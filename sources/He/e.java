package He;

import A.C0644w3;
import A.RunnableC0532a0;
import Be.l;
import Be.m;
import Ge.h;
import Ge.i;
import Me.AbstractC0940g;
import Me.C0939f;
import Me.C0942i;
import Me.C0945l;
import Me.C0949p;
import Me.t;
import Me.u;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Handler;
import android.util.Size;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import com.xiaomi.texture.jni.JniGraphicBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes6.dex */
public final class e {
    public C0939f d;
    public C0945l e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0949p f3510f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ce.a f3512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Ce.a f3513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Ce.a f3514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f3515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f3516l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Context f3521q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f3522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f3523s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f3524t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Ke.a f3525u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f3526v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f3508a = new u();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3509c = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f3511g = new l();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int[] f3517m = new int[1];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int[] f3518n = new int[1];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RectF f3519o = new RectF();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public m f3527w = m.f1180a;

    public e(Context context, Handler handler, boolean z4, boolean z7, boolean z10) {
        new Rect();
        this.f3521q = context;
        this.f3522r = z4;
        this.f3523s = z7;
        this.f3524t = z10;
        RunnableC0532a0 runnableC0532a0 = new RunnableC0532a0(this, 7);
        if (handler == null) {
            LogRE.w("LivePhotoRenderEngine", "postToGL: GL handler released!");
        } else {
            handler.post(runnableC0532a0);
        }
    }

    public static void i(List list, int[] iArr) {
        if (list == null || list.isEmpty()) {
            return;
        }
        MIGL.glDeleteTextures(iArr, "LivePhotoRenderEngine");
        Arrays.fill(iArr, 0);
        i.d(35866, iArr);
        MIGL.checkGlErrorAndExit("createTextureArray2D");
        for (int i10 = 0; i10 < list.size(); i10++) {
            Bitmap bitmap = ((a) list.get(i10)).e;
            if (bitmap != null) {
                int i11 = ((a) list.get(i10)).f3503f;
                int i12 = ((a) list.get(i10)).f3504g;
                int i13 = ((a) list.get(i10)).b;
                int i14 = iArr[i10];
                String str = U0.b.f8729a;
                JniGraphicBuffer.loadTextureArray(bitmap, i14, i13, i11, i12);
                bitmap.recycle();
            }
        }
    }

    public final void a(De.d dVar) {
        t tVarB = this.f3508a.b(dVar);
        if (tVarB == null) {
            LogRE.w("LivePhotoRenderEngine", "addLivePhotoRenderer fail, unknown renderer:" + dVar);
            return;
        }
        LogRE.d("LivePhotoRenderEngine", "Add livephoto renderer " + tVarB);
        ArrayList arrayList = this.b;
        if (!arrayList.contains(tVarB)) {
            arrayList.add(tVarB);
            tVarB.b(null);
        }
        if (tVarB.a() == De.d.e || tVarB.a() == De.d.f1963n) {
            ((AbstractC0940g) tVarB).d = this.f3521q;
        }
    }

    public final void b(HardwareBuffer hardwareBuffer, Fe.b bVar) {
        int[] iArr = this.f3517m;
        this.f3520p = JniGraphicBuffer.bindTexId(hardwareBuffer, iArr[0], 36197);
        float[] fArr = (float[]) bVar.f2916m.clone();
        i.e(1, -1, fArr);
        if (bVar.f2909f) {
            if (bVar.f2917n % 180 == 0) {
                i.e(1, -1, fArr);
            } else {
                i.e(-1, 1, fArr);
            }
        }
        l(iArr[0], fArr, bVar.f2914k, bVar.f2915l);
    }

