package rh;

import V3.InterfaceC1086o;
import com.android.camera.fragment.C1503g;
import v3.C3452D;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28037a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28038c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(Object obj, boolean z4, int i10, int i11) {
        this.f28037a = i11;
        this.d = obj;
        this.b = z4;
        this.f28038c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28037a) {
            case 0:
                boolean z4 = this.b;
                ((h) this.d).r(this.f28038c, z4);
                break;
            default:
                C3452D c3452d = (C3452D) this.d;
                c3452d.getClass();
                InterfaceC1086o.impl().ifPresent(new C1503g(c3452d, this.b, this.f28038c));
                break;
        }
    }
}
