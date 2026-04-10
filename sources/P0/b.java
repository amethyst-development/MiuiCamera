package P0;

import A.C0589l2;
import A.S;
import A3.C0690h1;
import Ge.i;
import Me.AbstractC0940g;
import Me.t;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Size;
import androidx.work.Data;
import com.android.camera.effect.EffectController;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.Optional;
import rc.C3240f;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6460a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6461c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b(int i10, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f6460a = i10;
        this.b = obj;
        this.f6461c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0502 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        Ce.b dVar;
        int currentFboId;
        Throwable th2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        switch (this.f6460a) {
            case 0:
                String str = (String) this.e;
                EffectController effectController = (EffectController) this.b;
                De.d dVar2 = De.d.e;
                Ie.b bVar = (Ie.b) this.f6461c;
                Optional<t> optionalB = bVar.b(dVar2);
                if (!optionalB.isPresent()) {
                    t tVarB = bVar.e.b(dVar2);
                    if (tVarB != null) {
                        LogRE.d("PictureRenderEngine", "Add Snapshot renderer " + tVarB);
                        synchronized (bVar.d) {
                            try {
                                bVar.d.add(tVarB);
                                if (tVarB.a() == dVar2 || tVarB.a() == De.d.f1963n || tVarB.a() == De.d.f1970u || tVarB.a() == De.d.f1971w || tVarB.a() == De.d.f1972x) {
                                    ((AbstractC0940g) tVarB).d = bVar.f3756a;
                                }
                                tVarB.b(null);
                                tVarB.f5555a = true;
                            } finally {
                            }
                        }
                    } else {
                        LogRE.w("PictureRenderEngine", "addSnapRenderer fail, unknown renderer:" + dVar2);
                    }
                    break;
                } else {
                    LogRE.d("PictureRenderEngine", "addSnapshotRenderer: skip  " + dVar2);
                    optionalB.get();
                }
                Fe.c cVar = new Fe.c(dVar2);
                cVar.f2926c = (String) this.d;
                cVar.d = false;
                cVar.e = 512;
                cVar.f2927f = 100;
                cVar.f2928g = false;
                cVar.f2929h = true;
                bVar.b((De.d) cVar.b).ifPresent(new C0690h1(cVar, 3));
                Bitmap bitmap = effectController.f12946o;
                Ie.a aVar = bVar.f3758f;
                aVar.getClass();
                int i10 = i.f3142a;
                int iGlGenTextures = MIGL.glGenTextures("GLUtils");
                GLES20.glBindTexture(3553, iGlGenTextures);
                float f10 = 9729;
                GLES20.glTexParameterf(3553, 10241, f10);
                GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, f10);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                if (bitmap != null) {
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                }
                aVar.b = iGlGenTextures;
                aVar.f3753f = true;
                Bitmap bitmap2 = effectController.f12947p;
                aVar.e = bitmap2;
                aVar.f3754g = true;
                int width = bitmap2.getWidth();
                int height = bitmap2.getHeight();
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                new Size(width, height);
                if (!i.c(width, height, iArr2, iArr)) {
                    i.c(width, height, iArr2, iArr);
                }
                Locale locale = Locale.ENGLISH;
                int i11 = iArr2[0];
                int i12 = iArr[0];
                long id2 = Thread.currentThread().getId();
                StringBuilder sbB = C0589l2.b(i11, i12, "New FrameBuffer: fbo=", " tex=", " ");
                androidx.concurrent.futures.a.h(sbB, width, CloudFilterItem.FILTER_TYPE_ALL, height, " tid=");
                sbB.append(id2);
                LogRE.v("FrameBuffer", sbB.toString());
                aVar.f3752c = iArr2[0];
                aVar.d = iArr[0];
                aVar.f3751a.set(0, 0, effectController.f12946o.getWidth(), effectController.f12946o.getHeight());
                LogRE.d("PictureRenderRequest", "sourceTextureId  : " + aVar.b + " targetFrameBufferId : " + aVar.f3752c + " targetTextureId : " + aVar.d + " renderRect : " + aVar.f3751a + " caller = " + DumpTrace.getCallers(4));
                StringBuilder sb2 = new StringBuilder(" render start ");
                sb2.append(DumpTrace.getCallers(1));
                LogRE.d("PictureRenderEngine", sb2.toString());
                long jA = bVar.a();
                if (jA != 0) {
                    MIGL.checkGlError("start process");
                    if (jA == 1) {
                        synchronized (bVar.d) {
                            try {
                                for (t tVar : bVar.d) {
                                    if (tVar.f5555a) {
                                        Ie.a aVar2 = bVar.f3758f;
                                        Ce.d dVar3 = new Ce.d(0, aVar2.b, aVar2.f3751a.width(), bVar.f3758f.f3751a.height());
                                        Ie.a aVar3 = bVar.f3758f;
                                        Ce.d dVar4 = new Ce.d(aVar3.f3752c, aVar3.d, aVar3.f3751a.width(), bVar.f3758f.f3751a.height());
                                        Ie.c cVar2 = bVar.f3759g;
                                        Ie.a aVar4 = bVar.f3758f;
                                        aVar4.getClass();
                                        Rect rect = aVar4.f3751a;
                                        Ge.h hVar = bVar.f3760h;
                                        cVar2.f1167c = dVar3;
                                        cVar2.d = dVar4;
                                        cVar2.f1168f.set(rect);
                                        cVar2.f1169g = null;
                                        cVar2.f1172j = hVar;
                                        tVar.e(cVar2);
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        Ie.a aVar5 = bVar.f3758f;
                        Ce.d dVar5 = new Ce.d(aVar5.f3752c, aVar5.d, aVar5.f3751a.width(), bVar.f3758f.f3751a.height());
                        boolean z4 = bVar.a() % 2 == 0;
                        Ce.c cVar3 = bVar.f3757c;
                        if (cVar3 == null) {
                            bVar.f3757c = new Ce.c(dVar5, z4);
                            LogRE.d("PictureRenderEngine", "initDoubleBuffer new: " + bVar.f3757c);
                        } else {
                            int iD = cVar3.f1720c.d();
                            Ie.a aVar6 = bVar.f3758f;
                            if (iD != aVar6.f3751a.width() || bVar.f3757c.f1720c.b() != aVar6.f3751a.height()) {
                                bVar.f3757c.e();
                                bVar.f3757c = new Ce.c(dVar5, z4);
                                LogRE.d("PictureRenderEngine", "initDoubleBuffer resize: " + bVar.f3757c);
                            }
                        }
                        if (z4) {
                            if (bVar.f3757c.d.a() != dVar5.f1721f[0]) {
                                bVar.f3757c.f();
                            }
                        } else if (bVar.f3757c.f1720c.a() != dVar5.f1721f[0]) {
                            bVar.f3757c.f();
                        }
                        MIGL.checkGlError("start render");
                        synchronized (bVar.d) {
                            try {
                                for (t tVar2 : bVar.d) {
                                    if (tVar2.f5555a) {
                                        int iIndexOf = bVar.d.indexOf(tVar2);
                                        if (iIndexOf == 0) {
                                            Ie.a aVar7 = bVar.f3758f;
                                            dVar = new Ce.d(0, aVar7.b, aVar7.f3751a.width(), bVar.f3758f.f3751a.height());
                                        } else {
                                            dVar = bVar.f3757c.f1720c;
                                        }
                                        Ce.b bVar2 = iIndexOf == 0 ? bVar.f3757c.f1720c : bVar.f3757c.d;
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        Ie.c cVar4 = bVar.f3759g;
                                        Ie.a aVar8 = bVar.f3758f;
                                        aVar8.getClass();
                                        Rect rect2 = aVar8.f3751a;
                                        Ge.h hVar2 = bVar.f3760h;
                                        cVar4.f1167c = dVar;
                                        cVar4.d = bVar2;
                                        cVar4.f1168f.set(rect2);
                                        cVar4.f1169g = null;
                                        cVar4.f1172j = hVar2;
                                        int iE = tVar2.e(cVar4);
                                        if (Ie.b.f3755i) {
                                            GLES20.glFinish();
                                            int iA = bVar2.a();
                                            int iD2 = bVar2.d();
                                            int iB = bVar2.b();
                                            C3240f.b(iA, iD2, iB, C3240f.c(iD2, iB, "after_" + tVar2.getClass().getSimpleName(), FUMediaConstants.IMAGE_FORMAT_JPG));
                                        }
                                        if (!C3594c.d && (tVar2 instanceof Ne.b)) {
                                            LogRE.v("PictureRenderEngine", "SORT_FOCUS_RENDER_TIME=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                        }
                                        if (iE == bVar.f3757c.d.c() && iIndexOf != bVar.d.size() - 1) {
                                            bVar.f3757c.f();
                                        }
                                        MIGL.checkGlError("error in " + tVar2);
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    Ie.a aVar9 = bVar.f3758f;
                    if (aVar9.e != null) {
                        int i13 = aVar9.f3752c;
                        int iWidth = aVar9.f3751a.width();
                        int iHeight = aVar9.f3751a.height();
                        if (i13 != -1) {
                            currentFboId = MIGLUtil.getCurrentFboId();
                            MIGL.glBindFramebuffer(i13);
                        } else {
                            currentFboId = -1;
                        }
                        ByteBuffer byteBufferE = C3240f.e(0, 0, iWidth, iHeight);
                        if (i13 != -1) {
                            MIGL.glBindFramebuffer(currentFboId);
                        }
                        aVar9.e.copyPixelsFromBuffer(byteBufferE);
                    }
                    LogRE.d("PictureRenderEngine", " render end");
                    break;
                } else {
                    LogRE.w("PictureRenderEngine", " invalid attribute , render fail!!! ");
                }
                synchronized (bVar.d) {
                    try {
                        for (t tVar3 : bVar.d) {
                            tVar3.f5555a = false;
                            tVar3.d();
                        }
                        bVar.d.clear();
                    } finally {
                    }
                    break;
                }
                Ie.a aVar10 = bVar.f3758f;
                if (aVar10.f3753f) {
                    aVar10.f3753f = false;
                    MIGL.glDeleteTexture(aVar10.b, "PictureRenderRequest");
                }
                if (aVar10.f3754g) {
                    aVar10.f3754g = false;
                    MIGL.glDeleteFramebuffer(aVar10.f3752c, "PictureRenderRequest");
                    MIGL.glDeleteTexture(aVar10.d, "PictureRenderRequest");
                }
                aVar10.e = null;
                aVar10.f3751a.setEmpty();
                aVar10.d = 0;
                aVar10.f3752c = 0;
                aVar10.b = 0;
                bVar.f3760h.b();
                Bitmap bitmap3 = effectController.f12947p;
                String str2 = U0.b.f8729a;
                try {
                    fileOutputStream2 = new FileOutputStream(str);
                    break;
                } catch (FileNotFoundException e) {
                    e = e;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th2 = th3;
                    fileOutputStream = null;
                }
                try {
                    bitmap3.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                    try {
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    } catch (Exception e2) {
                        Log.e("OpenGlUtils", S.h(e2, new StringBuilder("saveBitmap: ")), new Object[0]);
                    }
                    break;
                } catch (FileNotFoundException e4) {
                    e = e4;
                    fileOutputStream = fileOutputStream2;
                    try {
                        Log.w("OpenGlUtils", e);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (Exception e7) {
                                Log.e("OpenGlUtils", S.h(e7, new StringBuilder("saveBitmap: ")), new Object[0]);
                            }
                        }
                        break;
                    } catch (Throwable th4) {
                        th2 = th4;
                        if (fileOutputStream != null) {
                            throw th2;
                        }
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            throw th2;
                        } catch (Exception e10) {
                            Log.e("OpenGlUtils", S.h(e10, new StringBuilder("saveBitmap: ")), new Object[0]);
                            throw th2;
                        }
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                    }
                }
                effectController.f12946o.recycle();
                effectController.f12947p.recycle();
                return;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.b).lambda$loadStarted$0((MediaSourceEventListener) this.f6461c, (LoadEventInfo) this.d, (MediaLoadData) this.e);
                return;
        }
    }
}
