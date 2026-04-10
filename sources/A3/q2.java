package A3;

import A.R2;
import Me.C0951s;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.util.Size;
import b3.C1345e;
import com.android.camera.Camera;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.top.LabelItemView;
import com.android.camera.log.Log;
import com.faceunity.core.camera.FUCameraConstants;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.bean.CloudWmAttribute;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.renderengine.log.LogRE;
import ed.C2268b;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Optional;
import ma.C2972a;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f792a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f793c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q2(int i10, Serializable serializable, Object obj, Object obj2) {
        this.f792a = i10;
        this.b = obj;
        this.f793c = serializable;
        this.d = obj2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: java.io.Serializable */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02db  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        Bitmap bitmap;
        String str;
        com.android.camera.module.J j10;
        int i10;
        switch (this.f792a) {
            case 0:
                ((r2) this.b).B((String) this.f793c, (Runnable) this.d);
                return;
            case 1:
                Be.k kVar = (Be.k) this.b;
                C0951s c0951s = kVar.f1129G;
                boolean z4 = kVar.f1140S;
                Me.u uVar = c0951s.f5556c.f1123A;
                De.d dVar = (De.d) this.f793c;
                Me.t tVarB = uVar.b(dVar);
                if (tVarB == null) {
                    LogRE.w("PreviewRenderer", "addExtraRenderer fail, unknown renderer:" + dVar);
                    return;
                }
                c0951s.f5556c.k(new Me.r(c0951s, 0, tVarB, z4));
                Fe.k kVar2 = (Fe.k) this.d;
                if (kVar2 != null) {
                    tVarB.c(kVar2);
                    return;
                }
                return;
            case 2:
                Zc.j jVar = (Zc.j) this.b;
                byte[] bArr = (byte[]) this.f793c;
                Rect rect = (Rect) this.d;
                Camera camera = (Camera) jVar.b;
                Log.d("MIMOJI_PhotoState", "dealCaptureData: ", new Object[0]);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
                Matrix matrix = new Matrix();
                if (!jVar.f10579a.f10571j || (i10 = jVar.f10580c.f8612m) == 90 || i10 == 270) {
                    matrix.postScale(1.0f, -1.0f);
                } else if (i10 % 180 == 0) {
                    matrix.postScale(-1.0f, 1.0f);
                }
                try {
                    Size size = new Size(rect.width(), rect.height());
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, size.getWidth(), size.getHeight(), matrix, false);
                    if (camera != null) {
                        try {
                            try {
                                byte[] bArrF = C1115e.f(com.android.camera.data.data.h.r().f146a, bitmapCreateBitmap2);
                                MimojiModule mimojiModule = (MimojiModule) camera.Si().f18266i;
                                P9.o oVar = new P9.o(mimojiModule != null ? mimojiModule.getActualCameraId() : 0, -4, null, System.currentTimeMillis());
                                Optional.ofNullable(mimojiModule.getCameraManager()).ifPresent(new E3.b(oVar, 8));
                                oVar.a(0, bArrF);
                                oVar.f7791s0 = Eg.E0.e();
                                oVar.l(EffectController.q().c());
                                oVar.m(EffectController.q().w());
                                int iU = (Ag.c.u(jVar.f10579a.f10571j ? 1 : 0, jVar.f10580c.f8612m, 90) + FUCameraConstants.FRONT_CAMERA_ORIENTATION) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                                P9.p pVar = new P9.p();
                                pVar.f7806C = "";
                                R2 r22 = R2.NORMAL;
                                pVar.f7819Q = 87;
                                pVar.f7828Z = false;
                                pVar.f7830a0 = (byte) 0;
                                pVar.f7831b0 = false;
                                pVar.f7842i = size;
                                pVar.f7844j = size;
                                pVar.f7812I = size;
                                pVar.f7813J = 256;
                                Location locationC = q3.b.j().f27599a.c();
                                String strB = C1345e.b(Global.getApplication(), locationC);
                                boolean zE = C1345e.e(Global.getApplication());
                                com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                                C1345e.f(C2972a.d(locationC), strB, zE);
                                CloudWmAttribute cloudWmAttribute = bVarA != null ? new CloudWmAttribute(bVarA.z(), bVarA.w()) : null;
                                if (cloudWmAttribute == null) {
                                    str = "mimoji void CaptureCallback[byteBuffer] exception ";
                                    try {
                                        Log.d("MIMOJI_PhotoState", "item is null", new Object[0]);
                                    } catch (Exception e) {
                                        e = e;
                                        bitmap = bitmapCreateBitmap2;
                                        try {
                                            Log.e("MIMOJI_PhotoState", str + e, new Object[0]);
                                            if (!bitmapCreateBitmap.isRecycled()) {
                                                bitmapCreateBitmap.recycle();
                                            }
                                            if (bitmap != null && !bitmap.isRecycled()) {
                                                bitmap.recycle();
                                            }
                                            jVar.f10579a.Bb(0);
                                            if (camera != null) {
                                                j10 = camera.Si().f18266i;
                                                if (j10 instanceof MimojiModule) {
                                                }
                                            }
                                            C2268b.c().b(1);
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (!bitmapCreateBitmap.isRecycled()) {
                                            }
                                            if (bitmap != null) {
                                                bitmap.recycle();
                                            }
                                            jVar.f10579a.Bb(0);
                                            if (camera != null) {
                                            }
                                            C2268b.c().b(1);
                                            throw th;
                                        }
                                    }
                                } else {
                                    str = "mimoji void CaptureCallback[byteBuffer] exception ";
                                }
                                pVar.f7832c = com.android.camera.data.data.h.n0();
                                pVar.f7851m0 = cloudWmAttribute;
                                pVar.b = L9.r.a();
                                pVar.e = com.android.camera.data.data.o.s0();
                                pVar.f7836f = Z.a.f().i("pref_westcoast_watermark_figure", 1);
                                pVar.f7862w = iU;
                                pVar.f7863x = !Xb.I.b(Global.getContext());
                                int i11 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                                pVar.f7864y = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                                pVar.f7819Q = com.android.camera.data.data.h.r().f146a;
                                pVar.f7852n = P0.d.f6481y;
                                pVar.f7848l = P0.d.f6479w;
                                pVar.f7854o = P0.d.f6464V;
                                pVar.f7856q = P0.d.f6466Y;
                                pVar.f7855p = P0.d.f6465W;
                                pVar.f7857r = 0;
                                pVar.f7859t = 0;
                                pVar.f7858s = 0;
                                if (!Z.a.f().K()) {
                                    i11 = 90;
                                }
                                pVar.f7861v = i11;
                                pVar.f7809F = com.android.camera.data.data.h.Y0() ? E2.x.j() : null;
                                pVar.f7818P = Zc.j.c();
                                v9.f fVarD = jVar.d();
                                fVarD.f29228y = mimojiModule.getModuleIndex();
                                pVar.f7815M = fVarD;
                                pVar.f7806C = C3012E.d();
                                pVar.f7805B = locationC;
                                pVar.f7807D = strB;
                                pVar.f7808E = zE;
                                pVar.f7853n0 = r9.d.b();
                                oVar.f7788r = pVar;
                                oVar.f7734C = true;
                                camera.f12112g1.p(oVar, null, null, null, null);
                            } catch (Exception e2) {
                                e = e2;
                                str = "mimoji void CaptureCallback[byteBuffer] exception ";
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bitmap = bitmapCreateBitmap2;
                            if (!bitmapCreateBitmap.isRecycled()) {
                                bitmapCreateBitmap.recycle();
                            }
                            if (bitmap != null && !bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            jVar.f10579a.Bb(0);
                            if (camera != null) {
                                com.android.camera.module.J j11 = camera.Si().f18266i;
                                if (j11 instanceof MimojiModule) {
                                    ((MimojiModule) j11).onMimojiCaptureCallback();
                                }
                            }
                            C2268b.c().b(1);
                            throw th;
                        }
                    }
                    if (!bitmapCreateBitmap.isRecycled()) {
                        bitmapCreateBitmap.recycle();
                    }
                    if (bitmapCreateBitmap2 != null && !bitmapCreateBitmap2.isRecycled()) {
                        bitmapCreateBitmap2.recycle();
                    }
                    jVar.f10579a.Bb(0);
                    break;
                } catch (Exception e4) {
                    e = e4;
                    str = "mimoji void CaptureCallback[byteBuffer] exception ";
                    bitmap = null;
                } catch (Throwable th4) {
                    th = th4;
                    bitmap = null;
                }
                if (camera != null) {
                    j10 = camera.Si().f18266i;
                    if (j10 instanceof MimojiModule) {
                        ((MimojiModule) j10).onMimojiCaptureCallback();
                    }
                }
                C2268b.c().b(1);
                return;
            case 3:
                String str2 = ((String) this.f793c) + ", " + ((String) this.d);
                LabelItemView labelItemView = (LabelItemView) this.b;
                labelItemView.setContentDescription(str2);
                labelItemView.sendAccessibilityEvent(128);
                return;
            default:
                ((VlogProModule) this.b).lambda$onNewUriArrived$9((String) this.f793c, (Uri) this.d);
                return;
        }
    }
}
