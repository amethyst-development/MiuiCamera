package A;

import android.os.HandlerThread;
import android.os.Trace;
import com.android.camera.CameraAppImpl;
import com.android.camera.module.BaseModule;

/* JADX INFO: renamed from: A.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0643w2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f418a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.CameraAppImpl.attachBaseContext(android.content.Context):void, com.android.camera.CameraAppImpl.onCreate():void, com.android.camera.module.BaseModule.init():void] */
    public /* synthetic */ RunnableC0643w2(int i10) {
        this.f418a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f418a) {
            case 0:
                int i10 = CameraAppImpl.f12143f;
                F3.f.T();
                break;
            case 1:
                L3.l lVarG = L3.l.g();
                lVarG.getClass();
                Trace.beginSection("initHandlerInfoMap");
                for (String str : L3.l.f4734u) {
                    HandlerThread handlerThread = new HandlerThread(str);
                    handlerThread.start();
                    lVarG.f4741i.put(str, new L3.i(handlerThread, handlerThread.getLooper()));
                }
                Trace.endSection();
                L3.l.g().i();
                break;
            default:
                BaseModule.lambda$init$2();
                break;
        }
    }
}
