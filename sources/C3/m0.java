package C3;

import A.C0592m0;
import A.C0606p;
import A.H0;
import A.N2;
import android.hardware.camera2.CaptureResult;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.log.LogC;
import com.android.camera.module.LongExposureModule;
import e6.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends B3.l<byte[], CaptureModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference<y2.b> f1538i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f1539j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f1540k;

    @Override // B3.d
    public final void a() {
        int i10;
        i.a[] aVarArrB = e6.i.b(u(null));
        String strA = Wb.f.a("debug_composition_index");
        boolean z4 = this.f1537h;
        if (z4 && !TextUtils.isEmpty(strA)) {
            i.a aVar = new i.a();
            aVar.f21620a = 11;
            try {
                aVar.b = Integer.valueOf(strA).intValue();
                aVarArrB = new i.a[]{aVar};
            } catch (Exception unused) {
                LogC.v("SmartCompositionSimpleASD", N2.g("Debug data exception: ", strA), new Object[0]);
            }
        }
        if (aVarArrB == null || aVarArrB.length <= 0) {
            return;
        }
        LogC.v("SmartCompositionSimpleASD", "CaptureResult ASDScene=" + Arrays.toString(aVarArrB), new Object[0]);
        ArrayList arrayList = this.f1539j;
        arrayList.clear();
        ArrayList arrayList2 = this.f1540k;
        arrayList2.clear();
        for (i.a aVar2 : aVarArrB) {
            if (aVar2.f21620a == 11 && (i10 = aVar2.b) != 1111111) {
                if (i10 > 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
                int i11 = aVar2.b;
                if (i11 <= 0) {
                    arrayList2.add(Integer.valueOf(i11));
                }
                if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
                    arrayList2.clear();
                }
            }
        }
        if (z4) {
            y2.g.impl().ifPresent(new H0(this, 2));
        }
        LogC.v("SmartCompositionSimpleASD", "Smart composition valide ASDScene: CompositionList=" + Arrays.toString(arrayList.toArray()) + ",DetectTipList=" + Arrays.toString(arrayList2.toArray()), new Object[0]);
        WeakReference<y2.b> weakReference = this.f1538i;
        (weakReference == null ? Optional.empty() : Optional.ofNullable(weakReference.get())).ifPresent(new C0592m0(this, 1));
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        WeakReference<y2.b> weakReference = this.f1538i;
        return (weakReference == null ? Optional.empty() : Optional.ofNullable(weakReference.get())).filter(new C0606p(1)).isPresent();
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "SmartCompositionSimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        return com.android.camera.data.data.v.X(((CaptureModule) this.f1067a).getModuleIndex(), this.b);
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<byte[]> t() {
        return d6.I.f20848u0.a();
    }
}
