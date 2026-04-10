package com.faceunity.core.camera.impl;

import A.C0542c0;
import P9.B;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.Display;
import android.view.WindowManager;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.faceunity.core.FURenderConstants;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.core.camera.base.FUAbstractCamera;
import com.faceunity.core.camera.entity.FUCameraPreviewData;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.camera.listener.OnFUCameraListener;
import com.faceunity.toolbox.utils.FULogger;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 N2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003J7\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u0016J\u0019\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J'\u0010'\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010+\u001a\u00020\u00042\n\u0010*\u001a\u00060)R\u00020%H\u0002¢\u0006\u0004\b+\u0010,J#\u0010/\u001a\u00020\u00042\n\u0010*\u001a\u00060)R\u00020%2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J+\u00104\u001a\u0002032\n\u0010*\u001a\u00060)R\u00020%2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u00105J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u00106JW\u00108\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0002¢\u0006\u0004\b8\u00109J?\u0010=\u001a\u00020<2\u0006\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010A\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010I\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/faceunity/core/camera/impl/FUCamera1Impl;", "Lcom/faceunity/core/camera/base/FUAbstractCamera;", "<init>", "()V", "LWe/s;", "initCameraInfo", "openCamera", "startPreview", "closeCamera", "", "viewWidth", "viewHeight", "", "rawX", "rawY", "areaSize", "handleFocus", "(IIFFI)V", "getExposureCompensation", "()F", "value", "setExposureCompensation", "(F)V", "cameraWidth", "cameraHeight", "changeResolution", "(II)V", "zoomRatio", "setZoomRatio", "getZoomIndexByZoomRatio", "(F)Ljava/lang/Integer;", "", "getAllZoomRatio", "()Ljava/util/List;", "Landroid/content/Context;", "context", "cameraId", "Landroid/hardware/Camera;", "camera", "setCameraDisplayOrientation", "(Landroid/content/Context;ILandroid/hardware/Camera;)V", "Landroid/hardware/Camera$Parameters;", "parameters", "setFocusModes", "(Landroid/hardware/Camera$Parameters;)V", "", "isHighestRate", "chooseFrameRate", "(Landroid/hardware/Camera$Parameters;Z)V", "width", "height", "", "choosePreviewSize", "(Landroid/hardware/Camera$Parameters;II)[I", "(Landroid/hardware/Camera;F)V", "cameraFacing", "handleFocusMetering", "(Landroid/hardware/Camera;FFIIIIII)V", "x", "y", "Landroid/graphics/Rect;", "calculateTapArea", "(FFIIII)Landroid/graphics/Rect;", "", "focusMode", "resetFocus", "(Landroid/hardware/Camera;Ljava/lang/String;)V", "clamp", "(I)I", "mCamera", "Landroid/hardware/Camera;", "", "", "mPreviewCallbackBufferArray", "[[B", "Landroid/hardware/Camera$PreviewCallback;", "mPreviewCallback", "Landroid/hardware/Camera$PreviewCallback;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCamera1Impl extends FUAbstractCamera {
    public static final String TAG = "KIT_FUCamera1Impl";
    private Camera mCamera;
    private final Camera.PreviewCallback mPreviewCallback = new Camera.PreviewCallback() { // from class: com.faceunity.core.camera.impl.FUCamera1Impl$mPreviewCallback$1
        @Override // android.hardware.Camera.PreviewCallback
        public final void onPreviewFrame(byte[] data, Camera camera) {
            OnFUCameraListener mCameraListener;
            Camera camera2 = this.this$0.mCamera;
            if (camera2 != null) {
                camera2.addCallbackBuffer(data);
            }
            if (!this.this$0.getMIsPreviewing() || this.this$0.getMIsNeedStopPreviewing() || (mCameraListener = this.this$0.getMCameraListener()) == null) {
                return;
            }
            l.e(data, "data");
            mCameraListener.onPreviewFrame(new FUCameraPreviewData(data, this.this$0.getMCameraFacing(), this.this$0.getMCameraOrientation(), this.this$0.getMCameraWidth(), this.this$0.getMCameraHeight()));
        }
    };
    private byte[][] mPreviewCallbackBufferArray;

    private final Rect calculateTapArea(float x2, float y10, int width, int height, int areaSize, int cameraFacing) {
        float f10 = x2 / width;
        float f11 = 2000;
        float f12 = 1000;
        int i10 = (int) ((f10 * f11) - f12);
        int i11 = (int) (((y10 / height) * f11) - f12);
        int i12 = areaSize / 2;
        int iClamp = clamp(i10 - i12);
        int iClamp2 = clamp(iClamp + areaSize);
        RectF rectF = new RectF(clamp(i11 - i12), iClamp, clamp(areaSize + r3), iClamp2);
        Matrix matrix = new Matrix();
        matrix.setScale(cameraFacing == 1 ? -1 : 1, -1.0f);
        matrix.mapRect(rectF);
        return new Rect(B.m(rectF.left), B.m(rectF.top), B.m(rectF.right), B.m(rectF.bottom));
    }

    private final void chooseFrameRate(Camera.Parameters parameters, boolean isHighestRate) {
        int i10;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        int[] iArr = supportedPreviewFpsRange.get(0);
        if (isHighestRate) {
            for (int[] iArr2 : supportedPreviewFpsRange) {
                int i11 = iArr2[0];
                int i12 = iArr2[1];
                int i13 = iArr[1];
                if (i12 > i13 || (i12 == i13 && i11 > i13)) {
                    iArr = iArr2;
                }
            }
        } else {
            for (int[] iArr3 : supportedPreviewFpsRange) {
                int i14 = iArr3[0];
                int i15 = iArr3[1];
                int i16 = iArr[1];
                if (i14 >= 7000 && ((i10 = i15 - i14) > 0 || (i10 == 0 && i15 > i16))) {
                    iArr = iArr3;
                }
            }
        }
        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
    }

    private final int[] choosePreviewSize(Camera.Parameters parameters, int width, int height) {
        for (Camera.Size size : parameters.getSupportedPreviewSizes()) {
            if (size.width == width && size.height == height) {
                parameters.setPreviewSize(width, height);
                return new int[]{width, height};
            }
        }
        Camera.Size preferredPreviewSizeForVideo = parameters.getPreferredPreviewSizeForVideo();
        if (preferredPreviewSizeForVideo == null) {
            return new int[]{0, 0};
        }
        parameters.setPreviewSize(preferredPreviewSizeForVideo.width, preferredPreviewSizeForVideo.height);
        return new int[]{preferredPreviewSizeForVideo.width, preferredPreviewSizeForVideo.height};
    }

    private final int clamp(int x2) {
        int i10 = 1000;
        if (x2 <= 1000) {
            i10 = -1000;
            if (x2 >= -1000) {
                return x2;
            }
        }
        return i10;
    }

    private final List<Integer> getAllZoomRatio() {
        Camera camera = this.mCamera;
        Camera.Parameters parameters = camera != null ? camera.getParameters() : null;
        if (parameters == null || !parameters.isZoomSupported()) {
            return null;
        }
        return parameters.getZoomRatios();
    }

    private final Integer getZoomIndexByZoomRatio(float zoomRatio) {
        List<Integer> allZoomRatio = getAllZoomRatio();
        List<Integer> list = allZoomRatio;
        if (list == null || list.isEmpty()) {
            return null;
        }
        float fSqrt = (float) Math.sqrt(zoomRatio);
        int i10 = 0;
        if (fSqrt <= 1.0f) {
            return 0;
        }
        while (i10 < allZoomRatio.size() && allZoomRatio.get(i10).floatValue() < 100 * fSqrt) {
            i10++;
        }
        if (i10 == allZoomRatio.size()) {
            i10--;
        }
        return Integer.valueOf(i10);
    }

    private final void handleFocusMetering(Camera camera, float rawX, float rawY, int viewWidth, int viewHeight, int cameraWidth, int cameraHeight, int areaSize, int cameraFacing) {
        Camera.Parameters parameters = camera.getParameters();
        Rect rectCalculateTapArea = calculateTapArea(cameraHeight * (rawX / viewWidth), cameraWidth * (rawY / viewHeight), cameraHeight, cameraWidth, areaSize, cameraFacing);
        l.e(parameters, "parameters");
        final String focusMode = parameters.getFocusMode();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Camera.Area(rectCalculateTapArea, 1000));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Camera.Area(new Rect(rectCalculateTapArea), 1000));
        if (parameters.getMaxNumFocusAreas() > 0 && (l.a(focusMode, TtmlNode.TEXT_EMPHASIS_AUTO) || l.a(focusMode, "macro") || l.a(focusMode, "continuous-picture") || l.a(focusMode, "continuous-video"))) {
            parameters.setFocusMode(TtmlNode.TEXT_EMPHASIS_AUTO);
            parameters.setFocusAreas(arrayList);
            if (parameters.getMaxNumMeteringAreas() > 0) {
                parameters.setMeteringAreas(arrayList2);
            }
            camera.cancelAutoFocus();
            camera.setParameters(parameters);
            camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.faceunity.core.camera.impl.FUCamera1Impl.handleFocusMetering.1
                @Override // android.hardware.Camera.AutoFocusCallback
                public final void onAutoFocus(boolean z4, Camera it) {
                    FUCamera1Impl fUCamera1Impl = FUCamera1Impl.this;
                    l.e(it, "it");
                    fUCamera1Impl.resetFocus(it, focusMode);
                }
            });
            return;
        }
        if (parameters.getMaxNumMeteringAreas() <= 0) {
            camera.autoFocus(null);
            return;
        }
        if (!parameters.getSupportedFocusModes().contains(TtmlNode.TEXT_EMPHASIS_AUTO)) {
            FULogger.w(TAG, "handleFocusMetering: not support focus");
        }
        parameters.setMeteringAreas(arrayList2);
        camera.cancelAutoFocus();
        camera.setParameters(parameters);
        camera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.faceunity.core.camera.impl.FUCamera1Impl.handleFocusMetering.2
            @Override // android.hardware.Camera.AutoFocusCallback
            public final void onAutoFocus(boolean z4, Camera it) {
                FUCamera1Impl fUCamera1Impl = FUCamera1Impl.this;
                l.e(it, "it");
                String focusMode2 = focusMode;
                l.e(focusMode2, "focusMode");
                fUCamera1Impl.resetFocus(it, focusMode2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetFocus(Camera camera, String focusMode) {
        camera.cancelAutoFocus();
        Camera.Parameters parameter = camera.getParameters();
        l.e(parameter, "parameter");
        parameter.setFocusMode(focusMode);
        parameter.setFocusAreas(null);
        parameter.setMeteringAreas(null);
        camera.setParameters(parameter);
    }

    private final void setCameraDisplayOrientation(Context context, int cameraId, Camera camera) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(cameraId, cameraInfo);
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        l.e(defaultDisplay, "windowManager.defaultDisplay");
        int rotation = defaultDisplay.getRotation();
        int i10 = 0;
        if (rotation != 0) {
            if (rotation == 1) {
                i10 = 90;
            } else if (rotation == 2) {
                i10 = 180;
            } else if (rotation == 3) {
                i10 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
            }
        }
        camera.setDisplayOrientation(cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i10) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY)) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : ((cameraInfo.orientation - i10) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
    }

    private final void setFocusModes(Camera.Parameters parameters) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes.contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
        } else if (supportedFocusModes.contains("continuous-picture")) {
            parameters.setFocusMode("continuous-picture");
        } else if (supportedFocusModes.contains(TtmlNode.TEXT_EMPHASIS_AUTO)) {
            parameters.setFocusMode(TtmlNode.TEXT_EMPHASIS_AUTO);
        }
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void changeResolution(int cameraWidth, int cameraHeight) throws IOException {
        closeCamera();
        setMCameraWidth(cameraWidth);
        setMCameraHeight(cameraHeight);
        openCamera();
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void closeCamera() throws IOException {
        setMIsNeedStopPreviewing(true);
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.stopPreview();
            camera.setPreviewTexture(null);
            camera.setPreviewCallbackWithBuffer(null);
            camera.release();
        }
        this.mPreviewCallbackBufferArray = null;
        this.mCamera = null;
        SurfaceTexture mSurfaceTexture = getMSurfaceTexture();
        if (mSurfaceTexture != null) {
            mSurfaceTexture.release();
        }
        setMSurfaceTexture(null);
        setMIsPreviewing(false);
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public float getExposureCompensation() {
        return getMExposureCompensation();
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void handleFocus(int viewWidth, int viewHeight, float rawX, float rawY, int areaSize) {
        Camera camera = this.mCamera;
        if (camera == null) {
            FULogger.e(TAG, "handleFocus failed, mCamera is null");
        } else if (camera != null) {
            handleFocusMetering(camera, rawX, rawY, viewWidth, viewHeight, getMCameraWidth(), getMCameraHeight(), areaSize, getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? 1 : 0);
        }
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void initCameraInfo() {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras <= 0) {
            FULogger.e(TAG, "initCameraInfo failed, no camera support");
            return;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i10 = 0; i10 < numberOfCameras; i10++) {
            Camera.getCameraInfo(i10, cameraInfo);
            int i11 = cameraInfo.facing;
            if (i11 == 1) {
                setMFrontCameraId(i10);
                setMFrontCameraOrientation(cameraInfo.orientation);
            } else if (i11 == 0) {
                setMBackCameraId(i10);
                setMBackCameraOrientation(cameraInfo.orientation);
            }
        }
        setMCameraOrientation(getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? getMFrontCameraOrientation() : getMBackCameraOrientation());
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void openCamera() throws IOException {
        if (this.mCamera != null) {
            FULogger.e(TAG, "openCamera failed, mCamera is not null");
            return;
        }
        int mFrontCameraId = getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? getMFrontCameraId() : getMBackCameraId();
        Camera cameraOpen = Camera.open(mFrontCameraId);
        this.mCamera = cameraOpen;
        if (cameraOpen == null) {
            FULogger.e(TAG, "openCamera failed,  Camera.open(" + mFrontCameraId + ") return null");
            return;
        }
        if (cameraOpen != null) {
            setCameraDisplayOrientation(FURenderConstants.getApplication(), mFrontCameraId, cameraOpen);
            Camera.Parameters parameters = cameraOpen.getParameters();
            l.e(parameters, "it.parameters");
            setFocusModes(parameters);
            chooseFrameRate(parameters, getMIsHighestRate());
            int[] iArrChoosePreviewSize = choosePreviewSize(parameters, getMCameraWidth(), getMCameraHeight());
            setMCameraWidth(iArrChoosePreviewSize[0]);
            setMCameraHeight(iArrChoosePreviewSize[1]);
            parameters.setPreviewFormat(17);
            cameraOpen.setParameters(parameters);
            startPreview();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void setExposureCompensation(float value) {
        setMExposureCompensation(value);
        Camera camera = this.mCamera;
        if (camera == null) {
            FULogger.e(TAG, "setExposureCompensation failed, mCamera is null");
        } else if (camera != null) {
            setExposureCompensation(camera, value);
        }
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void setZoomRatio(float zoomRatio) {
        Integer zoomIndexByZoomRatio = getZoomIndexByZoomRatio(zoomRatio);
        if (zoomIndexByZoomRatio != null) {
            int iIntValue = zoomIndexByZoomRatio.intValue();
            Camera camera = this.mCamera;
            Camera.Parameters parameters = camera != null ? camera.getParameters() : null;
            if (parameters != null) {
                parameters.setZoom(iIntValue);
            }
            Camera camera2 = this.mCamera;
            if (camera2 != null) {
                camera2.setParameters(parameters);
            }
        }
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    @SuppressLint({"Recycle"})
    public void startPreview() throws IOException {
        if (getMCameraTexId() == 0 || this.mCamera == null || getMIsPreviewing()) {
            FULogger.e(TAG, "startPreview failed,  mCameraTexId:" + getMCameraTexId() + "   mCamera:" + this.mCamera + "  mIsPreviewing:" + getMIsPreviewing());
            return;
        }
        Camera camera = this.mCamera;
        if (camera != null) {
            camera.stopPreview();
        }
        if (this.mPreviewCallbackBufferArray == null) {
            byte[][] bArr = new byte[3][];
            for (int i10 = 0; i10 < 3; i10++) {
                bArr[i10] = new byte[(ImageFormat.getBitsPerPixel(17) * (getMCameraHeight() * getMCameraWidth())) / 8];
            }
            this.mPreviewCallbackBufferArray = bArr;
        }
        Camera camera2 = this.mCamera;
        if (camera2 != null) {
            camera2.setPreviewCallbackWithBuffer(this.mPreviewCallback);
        }
        byte[][] bArr2 = this.mPreviewCallbackBufferArray;
        if (bArr2 != null) {
            for (byte[] bArr3 : bArr2) {
                Camera camera3 = this.mCamera;
                if (camera3 != null) {
                    camera3.addCallbackBuffer(bArr3);
                }
            }
        }
        setMSurfaceTexture(new SurfaceTexture(getMCameraTexId()));
        Camera camera4 = this.mCamera;
        if (camera4 != null) {
            camera4.setPreviewTexture(getMSurfaceTexture());
        }
        Camera camera5 = this.mCamera;
        if (camera5 != null) {
            camera5.startPreview();
        }
        setMIsPreviewing(true);
        setMIsNeedStopPreviewing(false);
    }

    private final void setExposureCompensation(Camera camera, float value) {
        Camera.Parameters parameters = camera.getParameters();
        l.e(parameters, "parameters");
        float minExposureCompensation = parameters.getMinExposureCompensation();
        parameters.setExposureCompensation((int) C0542c0.d(parameters.getMaxExposureCompensation(), minExposureCompensation, value, minExposureCompensation));
        camera.setParameters(parameters);
    }
}
