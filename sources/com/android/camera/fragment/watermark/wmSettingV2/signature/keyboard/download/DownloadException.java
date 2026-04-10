package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/download/DownloadException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "msg", "", IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/download/DownloadException$ERROR;", "<init>", "(Ljava/lang/String;Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/download/DownloadException$ERROR;)V", "getMsg", "()Ljava/lang/String;", "getError", "()Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/download/DownloadException$ERROR;", "ERROR", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DownloadException extends Exception {
    private final a error;
    private final String msg;

    public static abstract class a {

        /* JADX INFO: renamed from: com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException$a$a, reason: collision with other inner class name */
        public static final class C0213a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0213a f15310a = new C0213a();
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f15311a = new b();
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f15312a = new c();
        }

        public static final class d extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f15313a = new d();
        }

        public static final class e extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f15314a = new e();
        }

        public static final class f extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final f f15315a = new f();
        }

        public static final class g extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final g f15316a = new g();
        }

        public static final class h extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final h f15317a = new h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadException(String msg, a error) {
        super(msg);
        l.f(msg, "msg");
        l.f(error, "error");
        this.msg = msg;
        this.error = error;
    }

    public final a getError() {
        return this.error;
    }

    public final String getMsg() {
        return this.msg;
    }
}
