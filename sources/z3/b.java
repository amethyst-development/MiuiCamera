package z3;

import A3.C0660a;
import A3.C0663a2;
import A3.C0664b;
import A3.C0675d2;
import A3.C0699j2;
import A3.G2;
import A3.Q0;
import A3.Y0;
import A3.Z0;
import A3.r2;
import A3.u2;
import A3.v2;
import A3.x2;
import A3.y2;
import A3.z2;
import Fc.l;
import Gc.c;
import H0.g;
import L0.C0931x;
import Rc.e;
import V3.B;
import V3.D;
import V3.E0;
import V3.F0;
import V3.G;
import V3.InterfaceC1060b;
import V3.InterfaceC1072h;
import V3.InterfaceC1098u0;
import V3.InterfaceC1104x0;
import V3.K0;
import V3.L0;
import V3.M0;
import V3.N;
import V3.O0;
import V3.Q;
import V3.U0;
import V3.V0;
import V3.W;
import V3.Y;
import V3.Z;
import V3.l1;
import V3.p1;
import Zc.h;
import android.content.ContentResolver;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.android.camera.module.video.r;
import com.xiaomi.camera.basic.Global;
import g3.C2625a;
import g3.C2626b;
import g5.InterfaceC2632a;
import g5.d;
import hd.f;
import i3.C2754a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements InterfaceC3738a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<ActivityBase> f30555a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f30556c;
    public ArrayList d;

    public b(Camera camera) {
        this.f30555a = new WeakReference<>(camera);
    }

    @Override // z3.InterfaceC3738a
    public final void a() {
        b(this.d);
    }

    public final synchronized void b(ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((S3.a) it.next()).unRegisterProtocol();
            }
            arrayList.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void c() {
        b(this.f30556c);
    }

    @SafeVarargs
    public final void d(Class<? extends S3.a>... clsArr) {
        if (this.f30556c == null) {
            this.f30556c = new ArrayList();
        }
        g(this.f30556c, clsArr);
    }

    @SafeVarargs
    public final void e(Class<? extends S3.a>... clsArr) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        g(this.b, clsArr);
    }

    @SafeVarargs
    public final void f(Class<? extends S3.a>... clsArr) {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        g(this.d, clsArr);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:126:0x03af */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [A3.Z0, android.content.BroadcastReceiver] */
    /* JADX WARN: Type inference failed for: r0v11, types: [A3.z2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12, types: [A3.Y0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13, types: [A3.V0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15, types: [A3.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16, types: [A3.G2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [A3.d2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v18, types: [Zc.h] */
    /* JADX WARN: Type inference failed for: r0v19, types: [Wc.b] */
    /* JADX WARN: Type inference failed for: r0v20, types: [hd.f] */
    /* JADX WARN: Type inference failed for: r0v21, types: [A3.v2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v22, types: [Rc.e] */
    /* JADX WARN: Type inference failed for: r0v26, types: [Fc.l] */
    /* JADX WARN: Type inference failed for: r0v27, types: [Hc.c] */
    /* JADX WARN: Type inference failed for: r0v28, types: [A3.j2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v29, types: [A3.x2] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v31, types: [I0.d] */
    /* JADX WARN: Type inference failed for: r0v32, types: [L0.x] */
    /* JADX WARN: Type inference failed for: r0v33, types: [A3.r2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v34, types: [g5.d] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v57, types: [A3.a2] */
    /* JADX WARN: Type inference failed for: r0v58, types: [A3.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v59, types: [S3.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [A3.u2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v60, types: [A3.Q0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.content.BroadcastReceiver, com.android.camera.module.video.r] */
    /* JADX WARN: Type inference failed for: r0v8, types: [t2.g] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, t2.f] */
    public final void g(ArrayList arrayList, Class[] clsArr) {
        ?? u2Var;
        String str;
        ActivityBase activityBase = this.f30555a.get();
        if (activityBase == null) {
            return;
        }
        for (Class cls : clsArr) {
            if (B.class.equals(cls)) {
                u2Var = new Q0();
                new com.android.camera.module.video.B();
                u2Var.f566c = 0;
                u2Var.f565a = activityBase;
            } else if (InterfaceC1072h.class.equals(cls)) {
                u2Var = new C0664b();
                u2Var.f643a = new Stack<>();
                LinkedList<Y> linkedList = InterfaceC1072h.f8959J;
                Iterator<Y> it = linkedList.iterator();
                while (it.hasNext()) {
                    u2Var.U5(it.next());
                }
                linkedList.clear();
            } else if (InterfaceC1104x0.class.equals(cls)) {
                u2Var = new C0663a2(activityBase);
            } else if (Z.class.equals(cls)) {
                C2626b c2626b = new C2626b();
                c2626b.f22201f = activityBase;
                ContentResolver contentResolver = Global.getContext().getContentResolver();
                try {
                    Log.d("HandleDetectorImpl", "getMiChargeValue start ", new Object[0]);
                    Object objF = Ec.a.f(Class.forName("miui.util.IMiCharge"), "getInstance", null, new Object[0]);
                    Log.d("HandleDetectorImpl", "getMiChargeValue IMiCharge " + objF, new Object[0]);
                    str = (String) Ec.a.d(objF, "getTypeCCommonInfo", new Class[]{String.class}, "getHandleColor");
                    Log.d("HandleDetectorImpl", "getMiChargeValue: methodName: getTypeCCommonInfo, nodeName: getHandleColor, value: " + str, new Object[0]);
                } catch (ClassNotFoundException e) {
                    Log.w("HandleDetectorImpl", "getMiChargeValue: " + e, new Object[0]);
                    str = "";
                }
                c2626b.f22200c = str;
                c2626b.f22199a = (c2626b.f22200c == null || c2626b.f22200c.isEmpty()) ? false : true;
                Log.d("HandleDetectorImpl", "initHandleConnectedState: mProHandleConnected = " + c2626b.f22199a + ", mProHandleColor = " + c2626b.f22200c, new Object[0]);
                if (Settings.Global.getInt(contentResolver, "is_bluetooth_photography_handle", 0) == 1) {
                    c2626b.b = true;
                    c2626b.d = Settings.Global.getString(contentResolver, "bluetooth_photography_handle_color");
                }
                Log.d("HandleDetectorImpl", "initHandleConnectedState: mLiteHandleConnected = " + c2626b.b + ", mLiteHandleColor = " + c2626b.d, new Object[0]);
                c2626b.f22202g = new IntentFilter("miui.intent.action.ACTION_HANDLE_STATE_CHANGED");
                c2626b.f22203h = new C2625a(c2626b);
                u2Var = c2626b;
            } else if (D.class.equals(cls)) {
                u2Var = new C2754a();
            } else if (InterfaceC2632a.class.equals(cls)) {
                u2Var = new d();
            } else if (E0.class.equals(cls)) {
                u2Var = new r2();
                u2Var.f805k = new r2.a();
                u2Var.f798a = activityBase;
                u2Var.b = activityBase.getApplicationContext();
                u2Var.f799c = new ArrayList();
                u2Var.d = new ArrayList();
            } else if (G.class.equals(cls)) {
                u2Var = new C0931x(activityBase.getResources());
            } else if (V3.Q0.class.equals(cls)) {
                u2Var = new I0.d(activityBase);
            } else if (V0.class.equals(cls)) {
                u2Var = new g();
            } else if (F0.class.equals(cls)) {
                u2Var = new x2(activityBase);
            } else if (InterfaceC1098u0.class.equals(cls)) {
                u2Var = new C0699j2();
                u2Var.b = activityBase.Si().f18266i;
                u2Var.f705a = new WeakReference<>(activityBase);
            } else if (c.class.equals(cls)) {
                boolean z4 = C3593b.f29847h;
                u2Var = C3593b.C0436b.f29857a.D0() ? new Hc.c(activityBase) : new l(activityBase);
            } else if (Rc.a.class.equals(cls)) {
                u2Var = new e(activityBase);
            } else if (O0.class.equals(cls)) {
                u2Var = new v2();
                u2Var.f832a = new WeakReference<>((Camera) activityBase);
            } else if (Yc.b.class.equals(cls)) {
                u2Var = new f(activityBase);
            } else if (Yc.g.class.equals(cls)) {
                u2Var = new Wc.b();
            } else if (Yc.f.class.equals(cls)) {
                u2Var = new h(activityBase);
            } else if (Y3.a.class.equals(cls)) {
                u2Var = new C0675d2();
                u2Var.f662i = -1;
                u2Var.f674u = null;
                u2Var.f658c = Global.getApplication();
                u2Var.f670q = activityBase.f11988k0;
                u2Var.f669p = new Handler(activityBase.getMainLooper());
            } else if (p1.class.equals(cls)) {
                u2Var = new G2();
                u2Var.f479j = 0;
                u2Var.f481l = -1;
                u2Var.f485p = 0L;
                u2Var.f473a = activityBase;
                u2Var.b = activityBase.getApplicationContext();
                u2Var.f474c = new Handler(Looper.getMainLooper());
            } else if (InterfaceC1060b.class.equals(cls)) {
                u2Var = new C0660a();
                u2Var.f633a = null;
                u2Var.b = 0;
            } else if (U0.class.equals(cls)) {
                u2Var = new y2();
            } else if (N.class.equals(cls)) {
                u2Var = new A3.V0();
                u2Var.f601m = 0;
                u2Var.f595g = activityBase;
                u2Var.f607s = activityBase.f11988k0;
                u2Var.f606r = new Handler(activityBase.getMainLooper());
            } else if (Q.class.equals(cls)) {
                u2Var = new Y0();
                u2Var.f621a = 0L;
                u2Var.b = 0L;
                u2Var.f624g = activityBase;
                u2Var.f626i = new Handler(activityBase.getMainLooper());
            } else if (l1.class.equals(cls)) {
                u2Var = new z2();
                u2Var.f849a = false;
                u2Var.b = 0L;
                u2Var.f850c = false;
            } else if (W.class.equals(cls)) {
                u2Var = new Z0();
                u2Var.f631a = (Camera) activityBase;
            } else if (L0.class.equals(cls)) {
                u2Var = new t2.f();
                u2Var.f28490c = -1;
                u2Var.b = (Camera) activityBase;
            } else if (M0.class.equals(cls)) {
                u2Var = new t2.g(activityBase);
            } else if (S3.e.class.equals(cls)) {
                u2Var = new r();
                u2Var.f15788a = false;
                u2Var.f15789c = false;
                u2Var.d = new WeakReference<>(activityBase);
            } else {
                if (!K0.class.equals(cls)) {
                    throw new RuntimeException("unknown protocol type");
                }
                u2Var = new u2();
                u2Var.f828a = new HashMap();
            }
            u2Var.registerProtocol();
            arrayList.add(u2Var);
        }
    }
}
