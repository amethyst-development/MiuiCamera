package com.android.camera.features.mode.cinematic;

import V3.InterfaceC1084n;
import V3.InterfaceC1098u0;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13100a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13101c;

    public /* synthetic */ f(Object obj, int i10, int i11) {
        this.f13100a = i11;
        this.f13101c = obj;
        this.b = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment.zh(com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment, int, V3.n):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13100a) {
            case 0:
                ((InterfaceC1098u0) obj).I1(Float.valueOf((String) this.f13101c).floatValue(), this.b);
                break;
            default:
                ((BaseFilterFragment) this.f13101c).lambda$notifyItemChanged$1(this.b, (InterfaceC1084n) obj);
                break;
        }
    }
}
