package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import h2.C2674a;
import o3.C3083f;
import r2.C3211a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17313a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17314c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ A0(int i10, C3211a.C0391a c0391a) {
        this.f17313a = 2;
        this.f17314c = i10;
        this.b = c0391a;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f17313a) {
            case 0:
                return TopConfigItemUtil.getMotionCaptureItemBuilder$lambda$263$lambda$261((C3211a.C0391a) this.b, this.f17314c, (b0.L) obj);
            case 1:
                return TopConfigItemUtil.getNewMacroModeItemBuilder$lambda$279$lambda$277((C3211a.C0391a) this.b, this.f17314c, (f0.Y) obj);
            case 2:
                return TopConfigItemUtil.getSlowMotionFpsItemBuilder$lambda$356$lambda$354(this.f17314c, (C3211a.C0391a) this.b, (b0.Y) obj);
            default:
                FragmentActivity activity = (FragmentActivity) obj;
                kotlin.jvm.internal.l.f(activity, "activity");
                View viewFindViewById = activity.findViewById(((C2674a) ((C3083f) this.b).f27069a).a(this.f17314c));
                return Integer.valueOf(viewFindViewById != null ? viewFindViewById.getVisibility() == 0 ? 12 : 20 : 2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ A0(Object obj, int i10, int i11) {
        this.f17313a = i11;
        this.b = obj;
        this.f17314c = i10;
    }
}
