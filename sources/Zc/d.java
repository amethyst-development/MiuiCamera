package Zc;

import A.C0624s3;
import A.D1;
import S3.g;
import Tc.v;
import V3.A0;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1075i0;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.opengl.GLES20;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import com.faceunity.core.camera.FUCameraConstants;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import e0.q;
import ed.C2268b;
import java.nio.ByteBuffer;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f10558a;
    public final ActivityBase b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f10559c = new int[2];
    public Yc.b d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v f10560f;

    public d(h hVar) {
        this.f10558a = hVar;
        this.b = hVar.f10573l.get();
    }

    @Override // Zc.g
    public final void O(Image image) {
        Yc.b bVar = this.d;
        if (bVar != null) {
            g.a.f8386a.d(InterfaceC1075i0.class).ifPresent(new a(bVar.O(image), 0));
            if (C2268b.f21680g) {
                r9.e.c(image, "mimoji_create");
            }
        }
    }

    @Override // Zc.g
    public final void P() {
        if (!this.f10558a.f10574m || this.b == null || !this.f10560f.c() || this.f10560f.f8606g == 1) {
            Log.e("MIMOJI_CreateState", "shutter action reject: ", new Object[0]);
            return;
        }
        this.f10558a.Bb(1);
        C2268b.c().getClass();
        if (C2268b.f21679f) {
            System.currentTimeMillis();
        }
        J j10 = this.b.Si().f18266i;
        if ((j10 instanceof MimojiModule) || (j10 instanceof MimojiVideoModule)) {
            BaseModule baseModule = (BaseModule) j10;
            com.android.camera.data.data.h.n1(0, "pref_old_beautify_level_key_capture");
            baseModule.updatePreferenceInWorkThread(13);
            baseModule.getCameraManager().j(3);
        }
        InterfaceC1064d.a().W0(true);
        this.e = true;
        if (C0624s3.c()) {
            C0624s3.a().j(0);
        }
    }

    @Override // Zc.g
    public final boolean a(final Rect rect, int i10, int i11, boolean z4, boolean z7) {
        Yc.b bVar = this.d;
        if (bVar == null) {
            return false;
        }
        boolean zMh = bVar.Mh(rect, i10, i11, z4, this.f10559c, z7, false);
        if (this.e) {
            this.e = false;
            final int i12 = this.f10560f.f8612m;
            C2268b.c().b(0);
            boolean z10 = C3593b.f29847h;
            int i13 = C3593b.C0436b.f29857a.o0() ? 0 : C3294f.f28100f - rect.bottom;
            int iHeight = rect.height();
            int i14 = rect.right;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i14 * iHeight * 4);
            GLES20.glReadPixels(0, i13, i14, iHeight, 6408, 5121, byteBufferAllocate);
            final byte[] bArrArray = byteBufferAllocate.array();
            this.f10558a.d.execute(new Runnable() { // from class: Zc.b
                @Override // java.lang.Runnable
                public final void run() {
                    d dVar = this.f10555a;
                    dVar.getClass();
                    Rect rect2 = rect;
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArrArray));
                    int i15 = i12;
                    if ((i15 > 315 && i15 <= 360) || (i15 >= 0 && i15 <= 45)) {
                        i15 = 90;
                    } else if (i15 > 225 && i15 <= 315) {
                        i15 = 0;
                    } else if (i15 > 135 && i15 <= 225) {
                        i15 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                    } else if (i15 > 45 && i15 <= 135) {
                        i15 = 180;
                    }
                    dVar.d.R4(C1115e.h(i15, bitmapCreateBitmap));
                }
            });
        }
        return zMh;
    }

    @Override // Zc.g
    public final void b() {
        this.d = Yc.b.a();
        this.f10560f = (v) Z.a.d().a(v.class);
        Log.d("MIMOJI_CreateState", "onCreateStatePrepare: ", new Object[0]);
        ActivityBase activityBase = this.b;
        if (activityBase != null && activityBase.Zh() == 184) {
            ((MimojiModule) this.b.Si().f18266i).setDisableSingleTapUp(false);
        }
        this.b.runOnUiThread(new D1(this, 8));
    }

    @Override // Zc.g
    public final void g0(int i10) {
        this.f10558a.Y0(((v) Z.a.d().a(v.class)).b(i10));
        InterfaceC1064d.a().c();
        A0 a0A = A0.a();
        if (a0A != null) {
            a0A.s0(true);
        }
        this.f10558a.m();
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        Y.a.f10219f.getClass();
        Y.a.n(iB, false, false, false, false);
        ((BaseModule) this.b.Si().f18266i).updatePreferenceInWorkThread(10);
        InterfaceC1065d0.impl().ifPresent(new c(0));
    }
}
