package com.android.camera.module;

import A.C0550d3;
import P5.AbstractC0984a;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.Nullable;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import java.io.File;
import java.nio.ByteBuffer;
import l4.v;
import o5.InterfaceC3087c;

/* JADX INFO: loaded from: classes2.dex */
public final class N implements InterfaceC3087c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0984a.i f15596a;
    public final AbstractC0984a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l4.j f15597c;
    public final CosmeticMirrorModule d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public N(AbstractC0984a.i iVar, AbstractC0984a abstractC0984a, l4.j jVar) {
        this.f15596a = iVar;
        this.b = abstractC0984a;
        this.f15597c = jVar;
        this.d = null;
    }

    @Override // o5.InterfaceC3087c
    public final void a(Bitmap bitmap, int i10, int i11, int i12) {
        c(this.b.A(), bitmap, i10, i11, i12);
    }

    @Override // o5.InterfaceC3087c
    public final void b(byte[] bArr, int i10, int i11, int i12, ColorSpace colorSpace) {
        kotlin.jvm.internal.l.f(colorSpace, "colorSpace");
        c(this.b.A(), C1115e.b(ByteBuffer.wrap(bArr), i10, i11, colorSpace), i10, i11, i12);
    }

    public final void c(@Nullable CaptureResult captureResult, @Nullable Bitmap bitmap, int i10, int i11, int i12) {
        if (bitmap == null) {
            Log.e("PreviewSaveImpl", "onPreviewShot: bitmap is null!", new Object[0]);
            return;
        }
        AbstractC0984a.i iVar = this.f15596a;
        if (iVar != null) {
            iVar.onPictureTakenFinished(true, 0L, 0);
        }
        v.a aVar = new v.a();
        if (captureResult != null) {
            aVar.f23616v = captureResult;
        }
        aVar.d = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = this.b.r().f6521a.a();
        aVar.f23488r = strA != null ? Xb.t.g(new File(strA)) : C0550d3.a(jCurrentTimeMillis);
        aVar.f23519n = jCurrentTimeMillis;
        aVar.f23517l = q3.b.j().f27599a.c();
        aVar.f23512g = i10;
        aVar.f23513h = i11;
        aVar.f23514i = i12;
        aVar.f23489s = true;
        aVar.f23490t = -1;
        aVar.f23617w = bitmap;
        CosmeticMirrorModule cosmeticMirrorModule = this.d;
        if (cosmeticMirrorModule != null) {
            cosmeticMirrorModule.previewCallback(aVar, Bitmap.createBitmap(bitmap));
            return;
        }
        l4.v vVar = new l4.v(aVar);
        vVar.f23614Z = aVar.f23616v;
        vVar.f23615a0 = aVar.f23617w;
        this.f15597c.c(vVar);
    }

    public N(CosmeticMirrorModule cosmeticMirrorModule, AbstractC0984a abstractC0984a, l4.j jVar, CosmeticMirrorModule cosmeticMirrorModule2) {
        this.f15596a = cosmeticMirrorModule;
        this.b = abstractC0984a;
        this.f15597c = jVar;
        this.d = cosmeticMirrorModule2;
    }
}
