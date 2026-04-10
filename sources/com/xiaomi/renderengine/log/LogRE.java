package com.xiaomi.renderengine.log;

import A.W;
import Wb.f;
import com.android.camera.log.LogUtil;
import com.android.camera.log.Prefix;
import com.xiaomi.onetrack.h.d.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0007\u001a!\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\u0007\u001a!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\r\u0010\u0007\u001a!\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0007\u001a+\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u000f\u0010\u0013\u001a!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0007\"\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u0019\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001b\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a\"\u0014\u0010\u001c\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"", "tag", "getTag", "(Ljava/lang/String;)Ljava/lang/String;", "msg", "LWe/s;", "v", "(Ljava/lang/String;Ljava/lang/String;)V", "logReV", "d", "logReD", "c", "logReC", "k", "logReK", "w", "logReW", "", a.e, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "e", "logReE", "", "PREVIEW_LOOP", "Z", "LOG_TAG_PREFIX", "Ljava/lang/String;", "LOG_TAG_K", "LOG_TAG_C", "mi-gl-util_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LogRE {
    private static final boolean PREVIEW_LOOP = f.c("camera.debug.preview.loop", false);
    private static final String LOG_TAG_PREFIX = W.h(new StringBuilder(), Prefix.CAMERA_LOGTAG_PREFIX, "CRE_");
    private static final String LOG_TAG_K = "[K_PROCESS]_";
    private static final String LOG_TAG_C = "[LOOP]_";

    public static final void c(String tag, String str) {
        l.f(tag, "tag");
        if (PREVIEW_LOOP) {
            LogUtil.d(LOG_TAG_C + getTag(tag), str);
        }
    }

    public static final void d(String tag, String str) {
        l.f(tag, "tag");
        LogUtil.d(getTag(tag), str);
    }

    public static final void e(String tag, String str) {
        l.f(tag, "tag");
        LogUtil.e(getTag(tag), str);
    }

    private static final String getTag(String str) {
        return W.h(new StringBuilder(), LOG_TAG_PREFIX, str);
    }

    public static final void k(String tag, String str) {
        l.f(tag, "tag");
        LogUtil.d(LOG_TAG_K + getTag(tag), str);
    }

    public static final void v(String tag, String str) {
        l.f(tag, "tag");
        LogUtil.v(getTag(tag), str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void w(String tag, String str) {
        l.f(tag, "tag");
        LogUtil.w(getTag(tag), str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void w(String tag, String str, Throwable th2) {
        l.f(tag, "tag");
        LogUtil.w(getTag(tag), str, th2);
    }
}
