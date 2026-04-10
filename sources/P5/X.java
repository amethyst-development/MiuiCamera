package P5;

import A.S1;
import c4.AbstractC1425b;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Flowable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import lc.C2901c;
import vb.AbstractC3502a;
import vb.p;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements CompletableOnSubscribe, ObservableOnSubscribe, d.InterfaceC0269d, AbstractC3502a.InterfaceC0418a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6858a;
    public final /* synthetic */ Object b;

    public /* synthetic */ X(Object obj, Object obj2) {
        this.f6858a = obj;
        this.b = obj2;
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
        C2901c c2901c = (C2901c) this.b;
        ((NetBusManager) this.f6858a).getClass();
        NetBusManager.b(exc, c2901c);
    }

    @Override // vb.AbstractC3502a.InterfaceC0418a
    public void onError(int i10) {
        ((vb.s) this.f6858a).getClass();
        p.a aVar = (p.a) this.b;
        if (aVar != null) {
            aVar.onError(1, i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        AbstractC1425b abstractC1425b = (AbstractC1425b) this.f6858a;
        abstractC1425b.f11659a = observableEmitter;
        abstractC1425b.f(abstractC1425b, this.b);
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public void subscribe(CompletableEmitter completableEmitter) {
        Z z4 = (Z) this.f6858a;
        z4.getClass();
        ((Flowable) this.b).subscribe(new T(0, z4, completableEmitter), new A3.Q(completableEmitter, 3), new S1(1, z4, completableEmitter));
    }
}
