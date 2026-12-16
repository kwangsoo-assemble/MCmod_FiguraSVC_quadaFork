package net.knownsh.figurasvc.svc;

import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

/**
 * 음성 조각의 소리 크기 — 0 ~ 1 (원작 FiguraSVC `373bfe24` 의 `voice.get_level` 과 같은 눈금).
 *
 * RMS → dBFS(-127 ~ 0) → (dBFS + 127) / 127. 무음 0 · 꽉 찬 소리 1.
 * ⓘ 원작은 RMS 를 `샘플 수 / 2` 로 나눠 약 3 dB 크게 쟀다 — 여기서는 바른 RMS 를 쓴다(원작보다 약 0.024 작다).
 */
public final class VoiceLevel {
    private static final double FLOOR_DB = -127.0;

    private VoiceLevel() {
    }

    public static double of(short[] pcm) {
        if (pcm == null || pcm.length == 0)
            return 0;
        double sum = 0;
        for (short s : pcm)
            sum += (double) s * s;
        return fromRms(Math.sqrt(sum / pcm.length));
    }

    /** PCM 표 — 0 번부터(이 판의 이벤트가 넘기는 꼴) · 1 번부터(Lua 에서 만든 표) 둘 다 받는다 */
    public static double of(LuaTable pcm) {
        double sum = 0;
        int n = 0;
        LuaValue zero = pcm.rawget(0);
        if (zero.isnumber()) {
            double v = zero.todouble();
            sum += v * v;
            n++;
        }
        int len = pcm.length();
        for (int i = 1; i <= len; i++) {
            LuaValue v = pcm.rawget(i);
            if (!v.isnumber())
                continue;
            double d = v.todouble();
            sum += d * d;
            n++;
        }
        return n == 0 ? 0 : fromRms(Math.sqrt(sum / n));
    }

    private static double fromRms(double rms) {
        if (rms <= 0)
            return 0;
        double db = Math.max(FLOOR_DB, Math.min(0.0, 20.0 * Math.log10(rms / Short.MAX_VALUE)));
        return (db - FLOOR_DB) / -FLOOR_DB;
    }
}
