package B3;

import A.C0627t1;
import A3.U;
import B3.i;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j<M extends i> extends d<M> {
    public ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f1070f;

    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
    @Override // B3.d
    public final boolean i(CaptureResult captureResult) {
        if (!this.f1068c || !c()) {
            return false;
        }
        if (((Boolean) Optional.ofNullable(this.f1067a).map(new C0627t1(3)).map(new C0627t1(0)).map(new U(1)).orElse(Boolean.FALSE)).booleanValue() && !l()) {
            return false;
        }
        Iterator it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            c cVar = (c) it.next();
            if (cVar.f1066c) {
                boolean z4 = c.e;
                CaptureResult.Key<T> key = cVar.b;
                if (z4) {
                    Log.d("ASDTagHolder", key.getName(), new Object[0]);
                }
                ?? r42 = captureResult.get(key);
                if (r42 != 0) {
                    cVar.d = true ^ r42.equals(cVar.f1065a);
                } else {
                    cVar.d = cVar.f1065a != 0;
                }
                cVar.f1065a = r42;
            }
        }
        ArrayList<k> arrayList = this.f1070f;
        if (arrayList != null) {
            for (k kVar : arrayList) {
                kVar.f1071a = captureResult.getRequest().get(kVar.b);
            }
        }
        s();
        j(captureResult);
        a();
        return true;
    }

    @Override // B3.d
    public final boolean k() {
        this.e = new ArrayList();
        q();
        p();
        boolean zG = g();
        this.f1068c = zG;
        if (!zG) {
            return false;
        }
        this.f1068c = false;
        for (c cVar : this.e) {
            C0996g c0996g = this.b;
            String name = cVar.b.getName();
            boolean z4 = true;
            boolean z7 = name.startsWith("android") || C0998h.y3(c0996g, name);
            cVar.f1066c = z7;
            if (!this.f1068c && !z7) {
                z4 = false;
            }
            this.f1068c = z4;
        }
        return this.f1068c;
    }

    public final c m(CaptureResult.Key key) {
        c cVar = new c(key);
        this.e.add(cVar);
        return cVar;
    }

    public final void n(CaptureResult.Key key) {
        this.e.add(new c(key));
    }

    public boolean o() {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).d) {
                return true;
            }
        }
        return false;
    }

    public void p() {
    }

    public abstract void q();

    @Nullable
    public final <T> T r(int i10, T t10) {
        return ((c) this.e.get(i10)).f1065a != null ? ((c) this.e.get(i10)).f1065a : t10;
    }

    public abstract void s();
}
