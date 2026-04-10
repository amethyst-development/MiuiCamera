package M0;

import A.C0542c0;
import A.C0635v;
import A3.C0;
import A3.C0714o0;
import A3.C0737w0;
import L0.A;
import L0.EnumC0933z;
import L0.M;
import L0.c0;
import M0.f;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static f b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f5072a;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final A f5073a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5074c;

        public a(A a10, int i10, String str) {
            this.f5074c = i10;
            this.b = str;
            this.f5073a = a10;
        }

        public final EnumC0933z a() {
            int i10 = this.f5074c;
            return i10 == 1000 ? EnumC0933z.f4626c : F3.f.T().b0(i10) ? EnumC0933z.f4625a : EnumC0933z.b;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ConfigItem{mLayoutType=");
            sb2.append(this.f5073a);
            sb2.append(", mDescription='");
            sb2.append(this.b);
            sb2.append("', mPresentZoom=1.0, mCameraId=");
            return C0542c0.k(sb2, ", mRelativeZoom=1.0}", this.f5074c);
        }
    }

    public f() {
        int i10 = 0;
        ArrayList<a> arrayList = new ArrayList<>();
        this.f5072a = arrayList;
        synchronized (this) {
            if (arrayList.isEmpty()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.n0();
                arrayList.add(new a(d(0), F3.f.T().x(), "1X"));
                arrayList.add(new a(d(1), F3.f.T().m(), "front"));
                arrayList.sort(new M0.a(i10));
                Log.d("CameraIDManager", "getGridWindowConfig:" + arrayList.toString(), new Object[0]);
            }
        }
    }

    public static A d(final int i10) {
        return (A) Stream.of((Object[]) A.values()).filter(new Predicate() { // from class: M0.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((A) obj).f4496a == 20 + i10;
            }
        }).findFirst().get();
    }

    public static synchronized f f() {
        try {
            if (b == null) {
                b = new f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b;
    }

    public final int a(A a10) {
        return ((Integer) this.f5072a.stream().filter(new d(a10, 0)).findFirst().map(new C0635v(4)).orElse(-1)).intValue();
    }

    /* JADX DEBUG: Type inference failed for r2v5. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional<java.lang.String> */
    public final Optional<String> b(A a10) {
        return this.f5072a.stream().filter(new c0(a10, 1)).findFirst().map(new C0737w0(6));
    }

    public final EnumC0933z c(A a10) {
        return (EnumC0933z) this.f5072a.stream().filter(new M(a10, 1)).findFirst().map(new C0714o0(7)).orElse(EnumC0933z.b);
    }

    public final float e(final int i10) {
        return ((Float) this.f5072a.stream().filter(new Predicate() { // from class: M0.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((f.a) obj).f5074c == i10;
            }
        }).findFirst().map(new C0(2)).orElse(Float.valueOf(1.0f))).floatValue();
    }
}
