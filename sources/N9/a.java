package N9;

import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.lang.reflect.Method;
import qb.c;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5698a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5699c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(Object obj, int i10, int i11, int i12) {
        this.f5698a = i12;
        this.d = obj;
        this.b = i10;
        this.f5699c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5698a) {
            case 0:
                try {
                    ((Method) this.d).invoke(null, Global.getContext().getPackageName(), Integer.valueOf(this.b), Integer.valueOf(this.f5699c), Integer.valueOf(f.d()));
                    return;
                } catch (Exception e) {
                    Log.e("CameraOptManager", "adjBoostInvoke invoke error:" + e.getMessage(), e);
                    return;
                }
            default:
                c.i iVar = (c.i) this.d;
                int i10 = this.b;
                int i11 = this.f5699c;
                synchronized (iVar.f27701a.f27684l) {
                    try {
                        for (qb.b bVar : iVar.f27701a.f27684l) {
                            if (bVar != null) {
                                bVar.onDiscoveryResult(i10, i11);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
