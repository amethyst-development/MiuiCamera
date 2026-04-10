package Ag;

import A.C0589l2;
import A.C0591m;
import A.P1;
import A3.C0740x0;
import Bf.InterfaceC0756i;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.M;
import Bf.Z;
import F1.C0862a;
import F1.C0863b;
import F1.C0864c;
import F1.C0865d;
import F1.C0866e;
import Jg.i;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1108z0;
import V3.a1;
import Vg.o;
import Vg.q;
import We.k;
import Xb.t;
import Xe.m;
import Xe.u;
import Xe.w;
import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.widget.TextView;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.miui.mediaeditor.apiservice.exception.ApiException;
import e0.p;
import e8.InterfaceC2262a;
import h8.InterfaceC2691b;
import hg.C2718b;
import java.io.File;
import java.io.InterruptedIOException;
import java.io.NotSerializableException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.security.MessageDigest;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.net.ssl.SSLHandshakeException;
import kotlin.jvm.internal.l;
import m6.C2960b;
import m7.C2962b;
import m7.C2964d;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg.AbstractC3250C;
import rg.Q;
import rg.a0;
import rg.m0;
import ri.C3283b;
import ri.InterfaceC3282a;
import s0.C3290b;
import s0.C3294f;
import sf.InterfaceC3332d;
import yf.j;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements F7.a, Q3.a, InterfaceC2262a, InterfaceC2691b, InterfaceC3282a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Typeface f973a;

    public static final AbstractC3250C A(Z z4) {
        l.f(z4, "<this>");
        InterfaceC0758k interfaceC0758kD = z4.d();
        l.e(interfaceC0758kD, "this.containingDeclaration");
        if (interfaceC0758kD instanceof InterfaceC0756i) {
            List<Z> parameters = ((InterfaceC0756i) interfaceC0758kD).i().getParameters();
            l.e(parameters, "descriptor.typeConstructor.parameters");
            List<Z> list = parameters;
            ArrayList arrayList = new ArrayList(m.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                a0 a0VarI = ((Z) it.next()).i();
                l.e(a0VarI, "it.typeConstructor");
                arrayList.add(a0VarI);
            }
            List<AbstractC3250C> upperBounds = z4.getUpperBounds();
            l.e(upperBounds, "upperBounds");
            return m(arrayList, upperBounds, C2718b.e(z4));
        }
        if (!(interfaceC0758kD instanceof InterfaceC0767u)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<Z> typeParameters = ((InterfaceC0767u) interfaceC0758kD).getTypeParameters();
        l.e(typeParameters, "descriptor.typeParameters");
        List<Z> list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(m.y(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            a0 a0VarI2 = ((Z) it2.next()).i();
            l.e(a0VarI2, "it.typeConstructor");
            arrayList2.add(a0VarI2);
        }
        List<AbstractC3250C> upperBounds2 = z4.getUpperBounds();
        l.e(upperBounds2, "upperBounds");
        return m(arrayList2, upperBounds2, C2718b.e(z4));
    }

    public static C2964d h(Ae.b bVar) {
        new ArrayList();
        new ArrayList(64);
        Ue.a aVar = new Ue.a();
        aVar.f8793a = bVar;
        C2964d c2964d = new C2964d(aVar);
        for (C2962b c2962b : c2964d.f24114f) {
            if (c2962b != null) {
                c2962b.d = true;
                c2962b.interrupt();
            }
        }
        for (int i10 = 0; i10 < c2964d.f24114f.length; i10++) {
            C2962b c2962b2 = new C2962b(c2964d.f24113c, c2964d.d, c2964d.e);
            c2964d.f24114f[i10] = c2962b2;
            c2962b2.start();
        }
        return c2964d;
    }

    public static byte[] i(int i10, int i11, byte[] bArr) {
        long j10 = i11;
        byte[] bArr2 = {(byte) (j10 & 255), (byte) ((j10 >> 8) & 255), (byte) ((j10 >> 16) & 255), (byte) ((j10 >> 24) & 255)};
        byte[] bytes = ("cmd data EXTLEN=" + (i10 + 4) + "\n").getBytes();
        int length = bytes.length + 4;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bytes, 0, bArr3, 0, bytes.length);
        System.arraycopy(bArr2, 0, bArr3, bytes.length, 4);
        byte[] bArr4 = new byte[bArr.length + length];
        System.arraycopy(bArr3, 0, bArr4, 0, length);
        System.arraycopy(bArr, 0, bArr4, length, bArr.length);
        return bArr4;
    }

    public static void j(boolean z4) {
        boolean z7;
        Object objV = Z.a.f().v(p.class);
        l.c(objV);
        p pVar = (p) objV;
        CopyOnWriteArrayList copyOnWriteArrayList = pVar.f21556f;
        if (copyOnWriteArrayList.contains(228)) {
            z7 = false;
        } else {
            copyOnWriteArrayList.add(228);
            z7 = true;
        }
        pVar.x(true);
        InterfaceC1108z0.impl().filter(new C0865d(new C0864c(z4), 0)).ifPresent(new C0740x0(new C0866e(z7), 1));
    }

    public static int k(int i10, C3283b c3283b) {
        Rect rect = c3283b.f28076p;
        int i11 = rect.top;
        Rect rect2 = c3283b.f28078r;
        int i12 = i11 + rect2.top;
        if (i10 < i12) {
            return i12;
        }
        int i13 = c3283b.f28068h;
        int i14 = i10 + i13;
        int i15 = rect.bottom - rect2.bottom;
        if (i14 >= i15) {
            i14 = i15;
        }
        return i14 - i13;
    }

    public static void l(TextView textView) {
        try {
            if (f973a == null) {
                f973a = Typeface.create("sans-serif-light", 0);
            }
            textView.setTypeface(f973a);
        } catch (Exception e) {
            Log.w("Typography", "Failed to set [sans-serif-medium normal] typeface!", e);
            textView.setTypeface(Typeface.DEFAULT);
        }
    }

    public static final AbstractC3250C m(ArrayList arrayList, List list, j jVar) {
        AbstractC3250C abstractC3250CJ = m0.e(new Q(arrayList)).j(3, (AbstractC3250C) u.U(list));
        return abstractC3250CJ == null ? jVar.m() : abstractC3250CJ;
    }

    public static final void n(Ug.b json, o oVar, Pg.a serializer, Object obj) {
        l.f(json, "json");
        l.f(serializer, "serializer");
        new q(json.f8817a.e ? new Vg.f(oVar, json) : new Vg.e(oVar), json, Vg.u.f9452c, new q[Vg.u.f9455h.size()]).o(serializer, obj);
    }

    public static void o(JSONObject jSONObject, Rd.a aVar) {
        Cc.b.b(2, "FUEntranceEngine", "generateUrlKeysWithJson");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("materialResource");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            try {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
                if (jSONObject2 != null) {
                    String string = jSONObject2.getString("key");
                    jSONObject2.optString("md5");
                    String strOptString = jSONObject2.optString("url");
                    i.u(string);
                    Hd.b bVar = new Hd.b();
                    bVar.f3499a = strOptString;
                    aVar.b.put(string, bVar);
                    aVar.f8279a.put(string, strOptString);
                }
            } catch (JSONException e) {
                com.android.camera.log.Log.e("FUEntranceEngine", "fillUrlJsonBeanByJSONObject: " + e.getMessage(), new Object[0]);
            }
        }
    }

    public static void p(String str, Rd.a aVar) {
        if (TextUtils.isEmpty(str)) {
            Cc.b.b(4, "FUEntranceEngine", "generateUrlKeysWithJson urlJson is empty");
            return;
        }
        try {
            t.o(new File(i.A("config/version.json")), str);
            o(new JSONObject(str), aVar);
        } catch (JSONException e) {
            Cc.b.b(4, "FUEntranceEngine", "generateUrlKeysWithJson error:" + e.getMessage());
        }
    }

    public static int q(int i10, int i11, int i12) {
        C0996g c0996gO = F3.f.T().O(i10);
        if (c0996gO == null) {
            com.android.camera.log.Log.e("RotationUtil", "fail to getAppRotationFromJpeg", new Object[0]);
            return i12;
        }
        int iU = C0998h.U(c0996gO);
        if (i11 == -1) {
            com.android.camera.log.Log.w("RotationUtil", "getAppRotationFromJpeg: UNKNOWN!!! return sensor orientation", new Object[0]);
            return iU;
        }
        int i13 = c0996gO.w() == 0 ? ((iU - i11) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : ((i11 - iU) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        com.android.camera.log.Log.v("RotationUtil", "getAppRotationFromJpeg: sensorOrientation:" + iU + ",jpegOrientation:" + i11);
        return i13;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x0087 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v0, types: [We.k$a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List r(Context context, String packageName) {
        ?? A10;
        l.f(context, "<this>");
        l.f(packageName, "packageName");
        try {
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(packageName, 134217728).signingInfo;
            if (signingInfo == null) {
                A10 = 0;
            } else {
                Signature[] apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
                if (apkContentsSigners != null) {
                    A10 = new ArrayList(apkContentsSigners.length);
                    for (Signature signature : apkContentsSigners) {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                        messageDigest.update(signature.toByteArray());
                        byte[] bArrDigest = messageDigest.digest();
                        l.e(bArrDigest, "digest(...)");
                        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
                        char[] cArr2 = new char[bArrDigest.length * 2];
                        int length = bArrDigest.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            byte b = bArrDigest[i10];
                            int i11 = i10 * 2;
                            cArr2[i11] = cArr[(b & 255) >>> 4];
                            cArr2[i11 + 1] = cArr[b & 15];
                        }
                        A10.add(new String(cArr2));
                    }
                }
            }
        } catch (Throwable th2) {
            A10 = We.l.a(th2);
        }
        Throwable thA = k.a(A10);
        if (thA != null) {
            com.android.camera.log.Log.w("PackageExt", "getAppSignature: failed! ".concat(packageName), thA);
        }
        List list = (List) (A10 instanceof k.a ? 0 : A10);
        return list == null ? w.f10168a : list;
    }

    public static int s(int i10, int i11) {
        C0996g c0996gO = F3.f.T().O(i11);
        if (c0996gO == null) {
            return 90;
        }
        int iU = C0998h.U(c0996gO);
        return c0996gO.w() == 0 ? (360 - ((iU + i10) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY)) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : ((iU - i10) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
    }

    public static final InterfaceC3332d t(Rg.d dVar) {
        l.f(dVar, "<this>");
        if (dVar instanceof Rg.a) {
            return null;
        }
        if (dVar instanceof Tg.w) {
            return t(((Tg.w) dVar).f8712a);
        }
        return null;
    }

    public static int u(int i10, int i11, int i12) {
        C0996g c0996gO = F3.f.T().O(i10);
        if (c0996gO == null) {
            com.android.camera.log.Log.e("RotationUtil", "fail to getRotation", new Object[0]);
            return i12;
        }
        int iU = C0998h.U(c0996gO);
        if (i11 == -1) {
            com.android.camera.log.Log.w("RotationUtil", "getRotation: UNKNOWN!!! return sensor orientation", new Object[0]);
            return iU;
        }
        int i13 = c0996gO.w() == 0 ? ((iU - i11) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : (iU + i11) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        StringBuilder sbB = C0589l2.b(iU, i11, "getRotation: sensorOrientation:", ",orientation:", ",cameraId:");
        sbB.append(i10);
        com.android.camera.log.Log.i("RotationUtil", sbB.toString(), new Object[0]);
        return i13;
    }

    public static final ApiException v(Throwable th2) {
        if (th2 instanceof vj.h) {
            return new ApiException("Http error, " + ((vj.h) th2).getMessage(), ApiException.a.C0260a.f18089a, null, 4, null);
        }
        if ((th2 instanceof JsonParseException) || (th2 instanceof JSONException) || (th2 instanceof JsonSyntaxException) || (th2 instanceof NotSerializableException) || (th2 instanceof ParseException)) {
            return new ApiException("body parse error", ApiException.a.c.f18091a, null, 4, null);
        }
        if (th2 instanceof ClassCastException) {
            return new ApiException("Class cast error, " + ((ClassCastException) th2).getMessage(), ApiException.a.g.f18095a, null, 4, null);
        }
        if (th2 instanceof ConnectException) {
            return new ApiException("Connect error, " + ((ConnectException) th2).getMessage(), ApiException.a.b.f18090a, null, 4, null);
        }
        if (th2 instanceof SSLHandshakeException) {
            return new ApiException("SSL Handshake error, " + ((SSLHandshakeException) th2).getMessage(), ApiException.a.e.f18093a, null, 4, null);
        }
        if (th2 instanceof ConnectTimeoutException) {
            return new ApiException("Connect time out, " + ((ConnectTimeoutException) th2).getMessage(), ApiException.a.f.f18094a, null, 4, null);
        }
        if (th2 instanceof SocketTimeoutException) {
            return new ApiException("Read time out, " + ((SocketTimeoutException) th2).getMessage(), ApiException.a.f.f18094a, null, 4, null);
        }
        if (th2 instanceof UnknownHostException) {
            return new ApiException("Unknown Host Error, " + ((UnknownHostException) th2).getMessage(), ApiException.a.h.f18096a, null, 4, null);
        }
        if (th2 instanceof UnknownServiceException) {
            return new ApiException("Unknown Service Error, " + ((UnknownServiceException) th2).getMessage(), ApiException.a.i.f18097a, null, 4, null);
        }
        if (th2 instanceof InterruptedIOException) {
            return new ApiException("Interrupted, " + ((InterruptedIOException) th2).getMessage(), ApiException.a.d.f18092a, null, 4, null);
        }
        Log.e("ApiExceptionHandler", "Unknown ApiError, Cause: " + th2);
        return new ApiException("Unknown Api Error", ApiException.a.g.f18095a, th2);
    }

    public static final boolean w(M m4) {
        l.f(m4, "<this>");
        return m4.getGetter() == null;
    }

    public static final boolean x(Context context, String str) {
        Object objA;
        if (context == null) {
            com.android.camera.log.Log.w("PackageExt", "isPackageAvailable: context null", new Object[0]);
            return false;
        }
        if (str == null || str.length() == 0) {
            com.android.camera.log.Log.w("PackageExt", "isPackageAvailable: packageName null or empty", new Object[0]);
            return false;
        }
        try {
            int applicationEnabledSetting = context.getPackageManager().getApplicationEnabledSetting(str);
            boolean z4 = true;
            if (applicationEnabledSetting != 0 && applicationEnabledSetting != 1) {
                z4 = false;
            }
            objA = Boolean.valueOf(z4);
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        if (k.a(objA) != null) {
            com.android.camera.log.Log.w("PackageExt", "isPackageAvailable: package not exist - ".concat(str), new Object[0]);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof k.a) {
            objA = bool;
        }
        return ((Boolean) objA).booleanValue();
    }

    public static final Zf.e y(ng.m mVar) {
        l.f(mVar, "<this>");
        return Zf.e.f10611g;
    }

    public static void z() {
        Object objV = Z.a.f().v(p.class);
        l.c(objV);
        p pVar = (p) objV;
        CopyOnWriteArrayList copyOnWriteArrayList = pVar.f21556f;
        if (copyOnWriteArrayList.contains(228)) {
            copyOnWriteArrayList.remove((Object) 228);
            pVar.x(true);
            if (Z.a.i().f21957x) {
                a1.impl().ifPresent(new C0591m(new C0862a(0), 5));
            }
            InterfaceC1108z0.impl().ifPresent(new P1(new C0863b(0), 1));
        }
    }

    @Override // ri.InterfaceC3282a
    public void a(C3283b c3283b) {
        int[][] iArr = c3283b.f28074n;
        if (iArr == null) {
            Rect rect = c3283b.f28075o;
            c3283b.f28066f = rect.height();
            c3283b.f28067g = rect.width();
            c3283b.f28068h = rect.height();
            return;
        }
        int i10 = c3283b.f28064a;
        int i11 = c3283b.f28065c;
        int i12 = 0;
        int iMax = 0;
        for (int[] iArr2 : iArr) {
            int i13 = iArr2[0];
            int i14 = iArr2[1];
            if (i13 > i10) {
                i13 = i10;
            }
            iMax = Math.max(i13, iMax);
            i12 += i14;
        }
        c3283b.f28066f = i12;
        if (i12 <= i11) {
            i11 = i12;
        }
        c3283b.f28068h = i11 + 70;
        int iMax2 = Math.max(iMax, c3283b.b);
        c3283b.e = iMax2;
        c3283b.f28067g = iMax2 + 70;
    }

    @Override // ri.InterfaceC3282a
    public boolean b(int i10, C3283b c3283b) {
        int i11 = c3283b.f28066f;
        return i11 > i10 || i11 > c3283b.f28065c;
    }

    @Override // ri.InterfaceC3282a
    public int c(C3283b c3283b) {
        int absoluteGravity = Gravity.getAbsoluteGravity(c3283b.f28069i, c3283b.f28079s) & 7;
        if (absoluteGravity == 1) {
            Rect rect = c3283b.f28077q;
            Rect rect2 = c3283b.f28076p;
            Rect rect3 = c3283b.f28078r;
            int i10 = c3283b.f28067g;
            int iCenterX = rect.centerX() - (i10 / 2);
            int i11 = iCenterX + i10;
            int i12 = (rect2.right - rect3.right) + 35;
            if (i11 > i12) {
                iCenterX = i12 - i10;
            }
            int i13 = (rect2.left + rect3.left) - 35;
            if (iCenterX < i13) {
                iCenterX = i13;
            }
            if (iCenterX + i10 > i12) {
                i10 = i12 - iCenterX;
            }
            c3283b.f28067g = i10;
            return iCenterX;
        }
        if (absoluteGravity != 5) {
            Rect rect4 = c3283b.f28077q;
            Rect rect5 = c3283b.f28076p;
            Rect rect6 = c3283b.f28078r;
            int i14 = c3283b.f28067g;
            int i15 = rect4.left - 35;
            int i16 = (rect5.left + rect6.left) - 35;
            if (i15 < i16) {
                i15 = i16;
            }
            int i17 = i15 + i14;
            int i18 = (rect5.right - rect6.right) + 35;
            if (i17 > i18) {
                i17 = i18;
            }
            int i19 = i17 - i14;
            if (i19 >= i16) {
                return i19;
            }
            c3283b.f28067g = i17 - i16;
            return i16;
        }
        Rect rect7 = c3283b.f28077q;
        Rect rect8 = c3283b.f28076p;
        Rect rect9 = c3283b.f28078r;
        int i20 = c3283b.f28067g;
        int i21 = rect7.right + 35;
        int i22 = rect8.right - rect9.right;
        int i23 = i22 + 35;
        if (i21 > i23) {
            i21 = i23;
        }
        int i24 = i21 - i20;
        int i25 = (rect8.left + rect9.left) - 35;
        if (i24 < i25) {
            i24 = i25;
        }
        if (i24 + i20 > i23) {
            i20 = i22 - i24;
        }
        c3283b.f28067g = i20;
        return i24;
    }

    @Override // h8.InterfaceC2691b
    public C2960b d(int i10) {
        if (i10 == 12) {
            return new C2960b();
        }
        return null;
    }

    @Override // F7.a
    public boolean e(String str, String cloudValue) {
        l.f(cloudValue, "cloudValue");
        return true;
    }

    @Override // e8.InterfaceC2262a
    public void f(String str) {
    }

    @Override // ri.InterfaceC3282a
    public int g(C3283b c3283b) {
        if ((c3283b.f28069i & 112) != 48) {
            Rect rect = c3283b.f28077q;
            Rect rect2 = c3283b.f28076p;
            Rect rect3 = c3283b.f28078r;
            int i10 = c3283b.f28068h - 70;
            int i11 = rect.bottom;
            int i12 = rect2.top;
            int i13 = rect3.top;
            int i14 = i12 + i13;
            if (i11 < i14) {
                i11 = i14;
            }
            int i15 = i11 + i10;
            int i16 = rect2.bottom;
            int i17 = i16 - rect3.bottom;
            if (i15 >= i17) {
                int i18 = rect.top;
                int i19 = i18 - i12;
                if (i16 - i18 >= i19) {
                    int iMin = i17 - i11;
                    if (iMin < c3283b.d) {
                        iMin = Math.min(i10, (rect2.height() - rect3.top) - rect3.bottom);
                        i11 = (rect2.bottom - rect3.bottom) - iMin;
                    }
                    c3283b.f28068h = iMin + 70;
                } else {
                    int iMin2 = Math.min(i10, i19 - i13);
                    if (iMin2 < c3283b.d) {
                        iMin2 = Math.min(i10, (rect2.height() - rect3.top) - rect3.bottom);
                    }
                    c3283b.f28068h = iMin2 + 70;
                    i11 = rect.top - iMin2;
                }
            }
            return k(i11 - 35, c3283b);
        }
        Rect rect4 = c3283b.f28077q;
        Rect rect5 = c3283b.f28076p;
        Rect rect6 = c3283b.f28078r;
        int i20 = c3283b.f28068h - 70;
        int i21 = rect4.top;
        int i22 = rect5.top;
        int i23 = rect6.top;
        int i24 = i22 + i23;
        if (i21 >= i24) {
            i24 = i21;
        }
        int i25 = i24 + i20;
        int i26 = rect5.bottom;
        int i27 = i26 - rect6.bottom;
        if (i25 < i27) {
            i24 -= 35;
        } else {
            int i28 = i21 - i22;
            if (i26 - i21 >= i28) {
                int iMin3 = i27 - i24;
                if (iMin3 < c3283b.d) {
                    iMin3 = Math.min(i20, (rect5.height() - rect6.top) - rect6.bottom);
                    i24 = (rect5.bottom - rect6.bottom) - iMin3;
                }
                c3283b.f28068h = iMin3 + 70;
            } else {
                int iMin4 = Math.min(i20, i28 - i23);
                if (iMin4 < c3283b.d) {
                    iMin4 = Math.min(i20, (rect5.height() - rect6.top) - rect6.bottom);
                }
                int i29 = rect4.top - iMin4;
                c3283b.f28068h = iMin4 + 70;
                i24 = i29;
            }
        }
        return k(i24, c3283b);
    }

    @Override // Q3.a
    public Rect overlayRect(int i10, Rect rect) {
        int iWidth;
        int i11;
        int iG;
        int iWidth2;
        int i12;
        int iWidth3;
        int i13 = 0;
        if (!C3290b.S()) {
            iWidth = 0;
            i11 = 0;
            iG = 0;
        } else if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    Rect rectQ = C3290b.q(i10, false);
                    int i14 = (C3294f.f28100f - C3290b.i()) - C3290b.A();
                    iG = C3290b.G();
                    i11 = i14 - iG;
                    if (i11 < rectQ.height()) {
                        i12 = (i11 * 2) / 3;
                        iWidth3 = rectQ.width();
                        int i15 = i12;
                        i13 = (iWidth3 - i12) >> 1;
                        iWidth2 = i15;
                    } else {
                        iWidth2 = rectQ.width();
                    }
                }
                iWidth = 0;
                i11 = 0;
                iG = 0;
            } else {
                Rect rectQ2 = C3290b.q(i10, false);
                int iH = C3290b.H();
                int iW = (C3290b.w() + (C3294f.f28100f - C3290b.i())) - iH;
                if (iW < rectQ2.height()) {
                    i13 = (iW * 9) / 16;
                    iWidth = (rectQ2.width() - i13) >> 1;
                    iG = iH;
                    i11 = iW;
                } else {
                    iWidth2 = rectQ2.width();
                    iG = iH;
                    i11 = iW;
                }
            }
            int i16 = i13;
            i13 = iWidth2;
            iWidth = i16;
        } else {
            Rect rectQ3 = C3290b.q(i10, false);
            int i17 = (C3294f.f28100f - C3290b.i()) - C3290b.A();
            iG = C3290b.G();
            i11 = i17 - iG;
            if (i11 < rectQ3.height()) {
                i12 = (i11 * 3) / 4;
                iWidth3 = rectQ3.width();
                int i152 = i12;
                i13 = (iWidth3 - i12) >> 1;
                iWidth2 = i152;
                int i162 = i13;
                i13 = iWidth2;
                iWidth = i162;
            } else {
                iWidth2 = rectQ3.width();
                int i1622 = i13;
                i13 = iWidth2;
                iWidth = i1622;
            }
        }
        return (i13 == 0 || i11 == 0) ? rect : new Rect(iWidth, iG, i13 + iWidth, i11 + iG);
    }
}
