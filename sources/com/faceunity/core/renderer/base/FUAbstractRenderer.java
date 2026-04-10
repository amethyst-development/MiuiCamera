package com.faceunity.core.renderer.base;

import Ag.a;
import We.f;
import android.graphics.Bitmap;
import android.opengl.EGLConfig;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.renderer.entity.FUDrawFrameMatrix;
import com.faceunity.core.renderer.infe.OnGLRendererListener;
import com.faceunity.core.weight.GLTextureView;
import com.faceunity.toolbox.program.FUProgramTexture2d;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import com.faceunity.toolbox.utils.FUGLUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.c.ah;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0013H&¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0013H&¢\u0006\u0004\b\u001a\u0010\u0003J\u0019\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH$¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H$¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H$¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0013H$¢\u0006\u0004\b&\u0010\u0003J\u0019\u0010'\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010\u001eJ\u001f\u0010(\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\"J\u000f\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0013H\u0016¢\u0006\u0004\b+\u0010\u0003J\u001d\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020.2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0011H\u0014¢\u0006\u0004\b5\u0010*J\u0017\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020#H\u0004¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0013H\u0014¢\u0006\u0004\b9\u0010\u0003J\u0015\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0013¢\u0006\u0004\b>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0013H\u0002¢\u0006\u0004\b?\u0010\u0003J\u000f\u0010@\u001a\u00020\u0013H\u0002¢\u0006\u0004\b@\u0010\u0003R$\u0010A\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010G\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010M\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\u0016\u0010U\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010SR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR$\u0010\\\u001a\u0004\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010%\"\u0004\b_\u0010`R\u001a\u0010b\u001a\u00020a8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR$\u0010g\u001a\u0004\u0018\u00010f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010m\u001a\u00020.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010s\u001a\u00020.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bs\u0010n\u001a\u0004\bt\u0010p\"\u0004\bu\u0010rR>\u0010y\u001a\u001e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020.0vj\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020.`x8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u0016\u0010\u007f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010HR\u0018\u0010\u0080\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010nR\u001c\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0084\u0001"}, d2 = {"Lcom/faceunity/core/renderer/base/FUAbstractRenderer;", "Lcom/faceunity/core/weight/GLTextureView$Renderer;", "<init>", "()V", "Lcom/faceunity/core/weight/GLTextureView;", al.f19795ah, "", "version", "renderMode", "bindGLTextureView", "(Lcom/faceunity/core/weight/GLTextureView;II)Lcom/faceunity/core/renderer/base/FUAbstractRenderer;", "Lcom/faceunity/core/renderer/infe/OnGLRendererListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "bindListener", "(Lcom/faceunity/core/renderer/infe/OnGLRendererListener;)Lcom/faceunity/core/renderer/base/FUAbstractRenderer;", "unbindListener", "()Lcom/faceunity/core/renderer/base/FUAbstractRenderer;", "", "isOpen", "LWe/s;", "setDrawFrameSwitch", "(Z)V", "setRenderKitSwitch", "release", "releaseGLResource", "pauseRender", "resumeRender", "Landroid/opengl/EGLConfig;", ah.f20051a, "surfaceCreated", "(Landroid/opengl/EGLConfig;)V", "width", "height", "surfaceChanged", "(II)V", "Lcom/faceunity/core/entity/FURenderInputData;", "buildFURenderInputData", "()Lcom/faceunity/core/entity/FURenderInputData;", "drawRenderFrame", "onSurfaceCreated", "onSurfaceChanged", "onDrawFrame", "()Z", "onGLThreadExit", "dataWidth", "dataHeight", "", "getRendererMvpMatrix", "(II)[F", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "cameraFacing", "getRendererTexMatrix", "(Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;)[F", "isRenderEnvironmentPrepare", "inputData", "verifyFURenderInputData", "(Lcom/faceunity/core/entity/FURenderInputData;)Z", "drawFrameComplete", "Landroid/graphics/Bitmap;", "bitmap", "showBitmapTexture", "(Landroid/graphics/Bitmap;)V", "dismissBitmapTexture", "drawBitmapFrame", "releaseBitmapTexture", "mGLTextureView", "Lcom/faceunity/core/weight/GLTextureView;", "getMGLTextureView", "()Lcom/faceunity/core/weight/GLTextureView;", "setMGLTextureView", "(Lcom/faceunity/core/weight/GLTextureView;)V", "mGlTextureWidth", "I", "getMGlTextureWidth", "()I", "setMGlTextureWidth", "(I)V", "mGlTextureHeight", "getMGlTextureHeight", "setMGlTextureHeight", "mOnGLRendererListener", "Lcom/faceunity/core/renderer/infe/OnGLRendererListener;", "mDrawFrameSwitch", "Z", "mFURenderKitSwitch", "mPreviewBitmapSwitch", "Lcom/faceunity/core/faceunity/FURenderKit;", "mFURenderKit$delegate", "LWe/f;", "getMFURenderKit", "()Lcom/faceunity/core/faceunity/FURenderKit;", "mFURenderKit", "mCurrentInputData", "Lcom/faceunity/core/entity/FURenderInputData;", "getMCurrentInputData", "setMCurrentInputData", "(Lcom/faceunity/core/entity/FURenderInputData;)V", "Ljava/util/concurrent/locks/ReentrantLock;", "mInputDataLock", "Ljava/util/concurrent/locks/ReentrantLock;", "getMInputDataLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "Lcom/faceunity/core/entity/FURenderOutputData;", "mCurrentOutputData", "Lcom/faceunity/core/entity/FURenderOutputData;", "getMCurrentOutputData", "()Lcom/faceunity/core/entity/FURenderOutputData;", "setMCurrentOutputData", "(Lcom/faceunity/core/entity/FURenderOutputData;)V", "mFURendererTexMatrix", "[F", "getMFURendererTexMatrix", "()[F", "setMFURendererTexMatrix", "([F)V", "mFURendererMvpMatrix", "getMFURendererMvpMatrix", "setMFURendererMvpMatrix", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mFURendererMvpMatrixMap", "Ljava/util/HashMap;", "getMFURendererMvpMatrixMap", "()Ljava/util/HashMap;", "setMFURendererMvpMatrixMap", "(Ljava/util/HashMap;)V", "mBitmap2dTexId", "mBitmapMvpMatrix", "Lcom/faceunity/toolbox/program/FUProgramTexture2d;", "mBitmapProgram", "Lcom/faceunity/toolbox/program/FUProgramTexture2d;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public abstract class FUAbstractRenderer implements GLTextureView.Renderer {
    private int mBitmap2dTexId;
    private float[] mBitmapMvpMatrix;
    private FUProgramTexture2d mBitmapProgram;
    private volatile FURenderInputData mCurrentInputData;
    private volatile FURenderOutputData mCurrentOutputData;
    private float[] mFURendererMvpMatrix;
    private HashMap<String, float[]> mFURendererMvpMatrixMap;
    private float[] mFURendererTexMatrix;
    private GLTextureView mGLTextureView;
    private OnGLRendererListener mOnGLRendererListener;
    private boolean mPreviewBitmapSwitch;
    private int mGlTextureWidth = 1;
    private int mGlTextureHeight = 1;
    private boolean mDrawFrameSwitch = true;
    private boolean mFURenderKitSwitch = true;

    /* JADX INFO: renamed from: mFURenderKit$delegate, reason: from kotlin metadata */
    private final f mFURenderKit = a.w(FUAbstractRenderer$mFURenderKit$2.INSTANCE);
    private final ReentrantLock mInputDataLock = new ReentrantLock(true);

    public FUAbstractRenderer() {
        float[] fArr = FUGLUtils.IDENTITY_MATRIX;
        l.e(fArr, "FUGLUtils.IDENTITY_MATRIX");
        this.mFURendererTexMatrix = FUDecimalUtils.copyArray(fArr);
        this.mFURendererMvpMatrix = FUDecimalUtils.copyArray(fArr);
        this.mFURendererMvpMatrixMap = new HashMap<>();
        this.mBitmapMvpMatrix = FUDecimalUtils.copyArray(fArr);
    }

    public static /* synthetic */ FUAbstractRenderer bindGLTextureView$default(FUAbstractRenderer fUAbstractRenderer, GLTextureView gLTextureView, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindGLTextureView");
        }
        if ((i12 & 2) != 0) {
            i10 = 2;
        }
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        return fUAbstractRenderer.bindGLTextureView(gLTextureView, i10, i11);
    }

    private final void drawBitmapFrame() {
        if (this.mBitmapProgram == null || this.mBitmap2dTexId <= 0) {
            return;
        }
        GLES20.glClear(16640);
        FUProgramTexture2d fUProgramTexture2d = this.mBitmapProgram;
        if (fUProgramTexture2d != null) {
            int i10 = this.mBitmap2dTexId;
            float[] fArr = FUGLUtils.IDENTITY_MATRIX;
            l.e(fArr, "FUGLUtils.IDENTITY_MATRIX");
            fUProgramTexture2d.drawFrame(i10, FUDecimalUtils.copyArray(fArr), this.mBitmapMvpMatrix);
        }
    }

    private final FURenderKit getMFURenderKit() {
        return (FURenderKit) this.mFURenderKit.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseBitmapTexture() {
        int i10 = this.mBitmap2dTexId;
        if (i10 > 0) {
            FUGLUtils.deleteTextures(new int[]{i10});
            this.mBitmap2dTexId = 0;
        }
        FUProgramTexture2d fUProgramTexture2d = this.mBitmapProgram;
        if (fUProgramTexture2d != null) {
            fUProgramTexture2d.release();
        }
        this.mBitmapProgram = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final FUAbstractRenderer bindGLTextureView(GLTextureView gLTextureView) {
        return bindGLTextureView$default(this, gLTextureView, 0, 0, 6, null);
    }

    public final FUAbstractRenderer bindListener(OnGLRendererListener listener) {
        l.f(listener, "listener");
        this.mOnGLRendererListener = listener;
        return this;
    }

    public abstract FURenderInputData buildFURenderInputData();

    public final void dismissBitmapTexture() {
        GLTextureView gLTextureView = this.mGLTextureView;
        if (gLTextureView != null) {
            gLTextureView.queueEvent(new Runnable() { // from class: com.faceunity.core.renderer.base.FUAbstractRenderer.dismissBitmapTexture.1
                @Override // java.lang.Runnable
                public final void run() {
                    FUAbstractRenderer.this.mPreviewBitmapSwitch = false;
                    FUAbstractRenderer.this.releaseBitmapTexture();
                    GLTextureView mGLTextureView = FUAbstractRenderer.this.getMGLTextureView();
                    if (mGLTextureView != null) {
                        mGLTextureView.requestRender();
                    }
                }
            });
        }
    }

    public void drawFrameComplete() {
    }

    public abstract void drawRenderFrame();

    public final FURenderInputData getMCurrentInputData() {
        return this.mCurrentInputData;
    }

    public final FURenderOutputData getMCurrentOutputData() {
        return this.mCurrentOutputData;
    }

    public final float[] getMFURendererMvpMatrix() {
        return this.mFURendererMvpMatrix;
    }

    public final HashMap<String, float[]> getMFURendererMvpMatrixMap() {
        return this.mFURendererMvpMatrixMap;
    }

    public final float[] getMFURendererTexMatrix() {
        return this.mFURendererTexMatrix;
    }

    public final GLTextureView getMGLTextureView() {
        return this.mGLTextureView;
    }

    public final int getMGlTextureHeight() {
        return this.mGlTextureHeight;
    }

    public final int getMGlTextureWidth() {
        return this.mGlTextureWidth;
    }

    public final ReentrantLock getMInputDataLock() {
        return this.mInputDataLock;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap:int:IGET), (wrap:char:SGET), (wrap:int:IGET), (wrap:char:SGET), r4v0, (wrap:char:SGET), r5v0 */
    public final float[] getRendererMvpMatrix(int dataWidth, int dataHeight) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mGlTextureWidth);
        sb2.append(NameUtil.USCORE);
        sb2.append(this.mGlTextureHeight);
        sb2.append(NameUtil.USCORE);
        sb2.append(dataWidth);
        sb2.append(NameUtil.USCORE);
        sb2.append(dataHeight);
        String string = sb2.toString();
        float[] fArr = this.mFURendererMvpMatrixMap.get(string);
        if (fArr != null) {
            return fArr;
        }
        float[] matrix = FUGLUtils.changeMvpMatrixCrop(this.mGlTextureWidth, this.mGlTextureHeight, dataWidth, dataHeight);
        HashMap<String, float[]> map = this.mFURendererMvpMatrixMap;
        l.e(matrix, "matrix");
        map.put(string, matrix);
        return matrix;
    }

    public final float[] getRendererTexMatrix(FUCameraFacingEnum cameraFacing) {
        l.f(cameraFacing, "cameraFacing");
        if (cameraFacing == FUCameraFacingEnum.CAMERA_FRONT) {
            float[] fArr = FUGLUtils.CAMERA_TEXTURE_MATRIX;
            l.e(fArr, "FUGLUtils.CAMERA_TEXTURE_MATRIX");
            return fArr;
        }
        float[] fArr2 = FUGLUtils.CAMERA_TEXTURE_MATRIX_BACK;
        l.e(fArr2, "FUGLUtils.CAMERA_TEXTURE_MATRIX_BACK");
        return fArr2;
    }

    public boolean isRenderEnvironmentPrepare() {
        return true;
    }

    @Override // com.faceunity.core.weight.GLTextureView.Renderer
    public boolean onDrawFrame() {
        if (!this.mDrawFrameSwitch) {
            return false;
        }
        if (this.mPreviewBitmapSwitch) {
            drawBitmapFrame();
            return false;
        }
        if (!isRenderEnvironmentPrepare()) {
            return false;
        }
        FURenderInputData fURenderInputDataBuildFURenderInputData = buildFURenderInputData();
        if (!verifyFURenderInputData(fURenderInputDataBuildFURenderInputData)) {
            return false;
        }
        this.mCurrentInputData = fURenderInputDataBuildFURenderInputData;
        this.mCurrentOutputData = null;
        OnGLRendererListener onGLRendererListener = this.mOnGLRendererListener;
        if (onGLRendererListener != null) {
            onGLRendererListener.onRenderBefore(fURenderInputDataBuildFURenderInputData);
        }
        if (this.mFURenderKitSwitch) {
            FURenderOutputData fURenderOutputDataRenderWithInput = getMFURenderKit().renderWithInput(fURenderInputDataBuildFURenderInputData);
            FURenderOutputData.FUTexture texture = fURenderOutputDataRenderWithInput.getTexture();
            float[] fArr = FUGLUtils.IDENTITY_MATRIX;
            l.e(fArr, "FUGLUtils.IDENTITY_MATRIX");
            FUDrawFrameMatrix fUDrawFrameMatrix = new FUDrawFrameMatrix(FUDecimalUtils.copyArray(fArr), texture != null ? getRendererMvpMatrix(texture.getWidth(), texture.getHeight()) : FUDecimalUtils.copyArray(fArr));
            OnGLRendererListener onGLRendererListener2 = this.mOnGLRendererListener;
            if (onGLRendererListener2 != null) {
                onGLRendererListener2.onRenderAfter(fURenderOutputDataRenderWithInput, fUDrawFrameMatrix);
            }
            this.mFURendererTexMatrix = fUDrawFrameMatrix.getTexMatrix();
            this.mFURendererMvpMatrix = fUDrawFrameMatrix.getMvpMatrix();
            this.mCurrentOutputData = fURenderOutputDataRenderWithInput;
        }
        GLES20.glClear(16640);
        drawRenderFrame();
        OnGLRendererListener onGLRendererListener3 = this.mOnGLRendererListener;
        if (onGLRendererListener3 != null) {
            onGLRendererListener3.onDrawFrameAfter();
        }
        drawFrameComplete();
        return true;
    }

    @Override // com.faceunity.core.weight.GLTextureView.Renderer
    public void onGLThreadExit() {
        releaseGLResource();
    }

    @Override // com.faceunity.core.weight.GLTextureView.Renderer
    public void onSurfaceChanged(int width, int height) {
        GLES20.glViewport(0, 0, width, height);
        this.mGlTextureWidth = width;
        this.mGlTextureHeight = height;
        surfaceChanged(width, height);
        OnGLRendererListener onGLRendererListener = this.mOnGLRendererListener;
        if (onGLRendererListener != null) {
            onGLRendererListener.onSurfaceChanged(width, height);
        }
    }

    @Override // com.faceunity.core.weight.GLTextureView.Renderer
    public void onSurfaceCreated(EGLConfig config) {
        FUGLUtils.logVersionInfo();
        surfaceCreated(config);
        OnGLRendererListener onGLRendererListener = this.mOnGLRendererListener;
        if (onGLRendererListener != null) {
            onGLRendererListener.onSurfaceCreated();
        }
    }

    public abstract void pauseRender();

    public void release() {
        this.mCurrentOutputData = null;
        this.mGLTextureView = null;
    }

    public void releaseGLResource() {
        releaseBitmapTexture();
        OnGLRendererListener onGLRendererListener = this.mOnGLRendererListener;
        if (onGLRendererListener != null) {
            onGLRendererListener.onSurfaceDestroy();
        }
    }

    public abstract void resumeRender();

    public final void setDrawFrameSwitch(boolean isOpen) {
        this.mDrawFrameSwitch = isOpen;
    }

    public final void setMCurrentInputData(FURenderInputData fURenderInputData) {
        this.mCurrentInputData = fURenderInputData;
    }

    public final void setMCurrentOutputData(FURenderOutputData fURenderOutputData) {
        this.mCurrentOutputData = fURenderOutputData;
    }

    public final void setMFURendererMvpMatrix(float[] fArr) {
        l.f(fArr, "<set-?>");
        this.mFURendererMvpMatrix = fArr;
    }

    public final void setMFURendererMvpMatrixMap(HashMap<String, float[]> map) {
        l.f(map, "<set-?>");
        this.mFURendererMvpMatrixMap = map;
    }

    public final void setMFURendererTexMatrix(float[] fArr) {
        l.f(fArr, "<set-?>");
        this.mFURendererTexMatrix = fArr;
    }

    public final void setMGLTextureView(GLTextureView gLTextureView) {
        this.mGLTextureView = gLTextureView;
    }

    public final void setMGlTextureHeight(int i10) {
        this.mGlTextureHeight = i10;
    }

    public final void setMGlTextureWidth(int i10) {
        this.mGlTextureWidth = i10;
    }

    public final void setRenderKitSwitch(boolean isOpen) {
        this.mFURenderKitSwitch = isOpen;
    }

    public final void showBitmapTexture(final Bitmap bitmap) {
        l.f(bitmap, "bitmap");
        GLTextureView gLTextureView = this.mGLTextureView;
        if (gLTextureView != null) {
            gLTextureView.queueEvent(new Runnable() { // from class: com.faceunity.core.renderer.base.FUAbstractRenderer.showBitmapTexture.1
                @Override // java.lang.Runnable
                public final void run() {
                    FUAbstractRenderer.this.mPreviewBitmapSwitch = true;
                    if (FUAbstractRenderer.this.mBitmapProgram == null) {
                        FUAbstractRenderer.this.mBitmapProgram = new FUProgramTexture2d();
                    }
                    FUAbstractRenderer.this.releaseBitmapTexture();
                    FUAbstractRenderer.this.mBitmap2dTexId = FUGLUtils.createImageTexture(bitmap);
                    FUAbstractRenderer fUAbstractRenderer = FUAbstractRenderer.this;
                    float[] fArrChangeMvpMatrixCrop = FUGLUtils.changeMvpMatrixCrop(fUAbstractRenderer.getMGlTextureWidth(), FUAbstractRenderer.this.getMGlTextureHeight(), bitmap.getWidth(), bitmap.getHeight());
                    l.e(fArrChangeMvpMatrixCrop, "FUGLUtils.changeMvpMatri… bitmap.height.toFloat())");
                    fUAbstractRenderer.mBitmapMvpMatrix = fArrChangeMvpMatrixCrop;
                    Matrix.scaleM(FUAbstractRenderer.this.mBitmapMvpMatrix, 0, 1.0f, -1.0f, 1.0f);
                    GLTextureView mGLTextureView = FUAbstractRenderer.this.getMGLTextureView();
                    if (mGLTextureView != null) {
                        mGLTextureView.requestRender();
                    }
                }
            });
        }
    }

    public abstract void surfaceChanged(int width, int height);

    public abstract void surfaceCreated(EGLConfig config);

    public final FUAbstractRenderer unbindListener() {
        this.mOnGLRendererListener = null;
        return this;
    }

    public final boolean verifyFURenderInputData(FURenderInputData inputData) {
        l.f(inputData, "inputData");
        return (inputData.getImageBuffer() == null && inputData.getTexture() == null) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final FUAbstractRenderer bindGLTextureView(GLTextureView gLTextureView, int i10) {
        return bindGLTextureView$default(this, gLTextureView, i10, 0, 4, null);
    }

    public final FUAbstractRenderer bindGLTextureView(GLTextureView view, int version, int renderMode) {
        l.f(view, "view");
        this.mGLTextureView = view;
        view.setEGLContextClientVersion(version);
        view.setRenderer(this);
        view.setRenderMode(renderMode);
        return this;
    }
}
