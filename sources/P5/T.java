package P5;

import A.M2;
import A3.C0704l;
import V3.InterfaceC1087o0;
import android.content.Intent;
import android.os.SystemClock;
import com.android.camera.AutoLockManager;
import com.android.camera.log.LogK;
import com.android.camera.module.BaseModule;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import io.reactivex.CompletableEmitter;
import io.reactivex.functions.Consumer;
import l2.C2863a;
import v3.C3468l;
import v3.CountDownTimerC3469m;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class T implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6834a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6835c;

    public /* synthetic */ T(int i10, Object obj, Object obj2) {
        this.f6834a = i10;
        this.b = obj;
        this.f6835c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    @Override // io.reactivex.functions.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        switch (this.f6834a) {
            case 0:
                OfflineSessionManager.OfflineSessionState offlineSessionState = (OfflineSessionManager.OfflineSessionState) obj;
                ((Z) this.b).getClass();
                CompletableEmitter completableEmitter = (CompletableEmitter) this.f6835c;
                if (!completableEmitter.isDisposed() && offlineSessionState != OfflineSessionManager.OfflineSessionState.IDLE && offlineSessionState != OfflineSessionManager.OfflineSessionState.CLOSED) {
                    if (OfflineSessionManager.getInstance().isExitCamera()) {
                        LogK.d("MiCamera2", "closeCameraIfExiting: pending to close camera");
                        ca.d.b(new String[0]);
                    }
                    completableEmitter.onComplete();
                    break;
                }
                break;
            default:
                C3468l c3468l = (C3468l) this.b;
                com.android.camera.module.J j10 = (com.android.camera.module.J) this.f6835c;
                Boolean bool = (Boolean) obj;
                c3468l.f28971i = false;
                if (bool != null && bool.booleanValue()) {
                    if (j10.getCameraManager().x0()) {
                        boolean z4 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.z3()) {
                            j10.getZoomManager().x2(true);
                        }
                    }
                    ((BaseModule) j10).lockScreenOrientation(true);
                    V3.O0.impl().ifPresent(new C2863a(2));
                    M2.g("LiveMediaManager", "startVideoRecording process done");
                    com.android.camera.module.J j11 = c3468l.f28966a.get();
                    if (j11 != null) {
                        j11.getUserEventMgr().enableCameraControls(true);
                        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.start_video_recording"));
                        c3468l.f28968f = true;
                        c3468l.d = SystemClock.uptimeMillis();
                        j11.listenPhoneState(true);
                        if (j11.getModuleState().A()) {
                            j11.getModuleCallback().setClickEnable(false);
                        }
                        InterfaceC1087o0.impl().ifPresent(new C0704l(c3468l.f28968f, 3));
                        if (c3468l.f28968f) {
                            CountDownTimerC3469m countDownTimerC3469m = c3468l.e;
                            if (countDownTimerC3469m != null) {
                                countDownTimerC3469m.cancel();
                            }
                            CountDownTimerC3469m countDownTimerC3469m2 = new CountDownTimerC3469m(c3468l, 15500);
                            c3468l.e = countDownTimerC3469m2;
                            countDownTimerC3469m2.start();
                        }
                        j11.keepScreenOn();
                        AutoLockManager.a().c();
                        break;
                    }
                } else {
                    M2.g("LiveMediaManager", "startVideoRecording process done");
                    c3468l.b(false);
                    break;
                }
                break;
        }
    }
}
