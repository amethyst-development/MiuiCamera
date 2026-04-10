package Dd;

import We.n;
import android.graphics.Bitmap;
import android.opengl.EGLConfig;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.media.photo.FUPhotoRecordHelper;
import com.faceunity.core.renderer.base.FUAbstractRenderer;
import com.faceunity.core.renderer.utils.FULimitFpsUtil;
import com.faceunity.core.weight.GLTextureView;
import com.faceunity.toolbox.program.FUProgramTexture2d;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import com.faceunity.toolbox.utils.FUGLUtils;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends FUAbstractRenderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FUProgramTexture2d f1920a;
    public int b = 720;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1921c = 1280;
    public float[] d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Bitmap f1922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f1924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1925i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f1926j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f1927k;

    public static final class a implements FUPhotoRecordHelper.OnPhotoRecordingListener {
        public a() {
        }

        @Override // com.faceunity.core.media.photo.FUPhotoRecordHelper.OnPhotoRecordingListener
        public final void onRecordSuccess(Bitmap bitmap, String tag) {
            l.f(tag, "tag");
            d.this.f1922f = bitmap;
        }
    }

    public d() {
        float[] IDENTITY_MATRIX = FUGLUtils.IDENTITY_MATRIX;
        l.e(IDENTITY_MATRIX, "IDENTITY_MATRIX");
        this.d = FUDecimalUtils.copyArray(IDENTITY_MATRIX);
        int i10 = 0;
        Ag.a.w(new Dd.a(this, i10));
        this.f1926j = Ag.a.w(new b(this, i10));
        this.f1927k = new a();
    }

    public static void a(d dVar, int i10, int i11) {
        dVar.b = i10;
        dVar.f1921c = i11;
        n nVar = dVar.f1926j;
        ((FURenderInputData) nVar.getValue()).setWidth(i10);
        ((FURenderInputData) nVar.getValue()).setHeight(i11);
        FULimitFpsUtil.setTargetFps(30);
        float[] fArrChangeMvpMatrixCrop = FUGLUtils.changeMvpMatrixCrop(dVar.getMGlTextureWidth(), dVar.getMGlTextureHeight(), dVar.b, dVar.f1921c);
        l.e(fArrChangeMvpMatrixCrop, "changeMvpMatrixCrop(...)");
        dVar.d = fArrChangeMvpMatrixCrop;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final FURenderInputData buildFURenderInputData() {
        return ((FURenderInputData) this.f1926j.getValue()).clone();
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final void drawFrameComplete() {
        FULimitFpsUtil.limitFrameRate();
        GLTextureView mGLTextureView = getMGLTextureView();
        if (mGLTextureView != null) {
            mGLTextureView.requestRender();
        }
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final void drawRenderFrame() {
        FURenderOutputData.FUTexture texture;
        int texId = 0;
        if (this.f1924h || this.f1922f == null) {
            FURenderOutputData mCurrentOutputData = getMCurrentOutputData();
            if (mCurrentOutputData != null && (texture = mCurrentOutputData.getTexture()) != null) {
                texId = texture.getTexId();
            }
            this.f1925i = texId;
            if (texId > 0) {
                FUProgramTexture2d fUProgramTexture2d = this.f1920a;
                if (fUProgramTexture2d != null) {
                    fUProgramTexture2d.drawFrame(texId, getMFURendererTexMatrix(), this.d);
                    return;
                }
                return;
            }
            FUProgramTexture2d fUProgramTexture2d2 = this.f1920a;
            if (fUProgramTexture2d2 != null) {
                fUProgramTexture2d2.drawFrame(texId, getMFURendererTexMatrix(), this.d);
                return;
            }
            return;
        }
        Bitmap bitmap = this.f1922f;
        if (bitmap != null) {
            int i10 = this.f1923g;
            if (i10 > 0) {
                FUGLUtils.deleteTextures(new int[]{i10});
                this.f1923g = 0;
            }
            this.f1923g = FUGLUtils.createImageTexture(bitmap);
            float[] fArrChangeMvpMatrixCrop = FUGLUtils.changeMvpMatrixCrop(getMGlTextureWidth(), getMGlTextureHeight(), bitmap.getWidth(), bitmap.getHeight());
            Matrix.scaleM(fArrChangeMvpMatrixCrop, 0, 1.0f, -1.0f, 1.0f);
            if (this.f1923g > 0) {
                GLES20.glClear(16640);
                FUProgramTexture2d fUProgramTexture2d3 = this.f1920a;
                if (fUProgramTexture2d3 != null) {
                    int i11 = this.f1923g;
                    float[] IDENTITY_MATRIX = FUGLUtils.IDENTITY_MATRIX;
                    l.e(IDENTITY_MATRIX, "IDENTITY_MATRIX");
                    fUProgramTexture2d3.drawFrame(i11, FUDecimalUtils.copyArray(IDENTITY_MATRIX), fArrChangeMvpMatrixCrop);
                }
            }
        }
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final boolean isRenderEnvironmentPrepare() {
        return this.f1920a != null;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final void pauseRender() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        GLTextureView mGLTextureView = getMGLTextureView();
        if (mGLTextureView != null) {
            mGLTextureView.queueEvent(new c(0, this, countDownLatch));
        }
        countDownLatch.await(500L, TimeUnit.MILLISECONDS);
        GLTextureView mGLTextureView2 = getMGLTextureView();
        if (mGLTextureView2 != null) {
            mGLTextureView2.onPause();
        }
        this.e = true;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final void release() {
        this.f1922f = null;
        super.release();
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final void releaseGLResource() {
        super.releaseGLResource();
        int i10 = this.f1925i;
        if (i10 != 0) {
            FUGLUtils.deleteTextures(new int[]{i10});
            this.f1925i = 0;
        }
        int i11 = this.f1923g;
        if (i11 > 0) {
            FUGLUtils.deleteTextures(new int[]{i11});
            this.f1923g = 0;
        }
        FUProgramTexture2d fUProgramTexture2d = this.f1920a;
        if (fUProgramTexture2d != null) {
            fUProgramTexture2d.release();
        }
        this.f1920a = null;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final void resumeRender() {
        GLTextureView mGLTextureView;
        if (this.e && (mGLTextureView = getMGLTextureView()) != null) {
            mGLTextureView.onResume();
        }
        this.e = false;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final void surfaceChanged(int i10, int i11) {
        float[] fArrChangeMvpMatrixCrop = FUGLUtils.changeMvpMatrixCrop(i10, i11, this.b, this.f1921c);
        l.e(fArrChangeMvpMatrixCrop, "changeMvpMatrixCrop(...)");
        this.d = fArrChangeMvpMatrixCrop;
    }

    @Override // com.faceunity.core.renderer.base.FUAbstractRenderer
    public final void surfaceCreated(EGLConfig eGLConfig) {
        this.f1920a = new FUProgramTexture2d();
        this.f1924h = false;
    }
}
