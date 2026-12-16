package net.knownsh.figurasvc.svc;

import net.knownsh.figurasvc.FiguraSVC;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.lua.FiguraLuaRuntime;
import org.figuramc.figura.lua.LuaNotNil;
import org.figuramc.figura.lua.LuaWhitelist;
import org.figuramc.figura.lua.docs.LuaMethodDoc;
import org.figuramc.figura.lua.docs.LuaMethodOverload;
import org.figuramc.figura.lua.docs.LuaTypeDoc;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;

@LuaWhitelist
@LuaTypeDoc(name = "FiguraSVC", value = "svc")
public class FiguraSVCAPI {
    private final FiguraLuaRuntime runtime;
    private final Avatar owner;

    public FiguraSVCAPI(FiguraLuaRuntime runtime) {
        this.runtime = runtime;
        this.owner = runtime.owner;
    }

    @LuaWhitelist
    @LuaMethodDoc(
            overloads = {
                    @LuaMethodOverload(
                            argumentTypes = {LuaTable.class, Number.class},
                            argumentNames = {"pcm", "amplification"}
                    ),
            },
            value = "svc.amplify"
    )
    public LuaTable amplify(@LuaNotNil LuaTable table, Number amplification) {
        LuaTable result = new LuaTable();
        for (int i = 0; i < table.length(); i++) {
            short sample = table.get(i).toshort();
            int amplifiedSample = sample * amplification.shortValue();

            amplifiedSample = Math.max(Short.MIN_VALUE, Math.min(Short.MAX_VALUE, amplifiedSample));
            result.set(i + 1, LuaValue.valueOf((short) amplifiedSample));
        }
        return result;
    }

    /** smoothing 이 이만큼 안 불리면 0 부터 다시 — 말이 끊긴 뒤 옛 값이 남지 않게(원작과 같은 1 초) */
    private static final long SMOOTHING_RESET_NS = 1_000_000_000L;
    private double smoothed;
    private long smoothedAt;

    @LuaWhitelist
    @LuaMethodDoc(
            overloads = @LuaMethodOverload(
                    argumentTypes = LuaTable.class,
                    argumentNames = "pcm"
            ),
            value = "svc.get_level"
    )
    public double getLevel(@LuaNotNil LuaTable pcm) {
        return VoiceLevel.of(pcm);
    }

    // ⚠ HOST_MICROPHONE(음성 스레드 · 아바타 잠금 안)과 메인 스레드 양쪽에서 불릴 수 있다
    @LuaWhitelist
    @LuaMethodDoc(
            overloads = @LuaMethodOverload(
                    argumentTypes = {Number.class, Number.class},
                    argumentNames = {"level", "sensitivity"}
            ),
            value = "svc.smoothing"
    )
    public synchronized double smoothing(@LuaNotNil Number level, @LuaNotNil Number sensitivity) {
        long now = System.nanoTime();
        if (now - smoothedAt > SMOOTHING_RESET_NS)
            smoothed = 0;
        double k = Math.max(0.0, Math.min(1.0, sensitivity.doubleValue()));
        smoothed = k * level.doubleValue() + (1 - k) * smoothed;
        smoothedAt = now;
        return smoothed;
    }

    @LuaWhitelist
    @LuaMethodDoc(value = "svc.test")
    public void test() {
        FiguraSVC.LOGGER.info("svc.test Logged!");
    }

    @Override
    public String toString() {
        return "FiguraSVCAPI";
    }
}