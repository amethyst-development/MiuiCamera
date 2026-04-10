package za;

import Xe.w;
import android.content.Context;
import com.android.camera.data.data.h;
import com.android.camera.data.data.k;
import com.android.camera.data.data.t;
import com.xiaomi.camera.basic.Global;
import j6.C2802g;
import java.util.List;
import kotlin.jvm.internal.l;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: za.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3767a extends com.android.camera.data.data.c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30669a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(t tVar) {
        boolean z4;
        t t10 = tVar;
        l.f(t10, "t");
        Context context = Global.getContext();
        l.e(context, "getContext(...)");
        if (Ag.c.x(context, "com.xiaomi.scanner") || (C3594c.f29867m && C2802g.c())) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            int i10 = t10.f12821a;
            z4 = isSupportMode(i10) && Z.a.f().I() && Z.a.f().O() && !h.c1(i10) && !h.A0(i10) && !C3290b.Z();
        }
        this.f30669a = z4;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return com.xiaomi.onetrack.util.a.f20365i;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return w.f10168a;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_scan_qrcode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalQRCode";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 163;
    }
}
