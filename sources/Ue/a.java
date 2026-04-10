package Ue;

import A.RunnableC0556f;
import A.RunnableC0571i;
import A.RunnableC0578j1;
import A3.C2;
import Eg.C0843k;
import Eg.V;
import N3.c;
import Xb.p;
import android.os.SystemClock;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.C;
import com.hannto.laser.HanntoError;
import g.C2615a;
import g.C2616b;
import j6.C2802g;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.SocketTimeoutException;
import kotlin.jvm.internal.l;
import m7.AbstractC2963c;
import org.apache.xmlbeans.impl.common.NameUtil;
import vj.b;
import vj.d;
import vj.h;
import vj.j;
import vj.u;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements c, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8793a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.top.FragmentTopMenu.mi():void, vj.i.b.c(vj.m, java.lang.Object[]):java.lang.Object] */
    public /* synthetic */ a(Object obj) {
        this.f8793a = obj;
    }

    public static void d(AbstractC2963c abstractC2963c, HanntoError hanntoError) throws HanntoError {
        C2615a c2615a = abstractC2963c.f24110f;
        int i10 = c2615a.f22192a + 1;
        c2615a.f22192a = i10;
        if (i10 > 1) {
            throw hanntoError;
        }
    }

    @Override // N3.c
    public void T(String str) {
        FragmentTopMenu fragmentTopMenu = (FragmentTopMenu) this.f8793a;
        if (fragmentTopMenu.f14766W != null) {
            return;
        }
        Camera camera = (Camera) fragmentTopMenu.getActivity();
        if (C2802g.d()) {
            fragmentTopMenu.f14766W = p.b(camera, null, camera.getString(R.string.frc), camera.getString(R.string.frp), new RunnableC0556f(fragmentTopMenu, 16), null, null, camera.getString(R.string.ffo), new C2(fragmentTopMenu, 10));
        } else {
            fragmentTopMenu.f14766W = p.b(camera, null, camera.getString(R.string.fre), camera.getString(R.string.frn), new RunnableC0578j1(fragmentTopMenu, camera), null, null, camera.getString(android.R.string.cancel), new RunnableC0571i(fragmentTopMenu, 14));
        }
        fragmentTopMenu.f14766W.setCanceledOnTouchOutside(false);
    }

    @Override // vj.d
    public void a(b call, u uVar) {
        l.g(call, "call");
        boolean zIsSuccessful = uVar.f29770a.isSuccessful();
        C0843k c0843k = (C0843k) this.f8793a;
        if (!zIsSuccessful) {
            c0843k.resumeWith(We.l.a(new h(uVar)));
            return;
        }
        Object obj = uVar.b;
        if (obj != null) {
            c0843k.resumeWith(obj);
            return;
        }
        Object objTag = call.request().tag(j.class);
        if (objTag == null) {
            l.l();
            throw null;
        }
        StringBuilder sb2 = new StringBuilder("Response from ");
        Method method = ((j) objTag).f29686a;
        l.b(method, "method");
        Class<?> declaringClass = method.getDeclaringClass();
        l.b(declaringClass, "method.declaringClass");
        sb2.append(declaringClass.getName());
        sb2.append(NameUtil.PERIOD);
        sb2.append(method.getName());
        sb2.append(" was null but response body type was declared as non-null");
        c0843k.resumeWith(We.l.a(new We.d(sb2.toString())));
    }

    @Override // vj.d
    public void b(b call, Throwable t10) {
        l.g(call, "call");
        l.g(t10, "t");
        ((C0843k) this.f8793a).resumeWith(We.l.a(t10));
    }

    public C2616b c(AbstractC2963c abstractC2963c) throws HanntoError {
        byte[] bArr;
        HanntoError dVar;
        SystemClock.elapsedRealtime();
        while (true) {
            try {
                try {
                    bArr = (byte[]) ((Ae.b) this.f8793a).a(abstractC2963c).b;
                } catch (SocketTimeoutException unused) {
                    dVar = new g.d();
                }
            } catch (IOException unused2) {
                bArr = null;
            }
            try {
                SystemClock.elapsedRealtime();
                SystemClock.elapsedRealtime();
                return new C2616b(bArr);
            } catch (IOException unused3) {
                if (bArr != null) {
                    SystemClock.elapsedRealtime();
                    dVar = new HanntoError();
                } else {
                    dVar = new HanntoError();
                }
                d(abstractC2963c, dVar);
            }
            d(abstractC2963c, dVar);
        }
    }

    public void e(int i10) {
        V v2 = (V) this.f8793a;
        if (v2 != null) {
            v2.getClass();
            Log.e("ExifLimitCallback", "overrunTotalLength totalLength = " + i10, new Object[0]);
            L3.l.g().a(L3.a.f4698q0, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, new String[0]);
        }
    }

    public boolean f(int i10, String str) {
        if (i10 < 1024) {
            return true;
        }
        if (((V) this.f8793a) != null) {
            Log.w("ExifLimitCallback", "overrunIfdLength tagName = " + str + " ifdLength = " + i10, new Object[0]);
            L3.l.g().a(L3.a.f4700r0, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, new String[0]);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public a() {
        this.f8793a = null;
    }
}
