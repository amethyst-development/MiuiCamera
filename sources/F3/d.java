package F3;

import A.B2;
import A.RunnableC0640w;
import A.W;
import P5.C0998h;
import Xb.G;
import android.hardware.camera2.CameraManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.room.QueryInterceptorDatabase;
import androidx.room.QueryInterceptorProgram;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.android.camera.log.Log;
import com.xiaomi.camera.mivi.qcom.MIVICaptureManagerQcomImpl;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import o3.C3080c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2673a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2674c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d(int i10, Object obj, Object obj2, Object obj3) {
        this.f2673a = i10;
        this.b = obj;
        this.f2674c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4;
        switch (this.f2673a) {
            case 0:
                e eVar = (e) this.b;
                CameraManager cameraManager = (CameraManager) this.f2674c;
                String[] strArr = (String[]) this.d;
                eVar.getClass();
                try {
                    Log.d("Camera2CompatAdapterRole", "E: initCameraCapabilitiesAsync()", new Object[0]);
                    for (String str : strArr) {
                        int i10 = Integer.parseInt(str);
                        synchronized (eVar) {
                            try {
                                z4 = eVar.b.size() == 0 || eVar.b.get(i10, null) == null;
                            } finally {
                            }
                        }
                        if (z4) {
                            eVar.S(i10, cameraManager);
                        }
                    }
                    synchronized (eVar) {
                        eVar.f2664f = true;
                        eVar.notifyAll();
                        break;
                    }
                    Log.d("Camera2CompatAdapterRole", "X: initCameraCapabilitiesAsync()", new Object[0]);
                } catch (Exception e) {
                    Log.e("Camera2CompatAdapterRole", W.d(e, "Failed to init CameraCapabilities: "), new Object[0]);
                    eVar.reset();
                }
                g gVar = eVar.f2678k;
                synchronized (gVar.f2681a) {
                    try {
                        gVar.d = true;
                        B2 b22 = gVar.f2682c;
                        if (b22 != null) {
                            b22.k(String.valueOf(gVar.b.N()), String.valueOf(gVar.b.k()), String.valueOf(gVar.b.c()), String.valueOf(gVar.b.u()), gVar.b.f2677j, gVar.b.f2663c);
                        }
                    } finally {
                    }
                    break;
                }
                synchronized (eVar) {
                    try {
                        if (eVar.isInitialized()) {
                            for (int i11 = 0; i11 < eVar.f2676i.size(); i11++) {
                                int iKeyAt = eVar.f2676i.keyAt(i11);
                                int iValueAt = eVar.f2676i.valueAt(i11);
                                if (eVar.b == null || eVar.b.get(iValueAt) == null) {
                                    Log.d("Camera2CompatAdapterRole", "mCapabilities.get(id)=null id=" + iValueAt, new Object[0]);
                                } else {
                                    Set<String> setF = eVar.b.get(iValueAt).F();
                                    float fL0 = C0998h.l0(eVar.b.get(iValueAt), false);
                                    if (setF == null || setF.isEmpty()) {
                                        Log.d("Camera2CompatAdapterRole", String.format(Locale.US, "role: %3d (%5.1f°) <-> %2d", Integer.valueOf(iKeyAt), Float.valueOf(fL0), Integer.valueOf(iValueAt)), new Object[0]);
                                    } else {
                                        Log.d("Camera2CompatAdapterRole", String.format(Locale.US, "role: %3d (%5.1f°) <-> %2d = %s", Integer.valueOf(iKeyAt), Float.valueOf(fL0), Integer.valueOf(iValueAt), setF), new Object[0]);
                                    }
                                }
                                break;
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 1:
                QueryInterceptorDatabase.query$lambda$8((QueryInterceptorDatabase) this.b, (SupportSQLiteQuery) this.f2674c, (QueryInterceptorProgram) this.d);
                return;
            case 2:
                ((MIVICaptureManagerQcomImpl) this.b).lambda$notifyFinish$1((ResultOutputData) this.f2674c, (String) this.d);
                return;
            default:
                C3080c.a aVar = (C3080c.a) this.b;
                aVar.getClass();
                boolean zC = G.c();
                int i12 = 0;
                String str2 = aVar.f27061a;
                if (!zC) {
                    Log.d(str2, "commit task run on work thread." + Thread.currentThread().getName(), new Object[0]);
                    return;
                }
                FragmentActivity fragmentActivity = (FragmentActivity) this.f2674c;
                if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                    Log.w(str2, "process skip caz activity is null or is finishing or destroyed!", new Object[0]);
                    return;
                }
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.runOnCommit(new RunnableC0640w(12, aVar, (c2.c) this.d));
                while (true) {
                    List<p3.g> list = aVar.b;
                    if (i12 >= list.size()) {
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        Log.v(str2, "apply end");
                        return;
                    }
                    p3.g gVar2 = list.get(i12);
                    boolean zC2 = gVar2.c();
                    C3080c c3080c = aVar.d;
                    if (zC2) {
                        gVar2.d(fragmentActivity, (Fragment) aVar.f27062c.poll(), c3080c.f27056f, fragmentTransactionBeginTransaction);
                    } else {
                        gVar2.d(fragmentActivity, null, c3080c.f27056f, fragmentTransactionBeginTransaction);
                    }
                    i12++;
                }
                break;
        }
    }
}
