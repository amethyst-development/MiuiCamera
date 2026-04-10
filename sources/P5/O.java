package P5;

import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.util.Size;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f6809a = new j(3);
    public static final k b = new k(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f6810c = new l(3);
    public static final m d = new m(3);
    public static final n e = new n(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f6811f = new o(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f6812g = new p(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q f6813h = new q(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final r f6814i = new r(3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f6815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f6816k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f6817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f6818m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f6819n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f6820o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final g f6821p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final h f6822q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final i f6823r;

    public class a extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            boolean zA3;
            int iA = F3.f.T().A();
            if (iA != -1) {
                C0996g c0996gO = F3.f.T().O(iA);
                Size sizeL = C3593b.l(C3593b.C0436b.f29857a.e.z0());
                zA3 = (c0996gO == null || sizeL == null) ? false : C0998h.A3(c0996gO, sizeL);
            }
            return Boolean.valueOf(zA3);
        }
    }

    public class b extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            boolean zA3;
            int iX = F3.f.T().x();
            if (iX != -1) {
                C0996g c0996gO = F3.f.T().O(iX);
                Size sizeL = C3593b.l(C3593b.C0436b.f29857a.e.w0());
                zA3 = (c0996gO == null || sizeL == null) ? false : C0998h.A3(c0996gO, sizeL);
            }
            return Boolean.valueOf(zA3);
        }
    }

    public class c extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            boolean zA3;
            int iJ = F3.f.T().j();
            if (iJ != -1) {
                C0996g c0996gO = F3.f.T().O(iJ);
                Size sizeL = C3593b.l(C3593b.C0436b.f29857a.e.v0());
                zA3 = (c0996gO == null || sizeL == null) ? false : C0998h.A3(c0996gO, sizeL);
            }
            return Boolean.valueOf(zA3);
        }
    }

    public class d extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            boolean zA3;
            int iS = F3.f.T().s();
            if (iS != -1) {
                C0996g c0996gO = F3.f.T().O(iS);
                Size sizeL = C3593b.l(C3593b.C0436b.f29857a.e.y0());
                zA3 = (c0996gO == null || sizeL == null) ? false : C0998h.A3(c0996gO, sizeL);
            }
            return Boolean.valueOf(zA3);
        }
    }

    public class e extends A5.a {
        @Override // A5.a
        public final Object c() {
            C0996g c0996gO;
            int iM = F3.f.T().m();
            HashMap<Float, Integer> mapI = (iM == -1 || (c0996gO = F3.f.T().O(iM)) == null) ? null : c0996gO.I();
            return mapI == null ? new HashMap() : mapI;
        }
    }

    public class f extends A5.a {
        @Override // A5.a
        public final Object c() {
            C0996g c0996gO;
            final HashMap map = new HashMap();
            int iM = F3.f.T().m();
            if (iM != -1 && (c0996gO = F3.f.T().O(iM)) != null) {
                c0996gO.G().forEach(new BiConsumer() { // from class: P5.P
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        HashMap map2 = map;
                        map2.put((Float) obj2, (Integer) obj);
                    }
                });
            }
            return map;
        }
    }

    public class g extends A5.a {
        @Override // A5.a
        public final Object c() {
            C0996g c0996gO = F3.f.T().O(F3.f.T().l() == -1 ? F3.f.T().w() : F3.f.T().l());
            HashMap<Float, Integer> mapI = c0996gO != null ? c0996gO.I() : null;
            return mapI == null ? new HashMap() : mapI;
        }
    }

    public class h extends A5.a {
        @Override // A5.a
        public final Object c() {
            final HashMap map = new HashMap();
            C0996g c0996gO = F3.f.T().O(F3.f.T().l() == -1 ? F3.f.T().w() : F3.f.T().l());
            if (c0996gO != null) {
                c0996gO.G().forEach(new BiConsumer() { // from class: P5.Q
                    @Override // java.util.function.BiConsumer
                    public final void accept(Object obj, Object obj2) {
                        HashMap map2 = map;
                        map2.put((Float) obj2, (Integer) obj);
                    }
                });
            }
            return map;
        }
    }

    public class i extends A5.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f6824c;

        @Override // A5.a
        public final Object c() {
            C0996g c0996gO;
            String next;
            int iG = F3.f.T().g();
            if (iG != -1 && (c0996gO = F3.f.T().O(iG)) != null) {
                Set<String> setF = c0996gO.F();
                if (setF == null || setF.size() == 0) {
                    return Float.valueOf(this.f6824c);
                }
                Iterator<String> it = setF.iterator();
                while (it.hasNext() && (next = it.next()) != null && !next.isEmpty()) {
                    try {
                        C0996g c0996gO2 = F3.f.T().O(Integer.parseInt(next));
                        if (c0996gO2 == null) {
                            break;
                        }
                        float fA = C0998h.A(c0996gO2);
                        if (fA != 0.0f && 1.0f / fA > this.f6824c) {
                            this.f6824c = ((float) Math.floor(10.0d / ((double) fA))) / 10.0f;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                return Float.valueOf(this.f6824c);
            }
            return Float.valueOf(this.f6824c);
        }
    }

    public class j extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            boolean zZ3;
            int iA = F3.f.T().A();
            if (iA != 1) {
                C0996g c0996gO = F3.f.T().O(iA);
                Size sizeL = C3593b.l(C3593b.C0436b.f29857a.e.z0());
                zZ3 = (c0996gO == null || sizeL == null) ? false : C0998h.z3(c0996gO, sizeL);
            }
            return Boolean.valueOf(zZ3);
        }
    }

    public class k extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            boolean zZ3;
            int iX = F3.f.T().x();
            if (iX != 1) {
                C0996g c0996gO = F3.f.T().O(iX);
                Size sizeL = C3593b.l(C3593b.C0436b.f29857a.e.w0());
                zZ3 = (c0996gO == null || sizeL == null) ? false : C0998h.z3(c0996gO, sizeL);
            }
            return Boolean.valueOf(zZ3);
        }
    }

    public class l extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            boolean zZ3;
            int iJ = F3.f.T().j();
            if (iJ != -1) {
                C0996g c0996gO = F3.f.T().O(iJ);
                Size sizeL = C3593b.l(C3593b.C0436b.f29857a.e.v0());
                zZ3 = (c0996gO == null || sizeL == null) ? false : C0998h.z3(c0996gO, sizeL);
            }
            return Boolean.valueOf(zZ3);
        }
    }

    public class m extends A5.a {
        /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
        @Override // A5.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c() {
            boolean zZ3;
            int iS = F3.f.T().s();
            if (iS != 1) {
                C0996g c0996gO = F3.f.T().O(iS);
                Size sizeL = C3593b.l(C3593b.C0436b.f29857a.e.y0());
                zZ3 = (c0996gO == null || sizeL == null) ? false : C0998h.z3(c0996gO, sizeL);
            }
            return Boolean.valueOf(zZ3);
        }
    }

    public class n extends A5.a {
        @Override // A5.a
        public final Object c() {
            Set<String> setF;
            String next;
            int iD = F3.f.T().d();
            int i10 = 0;
            if (iD == -1 || !C3593b.C0436b.f29857a.M1()) {
                int iX = F3.f.T().x();
                if (iX != -1) {
                    int iJ = F3.f.T().j();
                    int iS = F3.f.T().s();
                    if ((iJ != -1 || iS != -1) && O.a(iX) && (O.a(iJ) || O.a(iS))) {
                        return 1;
                    }
                }
            } else {
                C0996g c0996gO = F3.f.T().O(iD);
                if (c0996gO != null && (setF = c0996gO.F()) != null && setF.size() >= 3) {
                    Iterator<String> it = setF.iterator();
                    while (it.hasNext() && (next = it.next()) != null && !next.isEmpty()) {
                        try {
                            if (O.a(Integer.parseInt(next))) {
                                i10++;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (i10 != 0 && i10 != 1) {
                        return i10 < setF.size() ? 1 : 2;
                    }
                }
            }
            return 0;
        }
    }

    public class o extends A5.a {
        @Override // A5.a
        public final Object c() {
            C0996g c0996gO;
            String next;
            int iD = F3.f.T().d();
            if (iD != -1 && (c0996gO = F3.f.T().O(iD)) != null) {
                Set<String> setF = c0996gO.F();
                if (setF == null || setF.size() < 3) {
                    return Boolean.FALSE;
                }
                Iterator<String> it = setF.iterator();
                int i10 = 0;
                while (it.hasNext() && (next = it.next()) != null && !next.isEmpty()) {
                    try {
                        int i11 = Integer.parseInt(next);
                        C0996g c0996gO2 = F3.f.T().O(i11);
                        if (c0996gO2 == null) {
                            break;
                        }
                        List listC0 = c0996gO2.c0(32772, MediaRecorder.class);
                        int iF = C0996g.f();
                        if (listC0.contains(new Size(7680, 4320)) && CamcorderProfile.hasProfile(i11, iF)) {
                            i10++;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
                return Boolean.valueOf(i10 == setF.size());
            }
            return Boolean.FALSE;
        }
    }

    public class p extends A5.a {
        @Override // A5.a
        public final Object c() {
            C0996g c0996gO;
            int iA = F3.f.T().A();
            if (iA != -1 && (c0996gO = F3.f.T().O(iA)) != null) {
                return Boolean.valueOf(c0996gO.c0(32772, MediaRecorder.class).contains(new Size(7680, 4320)) && CamcorderProfile.hasProfile(iA, C0996g.f()));
            }
            return Boolean.FALSE;
        }
    }

    public class q extends A5.a {
        @Override // A5.a
        public final Object c() {
            C0996g c0996gO;
            int iA = F3.f.T().A();
            if (iA != -1 && (c0996gO = F3.f.T().O(iA)) != null) {
                return Boolean.valueOf(c0996gO.c0(32772, MediaRecorder.class).contains(new Size(3840, 2160)) && CamcorderProfile.hasProfile(iA, C0996g.e()));
            }
            return Boolean.FALSE;
        }
    }

    public class r extends A5.a {
        @Override // A5.a
        public final Object c() {
            C0996g c0996gO;
            int iA = F3.f.T().A();
            if (iA != -1 && (c0996gO = F3.f.T().O(iA)) != null) {
                ArrayList<H0> arrayListZ = C0998h.Z(c0996gO);
                if (arrayListZ == null || arrayListZ.isEmpty()) {
                    return Boolean.FALSE;
                }
                for (H0 h02 : arrayListZ) {
                    if (h02.f6774a == 1920 && h02.b == 1080 && h02.f6775c == 60) {
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
            }
            return Boolean.FALSE;
        }
    }

    static {
        new AtomicReference(Optional.empty());
        f6815j = new a(3);
        f6816k = new b(3);
        f6817l = new c(3);
        f6818m = new d(3);
        f6819n = new e(3);
        f6820o = new f(3);
        f6821p = new g(3);
        f6822q = new h(3);
        i iVar = new i(3);
        iVar.f6824c = 0.2f;
        f6823r = iVar;
    }

    public static boolean a(int i10) {
        C0996g c0996gO;
        if (i10 == -1 || (c0996gO = F3.f.T().O(i10)) == null) {
            return false;
        }
        List listC0 = c0996gO.c0(32772, MediaRecorder.class);
        boolean zHasProfile = CamcorderProfile.hasProfile(i10, C0996g.f());
        boolean zContains = listC0.contains(new Size(7680, 4320));
        Log.d("HardwareCapabilities", "support8K : cameraId = " + i10 + ", hasProfile = " + zHasProfile + ", hasSize = " + zContains, new Object[0]);
        return zContains && zHasProfile;
    }

    public static int b() {
        return ((Integer) e.d()).intValue();
    }

    public static int c(float f10, boolean z4) {
        Integer num;
        HashMap map = (HashMap) (z4 ? f6819n : f6821p).d();
        if (map == null || map.isEmpty() || (num = (Integer) map.get(Float.valueOf(f10))) == null) {
            return -1;
        }
        return num.intValue();
    }

    public static boolean d(boolean z4, boolean z7) {
        if (z7) {
            return false;
        }
        return !((HashMap) (z4 ? f6819n : f6821p).d()).isEmpty();
    }

    public static boolean e() {
        return ((Boolean) f6810c.d()).booleanValue();
    }

    public static boolean f() {
        return ((Boolean) d.d()).booleanValue();
    }

    public static boolean g() {
        return ((Boolean) f6809a.d()).booleanValue();
    }

    public static boolean h() {
        return ((Boolean) b.d()).booleanValue();
    }
}
