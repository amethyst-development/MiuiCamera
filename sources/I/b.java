package I;

import A.C0644w3;
import V3.B;
import V3.InterfaceC1058a;
import android.util.SparseArray;
import com.android.camera.log.Log;
import com.hannto.avocado.lib.SendFileListener;
import com.hannto.avocado.lib.wlan.ProgressListener;
import com.hannto.laser.HanntoError;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ProgressListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3625a;

    public boolean a(int i10) {
        Log.d("ASDHandler", C0644w3.i("onASDChange spots = ", i10), new Object[0]);
        c cVar = (c) this.f3625a;
        int i11 = cVar.d;
        SparseArray<String> sparseArray = F.a.f2519a;
        boolean z4 = (sparseArray.get(i11, "negative") == "negative" && sparseArray.get(i10, "negative") == "negative") ? false : true;
        cVar.d = i10;
        if (z4) {
            H.m mVarA = cVar.a();
            Log.d("ASDHandler", "item=" + mVarA, new Object[0]);
            if (mVarA != null) {
                InterfaceC1058a interfaceC1058aA = InterfaceC1058a.a();
                if (interfaceC1058aA != null) {
                    interfaceC1058aA.Xc(mVarA);
                }
                return true;
            }
            B bA = B.a();
            if (bA != null) {
                bA.findBestWatermarkItem(89);
            }
        }
        return false;
    }

    @Override // com.hannto.avocado.lib.wlan.ProgressListener
    public void onFinished(boolean z4, HanntoError hanntoError) {
        ((SendFileListener) this.f3625a).onFinished(z4, hanntoError);
    }

    @Override // com.hannto.avocado.lib.wlan.ProgressListener
    public void onProgressChange(boolean z4, int i10, HanntoError hanntoError) {
        ((SendFileListener) this.f3625a).onProgressChange(z4, i10, hanntoError);
    }
}
