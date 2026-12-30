package org.mantra.reader.ui.settings;

public final class RenderPolicy {
    public enum Tier { BALANCED, CONSTRAINED, PRESSURE, REDUCED }
    private Tier cap = Tier.BALANCED, current = Tier.BALANCED;
    private final boolean[] slow = new boolean[12];
    private int index, count, clean;
    private long healthy;
    private boolean reduced;

    public void configure(boolean limited, boolean reduced) {
        this.reduced = reduced;
        cap = limited ? Tier.CONSTRAINED : Tier.BALANCED;
        if (current.ordinal() < cap.ordinal()) current = cap;
    }
    public Tier tier() { return reduced ? Tier.REDUCED : current; }
    public void reset(long now) {
        healthy = now;
        index = count = clean = 0;
        java.util.Arrays.fill(slow,false);
    }
    public void pressure(long now) {
        current = Tier.PRESSURE;
        reset(now);
    }
    public void frame(long millis,long now) {
        if (slow[index]) count--;
        if ((slow[index] = millis > 34)) count++;
        index = (index+1)%12;
        if (count >= 3) pressure(now);
        else if (index == 0) {
            clean = count == 0 ? clean+1 : 0;
            if (clean >= 3 && now-healthy >= 60000 && current.ordinal() > cap.ordinal()) {
                current = Tier.values()[current.ordinal()-1];
                reset(now);
            }
        }
    }
}
