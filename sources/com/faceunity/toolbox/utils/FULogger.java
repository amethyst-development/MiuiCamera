package com.faceunity.toolbox.utils;

import android.util.Log;
import com.android.camera.data.data.c;
import com.xiaomi.onetrack.b.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0007¢\u0006\u0004\b\f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\rJ'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\rJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\rJ'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\rJ'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\rJ'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/faceunity/toolbox/utils/FULogger;", "", "<init>", "()V", "Lcom/faceunity/toolbox/utils/FULogger$LogLevel;", a.d, "LWe/s;", "setLogLevel", "(Lcom/faceunity/toolbox/utils/FULogger$LogLevel;)V", "", "tag", "msg", "v", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/Function0;", "unit", "(Ljava/lang/String;Llf/a;)V", "d", "i", "w", "e", "debugPrintStack", "logMsg", "(Lcom/faceunity/toolbox/utils/FULogger$LogLevel;Ljava/lang/String;Ljava/lang/String;)V", "(Lcom/faceunity/toolbox/utils/FULogger$LogLevel;Ljava/lang/String;Llf/a;)V", "PREFIX", "Ljava/lang/String;", "mLogLevel", "Lcom/faceunity/toolbox/utils/FULogger$LogLevel;", "LogLevel", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public final class FULogger {
    private static final String PREFIX = "FU-";
    public static final FULogger INSTANCE = new FULogger();
    private static LogLevel mLogLevel = LogLevel.OFF;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/faceunity/toolbox/utils/FULogger$LogLevel;", "", a.d, "", "(Ljava/lang/String;II)V", "getLevel$lib_toolbox_release", "()I", "VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", c.VALUE_OFF, "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
    public enum LogLevel {
        VERBOSE(0),
        DEBUG(1),
        INFO(2),
        WARN(3),
        ERROR(4),
        OFF(5);

        private final int level;

        LogLevel(int i10) {
            this.level = i10;
        }

        /* JADX INFO: renamed from: getLevel$lib_toolbox_release, reason: from getter */
        public final int getLevel() {
            return this.level;
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $EnumSwitchMapping$0 = iArr;
            LogLevel logLevel = LogLevel.VERBOSE;
            iArr[logLevel.ordinal()] = 1;
            LogLevel logLevel2 = LogLevel.DEBUG;
            iArr[logLevel2.ordinal()] = 2;
            LogLevel logLevel3 = LogLevel.INFO;
            iArr[logLevel3.ordinal()] = 3;
            LogLevel logLevel4 = LogLevel.WARN;
            iArr[logLevel4.ordinal()] = 4;
            LogLevel logLevel5 = LogLevel.ERROR;
            iArr[logLevel5.ordinal()] = 5;
            int[] iArr2 = new int[LogLevel.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[logLevel.ordinal()] = 1;
            iArr2[logLevel2.ordinal()] = 2;
            iArr2[logLevel3.ordinal()] = 3;
            iArr2[logLevel4.ordinal()] = 4;
            iArr2[logLevel5.ordinal()] = 5;
        }
    }

    private FULogger() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(String tag, String msg) {
        l.g(tag, "tag");
        l.g(msg, "msg");
        logMsg(LogLevel.DEBUG, tag, msg);
    }

    public static final void debugPrintStack(String tag, String msg) {
        l.g(tag, "tag");
        l.g(msg, "msg");
        LogLevel logLevel = LogLevel.INFO;
        logMsg(logLevel, tag, msg);
        String stackTraceString = Log.getStackTraceString(new Throwable());
        l.b(stackTraceString, "Log.getStackTraceString(Throwable())");
        logMsg(logLevel, tag, stackTraceString);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(String tag, String msg) {
        l.g(tag, "tag");
        l.g(msg, "msg");
        logMsg(LogLevel.ERROR, tag, msg);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(String tag, String msg) {
        l.g(tag, "tag");
        l.g(msg, "msg");
        logMsg(LogLevel.INFO, tag, msg);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void logMsg(LogLevel level, String tag, String msg) {
        l.g(level, "level");
        l.g(tag, "tag");
        l.g(msg, "msg");
        if (level.getLevel() < mLogLevel.getLevel()) {
            return;
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[level.ordinal()];
        if (i10 == 1) {
            Log.v(PREFIX.concat(tag), msg);
            return;
        }
        if (i10 == 2) {
            Log.d(PREFIX.concat(tag), msg);
            return;
        }
        if (i10 == 3) {
            Log.i(PREFIX.concat(tag), msg);
        } else if (i10 == 4) {
            Log.w(PREFIX.concat(tag), msg);
        } else {
            if (i10 != 5) {
                return;
            }
            Log.e(PREFIX.concat(tag), msg);
        }
    }

    public static final void setLogLevel(LogLevel level) {
        l.g(level, "level");
        mLogLevel = level;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void v(String tag, String msg) {
        l.g(tag, "tag");
        l.g(msg, "msg");
        logMsg(LogLevel.VERBOSE, tag, msg);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void w(String tag, String msg) {
        l.g(tag, "tag");
        l.g(msg, "msg");
        logMsg(LogLevel.WARN, tag, msg);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void d(String tag, InterfaceC2906a<? extends Object> unit) {
        l.g(tag, "tag");
        l.g(unit, "unit");
        logMsg(LogLevel.DEBUG, tag, unit);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void e(String tag, InterfaceC2906a<? extends Object> unit) {
        l.g(tag, "tag");
        l.g(unit, "unit");
        logMsg(LogLevel.ERROR, tag, unit);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void i(String tag, InterfaceC2906a<? extends Object> unit) {
        l.g(tag, "tag");
        l.g(unit, "unit");
        logMsg(LogLevel.INFO, tag, unit);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void v(String tag, InterfaceC2906a<? extends Object> unit) {
        l.g(tag, "tag");
        l.g(unit, "unit");
        logMsg(LogLevel.VERBOSE, tag, unit);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void w(String tag, InterfaceC2906a<? extends Object> unit) {
        l.g(tag, "tag");
        l.g(unit, "unit");
        logMsg(LogLevel.WARN, tag, unit);
    }

    public static final void logMsg(LogLevel level, String tag, InterfaceC2906a<? extends Object> unit) {
        l.g(level, "level");
        l.g(tag, "tag");
        l.g(unit, "unit");
        if (level.getLevel() < mLogLevel.getLevel()) {
            return;
        }
        int i10 = WhenMappings.$EnumSwitchMapping$1[level.ordinal()];
        if (i10 == 1) {
            Log.v(PREFIX.concat(tag), String.valueOf(unit.invoke()));
            return;
        }
        if (i10 == 2) {
            Log.d(PREFIX.concat(tag), String.valueOf(unit.invoke()));
            return;
        }
        if (i10 == 3) {
            Log.i(PREFIX.concat(tag), String.valueOf(unit.invoke()));
        } else if (i10 == 4) {
            Log.w(PREFIX.concat(tag), String.valueOf(unit.invoke()));
        } else {
            if (i10 != 5) {
                return;
            }
            Log.e(PREFIX.concat(tag), String.valueOf(unit.invoke()));
        }
    }
}
