package Tb;

import We.s;
import android.util.Size;
import androidx.fragment.app.FragmentManager;
import bb.InterfaceC1367a;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import he.C2702a;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import lf.l;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8529a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8530c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g(int i10, Object obj, Object obj2, Object obj3) {
        this.f8529a = i10;
        this.b = obj;
        this.f8530c = obj2;
        this.d = obj3;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f8530c;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (this.f8529a) {
            case 0:
                Disposable disposable = j.f8534a;
                j.c(null, (FragmentManager) ((WeakReference) obj4).get(), (String) obj2, (UpdateDialogFragment.a) obj3);
                break;
            default:
                InterfaceC1367a it = (InterfaceC1367a) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.p3((float[]) obj4, (C2702a.b) obj2, (Size) obj3);
                break;
        }
        return s.f9920a;
    }
}
