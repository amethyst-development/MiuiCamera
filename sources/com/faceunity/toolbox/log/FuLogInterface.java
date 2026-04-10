package com.faceunity.toolbox.log;

import com.faceunity.pta_helper.auth.BuildConfig;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0006J)\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/faceunity/toolbox/log/FuLogInterface;", "", "", al.f19808o, "LWe/s;", "info", "(Ljava/lang/String;)V", BuildConfig.BUILD_TYPE, "warn", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, "(Ljava/lang/String;Ljava/lang/Exception;)V", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public interface FuLogInterface {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static final class DefaultImpls {
        public static /* synthetic */ void error$default(FuLogInterface fuLogInterface, String str, Exception exc, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
            }
            if ((i10 & 2) != 0) {
                exc = null;
            }
            fuLogInterface.error(str, exc);
        }
    }

    void debug(String message);

    void error(String message, Exception exception);

    void info(String message);

    void warn(String message);
}
