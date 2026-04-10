package D5;

import A.O;
import A.W;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import b0.C1293d0;
import b0.V;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.xiaomi.cam.watermark.WatermarkRemover;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.libyuv.YuvUtils;
import ja.C2808a;
import ja.C2810c;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.l;
import la.C2897b;
import n9.C3012E;
import uc.v;
import vc.EnumC3506b;
import ve.C3508a;
import ve.n;
import w7.C3593b;
import zc.C3778g;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile b f1868c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1869a;
    public final C2897b b;

    public b() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        this.f1869a = 5;
        C2897b c2897b = new C2897b();
        this.b = c2897b;
        c2897b.f23840a = new C2810c(c3593b.p(), c3593b.q(), C3593b.j1());
    }

    public static b a() {
        if (f1868c == null) {
            synchronized (b.class) {
                try {
                    if (f1868c == null) {
                        f1868c = new b();
                    }
                } finally {
                }
            }
        }
        return f1868c;
    }

    public static boolean b() {
        int i10 = L.f15593a;
        int i11 = a().f1869a;
        if (i11 != 0 && i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4) {
            if (i11 != 5) {
                return false;
            }
            C3012E c3012e = C3012E.f26691a;
            return C3012E.f();
        }
        if (!Z.a.f().I() || !d(i10) || !Z.a.f().O()) {
            return false;
        }
        C3012E c3012e2 = C3012E.f26691a;
        if (C3012E.f()) {
            return Z.a.f().l("pref_camera_watermark_type_key", "").equals("watermark_leica") || Z.a.f().l("pref_camera_watermark_type_key", "").equals("watermark_film") || o.q0();
        }
        return false;
    }

    public static boolean c() {
        if (!q3.b.j().b) {
            return false;
        }
        a().b.getClass();
        return Z.a.f().g("pref_cv_watermark_location", true);
    }

    public static boolean d(int i10) {
        if (i10 != 0) {
            if (i10 != 163) {
                if (i10 == 167) {
                    return (((C1293d0) Z.a.a().v(C1293d0.class)).x() || ((V) Z.a.a().v(V.class)).isSwitchOn(i10)) ? false : true;
                }
                if (i10 != 171 && i10 != 173 && i10 != 191 && i10 != 225 && i10 != 229 && i10 != 187 && i10 != 188) {
                    return false;
                }
            } else {
                if (j.y()) {
                    return false;
                }
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.Y1()) {
                    return !j.L();
                }
            }
        }
        return true;
    }

    public static boolean e() {
        if (!q3.b.j().b) {
            return false;
        }
        a().b.getClass();
        return Z.a.f().g("pref_leica100_watermark_location", true);
    }

    public static boolean f() {
        int i10 = L.f15593a;
        int i11 = a().f1869a;
        return ((i11 == 0 || i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? d(i10) : i11 == 5) && Z.a.f().O() && !Z.a.f().K();
    }

    public final Bitmap g(C2808a c2808a) {
        C2897b c2897b = this.b;
        c2897b.getClass();
        Log.d("CloudWatermark", "processPreviewWatermark", new Object[0]);
        com.xiaomi.cam.watermark.b bVarB = C2897b.b(c2808a.f23026a);
        if (bVarB == null) {
            Log.i("CloudWatermark", "processPreviewWatermark currentItem is null", new Object[0]);
            return null;
        }
        Application application = Global.getApplication();
        c2897b.c(bVarB, c2808a);
        return bVarB.b(application, c2808a.d, c2808a.e, c2808a.f23027c);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v19, resolved type: com.xiaomi.cam.watermark.c */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.xiaomi.cam.watermark.c */
    /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: com.xiaomi.cam.watermark.c */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: com.xiaomi.cam.watermark.c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0223  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ja.f h(C2808a c2808a, boolean z4, int i10) {
        com.xiaomi.cam.watermark.c cVar;
        String str;
        WatermarkRemover.b bVar;
        ja.f fVarA;
        long jCurrentTimeMillis;
        String str2;
        C2808a c2808a2 = c2808a;
        C2897b c2897b = this.b;
        c2897b.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Log.d("CloudWatermark", "processWatermark: start: ", new Object[0]);
        ja.f fVar = c2808a2.b;
        byte[] bArr = fVar.f23047a;
        int i11 = c2808a2.f23027c;
        boolean z7 = i11 % 180 == 0;
        int i12 = fVar.f23048c;
        int i13 = fVar.b;
        int i14 = z7 ? i13 : i12;
        if (!z7) {
            i12 = i13;
        }
        StringBuilder sb2 = new StringBuilder("processWatermark: w=");
        sb2.append(fVar.b);
        sb2.append(", h=");
        Log.d("CloudWatermark", O.c(sb2, fVar.f23048c, i11, ", ori= "), new Object[0]);
        Bitmap srcBitmap = Bitmap.createBitmap(i14, i12, Bitmap.Config.ARGB_8888, true, ColorSpace.get(c2808a2.f23036n != null ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        YuvUtils.I420ToBitmap(srcBitmap, bArr, i11);
        com.xiaomi.cam.watermark.b bVarB = C2897b.b(c2808a2.f23026a);
        if (c2808a2.f23041s != 1.0f) {
            Log.d("CloudWatermark", "update scale:" + c2808a2.f23041s, new Object[0]);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(srcBitmap, (int) (((float) srcBitmap.getWidth()) * c2808a2.f23041s), (int) (((float) srcBitmap.getHeight()) * c2808a2.f23041s), true);
            srcBitmap.recycle();
            srcBitmap = bitmapCreateScaledBitmap;
        }
        if (bVarB != null) {
            Application context = Global.getApplication();
            c2897b.c(bVarB, c2808a2);
            EnumC3506b enumC3506b = EnumC3506b.b;
            int i15 = c2808a2.f23027c;
            byte[] bArr2 = c2808a2.f23036n;
            String str3 = " getWmRemoverInfo start";
            l.f(context, "context");
            l.f(srcBitmap, "srcBitmap");
            com.xiaomi.cam.watermark.c cVar2 = new com.xiaomi.cam.watermark.c();
            v watermarkConfig = bVarB.l();
            String folderPath = bVarB.f18246a.toString();
            l.f(watermarkConfig, "watermarkConfig");
            l.f(folderPath, "folderPath");
            try {
                cVar2.f18257h = watermarkConfig.f28812c.a();
                jCurrentTimeMillis = System.currentTimeMillis();
                str2 = cVar2.f18257h;
                try {
                } catch (Exception e) {
                    e = e;
                    cVar = c2808a2;
                }
            } catch (Exception e2) {
                e = e2;
                str3 = "WatermarkProcessor";
                cVar = cVar2;
            }
            if (str2 == null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.l("WatermarkProcessor", str2.concat(" getWmRemoverInfo start"));
            C3778g c3778gC = watermarkConfig.m().c();
            ve.e eVar = (ve.e) C3508a.l(new n(CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY), -1, -1, 0, 0, 0, 28);
            com.xiaomi.cam.watermark.c cVar3 = cVar2;
            try {
                eVar.o(cVar2.a(context, srcBitmap, enumC3506b, 0, watermarkConfig, folderPath, c3778gC, false, null));
                eVar.i(0, 0);
                eVar.g(eVar.f29379g, eVar.f29380h);
                WatermarkRemover watermarkRemover = new WatermarkRemover();
                String str4 = cVar3.f18257h;
                if (str4 == null) {
                    l.n("mWmDec");
                    throw null;
                }
                bVar = watermarkRemover.getWatermarkData(srcBitmap, eVar, watermarkConfig, str4, i15, 90, bArr2);
                String str5 = cVar3.f18257h;
                if (str5 == null) {
                    l.n("mWmDec");
                    throw null;
                }
                Ag.a.l("WatermarkProcessor", str5 + " getWmRemoverInfo end, time cost: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms " + bVar);
            } catch (Exception e4) {
                e = e4;
                str3 = "WatermarkProcessor";
                cVar = cVar3;
                str = cVar.f18257h;
                if (str != null) {
                }
            }
            Bitmap bitmapB = bVarB.b(context, srcBitmap, enumC3506b, 0);
            srcBitmap.recycle();
            if (z4) {
                fVarA = C2897b.a(bitmapB);
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                fVar = bitmapB.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream) ? new ja.f(byteArrayOutputStream.toByteArray(), bitmapB.getWidth(), bitmapB.getHeight(), 0) : null;
                if (fVar == null) {
                    fVarA = C2897b.a(bitmapB);
                }
                bitmapB.recycle();
                Log.d("CloudWatermark", W.a(jCurrentTimeMillis2, "ms", new StringBuilder("processWatermark: total: ")), new Object[0]);
                c2808a.f23038p = 701;
                c2808a.f23039q = bVar;
            }
            fVar = fVarA;
            bitmapB.recycle();
            Log.d("CloudWatermark", W.a(jCurrentTimeMillis2, "ms", new StringBuilder("processWatermark: total: ")), new Object[0]);
            c2808a.f23038p = 701;
            c2808a.f23039q = bVar;
            str = cVar.f18257h;
            if (str != null) {
                l.n("mWmDec");
                throw null;
            }
            Ag.a.n(str3, str + " getWmRemoverInfo Exception: " + e.getMessage(), null);
            bVar = new WatermarkRemover.b(127, null);
            Bitmap bitmapB2 = bVarB.b(context, srcBitmap, enumC3506b, 0);
            srcBitmap.recycle();
            if (z4) {
            }
            fVar = fVarA;
            bitmapB2.recycle();
            Log.d("CloudWatermark", W.a(jCurrentTimeMillis2, "ms", new StringBuilder("processWatermark: total: ")), new Object[0]);
            c2808a.f23038p = 701;
            c2808a.f23039q = bVar;
        } else {
            Log.i("CloudWatermark", "processWatermark currentItem is null", new Object[0]);
        }
        return fVar;
    }
}
