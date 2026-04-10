package com.miui.mediaeditor.apiservice.exception;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0014B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/miui/mediaeditor/apiservice/exception/ApiException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "msg", "Lcom/miui/mediaeditor/apiservice/exception/ApiException$a;", IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, "", com.xiaomi.onetrack.h.b.a.f20279g, "<init>", "(Ljava/lang/String;Lcom/miui/mediaeditor/apiservice/exception/ApiException$a;Ljava/lang/Throwable;)V", "Ljava/lang/String;", "getMsg", "()Ljava/lang/String;", "Lcom/miui/mediaeditor/apiservice/exception/ApiException$a;", "getError", "()Lcom/miui/mediaeditor/apiservice/exception/ApiException$a;", "Ljava/lang/Throwable;", "getReason", "()Ljava/lang/Throwable;", "a", "apiservice_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ApiException extends Exception {
    private final a error;
    private final String msg;
    private final Throwable reason;

    public static abstract class a {

        /* JADX INFO: renamed from: com.miui.mediaeditor.apiservice.exception.ApiException$a$a, reason: collision with other inner class name */
        public static final class C0260a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0260a f18089a = new C0260a();
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f18090a = new b();
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f18091a = new c();
        }

        public static final class d extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final d f18092a = new d();
        }

        public static final class e extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final e f18093a = new e();
        }

        public static final class f extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final f f18094a = new f();
        }

        public static final class g extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final g f18095a = new g();
        }

        public static final class h extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final h f18096a = new h();
        }

        public static final class i extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final i f18097a = new i();
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 java.lang.String)
      (r2v0 com.miui.mediaeditor.apiservice.exception.ApiException$a)
      (wrap:java.lang.Throwable:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Throwable) : (r3v0 java.lang.Throwable))
     A[MD:(java.lang.String, com.miui.mediaeditor.apiservice.exception.ApiException$a, java.lang.Throwable):void (m)] (LINE:1) call: com.miui.mediaeditor.apiservice.exception.ApiException.<init>(java.lang.String, com.miui.mediaeditor.apiservice.exception.ApiException$a, java.lang.Throwable):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ApiException(String str, a aVar, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, aVar, (i10 & 4) != 0 ? null : th2);
    }

    public final a getError() {
        return this.error;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final Throwable getReason() {
        return this.reason;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiException(String msg, a error, Throwable th2) {
        super(msg, th2);
        l.f(msg, "msg");
        l.f(error, "error");
        this.msg = msg;
        this.error = error;
        this.reason = th2;
    }
}
