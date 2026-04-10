package com.xiaomi.microfilm.dualcam.mode;

import Tc.t;
import Tc.v;
import V3.A0;
import V3.c1;
import com.android.camera.R;
import com.android.camera.fragment.lighting.FragmentLightView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18752a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18753c;

    public /* synthetic */ h(Object obj, boolean z4, int i10) {
        this.f18752a = i10;
        this.f18753c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4 = this.b;
        Object obj = this.f18753c;
        switch (this.f18752a) {
            case 0:
                ((A0) obj).s0(z4);
                break;
            case 1:
                FragmentLightView fragmentLightView = (FragmentLightView) obj;
                fragmentLightView.getClass();
                c1 c1VarA = c1.a();
                int i10 = -1;
                switch (fragmentLightView.f14289g) {
                    case 160:
                        boolean z7 = fragmentLightView.f14290h;
                        fragmentLightView.f14290h = false;
                        if (z7) {
                            int i11 = fragmentLightView.f14291i;
                            String str = t.f8588a;
                            switch (i11) {
                                case 1:
                                    i10 = R.string.fuw;
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    i10 = R.string.fu5;
                                    break;
                                case 9:
                                    i10 = R.string.fu4;
                                    break;
                                case 10:
                                    i10 = R.string.fu9;
                                    break;
                            }
                            fragmentLightView.f14292j = i10;
                            if (c1VarA != null) {
                                if (i10 <= 0) {
                                    int i12 = fragmentLightView.f14293k;
                                    if (i12 > 0) {
                                        c1VarA.alertFaceDetect(true, i12);
                                    }
                                } else {
                                    c1VarA.alertFaceDetect(true, i10);
                                }
                            }
                            break;
                        }
                        break;
                    case 161:
                        boolean z10 = fragmentLightView.f14290h;
                        fragmentLightView.f14290h = false;
                        if (z10) {
                            int iD = t.d(fragmentLightView.f14288f);
                            fragmentLightView.f14293k = iD;
                            if (c1VarA != null && iD > 0) {
                                c1VarA.alertFaceDetect(true, iD);
                            }
                            break;
                        }
                        break;
                    case 162:
                        int iD2 = t.d(7);
                        if (c1VarA != null && iD2 != -1 && z4) {
                            c1VarA.alertFaceDetect(true, iD2);
                        }
                        break;
                }
                boolean z11 = fragmentLightView.e && !z4;
                if (z11) {
                    if (!fragmentLightView.b.getIsFocusingSuccess()) {
                        fragmentLightView.b.f16413c.f23273p = 2;
                    }
                } else if (fragmentLightView.b.getIsFocusingSuccess()) {
                    fragmentLightView.b.a();
                }
                Yc.f fVarA = Yc.f.a();
                if (fVarA != null && c1VarA != null) {
                    fVarA.sa(z11);
                    if (z11) {
                        v vVar = (v) Z.a.d().a(v.class);
                        c1VarA.alertFaceDetect(vVar.f8605f == 0 || vVar.c(), R.string.fua);
                        break;
                    } else if (fragmentLightView.f14293k < 0 && fragmentLightView.f14292j < 0) {
                        c1VarA.alertFaceDetect(true, R.string.fuw);
                        break;
                    }
                }
                break;
            default:
                Iterator it = ((ob.q) obj).b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onConnected(z4);
                }
                break;
        }
    }
}