    public final void c(Fe.b bVar, Ce.b bVar2) {
        MIGL.glBindFramebuffer(0);
        for (t tVar : this.b) {
            k(tVar, bVar);
            if (tVar.f5555a) {
                l lVar = this.f3511g;
                Ge.a aVar = bVar.f2914k;
                Ge.a aVar2 = bVar.f2915l;
                int width = bVar2.d.getWidth();
                int height = bVar2.d.getHeight();
                h hVar = this.f3526v;
                float[] fArr = hVar.e;
                RectF rectF = this.f3519o;
                De.a aVar3 = De.a.f1929a;
                lVar.f1174l = 0;
                lVar.b = aVar;
                lVar.f1167c = bVar2;
                lVar.e = aVar2;
                lVar.c(width, height);
                lVar.f1170h = aVar3;
                lVar.f1171i = fArr;
                lVar.f1172j = hVar;
                lVar.f1176n = rectF;
                tVar.e(lVar);
            }
        }
    }

    public final void d(Fe.b bVar, int i10, a aVar, boolean z4, Ce.a aVar2) {
        MIGL.glBindFramebuffer(0);
        C0939f c0939f = this.d;
        l lVar = this.f3511g;
        lVar.a(i10, bVar.f2914k, aVar2.b(), aVar2.c(), bVar.f2915l, aVar2.d(), aVar2.a(), this.f3526v, bVar.f2919p, null, null, z4, false, aVar);
        if (c0939f.e(lVar) == aVar2.c().c()) {
            aVar2.f();
        }
    }

    public final void e(Fe.b bVar, Ce.a aVar, boolean z4) {
        Ce.a aVar2;
        Ce.a aVar3 = aVar;
        MIGL.glBindFramebuffer(0);
        for (t tVar : this.b) {
            k(tVar, bVar);
            if (tVar.f5555a) {
                l lVar = this.f3511g;
                Ge.a aVar4 = bVar.f2914k;
                Ce.a aVar5 = this.f3512h;
                Ce.b bVar2 = aVar5.f1717a;
                lVar.a(0, aVar4, bVar2, aVar5.b, bVar.f2915l, bVar2.d.getWidth(), this.f3512h.f1717a.d.getHeight(), this.f3526v, bVar.f2919p, aVar, this.f3519o, z4, false, null);
                int iE = tVar.e(lVar);
                Ce.a aVar6 = this.f3512h;
                if (iE == aVar6.b.b[0]) {
                    aVar6.f();
                }
                aVar2 = aVar;
                if (aVar2 != null && z4 && iE == aVar2.b.b[0]) {
                    aVar.f();
                }
            } else {
                aVar2 = aVar3;
            }
            aVar3 = aVar2;
        }
    }

    public final void f(int i10, int i11) {
        Ce.a aVar = this.f3512h;
        if (aVar == null) {
            this.f3512h = new Ce.a(i10, i11);
            LogRE.d("LivePhotoRenderEngine", "initDoubleBuffer new: " + this.f3512h);
            return;
        }
        if (aVar.d() == i10 && this.f3512h.a() == i11) {
            return;
        }
        this.f3512h.e();
        this.f3512h = new Ce.a(i10, i11);
        LogRE.d("LivePhotoRenderEngine", "initDoubleBuffer resize: " + this.f3512h);
    }

    public final void g(Fe.b bVar) {
        ArrayList arrayList = bVar.f2918o;
        if (arrayList == null || arrayList.isEmpty()) {
            e(bVar, this.f3513i, false);
            return;
        }
        List list = (List) arrayList.stream().filter(new b(0)).collect(Collectors.toList());
        List list2 = (List) arrayList.stream().filter(new H0.b(1)).collect(Collectors.toList());
        for (int i10 = 0; i10 < list.size(); i10++) {
            d(bVar, this.f3515k[i10], (a) list.get(i10), true, this.f3514j);
        }
        Ce.a aVar = this.f3513i;
        if (list.isEmpty()) {
            e(bVar, aVar, !list2.isEmpty());
        } else {
            aVar = this.f3514j;
            e(bVar, aVar, true);
            boolean z4 = !list2.isEmpty();
            RectF rectF = ((a) list.get(0)).f3502c;
            MIGL.glBindFramebuffer(0);
            C0945l c0945l = this.e;
            l lVar = this.f3511g;
            Ge.a aVar2 = bVar.f2914k;
            Ce.a aVar3 = this.f3514j;
            Ce.b bVar2 = aVar3.f1717a;
            lVar.a(0, aVar2, bVar2, aVar3.b, bVar.f2915l, bVar2.d(), this.f3514j.f1717a.b(), this.f3526v, bVar.f2919p, this.f3513i, rectF, z4, true, null);
            int iE = c0945l.e(lVar);
            Ce.a aVar4 = this.f3514j;
            if (iE == aVar4.b.b[0]) {
                aVar4.f();
            }
        }
        Ce.a aVar5 = aVar;
        int i11 = 0;
        while (i11 < list2.size()) {
            d(bVar, this.f3516l[i11], (a) list2.get(i11), i11 < list2.size() - 1, aVar5);
            i11++;
        }
    }

