package com.android.camera.effect.renders;

import A.C0594m2;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.util.SparseArray;
import com.android.camera.effect.renders.n;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class o extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<n> f13022a;
    public final ArrayList<n> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<n> f13023c;
    public int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public o(InterfaceC2342g interfaceC2342g) {
        super(interfaceC2342g);
        this.f13022a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.f13023c = new SparseArray<>();
    }

    public void a(n nVar) {
        this.f13023c.put(nVar == null ? P0.d.f6479w : nVar.getId(), nVar);
        this.f13022a.add(nVar);
        if (nVar != null) {
            int i10 = this.mPreviewWidth;
            if (i10 != 0 || this.mPreviewHeight != 0) {
                nVar.setPreviewSize(i10, this.mPreviewHeight);
            }
            int i11 = this.mViewportWidth;
            if (i11 != 0 || this.mViewportHeight != 0) {
                nVar.setViewportSize(i11, this.mViewportHeight);
            }
        }
        if (nVar != null) {
            nVar.setOrientation(this.mOrientation);
            nVar.setJpegOrientation(this.mJpegOrientation);
            nVar.setShootRotation(this.mShootRotation);
        }
    }

    public final void b(T0.d dVar) {
        MIGL.glBindFramebuffer(dVar.b());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, dVar.a(), 0);
        ((C2336a) this.mGLCanvas).f21996c.d();
        ((C2336a) this.mGLCanvas).f21996c.b();
        this.mOldViewportWidth = this.mViewportWidth;
        this.mOldViewportHeight = this.mViewportHeight;
        this.d = this.mParentFrameBufferId;
        setParentFrameBufferId(dVar.b());
        setViewportSize(dVar.getWidth(), dVar.getHeight());
    }

    public final void c() {
        this.f13022a.clear();
        this.f13023c.clear();
    }

    public final void d() {
        ((C2336a) this.mGLCanvas).f21996c.c();
        MIGL.glBindFramebuffer(this.d);
        setViewportSize(this.mOldViewportWidth, this.mOldViewportHeight);
        setParentFrameBufferId(this.d);
    }

    @Override // com.android.camera.effect.renders.n
    public void deleteBuffer() {
        super.deleteBuffer();
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.deleteBuffer();
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public void destroy() {
        for (n nVar : this.f13022a) {
            if (nVar != null) {
                nVar.destroy();
            }
        }
        c();
    }

    @Override // com.android.camera.effect.renders.n
    public boolean draw(Q0.b bVar) {
        for (n nVar : this.f13022a) {
            if (nVar != null && nVar.draw(bVar)) {
                return true;
            }
        }
        return false;
    }

    public final n e(int i10) {
        if (i10 < 0) {
            return null;
        }
        ArrayList<n> arrayList = this.b;
        if (i10 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i10);
    }

    public final n f(int i10) {
        if (i10 < 0) {
            Log.e("RenderGroup", V1.A.b(i10, new StringBuilder("invalid render id ")), new Throwable());
        }
        return this.f13023c.get(i10);
    }

    public final n g() {
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.size() - 1 >= 0) {
            return arrayList.get(0);
        }
        Log.e("RenderGroup", C0594m2.i(arrayList, new StringBuilder("invalid render index: 0 size: ")), new Object[0]);
        return null;
    }

    public final boolean h(int i10) {
        return i10 <= -1 || this.f13023c.indexOfKey(i10) < 0;
    }

    public final void i(int i10) {
        SparseArray<n> sparseArray = this.f13023c;
        if (sparseArray.indexOfKey(i10) >= 0) {
            n nVarF = f(i10);
            this.f13022a.remove(nVarF);
            sparseArray.delete(i10);
            if (nVarF != null) {
                nVarF.destroy();
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public void setDarkEffectEnable(boolean z4) {
        super.setDarkEffectEnable(z4);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setDarkEffectEnable(z4);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setEffectRangeAttribute(P0.c cVar) {
        super.setEffectRangeAttribute(cVar);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setEffectRangeAttribute(cVar);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setFrameBufferCallback(n.a aVar, int i10) {
        for (n nVar : this.f13022a) {
            if (nVar != null) {
                nVar.setFrameBufferCallback(null, i10);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setJpegOrientation(int i10) {
        if (this.mJpegOrientation == i10) {
            return;
        }
        super.setJpegOrientation(i10);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setJpegOrientation(i10);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setKaleidoscope(String str) {
        for (n nVar : this.f13022a) {
            if (nVar != null) {
                nVar.setKaleidoscope(str);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setMirror(boolean z4) {
        super.setMirror(z4);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setMirror(z4);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setOrientation(int i10) {
        if (this.mOrientation == i10) {
            return;
        }
        super.setOrientation(i10);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setOrientation(i10);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setParentFrameBufferId(int i10) {
        super.setParentFrameBufferId(i10);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setParentFrameBufferId(i10);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public void setPreviewSize(int i10, int i11) {
        super.setPreviewSize(i10, i11);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setPreviewSize(i10, i11);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setPreviousFrameBufferInfo(int i10, int i11, int i12) {
        for (n nVar : this.f13022a) {
            if (nVar != null) {
                nVar.setPreviousFrameBufferInfo(i10, i11, i12);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public void setRenderBlock(RectF rectF) {
        super.setRenderBlock(rectF);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setRenderBlock(rectF);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setShootRotation(float f10) {
        super.setShootRotation(f10);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setShootRotation(f10);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setSnapshotSize(int i10, int i11) {
        super.setSnapshotSize(i10, i11);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setSnapshotSize(i10, i11);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setSticker(String str) {
        for (n nVar : this.f13022a) {
            if (nVar != null) {
                nVar.setSticker(str);
            }
        }
    }

    @Override // com.android.camera.effect.renders.n
    public final void setViewportSize(int i10, int i11) {
        super.setViewportSize(i10, i11);
        ArrayList<n> arrayList = this.f13022a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (n nVar : arrayList) {
            if (nVar != null) {
                nVar.setViewportSize(i10, i11);
            }
        }
    }

    public o(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
        this.f13022a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.f13023c = new SparseArray<>();
    }
}
