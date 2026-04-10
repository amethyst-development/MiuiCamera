package E9;

import android.content.Context;
import com.android.camera.fragment.AbstractFragment;
import k3.g;
import z9.C3766a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2211a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2212c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(int i10, Object obj, Object obj2, Object obj3) {
        this.f2211a = i10;
        this.b = obj;
        this.f2212c = obj2;
        this.d = obj3;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.AbstractFragment.Ma(com.android.camera.fragment.AbstractFragment, k3.g, k3.g):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2211a) {
            case 0:
                C3766a.a((Context) this.b);
                D7.b.c("camera_feature", new b(), 4);
                break;
            default:
                ((AbstractFragment) this.b).lambda$onLayoutChange$1((g) this.f2212c, (g) this.d);
                break;
        }
    }
}
