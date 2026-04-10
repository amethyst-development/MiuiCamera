package com.faceunity.core.camera.impl;

import Ag.a;
import We.f;
import We.s;
import Xe.m;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.faceunity.core.FURenderConstants;
import com.faceunity.core.camera.base.FUAbstractCamera;
import com.faceunity.core.camera.entity.FUCameraPreviewData;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.camera.listener.OnFUCameraListener;
import com.faceunity.toolbox.media.FUMediaUtils;
import com.faceunity.toolbox.utils.FULogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002[^\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001iB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0003J7\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0017JE\u0010&\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'J'\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010,2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J7\u0010/\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u0010\u0012J\u000f\u00100\u001a\u00020*H\u0002¢\u0006\u0004\b0\u00101J)\u00107\u001a\u0004\u0018\u0001062\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010M\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\bM\u0010LR\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010LR\u0018\u0010S\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\\\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0017\u0010e\u001a\u00020d8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010h¨\u0006j"}, d2 = {"Lcom/faceunity/core/camera/impl/FUCamera2Impl;", "Lcom/faceunity/core/camera/base/FUAbstractCamera;", "<init>", "()V", "LWe/s;", "initCameraInfo", "openCamera", "startPreview", "closeCamera", "release", "", "viewWidth", "viewHeight", "", "rawX", "rawY", "areaSize", "handleFocus", "(IIFFI)V", "getExposureCompensation", "()F", "value", "setExposureCompensation", "(F)V", "cameraWidth", "cameraHeight", "changeResolution", "(II)V", "zoomRatio", "setZoomRatio", "", "Landroid/util/Size;", "choices", "textureViewWidth", "textureViewHeight", "maxWidth", "maxHeight", "aspectRatio", "chooseOptimalSize", "([Landroid/util/Size;IIIILandroid/util/Size;)Landroid/util/Size;", "Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;", "cameraFacing", "", "isHighestRate", "Landroid/util/Range;", "getBestRange", "(Lcom/faceunity/core/camera/enumeration/FUCameraFacingEnum;Z)Landroid/util/Range;", "handleFocusMetering", "isMeteringAreaAFSupported", "()Z", "Landroid/hardware/camera2/CameraCharacteristics;", "cameraCharacteristics", "zoomLevel", "maxDigitalZoom", "Landroid/graphics/Rect;", "getZoomRect", "(Landroid/hardware/camera2/CameraCharacteristics;FF)Landroid/graphics/Rect;", "Landroid/hardware/camera2/CameraManager;", "mCameraManager$delegate", "LWe/f;", "getMCameraManager", "()Landroid/hardware/camera2/CameraManager;", "mCameraManager", "mFrontCameraCharacteristics", "Landroid/hardware/camera2/CameraCharacteristics;", "mBackCameraCharacteristics", "Landroid/hardware/camera2/CaptureRequest$Builder;", "mCaptureRequestBuilder", "Landroid/hardware/camera2/CaptureRequest$Builder;", "Landroid/hardware/camera2/CameraCaptureSession;", "mCameraCaptureSession", "Landroid/hardware/camera2/CameraCaptureSession;", "Landroid/hardware/camera2/CameraDevice;", "mCameraDevice", "Landroid/hardware/camera2/CameraDevice;", "mMaxWidth", "I", "mMaxHeight", "", "mYuvDataBufferArray", "[[B", "mYuvDataBufferPosition", "Landroid/media/ImageReader;", "mImageReader", "Landroid/media/ImageReader;", "Landroid/os/HandlerThread;", "mCameraHandlerThread", "Landroid/os/HandlerThread;", "Landroid/os/Handler;", "mCameraHandler", "Landroid/os/Handler;", "com/faceunity/core/camera/impl/FUCamera2Impl$mStateCallback$1", "mStateCallback", "Lcom/faceunity/core/camera/impl/FUCamera2Impl$mStateCallback$1;", "com/faceunity/core/camera/impl/FUCamera2Impl$mCameraCaptureSessionStateCallback$1", "mCameraCaptureSessionStateCallback", "Lcom/faceunity/core/camera/impl/FUCamera2Impl$mCameraCaptureSessionStateCallback$1;", "Landroid/media/ImageReader$OnImageAvailableListener;", "mOnImageAvailableListener", "Landroid/media/ImageReader$OnImageAvailableListener;", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "mCaptureCallback", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "getMCaptureCallback", "()Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUCamera2Impl extends FUAbstractCamera {
    public static final String TAG = "KIT_FUCamera2Impl";
    private volatile CameraCharacteristics mBackCameraCharacteristics;
    private volatile CameraCaptureSession mCameraCaptureSession;
    private final FUCamera2Impl$mCameraCaptureSessionStateCallback$1 mCameraCaptureSessionStateCallback;
    private volatile CameraDevice mCameraDevice;
    private Handler mCameraHandler;
    private HandlerThread mCameraHandlerThread;
    private final CameraCaptureSession.CaptureCallback mCaptureCallback;
    private volatile CaptureRequest.Builder mCaptureRequestBuilder;
    private volatile CameraCharacteristics mFrontCameraCharacteristics;
    private volatile ImageReader mImageReader;
    private final ImageReader.OnImageAvailableListener mOnImageAvailableListener;
    private final FUCamera2Impl$mStateCallback$1 mStateCallback;
    private volatile byte[][] mYuvDataBufferArray;
    private volatile int mYuvDataBufferPosition;

    /* JADX INFO: renamed from: mCameraManager$delegate, reason: from kotlin metadata */
    private final f mCameraManager = a.w(FUCamera2Impl$mCameraManager$2.INSTANCE);
    private final int mMaxWidth = 1920;
    private final int mMaxHeight = 1080;

    /* JADX WARN: Type inference failed for: r0v5, types: [com.faceunity.core.camera.impl.FUCamera2Impl$mStateCallback$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.faceunity.core.camera.impl.FUCamera2Impl$mCameraCaptureSessionStateCallback$1] */
    public FUCamera2Impl() {
        HandlerThread handlerThread = new HandlerThread("FUCamera2Impl");
        handlerThread.start();
        this.mCameraHandler = new Handler(handlerThread.getLooper());
        s sVar = s.f9920a;
        this.mCameraHandlerThread = handlerThread;
        this.mStateCallback = new CameraDevice.StateCallback() { // from class: com.faceunity.core.camera.impl.FUCamera2Impl$mStateCallback$1
            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onDisconnected(CameraDevice camera) {
                l.f(camera, "camera");
                camera.close();
                this.this$0.mCameraDevice = null;
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onError(CameraDevice camera, int error) {
                l.f(camera, "camera");
                camera.close();
                this.this$0.mCameraDevice = null;
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onOpened(CameraDevice camera) {
                l.f(camera, "camera");
                this.this$0.mCameraDevice = camera;
                this.this$0.startPreview();
            }
        };
        this.mCameraCaptureSessionStateCallback = new CameraCaptureSession.StateCallback() { // from class: com.faceunity.core.camera.impl.FUCamera2Impl$mCameraCaptureSessionStateCallback$1
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigureFailed(CameraCaptureSession session) {
                l.f(session, "session");
                this.this$0.setMIsPreviewing(false);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public void onConfigured(CameraCaptureSession session) {
                l.f(session, "session");
                if (this.this$0.getMIsNeedStopPreviewing()) {
                    return;
                }
                try {
                    this.this$0.mCameraCaptureSession = session;
                    CaptureRequest.Builder builder = this.this$0.mCaptureRequestBuilder;
                    l.c(builder);
                    session.setRepeatingRequest(builder.build(), this.this$0.getMCaptureCallback(), null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.mOnImageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: com.faceunity.core.camera.impl.FUCamera2Impl$mOnImageAvailableListener$1
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                Image imageAcquireLatestImage;
                OnFUCameraListener mCameraListener;
                try {
                    if (!this.this$0.getMIsPreviewing() || this.this$0.getMIsNeedStopPreviewing() || imageReader == null || (imageAcquireLatestImage = imageReader.acquireLatestImage()) == null) {
                        return;
                    }
                    byte[][] bArr = this.this$0.mYuvDataBufferArray;
                    if (bArr != null) {
                        byte[] bArr2 = bArr[this.this$0.mYuvDataBufferPosition];
                        FUCamera2Impl fUCamera2Impl = this.this$0;
                        fUCamera2Impl.mYuvDataBufferPosition++;
                        int i10 = fUCamera2Impl.mYuvDataBufferPosition;
                        byte[][] bArr3 = this.this$0.mYuvDataBufferArray;
                        l.c(bArr3);
                        fUCamera2Impl.mYuvDataBufferPosition = i10 % bArr3.length;
                        FUMediaUtils.changeYUV420ToNV21(imageAcquireLatestImage, bArr2);
                        if (this.this$0.getMIsPreviewing() && !this.this$0.getMIsNeedStopPreviewing() && (mCameraListener = this.this$0.getMCameraListener()) != null) {
                            mCameraListener.onPreviewFrame(new FUCameraPreviewData(bArr2, this.this$0.getMCameraFacing(), this.this$0.getMCameraOrientation(), this.this$0.getMCameraWidth(), this.this$0.getMCameraHeight()));
                        }
                    }
                    imageAcquireLatestImage.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.mCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: com.faceunity.core.camera.impl.FUCamera2Impl$mCaptureCallback$1
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureSequenceCompleted(CameraCaptureSession session, int sequenceId, long frameNumber) {
                l.f(session, "session");
                super.onCaptureSequenceCompleted(session, sequenceId, frameNumber);
                try {
                    CaptureRequest.Builder builder = this.this$0.mCaptureRequestBuilder;
                    l.c(builder);
                    CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
                    builder.set(key, 0);
                    CaptureRequest.Builder builder2 = this.this$0.mCaptureRequestBuilder;
                    l.c(builder2);
                    builder2.set(key, 2);
                    CaptureRequest.Builder builder3 = this.this$0.mCaptureRequestBuilder;
                    l.c(builder3);
                    builder3.set(key, null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
    }

    private final Size chooseOptimalSize(Size[] choices, int textureViewWidth, int textureViewHeight, int maxWidth, int maxHeight, Size aspectRatio) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int width = aspectRatio.getWidth();
        int height = aspectRatio.getHeight();
        for (Size size : choices) {
            if (size.getWidth() <= maxWidth && size.getHeight() <= maxHeight && size.getHeight() == (size.getWidth() * height) / width) {
                if (size.getWidth() < textureViewWidth || size.getHeight() < textureViewHeight) {
                    arrayList2.add(size);
                } else {
                    arrayList.add(size);
                }
            }
        }
        FUCamera2Impl$chooseOptimalSize$comparator$1 fUCamera2Impl$chooseOptimalSize$comparator$1 = new Comparator<Size>() { // from class: com.faceunity.core.camera.impl.FUCamera2Impl$chooseOptimalSize$comparator$1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public final int compare(Size lhs, Size rhs) {
                l.e(lhs, "lhs");
                long width2 = ((long) lhs.getWidth()) * ((long) lhs.getHeight());
                l.e(rhs, "rhs");
                return Long.signum(width2 - (((long) rhs.getWidth()) * ((long) rhs.getHeight())));
            }
        };
        if (arrayList.size() > 0) {
            Object objMin = Collections.min(arrayList, fUCamera2Impl$chooseOptimalSize$comparator$1);
            l.e(objMin, "Collections.min(bigEnough, comparator)");
            return (Size) objMin;
        }
        if (arrayList2.size() <= 0) {
            FULogger.w(TAG, "couldn't find any suitable preview size");
            return choices[0];
        }
        Object objMax = Collections.max(arrayList2, fUCamera2Impl$chooseOptimalSize$comparator$1);
        l.e(objMax, "Collections.max(notBigEnough, comparator)");
        return (Size) objMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Range<Integer> getBestRange(FUCameraFacingEnum cameraFacing, boolean isHighestRate) throws CameraAccessException {
        CameraCharacteristics cameraCharacteristics = getMCameraManager().getCameraCharacteristics(String.valueOf(cameraFacing == FUCameraFacingEnum.CAMERA_FRONT ? getMFrontCameraId() : getMBackCameraId()));
        l.e(cameraCharacteristics, "mCameraManager.getCameraCharacteristics(cameraId)");
        Range<Integer>[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        Range<Integer> range = null;
        if (rangeArr != null) {
            for (Range<Integer> range2 : rangeArr) {
                l.e(range2, "range");
                if (((Number) range2.getLower()).intValue() >= 10) {
                    if (range == null) {
                        range = range2;
                    } else if (isHighestRate) {
                        int iIntValue = ((Number) range2.getUpper()).intValue();
                        Object upper = range.getUpper();
                        l.e(upper, "result.upper");
                        if (iIntValue <= ((Number) upper).intValue()) {
                            if (l.a((Integer) range2.getUpper(), (Integer) range.getUpper())) {
                                int iIntValue2 = ((Number) range2.getLower()).intValue();
                                Object lower = range.getLower();
                                l.e(lower, "result.lower");
                                if (iIntValue2 <= ((Number) lower).intValue()) {
                                    int iIntValue3 = ((Number) range2.getUpper()).intValue();
                                    Object lower2 = range2.getLower();
                                    l.e(lower2, "range.lower");
                                    int iIntValue4 = iIntValue3 - ((Number) lower2).intValue();
                                    int iIntValue5 = ((Number) range.getUpper()).intValue();
                                    Object lower3 = range.getLower();
                                    l.e(lower3, "result.lower");
                                    if (iIntValue4 <= iIntValue5 - ((Number) lower3).intValue()) {
                                        int iIntValue6 = ((Number) range2.getUpper()).intValue();
                                        Object lower4 = range2.getLower();
                                        l.e(lower4, "range.lower");
                                        int iIntValue7 = iIntValue6 - ((Number) lower4).intValue();
                                        int iIntValue8 = ((Number) range.getUpper()).intValue();
                                        Object lower5 = range.getLower();
                                        l.e(lower5, "result.lower");
                                        if (iIntValue7 == iIntValue8 - ((Number) lower5).intValue()) {
                                            int iIntValue9 = ((Number) range2.getUpper()).intValue();
                                            Object lower6 = range2.getLower();
                                            l.e(lower6, "range.lower");
                                            if (iIntValue9 > ((Number) lower6).intValue()) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        range = range2;
                    }
                }
            }
        }
        return range;
    }

    private final CameraManager getMCameraManager() {
        return (CameraManager) this.mCameraManager.getValue();
    }

    private final Rect getZoomRect(CameraCharacteristics cameraCharacteristics, float zoomLevel, float maxDigitalZoom) {
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if (rect == null) {
            return null;
        }
        int iWidth = rect.width() - ((int) (rect.width() / maxDigitalZoom));
        int iHeight = rect.height() - ((int) (rect.height() / maxDigitalZoom));
        float f10 = iWidth;
        float f11 = 1;
        float f12 = zoomLevel - f11;
        float f13 = maxDigitalZoom - f11;
        int i10 = (int) (((f10 * f12) / f13) / 2.0f);
        int i11 = (int) (((iHeight * f12) / f13) / 2.0f);
        return new Rect(i10, i11, rect.width() - i10, rect.height() - i11);
    }

    private final void handleFocusMetering(int viewWidth, int viewHeight, float rawX, float rawY, int areaSize) {
        if (this.mCameraCaptureSession == null) {
            return;
        }
        if (!isMeteringAreaAFSupported()) {
            FULogger.e(TAG, "handleFocus not supported");
            return;
        }
        try {
            CameraCharacteristics cameraCharacteristics = getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? this.mFrontCameraCharacteristics : this.mBackCameraCharacteristics;
            l.c(cameraCharacteristics);
            Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            l.c(rect);
            int iHeight = (int) ((rawX / viewWidth) * rect.height());
            int iWidth = (int) ((rawY / viewHeight) * rect.width());
            if (getMCameraOrientation() == 90) {
                iHeight = rect.height() - iHeight;
            }
            int i10 = areaSize / 2;
            int i11 = areaSize / 2;
            int i12 = iWidth - i10;
            int i13 = iHeight - i11;
            MeteringRectangle meteringRectangle = new MeteringRectangle(i12 < 0 ? 0 : i12, i13 < 0 ? 0 : i13, i10 * 2, i11 * 2, 999);
            CameraCaptureSession cameraCaptureSession = this.mCameraCaptureSession;
            l.c(cameraCaptureSession);
            cameraCaptureSession.stopRepeating();
            CaptureRequest.Builder builder = this.mCaptureRequestBuilder;
            l.c(builder);
            CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
            builder.set(key, 0);
            CaptureRequest.Builder builder2 = this.mCaptureRequestBuilder;
            l.c(builder2);
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_MODE;
            builder2.set(key2, 0);
            MeteringRectangle[] meteringRectangleArr = {meteringRectangle};
            CaptureRequest.Builder builder3 = this.mCaptureRequestBuilder;
            l.c(builder3);
            builder3.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
            CaptureRequest.Builder builder4 = this.mCaptureRequestBuilder;
            l.c(builder4);
            builder4.set(key2, 1);
            CaptureRequest.Builder builder5 = this.mCaptureRequestBuilder;
            l.c(builder5);
            builder5.set(key, 1);
            CameraCaptureSession cameraCaptureSession2 = this.mCameraCaptureSession;
            l.c(cameraCaptureSession2);
            CaptureRequest.Builder builder6 = this.mCaptureRequestBuilder;
            l.c(builder6);
            cameraCaptureSession2.setRepeatingRequest(builder6.build(), this.mCaptureCallback, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final boolean isMeteringAreaAFSupported() {
        CameraCharacteristics cameraCharacteristics = getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? this.mFrontCameraCharacteristics : this.mBackCameraCharacteristics;
        Integer num = cameraCharacteristics != null ? (Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF) : null;
        return num != null && num.intValue() >= 1;
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void changeResolution(int cameraWidth, int cameraHeight) throws CameraAccessException {
        closeCamera();
        this.mYuvDataBufferArray = null;
        setMCameraWidth(cameraWidth);
        setMCameraHeight(cameraHeight);
        openCamera();
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void closeCamera() {
        setMIsNeedStopPreviewing(true);
        CameraCaptureSession cameraCaptureSession = this.mCameraCaptureSession;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
        }
        this.mCameraCaptureSession = null;
        CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice != null) {
            cameraDevice.close();
        }
        this.mCameraDevice = null;
        ImageReader imageReader = this.mImageReader;
        if (imageReader != null) {
            imageReader.close();
        }
        this.mImageReader = null;
        SurfaceTexture mSurfaceTexture = getMSurfaceTexture();
        if (mSurfaceTexture != null) {
            mSurfaceTexture.release();
        }
        setMSurfaceTexture(null);
        setMIsPreviewing(false);
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public float getExposureCompensation() {
        int iIntValue;
        int iIntValue2;
        Integer num;
        try {
            CameraCharacteristics cameraCharacteristics = getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? this.mFrontCameraCharacteristics : this.mBackCameraCharacteristics;
            l.c(cameraCharacteristics);
            Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            if (range != null) {
                Object lower = range.getLower();
                l.e(lower, "range.lower");
                iIntValue = ((Number) lower).intValue();
                Object upper = range.getUpper();
                l.e(upper, "range.upper");
                iIntValue2 = ((Number) upper).intValue();
            } else {
                iIntValue = -1;
                iIntValue2 = 1;
            }
            CaptureRequest.Builder builder = this.mCaptureRequestBuilder;
            if (builder == null || (num = (Integer) builder.get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION)) == null) {
                num = 0;
            }
            return (num.intValue() - iIntValue) / (iIntValue2 - iIntValue);
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public final CameraCaptureSession.CaptureCallback getMCaptureCallback() {
        return this.mCaptureCallback;
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void handleFocus(int viewWidth, int viewHeight, float rawX, float rawY, int areaSize) {
        if (this.mCameraDevice == null) {
            FULogger.e(TAG, "handleFocus failed, mCamera is null");
        } else {
            handleFocusMetering(viewWidth, viewHeight, rawX, rawY, areaSize);
        }
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void initCameraInfo() throws CameraAccessException {
        Integer num;
        Integer num2;
        String[] cameraIdList = getMCameraManager().getCameraIdList();
        l.e(cameraIdList, "mCameraManager.cameraIdList");
        if (cameraIdList.length == 0) {
            FULogger.e(TAG, "initCameraInfo failed, no camera support");
            return;
        }
        for (String str : cameraIdList) {
            if (l.a(str, String.valueOf(getMFrontCameraId()))) {
                this.mFrontCameraCharacteristics = getMCameraManager().getCameraCharacteristics(str);
                CameraCharacteristics cameraCharacteristics = this.mFrontCameraCharacteristics;
                if (cameraCharacteristics != null && (num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)) != null) {
                    setMFrontCameraOrientation(num2.intValue());
                }
            } else if (l.a(str, String.valueOf(getMBackCameraId()))) {
                this.mBackCameraCharacteristics = getMCameraManager().getCameraCharacteristics(str);
                CameraCharacteristics cameraCharacteristics2 = this.mBackCameraCharacteristics;
                if (cameraCharacteristics2 != null && (num = (Integer) cameraCharacteristics2.get(CameraCharacteristics.SENSOR_ORIENTATION)) != null) {
                    setMBackCameraOrientation(num.intValue());
                }
            }
        }
        setMCameraOrientation(getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? getMFrontCameraOrientation() : getMBackCameraOrientation());
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void openCamera() throws CameraAccessException {
        if (this.mCameraDevice != null) {
            FULogger.e(TAG, "openCamera failed, mCameraDevice is not null");
            return;
        }
        int mFrontCameraId = getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? getMFrontCameraId() : getMBackCameraId();
        CameraCharacteristics cameraCharacteristics = getMCameraManager().getCameraCharacteristics(String.valueOf(mFrontCameraId));
        l.e(cameraCharacteristics, "mCameraManager.getCamera…tics(cameraId.toString())");
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap != null) {
            Size[] outputSizes = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            l.e(outputSizes, "outputSizes");
            Size sizeChooseOptimalSize = chooseOptimalSize(outputSizes, getMCameraWidth(), getMCameraHeight(), this.mMaxWidth, this.mMaxHeight, new Size(getMCameraWidth(), getMCameraHeight()));
            setMCameraWidth(sizeChooseOptimalSize.getWidth());
            setMCameraHeight(sizeChooseOptimalSize.getHeight());
        }
        byte[][] bArr = new byte[3][];
        for (int i10 = 0; i10 < 3; i10++) {
            bArr[i10] = new byte[(ImageFormat.getBitsPerPixel(35) * (getMCameraHeight() * getMCameraWidth())) / 8];
        }
        this.mYuvDataBufferArray = bArr;
        this.mImageReader = ImageReader.newInstance(getMCameraWidth(), getMCameraHeight(), 35, 3);
        ImageReader imageReader = this.mImageReader;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(this.mOnImageAvailableListener, this.mCameraHandler);
        }
        if (ContextCompat.checkSelfPermission(FURenderConstants.getApplication(), "android.permission.CAMERA") != 0) {
            FULogger.e(TAG, "openCamera failed , checkSelfPermission PERMISSION_GRANTED");
        } else {
            getMCameraManager().openCamera(String.valueOf(mFrontCameraId), this.mStateCallback, this.mCameraHandler);
        }
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void release() {
        super.release();
        Handler handler = this.mCameraHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(0);
        }
        this.mCameraHandler = null;
        HandlerThread handlerThread = this.mCameraHandlerThread;
        if (handlerThread != null) {
            handlerThread.interrupt();
        }
        this.mCameraHandlerThread = null;
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void setExposureCompensation(float value) {
        if (this.mCameraCaptureSession == null) {
            FULogger.e(TAG, "setExposureCompensation failed, mCameraCaptureSession is null");
            return;
        }
        try {
            CameraCharacteristics cameraCharacteristics = getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? this.mFrontCameraCharacteristics : this.mBackCameraCharacteristics;
            l.c(cameraCharacteristics);
            Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            if (range != null) {
                Integer min = (Integer) range.getLower();
                int iIntValue = ((Integer) range.getUpper()).intValue();
                l.e(min, "min");
                int iIntValue2 = (int) ((value * (iIntValue - min.intValue())) + min.intValue());
                CaptureRequest.Builder builder = this.mCaptureRequestBuilder;
                l.c(builder);
                builder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(iIntValue2));
                CameraCaptureSession cameraCaptureSession = this.mCameraCaptureSession;
                l.c(cameraCaptureSession);
                CaptureRequest.Builder builder2 = this.mCaptureRequestBuilder;
                l.c(builder2);
                cameraCaptureSession.setRepeatingRequest(builder2.build(), this.mCaptureCallback, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void setZoomRatio(float zoomRatio) throws CameraAccessException {
        Float f10;
        CameraCharacteristics cameraCharacteristics = getMCameraFacing() == FUCameraFacingEnum.CAMERA_FRONT ? this.mFrontCameraCharacteristics : this.mBackCameraCharacteristics;
        if (cameraCharacteristics == null || (f10 = (Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)) == null) {
            return;
        }
        float fFloatValue = f10.floatValue();
        if (zoomRatio < 1.0f) {
            zoomRatio = 1.0f;
        } else if (zoomRatio > fFloatValue) {
            zoomRatio = fFloatValue;
        }
        Rect zoomRect = getZoomRect(cameraCharacteristics, zoomRatio, fFloatValue);
        if (zoomRect != null) {
            CaptureRequest.Builder builder = this.mCaptureRequestBuilder;
            if (builder != null) {
                builder.set(CaptureRequest.SCALER_CROP_REGION, zoomRect);
            }
            CameraCaptureSession cameraCaptureSession = this.mCameraCaptureSession;
            l.c(cameraCaptureSession);
            CaptureRequest.Builder builder2 = this.mCaptureRequestBuilder;
            l.c(builder2);
            cameraCaptureSession.setRepeatingRequest(builder2.build(), this.mCaptureCallback, null);
        }
    }

    @Override // com.faceunity.core.camera.base.FUAbstractCamera
    public void startPreview() {
        if (getMCameraTexId() == 0 || this.mCameraDevice == null || getMIsPreviewing()) {
            FULogger.e(TAG, "startPreview failed,  mCameraTexId:" + getMCameraTexId() + "   mCamera:" + this.mCameraDevice + "  mIsPreviewing:" + getMIsPreviewing());
            return;
        }
        try {
            setMSurfaceTexture(new SurfaceTexture(getMCameraTexId()));
            SurfaceTexture mSurfaceTexture = getMSurfaceTexture();
            if (mSurfaceTexture != null) {
                mSurfaceTexture.setDefaultBufferSize(getMCameraWidth(), getMCameraHeight());
            }
            Range<Integer> bestRange = getBestRange(getMCameraFacing(), getMIsHighestRate());
            CameraDevice cameraDevice = this.mCameraDevice;
            l.c(cameraDevice);
            CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
            l.e(builderCreateCaptureRequest, "mCameraDevice!!.createCa…aDevice.TEMPLATE_PREVIEW)");
            if (bestRange != null) {
                builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, bestRange);
            }
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 3);
            builderCreateCaptureRequest.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            Surface surface = new Surface(getMSurfaceTexture());
            builderCreateCaptureRequest.addTarget(surface);
            ImageReader imageReader = this.mImageReader;
            l.c(imageReader);
            Surface surface2 = imageReader.getSurface();
            builderCreateCaptureRequest.addTarget(surface2);
            this.mCaptureRequestBuilder = builderCreateCaptureRequest;
            CameraDevice cameraDevice2 = this.mCameraDevice;
            l.c(cameraDevice2);
            cameraDevice2.createCaptureSession(m.x(surface2, surface), this.mCameraCaptureSessionStateCallback, null);
            setMIsPreviewing(true);
            setMIsNeedStopPreviewing(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
