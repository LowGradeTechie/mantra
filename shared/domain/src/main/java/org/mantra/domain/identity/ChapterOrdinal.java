package org.mantra.domain.identity;
public final class ChapterOrdinal {
    public enum Convention { DECIMAL, DOT_PART, UNKNOWN }
    public final String label;
    public final Long millionths;
    public final int part;
    private ChapterOrdinal(String label,Long number,int part) {
        this.label=label; millionths=number; this.part=part;
    }
    public static ChapterOrdinal parse(String label,Convention convention) {
        if(convention==Convention.UNKNOWN || !label.matches("[+-]?[0-9]{1,6}(\\.[0-9]{1,6})?"))
            return new ChapterOrdinal(label,null,0);
        int dot=label.indexOf('.');
        String fraction=dot<0?"":label.substring(dot+1);
        long value=Long.parseLong(dot<0?label:label.substring(0,dot))*1000000L;
        int part=0;
        if(dot>=0 && convention==Convention.DOT_PART) {
            part=Integer.parseInt(fraction);
            if(part==0) return new ChapterOrdinal(label,null,0);
        } else value+=(label.startsWith("-")?-1:1)*Long.parseLong((fraction+"000000").substring(0,6));
        return new ChapterOrdinal(label,value,part);
    }
}
