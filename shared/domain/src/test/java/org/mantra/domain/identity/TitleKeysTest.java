package org.mantra.domain.identity;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.*;
import java.text.Normalizer;
import java.nio.file.*;

public class TitleKeysTest {
    @Test public void vectors() throws Exception {
        try(BufferedReader in=new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("/identity/title-vectors.tsv"),"UTF-8"))) {
            for(String line;(line=in.readLine())!=null;) {
                String[] v=line.split("\\t");
                assertEquals(v[1],new TitleKeys(v[0]).strict);
            }
        }
        assertEquals("cafe 21.10",new TitleKeys("Café–21.10").latinCandidate);
        assertThrows(java.nio.charset.CharacterCodingException.class,()->TitleKeys.decode(new byte[]{-1}));
        for(String bad:new String[]{"x\ny","\ud800","a\u0085b",new String(new char[513]).replace('\0','x')})
            assertThrows(IllegalArgumentException.class,()->new TitleKeys(bad));
    }
    @Test public void normalization() throws Exception {
        String dir=System.getenv("MANTRA_UCD7_DIR");
        org.junit.Assume.assumeNotNull(dir);
        int n=0;
        for(String line:Files.readAllLines(Paths.get(dir,"NormalizationTest.txt"))) {
            if(line.isEmpty() || !Character.isDigit(line.charAt(0)) && "ABCDEF".indexOf(line.charAt(0))<0) continue;
            String[] fields=line.split(";");
            for(int i=0;i<5;i++) {
                StringBuilder b=new StringBuilder();
                for(String s:fields[i].split(" ")) b.appendCodePoint(Integer.parseInt(s,16));
                fields[i]=b.toString();
            }
            for(int i=0;i<5;i++) assertEquals(fields[i<3?1:3],TitleKeys.normalize(fields[i],Normalizer.Form.NFC));
            n++;
        }
        assertTrue(n>18000);
    }
}
