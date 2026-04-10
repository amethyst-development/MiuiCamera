package com.xiaomi.asr.engine;

import com.xiaomi.asr.engine.impl.MultiWakeupEngineImpl;
import com.xiaomi.asr.engine.utils.MultiWakeupLog;

/* JADX INFO: loaded from: classes4.dex */
public class MultiWakeupEngine {
    private MultiWakeupEngine() {
    }

    public static void init() {
        MultiWakeupEngineImpl.getInstance().init();
    }

    public static void openLog(boolean z4) {
        MultiWakeupLog.openLog(z4);
    }

    public static void release() {
        MultiWakeupEngineImpl.getInstance().release();
    }

    public static void restart() {
        MultiWakeupEngineImpl.getInstance().restart();
    }

    public static void saveRecord(boolean z4, String str) {
        MultiWakeupEngineImpl.getInstance().saveRecord(z4, str);
    }

    public static void setListener(WVPListener wVPListener) {
        MultiWakeupEngineImpl.getInstance().setListener(wVPListener);
    }

    public static void start() {
        MultiWakeupEngineImpl.getInstance().start(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void stop() {
        MultiWakeupEngineImpl.getInstance().stop(5000L);
    }

    public static String wakeupVersion() {
        return MultiWakeupEngineImpl.getInstance().wakeupVersion();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void stop(int i10) {
        MultiWakeupEngineImpl.getInstance().stop(i10);
    }
}
