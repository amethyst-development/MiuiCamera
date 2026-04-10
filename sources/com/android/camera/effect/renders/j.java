package com.android.camera.effect.renders;

import A.C0589l2;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.opengl.GLES20;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import f6.AbstractC2337b;
import f6.C2341f;
import f6.InterfaceC2342g;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class j extends o {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean f12994p = Wb.f.c("camera.debug.dump.preview", false);
    public T0.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public T0.c f12995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q0.e f12996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Q0.c f12997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f12998i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<T0.c> f12999j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13000k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13001l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public T0.c f13002m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13003n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public n f13004o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public j(InterfaceC2342g interfaceC2342g, n nVar, n nVar2) {
        super(interfaceC2342g);
        this.f12996g = new Q0.e();
        this.f12997h = new Q0.c();
        this.f12999j = new ArrayList<>();
        this.f13000k = -1;
        this.f13001l = -1;
        this.f13003n = false;
        if (nVar == this.f12998i && nVar2 == this.f13004o) {
            return;
        }
        c();
        if (nVar != null) {
            a(nVar);
        }
        if (nVar2 != null) {
            a(nVar2);
        }
        this.f12998i = nVar;
        this.f13004o = nVar2;
    }

    @JacocoForceIgnore
    public static void k(int i10, int i11, String str, String str2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10 * i11 * 4);
        GLES20.glReadPixels(0, 0, i10, i11, 6408, 5121, byteBufferAllocate);
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(File.separator);
        sbG.append(str2);
        String filePath = sbG.toString();
        kotlin.jvm.internal.l.f(filePath, "filePath");
        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        kotlin.jvm.internal.l.e(colorSpace, "get(...)");
        Bitmap bitmapB = C1115e.b(byteBufferAllocate, i10, i11, colorSpace);
        if (bitmapB != null) {
            C1115e.l(bitmapB, filePath, 0, null, 6);
        }
        Log.d("PipeRenderPair", "dump to ".concat(filePath), new Object[0]);
        byteBufferAllocate.rewind();
    }

    @Override // com.android.camera.effect.renders.o
    public final void a(n nVar) {
        if (this.f13022a.size() >= 2) {
            throw new RuntimeException("At most 2 renders are supported in PipeRenderPair!");
        }
        super.a(nVar);
    }

    @Override // com.android.camera.effect.renders.o, com.android.camera.effect.renders.n
    public final void deleteBuffer() {
        super.deleteBuffer();
        T0.c cVar = this.f13002m;
        if (cVar != null) {
            cVar.c();
            this.f13002m = null;
        }
        ArrayList<T0.c> arrayList = this.f12999j;
        Iterator<T0.c> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        arrayList.clear();
        this.e = null;
    }

    @Override // com.android.camera.effect.renders.o, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.size() == 0) {
            return false;
        }
        int size = arrayList.size();
        boolean z4 = f12994p;
        if (size == 1 || this.f12998i == this.f13004o) {
            boolean zDraw = g().draw(bVar);
            if (z4 && bVar.f7951a == 8) {
                j(bVar, false);
            }
            return zDraw;
        }
        int i10 = bVar.f7951a;
        Q0.c cVar = this.f12997h;
        if (i10 == 8) {
            Q0.e eVar = (Q0.e) bVar;
            U0.b.b("PipeRenderPair", "before mFirstRender=" + this.f12998i + " drawExt");
            T0.c cVarL = l(this.mPreviewWidth, this.mPreviewHeight);
            this.e = cVarL;
            b(cVarL);
            Q0.e eVar2 = this.f12996g;
            C2341f c2341f = eVar.d;
            float[] fArr = eVar.f7955c;
            f6.j jVar = this.e.b;
            eVar2.a(c2341f, fArr, new Rect(0, 0, jVar.f22005c, jVar.d));
            eVar2.f7957g = eVar.f7957g;
            this.f12998i.draw(eVar2);
            if (z4) {
                j(bVar, true);
            }
            U0.b.b("PipeRenderPair", "after mFirstRender=" + this.f12998i + " drawExt");
            d();
            n nVar = this.f13004o;
            T0.c cVar2 = this.e;
            int i11 = cVar2.f8500a[0];
            f6.j jVar2 = cVar2.b;
            nVar.setPreviousFrameBufferInfo(i11, jVar2.f22005c, jVar2.d);
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.R1()) {
                int iK = EffectController.q().k();
                int i12 = P0.d.f6467j;
                if (iK == i12) {
                    if (EffectController.q().k() == i12 && !this.f13003n) {
                        U0.b.b("PipeRenderPair", "before copyBlurTexture draw");
                        T0.c cVar3 = this.f13002m;
                        if (cVar3 == null || cVar3.b.f22005c != eVar.b.width() || this.f13002m.b.d != eVar.b.height()) {
                            T0.c cVar4 = this.f13002m;
                            if (cVar4 != null) {
                                cVar4.d();
                            }
                            this.f13002m = new T0.c(this.mGLCanvas, eVar.b.width(), eVar.b.height(), this.mParentFrameBufferId);
                        }
                        b(this.f13002m);
                        n nVar2 = this.f13004o;
                        f6.j jVar3 = this.e.b;
                        cVar.b.set(eVar.b);
                        cVar.f7952c = jVar3;
                        cVar.d = false;
                        nVar2.draw(cVar);
                        d();
                        this.f13003n = true;
                        U0.b.b("PipeRenderPair", "after copyBlurTexture draw");
                    }
                    if (EffectController.q().k() != i12 || !this.f13003n) {
                        return true;
                    }
                    U0.b.b("PipeRenderPair", "before drawBlurTexture draw");
                    this.mGLCanvas.b(new Q0.c(this.f13002m.b, eVar.b));
                    U0.b.b("PipeRenderPair", "after drawBlurTexture draw");
                    return true;
                }
            }
            U0.b.b("PipeRenderPair", "before mSecondRender=" + this.f13004o + " drawExt");
            n nVar3 = this.f13004o;
            f6.j jVar4 = this.e.b;
            Rect rect = eVar.b;
            int i13 = eVar.f7958h;
            cVar.b.set(rect);
            cVar.f7952c = jVar4;
            cVar.f7953f = i13;
            nVar3.draw(cVar);
            U0.b.b("PipeRenderPair", "after mSecondRender=" + this.f13004o + " drawExt");
            return true;
        }
        if (i10 == 5 || i10 == 10) {
            Q0.c cVar5 = (Q0.c) bVar;
            if (i10 == 10) {
                int iWidth = cVar5.b.width();
                int iHeight = cVar5.b.height();
                this.f13000k = iWidth;
                this.f13001l = iHeight;
            }
            U0.b.b("PipeRenderPair", "before mFirstRender=" + this.f12998i + " drawBasic");
            T0.c cVarL2 = l(this.f13000k, this.f13001l);
            this.e = cVarL2;
            b(cVarL2);
            n nVar4 = this.f12998i;
            AbstractC2337b abstractC2337b = cVar5.f7952c;
            int i14 = this.mParentFrameBufferId;
            f6.j jVar5 = this.e.b;
            cVar.b.set(Ec.a.g(jVar5.f22005c, jVar5.d));
            cVar.f7952c = abstractC2337b;
            cVar.f7954g = i14;
            cVar.d = false;
            nVar4.draw(cVar);
            d();
            U0.b.b("PipeRenderPair", "after mFirstRender=" + this.f12998i + " drawBasic");
            n nVar5 = this.f13004o;
            T0.c cVar6 = this.e;
            int i15 = cVar6.f8500a[0];
            f6.j jVar6 = cVar6.b;
            nVar5.setPreviousFrameBufferInfo(i15, jVar6.f22005c, jVar6.d);
            U0.b.b("PipeRenderPair", "before mSecondRender=" + this.f13004o + " drawBasic");
            n nVar6 = this.f13004o;
            f6.j jVar7 = this.e.b;
            cVar.b.set(cVar5.b);
            cVar.f7952c = jVar7;
            cVar.d = false;
            nVar6.draw(cVar);
            U0.b.b("PipeRenderPair", "after mSecondRender=" + this.f13004o + " drawBasic");
            return true;
        }
        if (i10 != 6) {
            return false;
        }
        Q0.g gVar = (Q0.g) bVar;
        U0.b.b("PipeRenderPair", "before mFirstRender=" + this.f12998i + " drawInt");
        T0.c cVarL3 = l(gVar.b.width(), gVar.b.height());
        this.e = cVarL3;
        b(cVarL3);
        n nVar7 = this.f12998i;
        int i16 = gVar.f7961c;
        int i17 = this.mParentFrameBufferId;
        f6.j jVar8 = this.e.b;
        Rect rectG = Ec.a.g(jVar8.f22005c, jVar8.d);
        boolean z10 = gVar.d;
        Q0.g gVar2 = new Q0.g();
        Rect rect2 = new Rect();
        gVar2.b = rect2;
        rect2.set(rectG);
        gVar2.f7961c = i16;
        gVar2.f7962f = i17;
        gVar2.f7951a = 6;
        gVar2.d = z10;
        nVar7.draw(gVar2);
        d();
        U0.b.b("PipeRenderPair", "after mFirstRender=" + this.f12998i + " drawInt");
        n nVar8 = this.f13004o;
        T0.c cVar7 = this.e;
        int i18 = cVar7.f8500a[0];
        f6.j jVar9 = cVar7.b;
        nVar8.setPreviousFrameBufferInfo(i18, jVar9.f22005c, jVar9.d);
        U0.b.b("PipeRenderPair", "before mSecondRender=" + this.f13004o + " drawInt");
        n nVar9 = this.f13004o;
        f6.j jVar10 = this.e.b;
        Rect rect3 = gVar.b;
        boolean z11 = gVar.d;
        cVar.b.set(rect3);
        cVar.f7952c = jVar10;
        cVar.d = z11;
        nVar9.draw(cVar);
        U0.b.b("PipeRenderPair", "after mSecondRender=" + this.f13004o + " drawInt");
        return true;
    }

    @JacocoForceIgnore
    public final void j(Q0.b bVar, boolean z4) {
        String absolutePath = Global.getApplication().getExternalFilesDir("preview_dump").getAbsolutePath();
        if (z4) {
            k(this.mPreviewWidth, this.mPreviewHeight, absolutePath, System.currentTimeMillis() + FUMediaConstants.IMAGE_FORMAT_JPG);
            return;
        }
        Q0.e eVar = (Q0.e) bVar;
        Q0.e eVar2 = new Q0.e(eVar.d, eVar.f7955c, new Rect(0, 0, this.mPreviewWidth, this.mPreviewHeight));
        b(l(this.mPreviewWidth, this.mPreviewHeight));
        g().draw(eVar2);
        k(this.mPreviewWidth, this.mPreviewHeight, absolutePath, System.currentTimeMillis() + FUMediaConstants.IMAGE_FORMAT_JPG);
        d();
    }

    public final T0.c l(int i10, int i11) {
        T0.c cVar;
        ArrayList<T0.c> arrayList = this.f12999j;
        if (arrayList.isEmpty()) {
            cVar = null;
        } else {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                int i12 = arrayList.get(size).b.f22005c;
                int i13 = arrayList.get(size).b.d;
                if ((i10 < i11 ? Math.abs((((double) i13) / ((double) i12)) - (((double) i11) / ((double) i10))) : Math.abs((((double) i12) / ((double) i13)) - (((double) i10) / ((double) i11)))) <= 0.1d && f6.o.a(i12) == f6.o.a(i10) && f6.o.a(i13) == f6.o.a(i11)) {
                    cVar = arrayList.get(size);
                    break;
                }
            }
            cVar = null;
        }
        if (cVar == null) {
            cVar = new T0.c(this.mGLCanvas, i10, i11, this.mParentFrameBufferId);
            Locale locale = Locale.ENGLISH;
            int i14 = cVar.f8500a[0];
            StringBuilder sbB = C0589l2.b(i10, i11, "FrameBuffer alloc size ", CloudFilterItem.FILTER_TYPE_ALL, " id ");
            sbB.append(i14);
            Log.i("Counter", sbB.toString(), new Object[0]);
            if (arrayList.size() > 5) {
                arrayList.remove(arrayList.size() - 1).d();
            }
            arrayList.add(cVar);
        }
        return cVar;
    }

    @Override // com.android.camera.effect.renders.o, com.android.camera.effect.renders.n
    public final void setPreviewSize(int i10, int i11) {
        super.setPreviewSize(i10, i11);
        this.f13000k = this.mPreviewWidth;
        this.f13001l = this.mPreviewHeight;
    }

    public j(InterfaceC2342g interfaceC2342g, int i10, n nVar, n nVar2) {
        super(interfaceC2342g, i10);
        this.f12996g = new Q0.e();
        this.f12997h = new Q0.c();
        this.f12999j = new ArrayList<>();
        this.f13000k = -1;
        this.f13001l = -1;
        this.f13003n = false;
        if (nVar == this.f12998i && nVar2 == this.f13004o) {
            return;
        }
        c();
        if (nVar != null) {
            a(nVar);
        }
        if (nVar2 != null) {
            a(nVar2);
        }
        this.f12998i = nVar;
        this.f13004o = nVar2;
    }
}
