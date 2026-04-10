package L9;

import A.N2;
import b0.V;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import f0.u0;
import java.util.Iterator;
import java.util.Objects;
import n9.C3012E;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4848a = Wb.f.c("camera.cloud.watermark.debug", false);

    public static boolean a() {
        C3012E c3012e = C3012E.f26691a;
        return C3012E.f() && c();
    }

    public static boolean b(int i10) {
        V v2 = (V) Z.a.a().v(V.class);
        Objects.requireNonNull(v2);
        if (!v2.k(i10)) {
            V v10 = (V) Z.a.a().v(V.class);
            Objects.requireNonNull(v10);
            if (!v10.l(i10)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c() {
        com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
        if (bVarA == null) {
            return false;
        }
        return d(bVarA);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x02de, code lost:
    
        if (r8 != 191) goto L186;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015f  */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(com.xiaomi.cam.watermark.b bVar) {
        boolean z4;
        boolean zB;
        ?? M4;
        int i10 = 0;
        int i11 = L.f15593a;
        Log.d("WmSupportUtils", "watermark id:" + bVar.z() + ", modeIndex: " + i11, new Object[0]);
        if (!Z.a.f().O()) {
            Log.d("WmSupportUtils", "isNormalIntent is false, this watermark is not support", new Object[0]);
            return false;
        }
        if (C3290b.Z()) {
            Log.d("WmSupportUtils", "Display.isSimpleMode", new Object[0]);
            return bVar.l().f28812c.f30045k.contains("showexternal");
        }
        for (String str : bVar.l().f28812c.f30044j) {
            if (!f4848a) {
                str.getClass();
                switch (str) {
                    case "street":
                        if (i11 != 225 && i11 != 229) {
                            M4 = 0;
                            break;
                        } else {
                            M4 = 1;
                            break;
                        }
                        break;
                    case "supermoon":
                        if (i11 == 188) {
                        }
                        break;
                    case "50m":
                        if (!com.android.camera.data.data.j.X() || com.android.camera.data.data.j.y() || com.android.camera.data.data.j.x()) {
                        }
                        break;
                    case "pro":
                        if (i11 == 167) {
                        }
                        break;
                    case "108m":
                        if (!com.android.camera.data.data.j.X() || !com.android.camera.data.data.j.x()) {
                        }
                        break;
                    case "200m":
                        if (!com.android.camera.data.data.j.X() || !com.android.camera.data.data.j.y()) {
                        }
                        break;
                    case "heif":
                        M4 = com.android.camera.data.data.o.M();
                        break;
                    case "main":
                        M4 = Z.a.f().I();
                        break;
                    case "front":
                        M4 = Z.a.f().K();
                        break;
                    case "night":
                        if (i11 == 173) {
                        }
                        break;
                    case "pixel":
                        if (i11 == 175) {
                        }
                        break;
                    case "supermoontext":
                        M4 = v.R();
                        break;
                    case "portrait":
                        if (i11 == 171) {
                        }
                        break;
                    case "cinematic":
                        int iB = ((u0) Z.a.i().v(u0.class)).b();
                        if (iB == 6 || iB == 5) {
                        }
                        break;
                    case "ambilight":
                        if (i11 == 187 || i11 == 191) {
                        }
                        break;
                }
            } else {
                Log.d("WmSupportUtils", "meetExcludeCase: debug mode", new Object[i10]);
                M4 = i10;
            }
            if (M4 != 0) {
                Log.d("WmSupportUtils", N2.g("excludeResult is true, excludeCase -> ", str), new Object[0]);
                return false;
            }
            i10 = 0;
        }
        Iterator it = bVar.l().f28812c.f30045k.iterator();
        while (true) {
            if (!it.hasNext()) {
                z4 = true;
                if (b(i11)) {
                    Log.d("WmSupportUtils", "isRawOrURwaOn is true, this watermark is not support", new Object[0]);
                } else {
                    boolean z7 = C3593b.f29847h;
                    if (!C3593b.C0436b.f29857a.e.w2()) {
                        if (i11 != 175 && (i11 != 167 || !com.android.camera.data.data.j.a0())) {
                        }
                    }
                    if (i11 != 163) {
                        if (i11 != 167) {
                            if (i11 != 188) {
                                if (i11 != 173) {
                                    if (i11 != 225) {
                                        if (i11 != 229) {
                                            if (i11 != 187) {
                                                if (i11 != 171) {
                                                    if (i11 != 175) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }
            String str2 = (String) it.next();
            str2.getClass();
            switch (str2) {
                case "mimoji":
                    z4 = true;
                    if (i11 == 184) {
                        zB = true;
                        break;
                    } else {
                        zB = false;
                        break;
                    }
                    break;
                case "thirdparty":
                    z4 = true;
                    zB = !Z.a.f().O();
                    break;
                case "cosmetic":
                    zB = i11 == 224;
                    z4 = true;
                    break;
                case "doc":
                    if (i11 == 186) {
                    }
                    z4 = true;
                    break;
                case "raw":
                    zB = b(i11);
                    z4 = true;
                    break;
                case "pano":
                    if (i11 == 166) {
                    }
                    z4 = true;
                    break;
                case "polaroid":
                    if (i11 == 228) {
                    }
                    z4 = true;
                    break;
            }
            if (zB) {
                Log.d("WmSupportUtils", "includeResult is true, includeCase -> ".concat(str2), new Object[0]);
            }
        }
        return z4;
    }
}
