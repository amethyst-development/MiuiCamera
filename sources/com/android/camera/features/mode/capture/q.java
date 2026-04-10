package com.android.camera.features.mode.capture;

import V3.InterfaceC1092r0;
import b0.I;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import f0.d0;
import java.util.ArrayList;
import java.util.function.Consumer;
import o3.C3080c;
import o3.C3081d;
import o3.C3083f;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13056a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13057c;
    public final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ q(d0 d0Var, I i10, int i11) {
        this.f13057c = d0Var;
        this.d = i10;
        this.b = i11;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13056a) {
            case 0:
                ((InterfaceC1092r0) obj).z1(O9.f.beauty_fragment_tab_name_makeups, ((d0) this.f13057c).A(), ((I) this.d).getComponentValue(this.b), false);
                break;
            default:
                C3080c c3080c = (C3080c) this.f13057c;
                c3080c.getClass();
                int i10 = this.b;
                C3081d c3081d = new C3081d(i10);
                int iIntValue = ((Integer) obj).intValue();
                c3081d.b();
                c3081d.f27063a = 1;
                c3081d.f27064c = iIntValue;
                c3081d.d = PsExtractor.VIDEO_STREAM_MASK;
                c3081d.f27067h = o3.p.f27104a;
                C3083f c3083f = c3080c.f27055c;
                p3.g gVarH = Ae.b.h(c3081d, c3083f);
                ArrayList arrayList = (ArrayList) this.d;
                arrayList.add(gVarH);
                C3081d c3081d2 = new C3081d(i10);
                c3081d2.b();
                c3081d2.f27063a = 20;
                c3081d2.f27064c = 0;
                arrayList.add(Ae.b.h(c3081d2, c3083f));
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ q(C3080c c3080c, int i10, ArrayList arrayList) {
        this.f13057c = c3080c;
        this.b = i10;
        this.d = arrayList;
    }
}
