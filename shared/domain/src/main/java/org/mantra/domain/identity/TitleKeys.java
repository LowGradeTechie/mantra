package org.mantra.domain.identity;
import java.nio.ByteBuffer;
import java.nio.charset.*;
import java.text.Normalizer;
import java.util.Arrays;
import static org.mantra.domain.identity.Unicode7Tables.*;

public final class TitleKeys {
    public final String original, strict, tokens, latinCandidate;
    public static TitleKeys decode(byte[] bytes) throws CharacterCodingException {
        return new TitleKeys(StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(bytes)).toString());
    }
    private static boolean in(int[] ranges,int cp) {
        int i=Arrays.binarySearch(ranges,cp);
        return i>=0 || (i&1)==0;
    }
    public static String nfc(String text) { return normalize(text,Normalizer.Form.NFC); }
    static String normalize(String text, Normalizer.Form form) {
        StringBuilder out=new StringBuilder();
        int start=0;
        for(int i=0;i<text.length();) {
            int cp=text.codePointAt(i);
            if(cp>=0xd800 && cp<=0xdfff) throw new IllegalArgumentException("surrogate");
            if(!in(assigned,cp)) {
                out.append(Normalizer.normalize(text.substring(start,i),form)).appendCodePoint(cp);
                start=i+Character.charCount(cp);
            }
            i+=Character.charCount(cp);
        }
        return out.append(Normalizer.normalize(text.substring(start),form)).toString();
    }
    public TitleKeys(String raw) {
        original=raw;
        int a=0,b=raw.length();
        while(a<b && in(space,raw.codePointAt(a))) a+=Character.charCount(raw.codePointAt(a));
        while(b>a && in(space,raw.codePointBefore(b))) b-=Character.charCount(raw.codePointBefore(b));
        if(a==b || raw.codePointCount(a,b)>512) throw new IllegalArgumentException("length");
        String text=normalize(raw.substring(a,b),Normalizer.Form.NFC);
        StringBuilder out=new StringBuilder();
        boolean gap=false;
        for(int i=0;i<text.length();) {
            int cp=text.codePointAt(i);
            i+=Character.charCount(cp);
            if(cp<32 || cp>=127 && cp<=159) throw new IllegalArgumentException("control");
            if(in(space,cp)) { gap=true; continue; }
            if(gap) out.append(' ');
            gap=false;
            if(cp>=0xff01 && cp<=0xff5e) cp-=0xfee0;
            int index=Arrays.binarySearch(keys,cp);
            if(index<0) out.appendCodePoint(cp);
            else for(int k=offsets[index];k<offsets[index+1];k++) out.appendCodePoint(values[k]);
        }
        strict=normalize(out.toString(),Normalizer.Form.NFC);
        out.setLength(0);
        for(int i=0;i<strict.length();) {
            int cp=strict.codePointAt(i), next=i+Character.charCount(cp);
            boolean numeric=i>0 && next<strict.length() && in(decimal,strict.codePointBefore(i))
                && in(decimal,strict.codePointAt(next));
            out.appendCodePoint(in(punct,cp) && !numeric ? 32 : cp);
            i=next;
        }
        tokens=out.toString().trim().replaceAll(" +"," ");
        text=normalize(tokens,Normalizer.Form.NFD);
        out.setLength(0);
        boolean base=false;
        for(int i=0;i<text.length();) {
            int cp=text.codePointAt(i);
            i+=Character.charCount(cp);
            if(!in(mark,cp)) base=in(latin,cp);
            else if(base) continue;
            out.appendCodePoint(cp);
        }
        latinCandidate=normalize(out.toString(),Normalizer.Form.NFC);
    }
}

