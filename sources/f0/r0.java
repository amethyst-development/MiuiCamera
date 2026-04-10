package f0;

import V3.InterfaceC1061b0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import f0.w0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21927a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21928c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r0(int i10, Object obj, Object obj2, Object obj3) {
        this.f21927a = i10;
        this.b = obj;
        this.f21928c = obj2;
        this.d = obj3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f21927a) {
            case 0:
                Object objV = ((s0) this.b).v((Class) obj);
                if (objV instanceof w0) {
                    ((w0) objV).c((w0.a) this.f21928c);
                } else if (objV instanceof com.android.camera.data.data.k) {
                    ((com.android.camera.data.data.k) objV).c((com.android.camera.data.data.t) this.d);
                }
                break;
            default:
                p3.n nVar = (p3.n) this.b;
                nVar.getClass();
                Fragment fragmentB = nVar.b(((FragmentActivity) this.f21928c).getSupportFragmentManager(), ((T.c) obj).f8495a);
                if (fragmentB != 0) {
                    if (fragmentB instanceof InterfaceC1061b0) {
                        ((InterfaceC1061b0) fragmentB).pendingGone(true);
                    }
                    ((FragmentTransaction) this.d).remove(fragmentB);
                }
                break;
        }
    }
}