    public final void h(ArrayList arrayList, Size size) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        List list = (List) arrayList.stream().filter(new c(0)).collect(Collectors.toList());
        List list2 = (List) arrayList.stream().filter(new d(0)).collect(Collectors.toList());
        if (this.f3515k == null && !list.isEmpty()) {
            this.f3515k = new int[list.size()];
            int width = size.getWidth();
            int height = size.getHeight();
            Ce.a aVar = this.f3514j;
            if (aVar == null) {
                this.f3514j = new Ce.a(width, height);
                LogRE.d("LivePhotoRenderEngine", "initDyWMDoubleBuffer new: " + this.f3514j);
            } else if (aVar.f1717a.d() != width || this.f3514j.f1717a.b() != height) {
                this.f3514j.e();
                this.f3514j = new Ce.a(width, height);
                LogRE.d("LivePhotoRenderEngine", "initDyWMDoubleBuffer resize: " + this.f3514j);
            }
        }
        if (this.f3516l == null && !list2.isEmpty()) {
            this.f3516l = new int[list2.size()];
        }
        i(list, this.f3515k);
        i(list2, this.f3516l);
    }

    public final void j(Bitmap bitmap, Size size, Rect rect, int i10, Fe.b bVar) {
        e eVar = this;
        char c6 = 0;
        Log.d("LivePhotoRenderEngine", C0644w3.j("processStaticWatermark resize: ", size), new Object[0]);
        int[] iArr = eVar.f3518n;
        i.d(3553, iArr);
        MIGL.checkGlErrorAndExit("createTextures2D");
        int width = size.getWidth();
        int height = size.getHeight();
        Ce.a aVar = eVar.f3513i;
        if (aVar == null) {
            eVar.f3513i = new Ce.a(width, height);
            LogRE.d("LivePhotoRenderEngine", "initWMDoubleBuffer new: " + eVar.f3513i);
        } else if (aVar.f1717a.d() != width || eVar.f3513i.f1717a.b() != height) {
            eVar.f3513i.e();
            eVar.f3513i = new Ce.a(width, height);
            LogRE.d("LivePhotoRenderEngine", "initWMDoubleBuffer resize: " + eVar.f3513i);
        }
        int i11 = iArr[0];
        String str = U0.b.f8729a;
        if (bitmap != null) {
            GLES20.glBindTexture(3553, i11);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            bitmap.recycle();
        }
        float[] fArr = (float[]) bVar.f2916m.clone();
        if (bVar.f2910g) {
            i.e(1, -1, fArr);
        }
        MIGL.glBindFramebuffer(0);
        Iterator it = eVar.f3509c.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            l lVar = eVar.f3511g;
            int i12 = iArr[c6];
            Ge.a aVar2 = bVar.f2914k;
            Ce.b bVar2 = eVar.f3513i.f1717a;
            Ge.a aVar3 = bVar.f2915l;
            int width2 = bVar2.d.getWidth();
            int height2 = eVar.f3513i.f1717a.d.getHeight();
            h hVar = eVar.f3526v;
            Iterator it2 = it;
            RectF rectF = eVar.f3519o;
            De.a aVar4 = De.a.f1929a;
            lVar.f1174l = i12;
            lVar.b = aVar2;
            lVar.f1167c = bVar2;
            lVar.e = aVar3;
            lVar.c(width2, height2);
            lVar.f1170h = aVar4;
            lVar.f1171i = fArr;
            lVar.f1172j = hVar;
            lVar.f1176n = rectF;
            tVar.e(lVar);
            c6 = 0;
            eVar = this;
            it = it2;
        }
        MIGL.glDeleteTextures(iArr, "LivePhotoRenderEngine");
        iArr[0] = 0;
        int width3 = (size.getWidth() - rect.right) - rect.left;
        int height3 = (size.getHeight() - rect.bottom) - rect.top;
        int i13 = bVar.f2917n;
        if (i13 == 0 || i13 == 180) {
            height3 = (size.getWidth() - rect.bottom) - rect.top;
            width3 = (size.getHeight() - rect.right) - rect.left;
        }
        RectF rectF2 = new RectF();
        rectF2.set(0.0f, 0.0f, this.f3513i.f1717a.d(), this.f3513i.f1717a.b());
        Matrix matrix = new Matrix();
        float fCenterX = rectF2.centerX();
        float fCenterY = rectF2.centerY();
        matrix.preTranslate(-fCenterX, -fCenterY);
        matrix.preRotate(i10 - bVar.f2917n);
        matrix.postTranslate(fCenterX, fCenterY);
        RectF rectF3 = new RectF();
        matrix.mapRect(rectF3, rectF2);
        RectF rectF4 = new RectF(rectF3.left + width3, rectF3.top + height3, rectF3.right - rect.left, rectF3.bottom - rect.top);
        matrix.reset();
        float fCenterX2 = rectF4.centerX();
        float fCenterY2 = rectF4.centerY();
        matrix.preTranslate(-fCenterX2, -fCenterY2);
        matrix.preRotate(bVar.f2917n - i10);
        matrix.postTranslate(fCenterX2, fCenterY2);
        RectF rectF5 = new RectF();
        matrix.mapRect(rectF5, rectF4);
        this.f3519o = rectF5;
    }

    public final void k(t tVar, Fe.b bVar) {
        int iOrdinal = tVar.a().ordinal();
        boolean z4 = false;
        if (iOrdinal == 4) {
            if (bVar.e && bVar.f2911h) {
                z4 = true;
            }
            tVar.f5555a = z4;
            tVar.c(bVar.f2923t);
            ((C0942i) tVar).f5451P = bVar.b;
            return;
        }
        boolean z7 = this.f3522r;
        if (iOrdinal == 17) {
            if (!z7 && bVar.f2920q) {
                z4 = true;
            }
            tVar.f5555a = z4;
            return;
        }
        if (iOrdinal == 20) {
            if (!z7 && !bVar.f2920q) {
                z4 = true;
            }
            tVar.f5555a = z4;
            return;
        }
        boolean z10 = this.f3523s;
        if (iOrdinal == 31) {
            if (z10 && z7 && !bVar.f2920q) {
                z4 = true;
            }
            tVar.f5555a = z4;
            return;
        }
        if (iOrdinal == 14) {
            if (bVar.e && bVar.f2912i) {
                z4 = true;
            }
            tVar.f5555a = z4;
            tVar.c(bVar.f2924u);
            return;
        }
        if (iOrdinal != 15) {
            return;
        }
        if (!z10 && z7 && !bVar.f2920q) {
            z4 = true;
        }
        tVar.f5555a = z4;
    }

    public final void l(int i10, float[] fArr, Ge.a aVar, Ge.a aVar2) {
        MIGL.glBindFramebuffer(0);
        C0949p c0949p = this.f3510f;
        Ce.b bVar = this.f3512h.f1717a;
        int width = bVar.d.getWidth();
        int height = this.f3512h.f1717a.d.getHeight();
        De.a aVar3 = De.a.f1929a;
        h hVar = this.f3526v;
        l lVar = this.f3511g;
        lVar.f1174l = i10;
        lVar.b = aVar;
        lVar.f1167c = bVar;
        lVar.d = bVar;
        lVar.e = aVar2;
        lVar.c(width, height);
        lVar.f1170h = aVar3;
        lVar.f1171i = fArr;
        lVar.f1172j = hVar;
        c0949p.e(lVar);
    }
}
