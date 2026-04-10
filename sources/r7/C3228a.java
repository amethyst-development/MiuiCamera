package r7;

import A.C0535a3;
import Dc.a;
import E2.x;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import n7.AbstractC3005a;
import s7.C3319a;

/* JADX INFO: renamed from: r7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3228a extends AbstractC3005a implements Dc.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Dc.a f27870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f27871j;

    /* JADX INFO: renamed from: r7.a$a, reason: collision with other inner class name */
    public class C0392a implements AbstractC3005a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3319a f27872a;
        public final /* synthetic */ Bundle b;

        public C0392a(C3319a c3319a, Bundle bundle) {
            this.f27872a = c3319a;
            this.b = bundle;
        }

        @Override // n7.AbstractC3005a.b
        public final void run() throws RemoteException {
            Dc.a aVar = C3228a.this.f27870i;
            if (aVar == null) {
                x.f("CheckUpdateServiceProxy", "ICheckUpdateManager is null");
            } else {
                this.f27872a.set(aVar.p(this.b));
            }
        }
    }

    /* JADX INFO: renamed from: r7.a$b */
    public class b implements AbstractC3005a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3319a f27874a;

        public b(C3319a c3319a) {
            this.f27874a = c3319a;
        }

        @Override // n7.AbstractC3005a.b
        public final void run() throws RemoteException {
            Dc.a aVar = C3228a.this.f27870i;
            if (aVar == null) {
                x.f("CheckUpdateServiceProxy", "ICheckUpdateManager is null");
            } else {
                this.f27874a.set(Boolean.valueOf(aVar.t()));
            }
        }
    }

    /* JADX INFO: renamed from: r7.a$c */
    public class c implements AbstractC3005a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3319a f27875a;

        public c(C3319a c3319a) {
            this.f27875a = c3319a;
        }

        @Override // n7.AbstractC3005a.b
        public final void run() throws RemoteException {
            Dc.a aVar = C3228a.this.f27870i;
            if (aVar == null) {
                x.f("CheckUpdateServiceProxy", "ICheckUpdateManager is null");
            } else {
                this.f27875a.set(Boolean.valueOf(aVar.f()));
            }
        }
    }

    public static C3228a x0(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent();
        intent.putExtra("packageName", C0535a3.i().getPackageName());
        intent.setComponent(new ComponentName(str, "com.xiaomi.market.marketsdk.MarketSdkCheckUpdateService"));
        return new C3228a(context, intent);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }

    @Override // Dc.a
    public final boolean f() throws RemoteException {
        C3319a c3319a = new C3319a();
        v0(new c(c3319a));
        w0();
        if (c3319a.isDone()) {
            return ((Boolean) c3319a.get()).booleanValue();
        }
        return false;
    }

    @Override // Dc.a
    public final Bundle p(Bundle bundle) throws RemoteException {
        C3319a c3319a = new C3319a();
        v0(new C0392a(c3319a, bundle));
        w0();
        if (c3319a.isDone()) {
            return (Bundle) c3319a.get();
        }
        return null;
    }

    @Override // Dc.a
    public final boolean t() throws RemoteException {
        C3319a c3319a = new C3319a();
        v0(new b(c3319a));
        w0();
        this.f27871j = this.f27870i != null;
        if (c3319a.isDone()) {
            return ((Boolean) c3319a.get()).booleanValue();
        }
        return false;
    }

    @Override // n7.AbstractC3005a
    public final void u0(IBinder iBinder) {
        Dc.a aVar;
        int i10 = a.AbstractBinderC0022a.f1914a;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.market.ICheckUpdateManager");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof Dc.a)) {
                a.AbstractBinderC0022a.C0023a c0023a = new a.AbstractBinderC0022a.C0023a();
                c0023a.f1915a = iBinder;
                aVar = c0023a;
            } else {
                aVar = (Dc.a) iInterfaceQueryLocalInterface;
            }
        }
        this.f27870i = aVar;
    }
}
