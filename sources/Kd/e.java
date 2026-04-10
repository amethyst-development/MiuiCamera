package Kd;

import A.RunnableC0571i;
import A.S3;
import A.Z;
import C3.r;
import H.m;
import Xb.p;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.aiwatermark.adapter.WatermarkAdapter;
import com.android.camera.log.LogU;
import j6.C2802g;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements N3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4373a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4374c;
    public Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e() {
        this.f4374c = new ArrayList();
        this.d = new HashMap();
        new HashMap();
    }

    @Override // N3.c
    public void T(String str) {
        WatermarkAdapter watermarkAdapter = (WatermarkAdapter) this.d;
        if (watermarkAdapter.f13516c != null) {
            return;
        }
        boolean zD = C2802g.d();
        FragmentActivity fragmentActivity = watermarkAdapter.b;
        if (zD) {
            watermarkAdapter.f13516c = p.b(fragmentActivity, null, fragmentActivity.getString(R.string.frc), fragmentActivity.getString(R.string.frp), new RunnableC0571i(watermarkAdapter, 6), null, null, fragmentActivity.getString(R.string.ffo), new Z(watermarkAdapter, 9));
        } else {
            watermarkAdapter.f13516c = p.b(fragmentActivity, null, fragmentActivity.getString(R.string.fre), fragmentActivity.getString(R.string.frn), new r(1, watermarkAdapter, fragmentActivity), null, null, fragmentActivity.getString(android.R.string.cancel), new S3(watermarkAdapter, 13));
        }
        watermarkAdapter.f13516c.setCanceledOnTouchOutside(false);
    }

    public void a() {
        LogU.i("WatermarkAdapter", "onPermissionResult result =true");
        q3.b.j().f(true);
        o.F0(true);
        ((WatermarkAdapter) this.d).j(this.f4373a, this.b, (m) this.f4374c);
    }

    public e(WatermarkAdapter watermarkAdapter, String str, int i10, m mVar) {
        this.d = watermarkAdapter;
        this.f4373a = str;
        this.b = i10;
        this.f4374c = mVar;
    }
}
