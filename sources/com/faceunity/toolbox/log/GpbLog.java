package com.faceunity.toolbox.log;

import com.faceunity.core.controller.bodyBeauty.BodyBeautyParam;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.b.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/faceunity/toolbox/log/GpbLog;", "", "", "enable", "LWe/s;", "enablePrint", "(Z)V", "", al.f19808o, "tag", "logV", "(Ljava/lang/String;Ljava/lang/String;)V", "logD", "logI", "logW", "logE", "Lcom/faceunity/toolbox/log/GpbLog$LogLevel;", "logLevel", "log", "(Ljava/lang/String;Lcom/faceunity/toolbox/log/GpbLog$LogLevel;Ljava/lang/String;)V", "LogLevel", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public interface GpbLog {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static final class DefaultImpls {
        public static void logD(GpbLog gpbLog, String message, String tag) {
            l.g(message, "message");
            l.g(tag, "tag");
            gpbLog.log(message, LogLevel.Debug, tag);
        }

        public static /* synthetic */ void logD$default(GpbLog gpbLog, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logD");
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            gpbLog.logD(str, str2);
        }

        public static void logE(GpbLog gpbLog, String message, String tag) {
            l.g(message, "message");
            l.g(tag, "tag");
            gpbLog.log(message, LogLevel.Error, tag);
        }

        public static /* synthetic */ void logE$default(GpbLog gpbLog, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logE");
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            gpbLog.logE(str, str2);
        }

        public static void logI(GpbLog gpbLog, String message, String tag) {
            l.g(message, "message");
            l.g(tag, "tag");
            gpbLog.log(message, LogLevel.Info, tag);
        }

        public static /* synthetic */ void logI$default(GpbLog gpbLog, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logI");
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            gpbLog.logI(str, str2);
        }

        public static void logV(GpbLog gpbLog, String message, String tag) {
            l.g(message, "message");
            l.g(tag, "tag");
            gpbLog.log(message, LogLevel.Verbose, tag);
        }

        public static /* synthetic */ void logV$default(GpbLog gpbLog, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logV");
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            gpbLog.logV(str, str2);
        }

        public static void logW(GpbLog gpbLog, String message, String tag) {
            l.g(message, "message");
            l.g(tag, "tag");
            gpbLog.log(message, LogLevel.Warn, tag);
        }

        public static /* synthetic */ void logW$default(GpbLog gpbLog, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logW");
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            gpbLog.logW(str, str2);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/faceunity/toolbox/log/GpbLog$LogLevel;", "", a.d, "", "(Ljava/lang/String;II)V", "Verbose", BodyBeautyParam.IS_DEBUG, "Info", "Warn", "Error", "Assert", "lib_toolbox_release"}, k = 1, mv = {1, 1, 15})
    public enum LogLevel {
        Verbose(0),
        Debug(1),
        Info(2),
        Warn(3),
        Error(4),
        Assert(5);

        LogLevel(int i10) {
        }
    }

    void enablePrint(boolean enable);

    void log(String message, LogLevel logLevel, String tag);

    void logD(String message, String tag);

    void logE(String message, String tag);

    void logI(String message, String tag);

    void logV(String message, String tag);

    void logW(String message, String tag);
}
