package E2;

import com.android.camera.log.Log;
import com.android.camera.module.pano.PanoramaModule;
import com.android.camera.module.video.B;
import com.android.camera.module.video.D;
import io.reactivex.functions.Action;
import java.io.File;
import java.io.FileNotFoundException;
import miuix.appcompat.app.ProgressDialog;
import p4.C3134a;
import q4.C3178b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2120a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f2120a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.f2120a) {
            case 0:
                ProgressDialog progressDialog = (ProgressDialog) this.b;
                if (progressDialog.isShowing()) {
                    progressDialog.dismiss();
                }
                break;
            case 1:
                ((PanoramaModule) this.b).savePanoramaPicture();
                break;
            default:
                com.android.camera.module.video.x xVar = (com.android.camera.module.video.x) this.b;
                xVar.e.f15720x = Long.MAX_VALUE;
                Log.d("RecorderController", "motionDetectionRestart E", new Object[0]);
                try {
                    xVar.j();
                    xVar.e.b();
                    xVar.e.a();
                    xVar.b();
                    xVar.c();
                    xVar.f15811a.j(xVar.m());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    B b = xVar.e;
                    b.f15711o = D.c(b.f15708l.get(), xVar.e.f15711o, jCurrentTimeMillis);
                    B b4 = xVar.e;
                    int i10 = b4.f15712p;
                    int i11 = b4.f15708l.get();
                    B b10 = xVar.e;
                    b4.f15710n = D.f(b4, i10, i11, b10.f15711o, b10.f15704h, b10.i(), false, true);
                    B b11 = xVar.e;
                    C3134a c3134a = b11.f15705i;
                    c3134a.d = b11.f15710n;
                    c3134a.k(xVar.f15811a, true);
                    xVar.e.f15714r = new File(xVar.f15818k, xVar.e.f15710n.getAsString("_display_name")).getPath();
                    xVar.f15811a.d(xVar.e());
                    xVar.i();
                    xVar.n(0, xVar.e);
                } catch (Exception e) {
                    Log.e("RecorderController", "prepare failed for " + xVar.e.f15705i.d() + ";" + (e instanceof FileNotFoundException ? C3178b.a(xVar.e.f15705i.d()) : ""), e);
                    xVar.j();
                }
                Log.d("RecorderController", "motionDetectionRestart X", new Object[0]);
                break;
        }
    }
}
