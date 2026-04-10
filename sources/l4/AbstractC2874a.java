package l4;

import A.C0550d3;
import A.N2;
import A.P;
import A.W;
import V0.b;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.xiaomi.camera.bean.CloudWmAttribute;
import com.xiaomi.protocol.ICustomCaptureResult;
import f8.C2346a;
import f8.C2347b;
import j6.C2797b;
import java.io.File;
import java.util.ArrayList;
import l4.AbstractC2875b;
import l4.C2877d;
import n9.C3012E;
import n9.I;
import r9.f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: l4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2874a extends AbstractC2875b {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f23481V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public String f23482W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Bb.c f23483Y;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f23484u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f23485w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f23486x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f23487y;

    /* JADX INFO: renamed from: l4.a$a, reason: collision with other inner class name */
    @JacocoForceIgnore
    public static abstract class AbstractC0332a extends AbstractC2875b.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f23488r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f23489s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f23490t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public Bb.c f23491u;

        @Override // l4.AbstractC2875b.a
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Builder{mUri=");
            sb2.append(this.f23509a);
            sb2.append(", title='");
            sb2.append(this.f23488r);
            sb2.append("', finalImage=");
            sb2.append(this.f23489s);
            sb2.append(", mirror=false, oldTitle='null', isParallelProcess=false, previewThumbnailHash=");
            sb2.append(this.f23490t);
            sb2.append(", mParallelTaskData=");
            sb2.append(this.b);
            sb2.append(", mNeedThumbnail=");
            sb2.append(this.d);
            sb2.append(", mSize=");
            sb2.append(this.f23511f);
            sb2.append(", mLocation=");
            sb2.append(this.f23517l);
            sb2.append(", mInfo=");
            sb2.append(this.f23518m);
            sb2.append(", mDate=");
            sb2.append(this.f23519n);
            sb2.append(", mWidth=");
            sb2.append(this.f23512g);
            sb2.append(", mHeight=");
            sb2.append(this.f23513h);
            sb2.append(", mOrientation=");
            sb2.append(this.f23514i);
            sb2.append(", mIsHeic=");
            sb2.append(this.f23515j);
            sb2.append(", mAlgorithmName='");
            return W.h(sb2, this.f23520o, "'}");
        }
    }

    public AbstractC2874a(AbstractC0332a abstractC0332a) {
        super(abstractC0332a);
        this.f23484u = abstractC0332a.f23488r;
        this.f23485w = abstractC0332a.f23489s;
        this.f23486x = false;
        this.f23487y = abstractC0332a.f23490t;
        this.f23481V = 0L;
        this.f23482W = null;
        this.f23483Y = abstractC0332a.f23491u;
    }

    public static V0.d e(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, boolean z4, String str, boolean z7, boolean z10, boolean z11, ec.b bVar, v9.f fVar, String str2, int i26, boolean z12, P0.c cVar, ArrayList<Bitmap> arrayList, Rect rect, ArrayList<String> arrayList2, boolean z13) {
        int iMax = i21 > i22 ? Math.max(i10, i11) : Math.min(i10, i11);
        int iMax2 = i22 > i21 ? Math.max(i10, i11) : Math.min(i10, i11);
        b.a aVar = new b.a();
        aVar.f8863a = str2;
        aVar.b = i14;
        aVar.f8864c = i12;
        aVar.d = i13;
        aVar.e = i15;
        aVar.f8865f = i18;
        aVar.f8866g = i16;
        aVar.f8867h = i19;
        aVar.f8868i = i17;
        aVar.f8869j = i20;
        aVar.f8870k = cVar;
        V0.b bVar2 = new V0.b(aVar);
        V0.f fVar2 = new V0.f();
        if (bVar != null) {
            fVar2.f8903u = bVar.b;
        }
        fVar2.f8886a = 0L;
        fVar2.b = z12;
        fVar2.f8887c = str;
        fVar2.d = z7;
        fVar2.e = z11;
        fVar2.f8888f = z10;
        fVar2.f8891i = bVar;
        boolean z14 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        fVar2.f8892j = new E5.c(c3593b.p(), c3593b.q(), C3593b.i1(), C2797b.f23002r.equals("WestCoast-II"));
        fVar2.f8893k = null;
        fVar2.f8894l = null;
        fVar2.f8895m = z4;
        fVar2.f8896n = null;
        fVar2.f8897o = null;
        fVar2.f8898p = null;
        fVar2.f8899q = fVar.f29208c;
        fVar2.f8901s = false;
        fVar2.f8902t = z13;
        V0.e eVar = new V0.e(fVar2, bVar2, null, false, new Size(iMax, iMax2), new Size(i21, i22), i23, i24, i25, i26, arrayList, rect, arrayList2);
        V0.d dVar = new V0.d();
        dVar.f8873a = bArr;
        dVar.b = eVar;
        return dVar;
    }

    public final Bb.b d() {
        int i10;
        int i11;
        P9.o oVar = this.d;
        if ((this.f23499k + oVar.f7789r0.a(this.e).r()) % 180 == 0) {
            i10 = this.f23497i;
            i11 = this.f23498j;
        } else {
            i10 = this.f23498j;
            i11 = this.f23497i;
        }
        return new Bb.b(i10, i11, this.f23504p, this.f23502n, this.f23506r, this.f23505q, this.f23503o, this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(P9.o oVar, V0.h hVar, boolean z4, P0.c cVar) {
        String str;
        String str2;
        P9.h hVar2;
        long j10;
        CloudWmAttribute cloudWmAttribute;
        byte[] bArr;
        int i10;
        int i11;
        P9.p pVar = oVar.f7788r;
        Log.d("AbstractSaveRequest", "addParallel: path=" + oVar.f7786q, new Object[0]);
        boolean z7 = oVar.f7744N;
        boolean z10 = (!z4 && pVar.f7848l == P0.d.f6479w && pVar.f7852n == P0.d.f6481y && pVar.f7854o == P0.d.f6464V && pVar.f7855p == P0.d.f6465W && pVar.f7856q == P0.d.f6466Y) ? false : true;
        byte[] bArr2 = oVar.f7772j;
        if (bArr2 == null) {
            Log.e("AbstractSaveRequest", "addParallel: jpegData is null,timestamp =" + oVar.e, new Object[0]);
        }
        byte[] bArrH = h(bArr2, oVar);
        if (z7) {
            this.e = bArrH;
            this.f23481V = oVar.e;
            this.f23504p = oVar.f7740I;
            this.f23502n = pVar.f7805B;
            this.f23499k = pVar.f7862w;
            this.f23482W = oVar.f7786q;
            this.f23497i = pVar.f7812I.getWidth();
            this.f23498j = pVar.f7812I.getHeight();
            this.f23494f = oVar.f7734C;
            this.f23505q = pVar.L;
            this.f23503o = pVar.f7815M;
            return;
        }
        P9.h hVar3 = oVar.f7789r0;
        if (z10 && this.d.f7792t == 228) {
            int width = pVar.f7812I.getWidth();
            int height = pVar.f7812I.getHeight();
            C2347b c2347bA = hVar3.a(bArrH);
            int iR = c2347bA.r();
            int i12 = pVar.f7862w;
            if (oVar.f7737F) {
                width = c2347bA.g(ExifInterface.TAG_IMAGE_WIDTH, 0);
                height = c2347bA.g(ExifInterface.TAG_IMAGE_LENGTH, 0);
            } else {
                if ((i12 + iR) % 180 != 0) {
                    i10 = width;
                    i11 = height;
                }
                Size size = pVar.f7842i;
                int width2 = size.getWidth();
                int height2 = size.getHeight();
                int i13 = pVar.f7848l;
                int i14 = pVar.f7850m;
                int i15 = pVar.f7852n;
                int i16 = pVar.f7854o;
                int i17 = pVar.f7855p;
                int i18 = pVar.f7856q;
                int i19 = pVar.f7857r;
                str = ExifInterface.TAG_IMAGE_WIDTH;
                str2 = "AbstractSaveRequest";
                hVar2 = hVar3;
                V0.d dVarE = e(bArrH, width2, height2, i13, i14, i15, i16, i17, i18, i19, pVar.f7858s, pVar.f7859t, i11, i10, pVar.f7865z, iR, pVar.f7864y, pVar.c(), pVar.f7809F, pVar.f7832c, pVar.b(), pVar.d, pVar.f7818P, pVar.f7815M, pVar.f7817O, pVar.f7819Q, false, cVar, pVar.f7845j0, pVar.f7847k0, pVar.f7849l0, false);
                C2347b c2347bA2 = this.d.f7789r0.a(bArrH);
                if (!TextUtils.isEmpty(pVar.L)) {
                    c2347bA2.R("algorithmComment", pVar.L);
                }
                ((j) this.b).v(dVarE, c2347bA2, hVar);
                bArrH = dVarE.f8873a;
                byte[] bArr3 = dVarE.b.b.f8893k;
            }
            i11 = width;
            i10 = height;
            Size size2 = pVar.f7842i;
            int width22 = size2.getWidth();
            int height22 = size2.getHeight();
            int i132 = pVar.f7848l;
            int i142 = pVar.f7850m;
            int i152 = pVar.f7852n;
            int i162 = pVar.f7854o;
            int i172 = pVar.f7855p;
            int i182 = pVar.f7856q;
            int i192 = pVar.f7857r;
            str = ExifInterface.TAG_IMAGE_WIDTH;
            str2 = "AbstractSaveRequest";
            hVar2 = hVar3;
            V0.d dVarE2 = e(bArrH, width22, height22, i132, i142, i152, i162, i172, i182, i192, pVar.f7858s, pVar.f7859t, i11, i10, pVar.f7865z, iR, pVar.f7864y, pVar.c(), pVar.f7809F, pVar.f7832c, pVar.b(), pVar.d, pVar.f7818P, pVar.f7815M, pVar.f7817O, pVar.f7819Q, false, cVar, pVar.f7845j0, pVar.f7847k0, pVar.f7849l0, false);
            C2347b c2347bA22 = this.d.f7789r0.a(bArrH);
            if (!TextUtils.isEmpty(pVar.L)) {
            }
            ((j) this.b).v(dVarE2, c2347bA22, hVar);
            bArrH = dVarE2.f8873a;
            byte[] bArr32 = dVarE2.b.b.f8893k;
        } else {
            str = ExifInterface.TAG_IMAGE_WIDTH;
            str2 = "AbstractSaveRequest";
            hVar2 = hVar3;
        }
        P9.h hVar4 = hVar2;
        int iR2 = hVar4.a(bArrH).r();
        int i20 = pVar.f7862w;
        if (iR2 == i20) {
            i20 = -1;
        }
        int i21 = i20;
        C2347b c2347bA3 = hVar4.a(bArrH);
        if (pVar.b && (cloudWmAttribute = pVar.f7851m0) != null && (bArr = cloudWmAttribute.mUserConfigData) != null && bArr.length > 0) {
            c2347bA3.T(bArr);
        }
        r9.f fVar = new r9.f(c2347bA3, bArrH);
        int i22 = oVar.f7760c;
        if ((6 == i22 || 11 == i22 || 21 == i22 || 15 == i22 || 8 == i22 || 7 == i22 || 13 == i22 || -6 == i22 || -7 == i22 || 18 == i22 || 102 == i22) && Ag.d.m(oVar.f7778m) && !oVar.f7761c0) {
            v9.f fVar2 = pVar.f7815M;
            boolean z11 = fVar2.f29207a == "front";
            boolean z12 = fVar2.e && fVar2.d == 10;
            byte[] bArr4 = oVar.f7778m;
            byte[] bArr5 = oVar.f7776l;
            boolean z13 = pVar.f7804A;
            boolean z14 = pVar.f7838g;
            boolean z15 = pVar.f7814K;
            long j11 = oVar.e;
            int i23 = pVar.f7825W;
            String str3 = pVar.L;
            boolean zA = pVar.a();
            boolean z16 = C3593b.f29847h;
            fVar.a(bArr4, bArr5, i21, z13, z14, z15, z11, z12, j11, i23, str3, zA, C3593b.C0436b.f29857a.e.J(), pVar.f7835e0, oVar.f7785p0);
        }
        if (oVar.f7735D) {
            String strE = oVar.e();
            synchronized (oVar) {
                j10 = oVar.f7784p;
            }
            StringBuilder sb2 = new StringBuilder("parserParallelDualTask: hashcode = ");
            sb2.append(oVar.hashCode());
            sb2.append(", savePath = ");
            Log.d(str2, P.f(sb2, oVar.f7786q, ", videoPath = ", strE), new Object[0]);
            fVar.b(j10, strE, (android.util.Log.isLoggable("liveshotsmv", 3) || oVar.f7788r.f7831b0) ? false : true);
        }
        P9.p pVar2 = oVar.f7788r;
        if (pVar.b) {
            com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
            I i24 = bVarA != null ? bVarA.f18248f : null;
            String strM = i24 != null ? i24.m() : null;
            fVar.c(pVar.f7862w, pVar.f7863x, pVar2.f7837f0, pVar2.f7839g0, strM != null && ("location_latlng_switch".equals(strM) || "location_latlng".equals(strM)), (i24 == null || i24.q() == null || !i24.q().booleanValue()) ? false : true, pVar2.f7841h0, oVar.f7735D);
        }
        f.a aVarI = fVar.i();
        if (aVarI.f27888a) {
            hVar4.b = null;
        }
        int i25 = oVar.f7760c;
        byte[] bArr6 = aVarI.b;
        if (i25 == -7 || i25 == -6 || i25 == -5 || i25 == -9 || i25 == -11) {
            C2347b c2347bC = C2346a.c(bArr6);
            this.f23499k = c2347bC != null ? c2347bC.r() : 0;
            this.f23497i = c2347bC != null ? c2347bC.g(str, 0) : 0;
            oVar.j(bArr6);
            return;
        }
        this.e = bArr6;
        this.f23481V = oVar.e;
        this.f23504p = oVar.f7740I;
        this.f23502n = pVar.f7805B;
        this.f23499k = pVar.f7862w;
        this.f23482W = oVar.f7786q;
        this.f23497i = pVar.f7812I.getWidth();
        this.f23498j = pVar.f7812I.getHeight();
        this.f23494f = oVar.f7734C;
        this.f23505q = pVar.L;
        this.f23503o = pVar.f7815M;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r22v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r22v2, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03fb  */
    @SuppressLint({"SwitchIntDef"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(V0.h hVar) {
        int i10;
        String strG;
        P0.c cVar;
        boolean z4;
        int i11;
        int i12;
        String str;
        P9.h hVar2;
        String str2;
        P9.o oVar;
        V0.h hVar3;
        String str3;
        String str4;
        AbstractC2874a abstractC2874a;
        String str5;
        byte[] bArr;
        long j10;
        P9.p pVar;
        Uri uri;
        String str6;
        CloudWmAttribute cloudWmAttribute;
        byte[] bArr2;
        int i13;
        int i14;
        String strG2;
        boolean z7;
        P0.c cVar2;
        String str7;
        int i15;
        int i16;
        int i17;
        String str8;
        P9.o oVar2;
        byte[] bArr3;
        byte[] bArr4;
        String str9;
        V0.h hVar4;
        P9.h hVar5;
        byte[] bArr5;
        C2347b c2347bA;
        f.a aVarI;
        boolean z10;
        CloudWmAttribute cloudWmAttribute2;
        byte[] bArr6;
        V0.d dVar;
        byte[] bArr7;
        V0.d dVarE;
        String str10;
        AbstractC2874a abstractC2874a2 = this;
        P9.o oVar3 = abstractC2874a2.d;
        if (oVar3 == null) {
            Log.v("AbstractSaveRequest", "mParallelTaskData is null, ignore");
            return;
        }
        boolean zIsHasEffect = oVar3.f7793t0.isHasEffect();
        P0.c effectRectAttribute = abstractC2874a2.d.f7793t0.getEffectRectAttribute();
        Log.d("AbstractSaveRequest", "parserParallelTaskData: hashcode = " + abstractC2874a2.d.hashCode() + ", savePath = " + abstractC2874a2.d.f7786q + ", parallelType = " + abstractC2874a2.d.f7760c, new Object[0]);
        P9.o oVar4 = abstractC2874a2.d;
        int i18 = oVar4.f7760c;
        if (i18 != -7 && i18 != -6 && i18 != -5) {
            if (i18 == -3 || i18 == -2 || i18 == 0 || i18 == 1) {
                String str11 = "AbstractSaveRequest";
                P9.p pVar2 = oVar4.f7788r;
                String str12 = str11;
                boolean z11 = (!zIsHasEffect && pVar2.f7848l == P0.d.f6479w && pVar2.f7852n == P0.d.f6481y && pVar2.f7854o == P0.d.f6464V && pVar2.f7855p == P0.d.f6465W && pVar2.f7856q == P0.d.f6466Y) ? false : true;
                byte[] bArr8 = oVar4.f7772j;
                int width = pVar2.f7812I.getWidth();
                int height = pVar2.f7812I.getHeight();
                P9.h hVar6 = oVar4.f7789r0;
                C2347b c2347bA2 = hVar6.a(bArr8);
                int iR = c2347bA2.r();
                int width2 = width;
                int i19 = pVar2.f7862w;
                int height2 = height;
                if (oVar4.f7737F) {
                    i10 = 0;
                    width2 = c2347bA2.g(ExifInterface.TAG_IMAGE_WIDTH, 0);
                    height2 = c2347bA2.g(ExifInterface.TAG_IMAGE_LENGTH, 0);
                } else {
                    i10 = 0;
                    if ((i19 + iR) % 180 != 0) {
                        height2 = width2;
                        width2 = height2;
                    }
                }
                if (oVar4.f7757a || oVar4.d || oVar4.b) {
                    strG = Xb.t.g(new File(oVar4.f7786q));
                } else {
                    strG = C0550d3.a(System.currentTimeMillis()) + pVar2.f7816N;
                }
                String str13 = strG;
                int i20 = (!C3594c.f29866l || pVar2.f7829a) ? i10 : 1;
                if (!z11) {
                    cVar = effectRectAttribute;
                    z4 = z11;
                    i11 = iR;
                    i12 = i10;
                    str = str13;
                    hVar2 = hVar6;
                    str2 = "location_latlng_switch";
                    oVar = oVar4;
                    hVar3 = hVar;
                    str3 = str12;
                    str4 = "location_latlng";
                    abstractC2874a = abstractC2874a2;
                    str5 = ", savePath = ";
                    bArr = bArr8;
                } else if (i20 == 0) {
                    boolean z12 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    cVar = effectRectAttribute;
                    z4 = z11;
                    i11 = iR;
                    i12 = i10;
                    str = str13;
                    hVar2 = hVar6;
                    str2 = "location_latlng_switch";
                    oVar = oVar4;
                    hVar3 = hVar;
                    str3 = str12;
                    str4 = "location_latlng";
                    abstractC2874a = abstractC2874a2;
                    str5 = ", savePath = ";
                    bArr = bArr8;
                } else {
                    Size size = pVar2.f7842i;
                    z4 = z11;
                    cVar = effectRectAttribute;
                    i11 = iR;
                    str = str13;
                    hVar2 = hVar6;
                    str4 = "location_latlng";
                    str2 = "location_latlng_switch";
                    oVar = oVar4;
                    str5 = ", savePath = ";
                    V0.d dVarE2 = e(bArr8, size.getWidth(), size.getHeight(), pVar2.f7848l, pVar2.f7850m, pVar2.f7852n, pVar2.f7854o, pVar2.f7855p, pVar2.f7856q, pVar2.f7857r, pVar2.f7858s, pVar2.f7859t, width2, height2, pVar2.f7865z, i11, pVar2.f7864y, pVar2.c(), pVar2.f7809F, pVar2.f7832c, pVar2.b(), pVar2.d, pVar2.f7818P, pVar2.f7815M, pVar2.f7817O, pVar2.f7819Q, false, cVar, pVar2.f7845j0, pVar2.f7847k0, pVar2.f7849l0, true);
                    abstractC2874a = this;
                    C2347b c2347bA3 = abstractC2874a.d.f7789r0.a(bArr8);
                    if (!TextUtils.isEmpty(pVar2.L)) {
                        c2347bA3.R("algorithmComment", pVar2.L);
                    }
                    hVar3 = hVar;
                    ((j) abstractC2874a.b).v(dVarE2, c2347bA3, hVar3);
                    bArr = dVarE2.f8873a;
                    if (bArr != null) {
                        str3 = str12;
                        i12 = 0;
                    } else {
                        i12 = 0;
                        str3 = str12;
                        Log.e(str3, "parserSingleTask(): DrawJPEGAttribute jpegData is " + bArr8, new Object[0]);
                        bArr = bArr8;
                    }
                    width2 = dVarE2.b.f8877g.getWidth();
                    height2 = dVarE2.b.f8877g.getHeight();
                    byte[] bArr9 = dVarE2.b.b.f8893k;
                }
                int i21 = width2;
                int i22 = height2;
                String strE = oVar.e();
                P9.o oVar5 = oVar;
                synchronized (oVar5) {
                    j10 = oVar5.f7784p;
                }
                StringBuilder sb2 = new StringBuilder("parserSingleTask: hashcode = ");
                sb2.append(oVar5.hashCode());
                sb2.append(str5);
                Log.d(str3, P.f(sb2, oVar5.f7786q, ", videoPath = ", strE), new Object[i12]);
                P9.h hVar7 = hVar2;
                C2347b c2347bA4 = hVar7.a(bArr);
                if (pVar2.b && (cloudWmAttribute = pVar2.f7851m0) != null && (bArr2 = cloudWmAttribute.mUserConfigData) != null && bArr2.length > 0) {
                    c2347bA4.T(bArr2);
                }
                r9.f fVar = new r9.f(c2347bA4, bArr);
                fVar.b(j10, strE, true);
                P9.p pVar3 = oVar5.f7788r;
                if (pVar2.b) {
                    com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                    I i23 = bVarA != null ? bVarA.f18248f : null;
                    String strM = i23 != null ? i23.m() : null;
                    pVar = pVar2;
                    fVar.c(pVar2.f7862w, pVar2.f7863x, pVar3.f7837f0, pVar3.f7839g0, strM != null && (str2.equals(strM) || str4.equals(strM)), (i23 == null || i23.q() == null || !i23.q().booleanValue()) ? i12 : 1, pVar3.f7841h0, false);
                } else {
                    pVar = pVar2;
                }
                f.a aVarI2 = fVar.i();
                if (aVarI2.f27888a) {
                    uri = null;
                    hVar7.b = null;
                } else {
                    uri = null;
                }
                byte[] bArr10 = aVarI2.b;
                if (bArr10 == null || bArr10.length < bArr.length) {
                    str6 = str;
                    Log.e(str3, N2.g("Failed to compose LiveShot photo: ", str6), new Object[0]);
                } else {
                    bArr = bArr10;
                    str6 = str;
                }
                int i24 = oVar5.f7760c;
                if (i24 == -2 || i24 == -3) {
                    int i25 = i11;
                    abstractC2874a.f23497i = i21;
                    abstractC2874a.f23498j = i22;
                    abstractC2874a.f23499k = i25;
                    oVar5.j(bArr);
                    return;
                }
                Log.d(str3, "insertSingleTask: isShot2Gallery = " + oVar5.f7757a, new Object[0]);
                if (oVar5.f7757a) {
                    oVar5.j(bArr);
                    P9.p pVar4 = oVar5.f7788r;
                    pVar4.getClass();
                    pVar4.f7812I = new Size(i21, i22);
                    abstractC2874a.f(oVar5, hVar3, z4, cVar);
                    return;
                }
                abstractC2874a.e = bArr;
                abstractC2874a.f23494f = oVar5.f7734C;
                abstractC2874a.f23484u = str6;
                abstractC2874a.f23504p = oVar5.f7740I;
                abstractC2874a.f23493c = uri;
                P9.p pVar5 = pVar;
                abstractC2874a.f23502n = pVar5.f7805B;
                abstractC2874a.f23497i = i21;
                abstractC2874a.f23498j = i22;
                abstractC2874a.f23499k = i11;
                abstractC2874a.f23485w = true;
                abstractC2874a.f23486x = false;
                abstractC2874a.f23505q = pVar5.L;
                abstractC2874a.f23503o = pVar5.f7815M;
                abstractC2874a.f23487y = oVar5.f7790s;
                return;
            }
            if (i18 == 2) {
                boolean zM = Ag.d.m(oVar4.f7778m);
                byte[] bArr11 = oVar4.f7772j;
                byte[] bArr12 = oVar4.f7776l;
                byte[] bArr13 = oVar4.f7778m;
                P9.p pVar6 = oVar4.f7788r;
                boolean z13 = (!zIsHasEffect && pVar6.f7848l == P0.d.f6479w && pVar6.f7852n == P0.d.f6481y && pVar6.f7854o == P0.d.f6464V && pVar6.f7855p == P0.d.f6465W && pVar6.f7856q == P0.d.f6466Y) ? false : true;
                int width3 = pVar6.f7812I.getWidth();
                int height3 = pVar6.f7812I.getHeight();
                P9.h hVar8 = oVar4.f7789r0;
                C2347b c2347bA5 = hVar8.a(bArr11);
                int iR2 = c2347bA5.r();
                int i26 = pVar6.f7862w;
                if (oVar4.f7737F) {
                    int iG = c2347bA5.g(ExifInterface.TAG_IMAGE_WIDTH, 0);
                    int iG2 = c2347bA5.g(ExifInterface.TAG_IMAGE_LENGTH, 0);
                    i14 = iG;
                    i13 = iG2;
                } else if ((i26 + iR2) % 180 == 0) {
                    i14 = width3;
                    i13 = height3;
                } else {
                    i13 = width3;
                    i14 = height3;
                }
                if (oVar4.f7757a || oVar4.b) {
                    strG2 = Xb.t.g(new File(oVar4.f7786q));
                } else {
                    strG2 = C0550d3.a(System.currentTimeMillis()) + pVar6.f7816N;
                }
                String str14 = strG2;
                if (z13) {
                    Size size2 = pVar6.f7842i;
                    z7 = z13;
                    cVar2 = effectRectAttribute;
                    bArr4 = bArr13;
                    str7 = str14;
                    i15 = i13;
                    i16 = i14;
                    i17 = iR2;
                    str9 = "location_latlng_switch";
                    str8 = "location_latlng";
                    oVar2 = oVar4;
                    bArr3 = bArr12;
                    V0.d dVarE3 = e(bArr11, size2.getWidth(), size2.getHeight(), pVar6.f7848l, pVar6.f7850m, pVar6.f7852n, pVar6.f7854o, pVar6.f7855p, pVar6.f7856q, pVar6.f7857r, pVar6.f7858s, pVar6.f7859t, i16, i15, pVar6.f7865z, i17, pVar6.f7864y, pVar6.c(), pVar6.f7809F, pVar6.f7832c, pVar6.b(), pVar6.d, pVar6.f7818P, pVar6.f7815M, pVar6.f7817O, pVar6.f7819Q, false, cVar2, pVar6.f7845j0, pVar6.f7847k0, pVar6.f7849l0, true);
                    if (zM) {
                        dVar = dVarE3;
                        bArr7 = bArr11;
                        dVarE = e(bArr3, size2.getWidth(), size2.getHeight(), pVar6.f7848l, pVar6.f7850m, pVar6.f7852n, pVar6.f7854o, pVar6.f7855p, pVar6.f7856q, pVar6.f7857r, pVar6.f7858s, pVar6.f7859t, i16, i15, pVar6.f7865z, i17, pVar6.f7864y, false, pVar6.f7809F, pVar6.f7832c, pVar6.b(), pVar6.d, pVar6.f7818P, pVar6.f7815M, pVar6.f7817O, pVar6.f7819Q, true, cVar2, pVar6.f7845j0, pVar6.f7847k0, pVar6.f7849l0, true);
                    } else {
                        dVar = dVarE3;
                        bArr7 = bArr11;
                        dVarE = null;
                    }
                    abstractC2874a2 = this;
                    C2347b c2347bA6 = abstractC2874a2.d.f7789r0.a(bArr7);
                    if (TextUtils.isEmpty(pVar6.L)) {
                        str10 = "algorithmComment";
                    } else {
                        str10 = "algorithmComment";
                        c2347bA6.R(str10, pVar6.L);
                    }
                    hVar4 = hVar;
                    V0.d dVar2 = dVar;
                    ((j) abstractC2874a2.b).v(dVar2, c2347bA6, hVar4);
                    C2347b c2347bC = C2346a.c(bArr3);
                    if (!TextUtils.isEmpty(pVar6.L) && c2347bC != null) {
                        c2347bC.R(str10, pVar6.L);
                    }
                    ((j) abstractC2874a2.b).v(dVarE, c2347bC, hVar4);
                    bArr11 = dVar2.f8873a;
                    byte[] bArr14 = dVar2.b.b.f8893k;
                    if (zM) {
                        bArr5 = dVarE.f8873a;
                        hVar5 = hVar8;
                        c2347bA = hVar5.a(bArr11);
                        if (pVar6.b && (cloudWmAttribute2 = pVar6.f7851m0) != null && (bArr6 = cloudWmAttribute2.mUserConfigData) != null && bArr6.length > 0) {
                            c2347bA.T(bArr6);
                        }
                        r9.f fVar2 = new r9.f(c2347bA, bArr11);
                        v9.f fVar3 = pVar6.f7815M;
                        boolean z14 = fVar3.f29207a != "front";
                        boolean z15 = !fVar3.e && fVar3.d == 10;
                        boolean z16 = pVar6.f7804A;
                        boolean z17 = pVar6.f7838g;
                        boolean z18 = pVar6.f7814K;
                        P9.o oVar6 = oVar2;
                        long j11 = oVar6.e;
                        int i27 = pVar6.f7825W;
                        String str15 = pVar6.L;
                        boolean zA = pVar6.a();
                        boolean z19 = C3593b.f29847h;
                        fVar2.a(bArr4, bArr5, -1, z16, z17, z18, z14, z15, j11, i27, str15, zA, C3593b.C0436b.f29857a.e.J(), pVar6.f7835e0, oVar6.f7785p0);
                        P9.p pVar7 = oVar6.f7788r;
                        if (pVar6.b) {
                            com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
                            I i28 = bVarA2 != null ? bVarA2.f18248f : null;
                            String strM2 = i28 != null ? i28.m() : null;
                            fVar2.c(pVar6.f7862w, pVar6.f7863x, pVar7.f7837f0, pVar7.f7839g0, strM2 != null && (str9.equals(strM2) || str8.equals(strM2)), (i28 == null || i28.q() == null || !i28.q().booleanValue()) ? false : true, pVar7.f7841h0, false);
                        }
                        aVarI = fVar2.i();
                        if (aVarI.f27888a) {
                            hVar5.b = null;
                        }
                        Log.d("AbstractSaveRequest", "insertNormalDualTask: isShot2Gallery = " + oVar6.f7757a, new Object[0]);
                        z10 = oVar6.f7757a;
                        byte[] bArr15 = aVarI.b;
                        if (!z10) {
                            oVar6.j(bArr15);
                            abstractC2874a2.f(oVar6, hVar4, z7, cVar2);
                            return;
                        }
                        abstractC2874a2.e = bArr15;
                        abstractC2874a2.f23494f = oVar6.f7734C;
                        abstractC2874a2.f23484u = str7;
                        abstractC2874a2.f23504p = oVar6.f7740I;
                        abstractC2874a2.f23493c = null;
                        abstractC2874a2.f23502n = pVar6.f7805B;
                        abstractC2874a2.f23497i = i16;
                        abstractC2874a2.f23498j = i15;
                        abstractC2874a2.f23499k = i17;
                        abstractC2874a2.f23485w = true;
                        abstractC2874a2.f23486x = false;
                        abstractC2874a2.f23505q = pVar6.L;
                        abstractC2874a2.f23503o = pVar6.f7815M;
                        abstractC2874a2.f23487y = -1;
                        return;
                    }
                    hVar5 = hVar8;
                } else {
                    z7 = z13;
                    cVar2 = effectRectAttribute;
                    str7 = str14;
                    i15 = i13;
                    i16 = i14;
                    i17 = iR2;
                    str8 = "location_latlng";
                    oVar2 = oVar4;
                    bArr3 = bArr12;
                    bArr4 = bArr13;
                    str9 = "location_latlng_switch";
                    hVar4 = hVar;
                    hVar5 = hVar8;
                }
                bArr5 = bArr3;
                c2347bA = hVar5.a(bArr11);
                if (pVar6.b) {
                    c2347bA.T(bArr6);
                }
                r9.f fVar22 = new r9.f(c2347bA, bArr11);
                v9.f fVar32 = pVar6.f7815M;
                if (fVar32.f29207a != "front") {
                }
                if (fVar32.e) {
                }
                boolean z162 = pVar6.f7804A;
                boolean z172 = pVar6.f7838g;
                boolean z182 = pVar6.f7814K;
                P9.o oVar62 = oVar2;
                long j112 = oVar62.e;
                int i272 = pVar6.f7825W;
                String str152 = pVar6.L;
                boolean zA2 = pVar6.a();
                boolean z192 = C3593b.f29847h;
                fVar22.a(bArr4, bArr5, -1, z162, z172, z182, z14, z15, j112, i272, str152, zA2, C3593b.C0436b.f29857a.e.J(), pVar6.f7835e0, oVar62.f7785p0);
                P9.p pVar72 = oVar62.f7788r;
                if (pVar6.b) {
                }
                aVarI = fVar22.i();
                if (aVarI.f27888a) {
                }
                Log.d("AbstractSaveRequest", "insertNormalDualTask: isShot2Gallery = " + oVar62.f7757a, new Object[0]);
                z10 = oVar62.f7757a;
                byte[] bArr152 = aVarI.b;
                if (!z10) {
                }
            } else if (i18 != 5 && i18 != 6 && i18 != 7 && i18 != 8 && i18 != 11 && i18 != 101 && i18 != 102) {
                switch (i18) {
                    case SplitInstallError.APK_FILE_ILLEGAL /* -11 */:
                    case -10:
                    case SplitInstallErrorCode.SERVICE_DIED /* -9 */:
                        break;
                    default:
                        switch (i18) {
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                                break;
                            default:
                                switch (i18) {
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                        break;
                                    default:
                                        Log.e("AbstractSaveRequest", "Unknown shot type: " + abstractC2874a2.d.f7760c, new Object[0]);
                                        return;
                                }
                                break;
                        }
                        break;
                }
            }
        }
        abstractC2874a2.f(oVar4, hVar, zIsHasEffect, effectRectAttribute);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] h(byte[] bArr, P9.o oVar) {
        if (oVar == null) {
            return bArr;
        }
        TotalCaptureResult totalCaptureResult = oVar.f7768h;
        if (totalCaptureResult == null) {
            ICustomCaptureResult iCustomCaptureResult = oVar.f7766g;
            if (iCustomCaptureResult != null) {
                totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(iCustomCaptureResult, oVar.f7739H);
                if (C3594c.f29863i) {
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (!c3593b.B1() && !c3593b.x1() && totalCaptureResult != null) {
                        Log.d("AbstractSaveRequest", "populateExif: E", new Object[0]);
                        this.f23506r = true;
                        int width = oVar.f7788r.f7812I.getWidth();
                        int height = oVar.f7788r.f7812I.getHeight();
                        P9.p pVar = oVar.f7788r;
                        int i10 = pVar.f7862w;
                        long j10 = oVar.f7740I;
                        Location location = pVar.f7805B;
                        C2877d.a aVarI = C2877d.i(bArr);
                        aVarI.b(i10, width, height);
                        aVarI.f23530c = j10;
                        P9.p pVar2 = oVar.f7788r;
                        aVarI.f23539n = pVar2.L;
                        aVarI.f23531f = pVar2.f7815M;
                        aVarI.f23535j = location;
                        aVarI.a(totalCaptureResult);
                        aVarI.f23537l = null;
                        aVarI.f23538m = Z.a.f().z();
                        byte[] bArrE = aVarI.e();
                        Log.d("AbstractSaveRequest", "populateExif: X", new Object[0]);
                        return bArrE;
                    }
                }
            }
        } else if (C3594c.f29863i) {
        }
        return bArr;
    }
}
