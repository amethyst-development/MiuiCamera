package com.android.camera.module.pano;

import A.C0591m;
import A.C0594m2;
import A.C0611q;
import A.C0644w3;
import A.E1;
import A.N2;
import A.Q;
import A.R2;
import A.RunnableC0556f;
import A.RunnableC0616r0;
import A.S;
import A.W3;
import A.X;
import A3.H2;
import A3.T1;
import E2.p;
import Ge.a;
import Jg.i;
import P5.AbstractC0984a;
import P5.G;
import P5.H;
import S3.g;
import V3.H0;
import V3.O0;
import V3.Z0;
import V3.e1;
import Xb.t;
import android.app.Application;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.media.Image;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import b3.C1341a;
import c1.o;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.capture.f;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.s;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera.panorama.AttachHelper;
import com.android.camera.panorama.Camera2Image;
import com.android.camera.panorama.CaptureImage;
import com.android.camera.panorama.MorphoPanoramaGP3;
import com.android.camera.panorama.MorphoSensorFusion;
import com.android.camera.panorama.PanoramaGP3ImageFormat;
import com.android.camera.panorama.PositionDetector;
import com.android.camera.panorama.SensorFusion;
import com.android.camera.panorama.SensorInfoManager;
import com.android.camera.panorama.direction.DirectionFunction;
import com.android.camera.panorama.direction.DownDirectionFunction;
import com.android.camera.panorama.direction.LeftDirectionFunction;
import com.android.camera.panorama.direction.RightDirectionFunction;
import com.android.camera.panorama.direction.UpDirectionFunction;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import f8.C2346a;
import f8.C2347b;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import l4.C;
import l4.C2877d;
import l4.k;
import org.apache.poi.hssf.record.BOFRecord;
import s0.C3294f;
import s3.C3305a;
import s3.InterfaceC3306b;
import v3.C3470n;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class PanoramaModule extends PanoramaModuleBase {
    private static final long MIN_SHOOTING_TIME = 600;
    private static final String TAG = "PanoramaModule";
    private volatile boolean mCanSavePanorama;
    private boolean mCaptureDirectionDecided;
    private c mDecideDirectionAttach;
    private int mDirection;
    private DirectionFunction mDirectionFunction;
    private volatile Bitmap mDispPreviewImage;
    private Canvas mDispPreviewImageCanvas;
    private Paint mDispPreviewImagePaint;
    private String mImageFormat;
    private Location mLocation;
    private int mMaxHeight;
    private int mMaxWidth;
    private MorphoPanoramaGP3 mMorphoPanoramaGP3;
    private final b mPanoState;
    private e mPreviewAttach;
    private volatile Bitmap mPreviewImage;
    private long mShootingStartTime;
    private String mShutterEndTime;
    private String mShutterStartTime;
    private long mTimeTaken;

    public class a implements AbstractC0984a.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FlowableEmitter f15673a;
        public final /* synthetic */ AtomicReference b;

        public a(AtomicReference atomicReference, FlowableEmitter flowableEmitter) {
            this.f15673a = flowableEmitter;
            this.b = atomicReference;
        }

        @Override // P5.AbstractC0984a.i
        public final void onPictureTakenFinished(boolean z4, long j10, int i10) {
            LogK.i(PanoramaModule.TAG, "onPictureTakenFinished: success=" + z4 + ", captureStartTime=" + j10 + ", reason=0");
            this.f15673a.onComplete();
        }

        @Override // P5.AbstractC0984a.i
        public final boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
            FlowableEmitter flowableEmitter = this.f15673a;
            if (flowableEmitter.isCancelled()) {
                Log.v(PanoramaModule.TAG, "onPictureTakenImageConsumed: flow cancelled");
                image.close();
                return true;
            }
            LogK.v(PanoramaModule.TAG, "onPictureTakenImageConsumed: image=" + image);
            Image image2 = (Image) this.b.getAndSet(image);
            if (image2 == null) {
                flowableEmitter.onNext(Boolean.TRUE);
                return true;
            }
            image2.close();
            Log.v(PanoramaModule.TAG, "onPictureTakenImageConsumed: last image dropped");
            return true;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile d f15674a;

        @JacocoForceIgnore
        public final boolean a(d dVar) {
            int iOrdinal = dVar.ordinal();
            if (iOrdinal == 0) {
                return this.f15674a == d.f15678f;
            }
            if (iOrdinal == 1) {
                return this.f15674a == d.f15676a;
            }
            d dVar2 = d.b;
            if (iOrdinal == 2) {
                return this.f15674a == dVar2;
            }
            d dVar3 = d.f15677c;
            if (iOrdinal == 3) {
                return this.f15674a == dVar3;
            }
            d dVar4 = d.d;
            if (iOrdinal == 4) {
                return this.f15674a == dVar2 || this.f15674a == dVar3 || this.f15674a == dVar4;
            }
            if (iOrdinal != 5) {
                return false;
            }
            return this.f15674a == dVar2 || this.f15674a == dVar3 || this.f15674a == dVar4 || this.f15674a == d.e;
        }

        public final void b(d dVar) {
            if (this.f15674a != dVar) {
                synchronized (this) {
                    try {
                        if (a(dVar)) {
                            this.f15674a = dVar;
                            Log.i(PanoramaModule.TAG, "AtomicPanoState: pano state changed to " + this.f15674a.name(), new Object[0]);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    public class c extends AttachHelper {
        public c() {
        }

        public final int a() {
            return Math.max(1, (PanoramaModule.this.mMaxHeight / C3294f.f28100f) * 2);
        }

        public final int b() {
            boolean zJ = v.J(Global.getApplication());
            PanoramaModule panoramaModule = PanoramaModule.this;
            return Math.max(1, (panoramaModule.mMaxHeight / (zJ ? panoramaModule.mSmallPreviewHeightVertical : panoramaModule.mSmallPreviewHeight)) - 1);
        }

        @Override // com.android.camera.panorama.AttachHelper
        public final boolean handleAttachImage() {
            int direction;
            PanoramaModule panoramaModule = PanoramaModule.this;
            Log.v(PanoramaModule.TAG, "DecideDirectionAttach attach start");
            try {
                panoramaModule.setSensorFusionValue(this.srcImage);
                MorphoPanoramaGP3 morphoPanoramaGP3 = panoramaModule.mMorphoPanoramaGP3;
                ByteBuffer[] byteBufferArr = this.byteBuffer;
                ByteBuffer byteBuffer = byteBufferArr[0];
                ByteBuffer byteBuffer2 = byteBufferArr[1];
                ByteBuffer byteBuffer3 = byteBufferArr[2];
                int[] iArr = this.rowStride;
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = iArr[2];
                int[] iArr2 = this.pixelStride;
                int iAttach = morphoPanoramaGP3.attach(byteBuffer, byteBuffer2, byteBuffer3, i10, i11, i12, iArr2[0], iArr2[1], iArr2[2], null, null);
                if (iAttach != 0) {
                    Log.e(PanoramaModule.TAG, String.format(Locale.US, "DecideDirectionAttach attach error, resultCode: 0x%08X", Integer.valueOf(iAttach)), new Object[0]);
                    return false;
                }
                if (MorphoPanoramaGP3.checkPanoDirectionStatus(panoramaModule.mInitParam.direction) == 0) {
                    Log.e(PanoramaModule.TAG, "DecideDirectionAttach isUnDecideDirection", new Object[0]);
                    direction = panoramaModule.mMorphoPanoramaGP3.getDirection();
                    if (direction == panoramaModule.mInitParam.direction) {
                        return true;
                    }
                } else {
                    direction = panoramaModule.mInitParam.direction;
                }
                Log.d(PanoramaModule.TAG, "DecideDirectionAttach getDirection = " + direction, new Object[0]);
                int[] iArr3 = new int[2];
                int outputImageSize = panoramaModule.mMorphoPanoramaGP3.getOutputImageSize(iArr3);
                if (outputImageSize != 0) {
                    Log.e(PanoramaModule.TAG, String.format(Locale.US, "getOutputImageSize error ret:0x%08X", Integer.valueOf(outputImageSize)), new Object[0]);
                    return false;
                }
                panoramaModule.mMaxWidth = iArr3[0];
                panoramaModule.mMaxHeight = iArr3[1];
                Log.d(PanoramaModule.TAG, "DecideDirectionAttach mMaxWidth = " + panoramaModule.mMaxWidth + ", mMaxHeight = " + panoramaModule.mMaxHeight, new Object[0]);
                closeSrc();
                panoramaModule.mDirection = direction;
                Size size = panoramaModule.mThumbnailViewSize;
                int i13 = panoramaModule.mInitParam.output_rotation;
                if (i13 == 90 || i13 == 270) {
                    if (direction == 3) {
                        Log.i(PanoramaModule.TAG, "direction : VERTICAL_UP", new Object[0]);
                        float fB = b();
                        if (panoramaModule.mCameraOrientation == 90) {
                            panoramaModule.mDirectionFunction = new RightDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fB, panoramaModule.mInitParam.output_rotation);
                        } else {
                            panoramaModule.mDirectionFunction = new LeftDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fB, panoramaModule.mInitParam.output_rotation);
                        }
                    } else if (direction == 4) {
                        Log.i(PanoramaModule.TAG, "direction : VERTICAL_DOWN", new Object[0]);
                        float fB2 = b();
                        if (panoramaModule.mCameraOrientation == 90) {
                            panoramaModule.mDirectionFunction = new LeftDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fB2, panoramaModule.mInitParam.output_rotation);
                        } else {
                            panoramaModule.mDirectionFunction = new RightDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fB2, panoramaModule.mInitParam.output_rotation);
                        }
                    } else if (direction == 5) {
                        Log.i(PanoramaModule.TAG, "direction : HORIZONTAL_LEFT " + panoramaModule.mCameraOrientation, new Object[0]);
                        float fB3 = (float) b();
                        if (panoramaModule.mCameraOrientation == 90) {
                            panoramaModule.mDirectionFunction = new UpDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, panoramaModule.mPictureHeight / size.getWidth(), panoramaModule.mInitParam.output_rotation);
                        } else {
                            panoramaModule.mDirectionFunction = new DownDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fB3, panoramaModule.mInitParam.output_rotation);
                        }
                    } else if (direction == 6) {
                        Log.i(PanoramaModule.TAG, "direction : DIRECTION_HORIZONTAL_RIGHT " + panoramaModule.mCameraOrientation, new Object[0]);
                        float fB4 = (float) b();
                        if (panoramaModule.mCameraOrientation == 90) {
                            panoramaModule.mDirectionFunction = new DownDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, panoramaModule.mPictureHeight / size.getWidth(), panoramaModule.mInitParam.output_rotation);
                        } else {
                            panoramaModule.mDirectionFunction = new UpDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fB4, panoramaModule.mInitParam.output_rotation);
                        }
                    }
                } else if (direction == 3) {
                    Log.i(PanoramaModule.TAG, "direction : VERTICAL_UP", new Object[0]);
                    float fA = a();
                    if (panoramaModule.mCameraOrientation == 90) {
                        panoramaModule.mDirectionFunction = new UpDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fA, panoramaModule.mInitParam.output_rotation);
                    } else {
                        panoramaModule.mDirectionFunction = new DownDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fA, panoramaModule.mInitParam.output_rotation);
                    }
                } else if (direction == 4) {
                    Log.i(PanoramaModule.TAG, "direction : VERTICAL_DOWN", new Object[0]);
                    float fA2 = a();
                    if (panoramaModule.mCameraOrientation == 90) {
                        panoramaModule.mDirectionFunction = new DownDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fA2, panoramaModule.mInitParam.output_rotation);
                    } else {
                        panoramaModule.mDirectionFunction = new UpDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fA2, panoramaModule.mInitParam.output_rotation);
                    }
                } else if (direction == 5) {
                    Log.i(PanoramaModule.TAG, "direction : HORIZONTAL_LEFT " + panoramaModule.mCameraOrientation, new Object[0]);
                    float fA3 = (float) a();
                    if (panoramaModule.mCameraOrientation == 90) {
                        panoramaModule.mDirectionFunction = new LeftDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, panoramaModule.mPictureHeight / size.getWidth(), panoramaModule.mInitParam.output_rotation);
                    } else {
                        panoramaModule.mDirectionFunction = new RightDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fA3, panoramaModule.mInitParam.output_rotation);
                    }
                } else if (direction == 6) {
                    Log.i(PanoramaModule.TAG, "direction : DIRECTION_HORIZONTAL_RIGHT " + panoramaModule.mCameraOrientation, new Object[0]);
                    float fA4 = (float) a();
                    if (panoramaModule.mCameraOrientation == 90) {
                        panoramaModule.mDirectionFunction = new RightDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, panoramaModule.mPictureHeight / size.getWidth(), panoramaModule.mInitParam.output_rotation);
                    } else {
                        panoramaModule.mDirectionFunction = new LeftDirectionFunction(panoramaModule.mPictureWidth, panoramaModule.mPictureHeight, panoramaModule.mMaxWidth, panoramaModule.mMaxHeight, fA4, panoramaModule.mInitParam.output_rotation);
                    }
                }
                if (panoramaModule.mDirectionFunction.enabled()) {
                    panoramaModule.mPanoState.b(d.d);
                }
                Log.v(PanoramaModule.TAG, "DecideDirectionAttach attach end");
                return true;
            } finally {
                closeSrc();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f15676a;
        public static final d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f15677c;
        public static final d d;
        public static final d e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f15678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ d[] f15679g;

        static {
            d dVar = new d("PREVIEW", 0);
            f15676a = dVar;
            d dVar2 = new d("INIT", 1);
            b = dVar2;
            d dVar3 = new d("DECIDE_DIR", 2);
            f15677c = dVar3;
            d dVar4 = new d("SHOOTING", 3);
            d = dVar4;
            d dVar5 = new d("WAITING_STOP", 4);
            e = dVar5;
            d dVar6 = new d("STOP", 5);
            f15678f = dVar6;
            f15679g = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f15679g.clone();
        }
    }

    public class e extends AttachHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15680a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PositionDetector f15681c;
        public final int d;

        public e() {
            if (PanoramaModule.this.mInitParam.output_rotation % 180 == 90) {
                this.f15680a = PanoramaModule.this.mThumbnailViewSize.getWidth();
                this.b = PanoramaModule.this.mThumbnailViewSize.getHeight();
            } else {
                this.f15680a = PanoramaModule.this.mThumbnailViewSize.getHeight();
                this.b = PanoramaModule.this.mThumbnailViewSize.getWidth();
            }
            Log.d(PanoramaModule.TAG, "PreviewAttach mPreviewImgWidth = " + this.f15680a + ", mPreviewImgHeight = " + this.b, new Object[0]);
            int previewImage = PanoramaModule.this.mMorphoPanoramaGP3.setPreviewImage(this.f15680a, this.b);
            if (previewImage != 0) {
                Log.e(PanoramaModule.TAG, String.format(Locale.US, "PreviewAttach setPreviewImage error ret:0x%08X", Integer.valueOf(previewImage)), new Object[0]);
            }
            H0 h02 = (H0) g.a.f8386a.c(H0.class);
            if (h02 != null) {
                this.f15681c = new PositionDetector(PanoramaModule.this.mInitParam, h02.zc(), PanoramaModule.this.mPictureWidth, PanoramaModule.this.mDirectionFunction.getDirection(), PanoramaModule.this.mMaxWidth, PanoramaModule.this.mMaxHeight);
                PanoramaModule.this.mRoundDetector.setStartPosition(PanoramaModule.this.mInitParam.output_rotation, 1, PanoramaModule.this.mViewAngleH, PanoramaModule.this.mViewAngleV, false);
                Bitmap bitmap = PanoramaModule.this.mPreviewImage;
                int i10 = this.b;
                int i11 = this.f15680a;
                if (bitmap != null && (PanoramaModule.this.mPreviewImage.getWidth() != i11 || PanoramaModule.this.mPreviewImage.getHeight() != i10)) {
                    PanoramaModule.this.mPreviewImage.recycle();
                    PanoramaModule.this.mPreviewImage = null;
                }
                if (PanoramaModule.this.mDispPreviewImage != null && (PanoramaModule.this.mDispPreviewImage.getWidth() != PanoramaModule.this.mThumbnailViewSize.getWidth() || PanoramaModule.this.mDispPreviewImage.getHeight() != PanoramaModule.this.mThumbnailViewSize.getHeight())) {
                    PanoramaModule.this.mDispPreviewImage.recycle();
                    PanoramaModule.this.mDispPreviewImage = null;
                }
                if (PanoramaModule.this.mPreviewImage == null) {
                    PanoramaModule.this.mPreviewImage = Bitmap.createBitmap(i11, i10, Bitmap.Config.ARGB_8888);
                }
                if (PanoramaModule.this.mDispPreviewImage == null) {
                    PanoramaModule.this.mDispPreviewImage = Bitmap.createBitmap(PanoramaModule.this.mThumbnailViewSize.getWidth(), PanoramaModule.this.mThumbnailViewSize.getHeight(), Bitmap.Config.ARGB_8888);
                    this.d = ((PanoramaModule.this.mDispPreviewImage.getWidth() * PanoramaModule.this.mPictureWidth) / PanoramaModule.this.mPictureHeight) / 2;
                    Log.d(PanoramaModule.TAG, "allocateDisplayBuffers: mDispPreviewImage %s x %s mPicture %s x %s mAttachPosOffsetY %s", Integer.valueOf(PanoramaModule.this.mDispPreviewImage.getWidth()), Integer.valueOf(PanoramaModule.this.mDispPreviewImage.getHeight()), Integer.valueOf(PanoramaModule.this.mPictureWidth), Integer.valueOf(PanoramaModule.this.mPictureHeight), Integer.valueOf(this.d));
                    PanoramaModule.this.mDispPreviewImageCanvas = new Canvas(PanoramaModule.this.mDispPreviewImage);
                    PanoramaModule.this.mDispPreviewImagePaint = new Paint();
                    PanoramaModule.this.mDispPreviewImagePaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                }
            }
        }

        public final void a() {
            Rect rect;
            PanoramaModule panoramaModule = PanoramaModule.this;
            int iUpdatePreviewImage = panoramaModule.mMorphoPanoramaGP3.updatePreviewImage(panoramaModule.mPreviewImage);
            if (iUpdatePreviewImage != 0) {
                Log.e(PanoramaModule.TAG, C0644w3.i("updatePreviewImage: error ret=", iUpdatePreviewImage), new Object[0]);
                return;
            }
            if (panoramaModule.mPreviewImage == null) {
                Log.w(PanoramaModule.TAG, "updatePreviewImage: mPreviewImage is null", new Object[0]);
                return;
            }
            int width = panoramaModule.mDispPreviewImage.getWidth();
            int height = panoramaModule.mDispPreviewImage.getHeight();
            int width2 = panoramaModule.mDispPreviewImage.getWidth();
            int height2 = panoramaModule.mDispPreviewImage.getHeight();
            int i10 = 180;
            if ((panoramaModule.mPreviewImage.getWidth() <= panoramaModule.mPreviewImage.getHeight() || width2 <= height2) && (panoramaModule.mPreviewImage.getWidth() >= panoramaModule.mPreviewImage.getHeight() || width2 >= height2)) {
                i10 = (MorphoPanoramaGP3.checkPanoDirectionStatus(panoramaModule.mInitParam.direction) == 1 && panoramaModule.mInitParam.output_rotation == 180) ? 270 : 90;
            } else if (MorphoPanoramaGP3.checkPanoDirectionStatus(panoramaModule.mInitParam.direction) != 1 || panoramaModule.mInitParam.output_rotation != 270) {
                i10 = 0;
            }
            Bitmap bitmapCreateBitmap = panoramaModule.mPreviewImage;
            if (i10 != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(i10);
                bitmapCreateBitmap = Bitmap.createBitmap(panoramaModule.mPreviewImage, 0, 0, panoramaModule.mPreviewImage.getWidth(), panoramaModule.mPreviewImage.getHeight(), matrix, true);
            }
            Rect rect2 = new Rect(0, 0, width, height);
            if (width > height) {
                int width3 = bitmapCreateBitmap.getWidth();
                int i11 = (int) (width3 / (width / height));
                int height3 = (i11 - bitmapCreateBitmap.getHeight()) / 2;
                rect = new Rect(0, height3, width3, i11 + height3);
            } else {
                int height4 = bitmapCreateBitmap.getHeight();
                rect = new Rect(0, 0, (int) (height4 * (width / height)), height4);
            }
            panoramaModule.mDispPreviewImageCanvas.drawBitmap(bitmapCreateBitmap, rect, rect2, panoramaModule.mDispPreviewImagePaint);
            Log.d(PanoramaModule.TAG, "updatePreviewImage: src " + rect + ", dst = " + rect2, new Object[0]);
        }

        @Override // com.android.camera.panorama.AttachHelper
        public final boolean handleAttachImage() {
            String str;
            PanoramaModule panoramaModule = PanoramaModule.this;
            Log.v(PanoramaModule.TAG, "PreviewAttach attach start");
            try {
                panoramaModule.setSensorFusionValue(this.srcImage);
                double[] dArr = new double[2];
                int[] iArr = new int[1];
                MorphoPanoramaGP3 morphoPanoramaGP3 = panoramaModule.mMorphoPanoramaGP3;
                ByteBuffer[] byteBufferArr = this.byteBuffer;
                ByteBuffer byteBuffer = byteBufferArr[0];
                ByteBuffer byteBuffer2 = byteBufferArr[1];
                ByteBuffer byteBuffer3 = byteBufferArr[2];
                int[] iArr2 = this.rowStride;
                int i10 = iArr2[0];
                int i11 = iArr2[1];
                int i12 = iArr2[2];
                int[] iArr3 = this.pixelStride;
                morphoPanoramaGP3.attach(byteBuffer, byteBuffer2, byteBuffer3, i10, i11, i12, iArr3[0], iArr3[1], iArr3[2], dArr, iArr);
                Log.d(PanoramaModule.TAG, "PreviewAttach status=0x%08X", Integer.valueOf(iArr[0]));
                int i13 = iArr[0];
                int[] iArr4 = {2048, 4096};
                int i14 = 0;
                while (true) {
                    if (i14 >= 2) {
                        str = (i13 & 1024) != 0 ? "stop_capture_reverse" : null;
                    } else {
                        if ((iArr4[i14] & i13) != 0) {
                            str = "stop_capture_out_of_range";
                            break;
                        }
                        i14++;
                    }
                }
                if (str != null) {
                    panoramaModule.mMistatsStopMode = str;
                    Log.d(PanoramaModule.TAG, "PreviewAttach exit. (error attach status)", new Object[0]);
                    closeSrc();
                    return false;
                }
                panoramaModule.mCanSavePanorama = true;
                a();
                Log.v(PanoramaModule.TAG, "mCenter = " + dArr[0] + ", " + dArr[1]);
                ((BaseModule) panoramaModule).mHandler.post(new RunnableC0556f(this, 18));
                boolean z4 = false;
                int iDetect = this.f15681c.detect(dArr[0], dArr[1]);
                C0594m2.k(iDetect, "checkAttachEnd: detectResult=", PanoramaModule.TAG);
                if (iDetect == 1) {
                    z4 = true;
                } else {
                    ((BaseModule) PanoramaModule.this).mHandler.post(new M2.a(this, iDetect, 4));
                }
                if (!z4) {
                    closeSrc();
                    Log.v(PanoramaModule.TAG, "PreviewAttach attach end");
                    return true;
                }
                panoramaModule.mMistatsStopMode = "stop_capture_complete";
                Log.d(PanoramaModule.TAG, "PreviewAttach exit. (attach completed)", new Object[0]);
                closeSrc();
                return false;
            } catch (Throwable th2) {
                closeSrc();
                throw th2;
            }
        }
    }

    public PanoramaModule() {
        d dVar = d.f15676a;
        b bVar = new b();
        bVar.f15674a = dVar;
        this.mPanoState = bVar;
        this.mImageFormat = PanoramaGP3ImageFormat.YVU420_SEMIPLANAR;
        this.mDecideDirectionAttach = null;
        this.mPreviewAttach = null;
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v2, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void addImageAsApplication(Uri uri, String str, String str2, int i10, int i11) {
        C2347b c2347b;
        boolean z4;
        String str3;
        int i12;
        Object obj;
        Uri uriA;
        int i13;
        Object obj2;
        File file;
        Location locationC = q3.b.j().f27599a.c();
        if (uri != null) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = Global.getApplication().getContentResolver().openFileDescriptor(uri, "w");
                try {
                    FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                    long j10 = this.mTimeTaken;
                    int i14 = this.mModuleIndex;
                    boolean z7 = C3593b.f29847h;
                    byte[] bArrK = C3593b.C0436b.f29857a.W0() ? i.k() : null;
                    Long l8 = C2877d.b;
                    try {
                        Charset charset = C2346a.f22044a;
                        try {
                            c2347b = new C2347b(fileDescriptor);
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            c2347b = null;
                        }
                        C2877d.l(c2347b, locationC, j10, i14, bArrK);
                        c2347b.N();
                    } catch (Exception e4) {
                        Log.e("ExifToolBuild", "writeExifByFd error ", e4);
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } finally {
                }
            } catch (Exception e7) {
                Log.e(TAG, "addImageAsApplication: failed, filePath " + str, e7);
            }
        } else {
            long j11 = this.mTimeTaken;
            Long l10 = C2877d.b;
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str) || !H2.l(str) || new File(str).length() == 0) {
                Log.e("ExifToolBuild", Q.e("writeExifByFilePath: ", str, " does not exist or its content is empty"), new Object[0]);
            } else {
                try {
                    C2347b c2347b2 = new C2347b(str);
                    try {
                        C2877d.l(c2347b2, locationC, j11, -1, null);
                        c2347b2.N();
                    } catch (Exception e10) {
                        Log.w("ExifToolBuild", "writeExifByFilePath: failed to update exif info for ".concat(str), e10);
                    }
                } catch (IOException e11) {
                    Log.w("ExifToolBuild", "writeExifByFilePath: failed to extract exif from " + str, e11);
                }
            }
        }
        boolean z10 = locationC != null;
        int iB = r9.d.b();
        if (uri == null) {
            Application application = Global.getApplication();
            long j12 = this.mTimeTaken;
            Location location = this.mLocation;
            String str4 = C.f23450a;
            if (application == null || str == null) {
                z4 = z10;
                str3 = TAG;
                i13 = 0;
                obj2 = null;
                uriA = null;
                i12 = i13;
                obj = obj2;
            } else {
                try {
                    file = new File(str);
                } catch (Exception e12) {
                    Log.e("Storage", "Failed to open panorama file: " + e12.getMessage(), e12);
                    file = null;
                }
                if (file != null && file.exists()) {
                    String name = file.getName();
                    str3 = TAG;
                    i13 = 0;
                    z4 = z10;
                    obj2 = null;
                    uriA = C.m(application, name, name, j12, "image/jpeg", 0, str, file.length(), i10, i11, location, false, false, 0L);
                    C.y(iB, -1L, -1L, 0L, application, location, str, false, false);
                }
                i12 = i13;
                obj = obj2;
            }
        } else {
            z4 = z10;
            str3 = TAG;
            i12 = 0;
            obj = null;
            Application application2 = Global.getApplication();
            long j13 = this.mTimeTaken;
            Location location2 = this.mLocation;
            String str5 = C.f23450a;
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", str2);
            contentValues.put("_display_name", str2);
            contentValues.put("datetaken", Long.valueOf(j13));
            contentValues.put("orientation", (Integer) 0);
            contentValues.put("width", Integer.valueOf(i10));
            contentValues.put("height", Integer.valueOf(i11));
            contentValues.put("is_pending", (Integer) 0);
            if (location2 != null) {
                contentValues.put("latitude", Double.valueOf(location2.getLatitude()));
                contentValues.put("longitude", Double.valueOf(location2.getLongitude()));
            }
            int iUpdate = -1;
            try {
                iUpdate = application2.getContentResolver().update(uri, contentValues, null, null);
                application2.getContentResolver().notifyChange(uri, null);
                Log.d("Storage", "insert: title %s, orientation = %s, uri = %s", str2, 0, uri);
            } catch (Exception e13) {
                Log.e("Storage", S.h(e13, new StringBuilder("Failed to write MediaStore: ")), new Object[0]);
            }
            if (iUpdate != 0) {
                C.y(iB, -1L, -1L, 0L, application2, location2, str, false, false);
            }
            uriA = uri;
        }
        if (uriA == null) {
            Log.w(str3, N2.g("addImageAsApplication: insert MediaProvider failed, attempt to find uri by path, ", str), new Object[i12]);
            uriA = k.a(Global.getApplication(), str);
        }
        Log.d(str3, "addImageAsApplication: uri = " + uriA + ", path = " + str, new Object[i12]);
        boolean z11 = i12;
        trackGeneralInfo(false, null, z4, 0, Boolean.FALSE, this.mMistatsStopMode, null, null, null);
        v9.g gVar = new v9.g();
        gVar.f29235i = this.mTimeTaken;
        gVar.f29230a = 1;
        gVar.b = z11;
        gVar.f29231c = z11 ? 1 : 0;
        gVar.f29233g = null;
        gVar.f29238l = getModuleIndex();
        getCameraManager().x0();
        getCameraManager().h();
        gVar.f29239m = EffectController.q().l();
        trackPictureTaken(gVar);
        K k10 = this.mCallback;
        if (!isCreated() || k10 == null) {
            return;
        }
        this.mHandler.post(new RunnableC0616r0(k10, 21));
        if (uriA != null) {
            k10.Aa(uriA, z11, str2, z11);
            W3 w3E = W3.e(Global.getContext(), uriA);
            Global.getContext().sendBroadcast(new Intent("android.hardware.action.NEW_PICTURE", uriA));
            k10.ie(w3E, z11, z11);
            boolean z12 = C3593b.f29847h;
            C3593b.C0436b.f29857a.t0();
        }
    }

    @JacocoForceIgnore
    private void configEngine() {
        Log.d(TAG, "configEngine start", new Object[0]);
        int shrinkRatio = this.mMorphoPanoramaGP3.setShrinkRatio(this.mPanoramaSetting.getShrink_ratio());
        if (shrinkRatio != 0) {
            Log.e(TAG, String.format(Locale.US, "setShrinkRatio error ret:0x%08X", Integer.valueOf(shrinkRatio)), new Object[0]);
        }
        int useDeform = this.mMorphoPanoramaGP3.setUseDeform(this.mPanoramaSetting.isUse_deform());
        if (useDeform != 0) {
            Log.e(TAG, String.format(Locale.US, "setUseDeform error ret:0x%08X", Integer.valueOf(useDeform)), new Object[0]);
        }
        int zrotationCoeff = this.mMorphoPanoramaGP3.setZrotationCoeff(this.mPanoramaSetting.getZrotation_coeff());
        if (zrotationCoeff != 0) {
            Log.e(TAG, String.format(Locale.US, "setZrotationCoeff error ret:0x%08X", Integer.valueOf(zrotationCoeff)), new Object[0]);
        }
        int drawThreshold = this.mMorphoPanoramaGP3.setDrawThreshold(this.mPanoramaSetting.getDraw_threshold());
        if (drawThreshold != 0) {
            Log.e(TAG, String.format(Locale.US, "setDrawThreshold error ret:0x%08X", Integer.valueOf(drawThreshold)), new Object[0]);
        }
        int aovGain = this.mMorphoPanoramaGP3.setAovGain(this.mPanoramaSetting.getAov_gain());
        if (aovGain != 0) {
            Log.e(TAG, String.format(Locale.US, "setAovGain error ret:0x%08X", Integer.valueOf(aovGain)), new Object[0]);
        }
        int distortionCorrectionParam = this.mMorphoPanoramaGP3.setDistortionCorrectionParam(this.mPanoramaSetting.getDistortion_k1(), this.mPanoramaSetting.getDistortion_k2(), this.mPanoramaSetting.getDistortion_k3(), this.mPanoramaSetting.getDistortion_k4());
        if (distortionCorrectionParam != 0) {
            Log.e(TAG, String.format(Locale.US, "setDistortionCorrectionParam error ret:0x%08X", Integer.valueOf(distortionCorrectionParam)), new Object[0]);
        }
        int rotationRatio = this.mMorphoPanoramaGP3.setRotationRatio(this.mPanoramaSetting.getRotation_ratio());
        if (rotationRatio != 0) {
            Log.e(TAG, String.format(Locale.US, "setRotationRatio error ret:0x%08X", Integer.valueOf(rotationRatio)), new Object[0]);
        }
        int sensorUseMode = this.mMorphoPanoramaGP3.setSensorUseMode(0);
        if (sensorUseMode != 0) {
            Log.e(TAG, String.format(Locale.US, "setSensorUseMode error ret:0x%08X", Integer.valueOf(sensorUseMode)), new Object[0]);
        }
        int projectionMode = this.mMorphoPanoramaGP3.setProjectionMode(0);
        if (projectionMode != 0) {
            Log.e(TAG, String.format(Locale.US, "setProjectionMode error ret:0x%08X", Integer.valueOf(projectionMode)), new Object[0]);
        }
        int motionDetectionMode = this.mMorphoPanoramaGP3.setMotionDetectionMode(0);
        if (motionDetectionMode != 0) {
            Log.e(TAG, String.format(Locale.US, "setMotionDetectionMode error ret:0x%08X", Integer.valueOf(motionDetectionMode)), new Object[0]);
        }
        int i10 = this.mDirection;
        double d10 = 1.0d;
        if (i10 == 5 || i10 == 6) {
            double d11 = ((double) this.mPictureWidth) / ((double) this.mPictureHeight);
            if (d11 > 1.0d) {
                d11 = 1.0d / d11;
            }
            d10 = 1.0d * d11;
        }
        int reverseParam = this.mMorphoPanoramaGP3.setReverseParam(0.25d * d10, d10 * 0.5d);
        if (reverseParam != 0) {
            Log.e(TAG, String.format(Locale.US, "setReverseParam error ret:0x%08X", Integer.valueOf(reverseParam)), new Object[0]);
        }
        int usePackBuffer = this.mMorphoPanoramaGP3.setUsePackBuffer(false);
        if (usePackBuffer != 0) {
            Log.e(TAG, String.format(Locale.US, "setUsePackBuffer error ret:0x%08X", Integer.valueOf(usePackBuffer)), new Object[0]);
        }
        Log.d(TAG, "configEngine end", new Object[0]);
    }

    private static String createDateStringForAppSeg(long j10) {
        Date date = new Date(j10);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat.format(date);
    }

    private boolean createEngine(double d10) {
        if (this.mMorphoPanoramaGP3 != null) {
            Log.w(TAG, "createEngine: finish prior Engine", new Object[0]);
            finishEngine();
        }
        this.mMorphoPanoramaGP3 = new MorphoPanoramaGP3();
        if (PanoramaGP3ImageFormat.YUV420_PLANAR.equals(this.mImageFormat)) {
            MorphoPanoramaGP3.InitParam initParam = this.mInitParam;
            initParam.input_format = this.mImageFormat;
            initParam.output_format = PanoramaGP3ImageFormat.YUV420_SEMIPLANAR;
        } else {
            MorphoPanoramaGP3.InitParam initParam2 = this.mInitParam;
            String str = this.mImageFormat;
            initParam2.input_format = str;
            initParam2.output_format = str;
        }
        MorphoPanoramaGP3.InitParam initParam3 = this.mInitParam;
        initParam3.input_width = this.mPictureWidth;
        initParam3.input_height = this.mPictureHeight;
        initParam3.aovx = this.mViewAngleH;
        initParam3.aovy = this.mViewAngleV;
        initParam3.direction = ((Integer) H0.impl().map(new C0611q(19)).orElse(-1)).intValue();
        if (this.mInitParam.direction == -1) {
            Log.w(TAG, "createEngine: direction invalid", new Object[0]);
            return false;
        }
        int displayRotation = getDisplayRotation();
        InterfaceC3306b interfaceC3306b = this.mAppStateMgr;
        if (((C3305a) interfaceC3306b).f28147c == -1) {
            this.mInitParam.output_rotation = ((this.mCameraOrientation + displayRotation) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        } else {
            this.mInitParam.output_rotation = ((this.mCameraOrientation + ((C3305a) interfaceC3306b).f28147c) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        }
        String strF = j.f(166);
        Log.d(TAG, N2.g("lensType ", strF), new Object[0]);
        if ("wide".equals(strF)) {
            this.mInitParam.goal_angle = v.J(Global.getApplication()) ? this.mGoalAngleVertical : this.mGoalAngle;
        } else {
            this.mInitParam.goal_angle = ((double) this.mGoalAngle) * 0.6265d;
        }
        int i10 = this.mCameraOrientation;
        int rotation = this.mSensorFusion.setRotation(i10 != 90 ? i10 != 180 ? i10 != 270 ? 0 : 3 : 2 : 1);
        if (rotation != 0) {
            Log.e(TAG, String.format(Locale.US, "SensorFusion.setRotation error ret:0x%08X", Integer.valueOf(rotation)), new Object[0]);
        }
        LogK.v(TAG, "initializeEngine start " + this.mInitParam);
        this.mDirection = this.mInitParam.direction;
        int iCreateNativeOutputInfo = this.mMorphoPanoramaGP3.createNativeOutputInfo();
        if (iCreateNativeOutputInfo != 0) {
            Log.e(TAG, String.format(Locale.US, "createNativeOutputInfo error ret:0x%08X", Integer.valueOf(iCreateNativeOutputInfo)), new Object[0]);
        }
        int iInitialize = this.mMorphoPanoramaGP3.initialize(this.mInitParam, d10);
        if (iInitialize != 0) {
            Log.e(TAG, String.format(Locale.US, "initialize error ret:0x%08X", Integer.valueOf(iInitialize)), new Object[0]);
            return false;
        }
        LogK.v(TAG, "initializeEngine end " + MorphoPanoramaGP3.getVersion());
        return true;
    }

    private static String createNameString(long j10) {
        return DateFormat.format(Global.getContext().getString(R.string.g2q), j10).toString();
    }

    private void finishEngine() {
        if (this.mMorphoPanoramaGP3 != null) {
            Log.d(TAG, "finishEngine start", new Object[0]);
            this.mMorphoPanoramaGP3.deleteNativeOutputInfo();
            int iFinish = this.mMorphoPanoramaGP3.finish(true);
            if (iFinish != 0) {
                Log.e(TAG, String.format(Locale.US, "finish error ret:0x%08X", Integer.valueOf(iFinish)), new Object[0]);
            }
            Log.d(TAG, "finishEngine end", new Object[0]);
            this.mMorphoPanoramaGP3 = null;
        }
    }

    private int getQuality() {
        R2 r2R = h.r();
        int i10 = (r2R.f146a * 256) / 100;
        int iOrdinal = r2R.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? i10 : i10 + 2 : i10 + 8 : i10 + 23;
    }

    private void handleCaptureImage(Image image) {
        int iOrdinal = this.mPanoState.f15674a.ordinal();
        if (iOrdinal == 1) {
            if (initPanoShootingEngine(image)) {
                this.mPanoState.b(d.f15677c);
                return;
            } else {
                this.mMistatsStopMode = "stop_capture_un_expect";
                requestStopShooting();
                return;
            }
        }
        if (iOrdinal == 2) {
            if (this.mDecideDirectionAttach == null) {
                this.mDecideDirectionAttach = new c();
            }
            if (this.mDecideDirectionAttach.attach(new Camera2Image(image))) {
                return;
            }
            this.mMistatsStopMode = "stop_capture_un_expect";
            requestStopShooting();
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        if (this.mPreviewAttach == null) {
            this.mPreviewAttach = new e();
        }
        if (this.mPreviewAttach.attach(new Camera2Image(image))) {
            return;
        }
        requestStopShooting();
    }

    @JacocoForceIgnore
    private boolean initPanoShootingEngine(Image image) {
        float fMax = Math.max(this.mThumbnailViewSize.getWidth(), this.mThumbnailViewSize.getHeight()) / Math.min(this.mThumbnailViewSize.getWidth(), this.mThumbnailViewSize.getHeight());
        float f10 = this.mIsVertical ? 0.9f : 0.8f;
        this.mImageFormat = PanoramaGP3ImageFormat.getImageFormat(image);
        Log.d(TAG, "initPanoShootingEngine: ImageFormat=" + this.mImageFormat, new Object[0]);
        if (!createEngine(fMax * f10)) {
            this.mMorphoPanoramaGP3 = null;
            Log.e(TAG, "initPanoShootingEngine: failed", new Object[0]);
            return false;
        }
        int inputImageFormat = this.mMorphoPanoramaGP3.setInputImageFormat(this.mImageFormat);
        if (inputImageFormat != 0) {
            Log.e(TAG, C0644w3.i("initPanoShootingEngine: setInputImageFormat error resultCode:", inputImageFormat), new Object[0]);
        }
        this.mDirectionFunction = new DirectionFunction(this.mPictureWidth, this.mPictureHeight, 1, 1, 1.0f, 0);
        configEngine();
        int iStart = this.mMorphoPanoramaGP3.start(this.mPictureWidth, this.mPictureHeight);
        if (iStart != 0) {
            Log.e(TAG, C0644w3.i("initPanoShootingEngine: start error resultCode:", iStart), new Object[0]);
            return false;
        }
        Log.d(TAG, "initPanoShootingEngine: end", new Object[0]);
        return true;
    }

    private boolean isShootingTooShort() {
        return SystemClock.elapsedRealtime() - this.mShootingStartTime < MIN_SHOOTING_TIME;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isStopping() {
        return this.mPanoState.f15674a == d.f15678f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$launchShootingTask$1(AtomicReference atomicReference, FlowableEmitter flowableEmitter) throws Exception {
        startBurstRequest(atomicReference, flowableEmitter.serialize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$launchShootingTask$2(AtomicReference atomicReference) throws Exception {
        Image image = (Image) atomicReference.getAndSet(null);
        if (image != null) {
            image.close();
            Log.d(TAG, "launchShootingTask: image cleared", new Object[0]);
        }
        Log.d(TAG, "launchShootingTask: doFinally done", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$launchShootingTask$3(AtomicReference atomicReference, Boolean bool) throws Exception {
        Image image = (Image) atomicReference.getAndSet(null);
        if (image == null) {
            Log.e(TAG, "launchShootingTask: image lost", new Object[0]);
        } else {
            handleCaptureImage(image);
            image.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$launchShootingTask$4(Throwable th2) throws Exception {
        Log.e(TAG, X.j(th2, new StringBuilder("launchShootingTask: onError ")), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onSaveCompleted$8(e1 e1Var) {
        e1Var.showTopBar(true, new int[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStopShooting$6(boolean z4, O0 o02) {
        if (z4) {
            o02.B2(2);
        } else {
            o02.Ye();
        }
        if (this.mDispPreviewImage != null) {
            this.mDispPreviewImage.eraseColor(0);
        }
        if (this.mModuleStateMgr.w()) {
            resumePreview();
            o02.xg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestStopShooting$7() {
        stopShooting(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startShooting$0(O0 o02) {
        o02.le(this);
        LogK.v(TAG, "startShooting");
        this.mCanSavePanorama = false;
        this.mCaptureDirectionDecided = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mTimeTaken = jCurrentTimeMillis;
        this.mShutterStartTime = createDateStringForAppSeg(jCurrentTimeMillis);
        this.mShutterEndTime = "";
        this.mPanoState.b(d.b);
        launchShootingTask();
        keepScreenOnAwhile();
        o02.onStart();
        this.mShootingStartTime = SystemClock.elapsedRealtime();
        keepScreenOn();
        AutoLockManager.a().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$stopShooting$5(H0 h02) {
        Log.d(TAG, "stopShooting: setDisplayPreviewBitmap null", new Object[0]);
        h02.Ec(null);
    }

    private Disposable launchShootingTask() {
        final AtomicReference atomicReference = new AtomicReference(null);
        Flowable flowableCreate = Flowable.create(new com.android.camera.module.pano.a(0, this, atomicReference), BackpressureStrategy.LATEST);
        Scheduler scheduler = CameraSchedulers.sSDKScheduler;
        return flowableCreate.observeOn(scheduler, false, 1).doFinally(new Action() { // from class: com.android.camera.module.pano.b
            @Override // io.reactivex.functions.Action
            public final void run() throws Exception {
                PanoramaModule.lambda$launchShootingTask$2(atomicReference);
            }
        }).unsubscribeOn(scheduler).subscribe(new V2.g(this, atomicReference, 1), new C1341a(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSaveCompleted() {
        Log.d(TAG, "onSaveCompleted", new Object[0]);
        this.mPanoState.b(d.f15676a);
        e1.impl().ifPresent(new Vc.a(19));
        this.mDecideDirectionAttach = null;
        this.mPreviewAttach = null;
        K moduleCallback = getModuleCallback();
        AutoLockManager.a().b();
        if (this.mModuleStateMgr.isPaused()) {
            g.a.f8386a.d(Z0.class).ifPresent(new f(12));
            Log.w(TAG, "onSaveCompleted: panorama mode has been paused", new Object[0]);
        } else {
            if (moduleCallback != null) {
                moduleCallback.h7();
            }
            this.mHandler.removeCallbacksAndMessages(null);
            enableCameraControls(true);
        }
    }

    private void onStopShooting(boolean z4) {
        O0.impl().ifPresent(new T1(this, z4, 2));
    }

    @WorkerThread
    private void requestStopShooting() {
        if (isStopping()) {
            return;
        }
        this.mPanoState.b(d.e);
        this.mHandler.post(new E1(this, 21));
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean savePanoramaFile(Uri[] uriArr, String str, int i10, int i11) {
        String str2;
        if (t.n(str, FUMediaConstants.IMAGE_FORMAT_JPG) == null) {
            Log.e(TAG, "savePanoramaFile: file path invalid! ".concat(str), new Object[0]);
            return false;
        }
        MorphoPanoramaGP3.GalleryInfoData galleryInfoData = new MorphoPanoramaGP3.GalleryInfoData();
        Application application = Global.getApplication();
        String name = new File(str).getName();
        String name2 = new File(str).getName();
        long j10 = this.mTimeTaken;
        long length = new File(str).length();
        Location location = this.mLocation;
        r9.d.b();
        uriArr[0] = C.m(application, name, name2, j10, "image/jpeg", 0, str, length, i10, i11, location, false, true, 0L);
        int iSavePanorama360 = -1;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = Global.getApplication().getContentResolver().openFileDescriptor(uriArr[0], "w");
            try {
                iSavePanorama360 = this.mMorphoPanoramaGP3.savePanorama360(i10, i11, parcelFileDescriptorOpenFileDescriptor.detachFd(), getQuality(), this.mShutterStartTime, this.mShutterEndTime, false, galleryInfoData, false);
                parcelFileDescriptorOpenFileDescriptor.close();
                str2 = TAG;
            } finally {
                if (iSavePanorama360 != 0) {
                }
            }
        } catch (Exception e2) {
            String strConcat = "savePanoramaFile: open file failed, filePath ".concat(str);
            str2 = TAG;
            Log.e(str2, strConcat, e2);
            Global.getApplication().getContentResolver().delete(uriArr[0], null, null);
            Global.getApplication().getContentResolver().notifyChange(uriArr[0], null);
        }
        if (iSavePanorama360 != 0) {
            LogK.i(str2, galleryInfoData.toString());
            return true;
        }
        LogK.e(str2, String.format("savePanorama360() -> 0x%x, delete uri", Integer.valueOf(iSavePanorama360)));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void savePanoramaPicture() {
        if (this.mMorphoPanoramaGP3 == null) {
            Log.w(TAG, "savePanoramaPicture: while mMorphoPanoramaGP3 is null", new Object[0]);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Log.d(TAG, "savePanoramaPicture", new Object[0]);
        try {
            if (!this.mCanSavePanorama) {
                Log.w(TAG, "savePanoramaPicture: don't save image", new Object[0]);
                int iEnd = this.mMorphoPanoramaGP3.end(1, this.mRoundDetector.currentDegree0Base());
                if (iEnd != 0) {
                    Log.e(TAG, String.format("savePanoramaPicture: end() -> 0x%x", Integer.valueOf(iEnd)), new Object[0]);
                }
                return;
            }
            int noiseReductionParam = this.mMorphoPanoramaGP3.setNoiseReductionParam(0);
            if (noiseReductionParam != 0) {
                Log.e(TAG, "savePanoramaPicture: setNoiseReductionParam error ret:" + noiseReductionParam, new Object[0]);
            }
            int unsharpStrength = this.mMorphoPanoramaGP3.setUnsharpStrength(BOFRecord.VERSION);
            if (unsharpStrength != 0) {
                Log.e(TAG, String.format(Locale.US, "savePanoramaPicture: setUnsharpStrength error ret:0x%08X", Integer.valueOf(unsharpStrength)), new Object[0]);
            }
            int iEnd2 = this.mMorphoPanoramaGP3.end(1, this.mRoundDetector.currentDegree0Base());
            if (iEnd2 != 0) {
                Log.e(TAG, String.format("savePanoramaPicture: end() -> 0x%x", Integer.valueOf(iEnd2)), new Object[0]);
                return;
            }
            Rect rect = new Rect();
            int clippingRect = this.mMorphoPanoramaGP3.getClippingRect(rect);
            if (clippingRect != 0) {
                Log.e(TAG, String.format("savePanoramaPicture: getClippingRect() -> 0x%x", Integer.valueOf(clippingRect)), new Object[0]);
                return;
            }
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (iWidth != 0 && iHeight != 0) {
                int iCreateOutputImage = this.mMorphoPanoramaGP3.createOutputImage(rect);
                if (iCreateOutputImage != 0) {
                    Log.e(TAG, "savePanoramaPicture: createOutputImage error ret:" + iCreateOutputImage, new Object[0]);
                    return;
                }
                int iF = P9.c.b().f(5000, 7);
                String strCreateNameString = createNameString(this.mTimeTaken);
                String strD = C.d(strCreateNameString, FUMediaConstants.IMAGE_FORMAT_JPG);
                Uri[] uriArr = new Uri[1];
                if (savePanoramaFile(uriArr, strD, iWidth, iHeight)) {
                    Log.d(TAG, "savePanoramaPicture: process duration %s ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    addImageAsApplication(uriArr[0], strD, strCreateNameString, iWidth, iHeight);
                    P9.c.b().i(iF);
                }
                finishEngine();
                Log.d(TAG, "savePanoramaPicture: total duration %s ms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                return;
            }
            Log.e(TAG, "savePanoramaPicture: getClippingRect() " + rect, new Object[0]);
        } finally {
            finishEngine();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSensorFusionValue(CaptureImage captureImage) {
        int gyroscopeData;
        SensorFusion sensorFusion = this.mSensorFusion;
        if (sensorFusion == null) {
            return;
        }
        int[] iArr = new int[4];
        int sensorMatrix = sensorFusion.getSensorMatrix(null, null, null, iArr);
        if (sensorMatrix != 0) {
            Log.e(TAG, String.format(Locale.US, "SensorFusion.getSensorMatrix error ret:0x%08X", Integer.valueOf(sensorMatrix)), new Object[0]);
        }
        ArrayList<ArrayList<MorphoSensorFusion.SensorData>> stockData = this.mSensorFusion.getStockData();
        ArrayList<MorphoSensorFusion.SensorData> arrayList = new ArrayList<>();
        SensorInfoManager sensorInfoManager = new SensorInfoManager(4);
        sensorInfoManager.g_ix = iArr[0];
        sensorInfoManager.r_ix = iArr[3];
        sensorInfoManager.a_ix = iArr[1];
        sensorInfoManager.img_ix = this.mMorphoPanoramaGP3.getAttachCount();
        sensorInfoManager.timeMillis = System.currentTimeMillis();
        sensorInfoManager.imageTimeStamp = captureImage.getTimestamp();
        sensorInfoManager.sensitivity = captureImage.getSensitivity();
        sensorInfoManager.exposureTime = captureImage.getExposureTime();
        sensorInfoManager.rollingShutterSkew = captureImage.getRollingShutterSkew();
        sensorInfoManager.sensorTimeStamp = captureImage.getSensorTimeStamp();
        sensorInfoManager.sensorData.put(0, new ArrayList<>(stockData.get(0)));
        sensorInfoManager.sensorData.put(3, new ArrayList<>(stockData.get(3)));
        sensorInfoManager.sensorData.put(1, new ArrayList<>(stockData.get(1)));
        int size = this.mSensorInfoManagerList.size();
        if (sensorInfoManager.sensorData.get(0, arrayList).isEmpty() && size > 0) {
            SensorInfoManager sensorInfoManager2 = this.mSensorInfoManagerList.get(size - 1);
            sensorInfoManager.g_ix = sensorInfoManager2.g_ix;
            sensorInfoManager.sensorData.put(0, sensorInfoManager2.sensorData.get(0));
        }
        if (sensorInfoManager.sensorData.get(3, arrayList).isEmpty() && size > 0) {
            SensorInfoManager sensorInfoManager3 = this.mSensorInfoManagerList.get(size - 1);
            sensorInfoManager.r_ix = sensorInfoManager3.r_ix;
            sensorInfoManager.sensorData.put(3, sensorInfoManager3.sensorData.get(3));
        }
        if (sensorInfoManager.sensorData.get(1, arrayList).isEmpty() && size > 0) {
            SensorInfoManager sensorInfoManager4 = this.mSensorInfoManagerList.get(size - 1);
            sensorInfoManager.a_ix = sensorInfoManager4.a_ix;
            sensorInfoManager.sensorData.put(1, sensorInfoManager4.sensorData.get(1));
        }
        this.mSensorInfoManagerList.add(sensorInfoManager);
        long attachCount = this.mMorphoPanoramaGP3.getAttachCount();
        int size2 = stockData.get(0).size();
        if (size2 > 0 && attachCount > 0 && (gyroscopeData = this.mMorphoPanoramaGP3.setGyroscopeData((MorphoSensorFusion.SensorData[]) stockData.get(0).toArray(new MorphoSensorFusion.SensorData[size2]))) != 0) {
            Log.e(TAG, String.format(Locale.US, "setGyroscopeData error ret:0x%08X", Integer.valueOf(gyroscopeData)), new Object[0]);
        }
        this.mSensorFusion.clearStockData();
    }

    private void startBurstRequest(AtomicReference<Image> atomicReference, FlowableEmitter<Boolean> flowableEmitter) {
        synchronized (this.mCameraManager.N0()) {
            try {
                if (this.mCameraManager.n()) {
                    this.mCameraManager.N().d(true);
                }
                if (this.mCameraManager.O()) {
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.F1()) {
                        this.mCameraManager.N().i(true);
                    }
                }
                this.mLocation = q3.b.j().f27599a.c();
                this.mCameraManager.N().f6521a.f6653a = this.mLocation;
                this.mCameraManager.N().I(1);
                this.mCameraManager.N().M(h.r().f146a);
                G gN = this.mCameraManager.N();
                Size sizeA = C3470n.a(this.mCameraManager);
                H h10 = gN.f6521a;
                if (!Objects.equals(h10.f6588J, sizeA)) {
                    h10.f6588J = sizeA;
                }
                this.mCameraManager.N().D(isZslPreferred());
                H h11 = this.mCameraManager.N().f6521a;
                if (h11.f6719o1) {
                    h11.f6719o1 = false;
                }
                this.mCameraManager.N().W(3);
                this.mCameraManager.r().f(-1, new a(atomicReference, flowableEmitter), null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private Disposable startSaveTask() {
        int i10 = 1;
        return Completable.complete().subscribeOn(CameraSchedulers.sSDKScheduler).observeOn(CameraSchedulers.sCameraWorkScheduler).andThen(Completable.fromAction(new p(this, i10))).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new bc.c(this, i10));
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canDragOutSuspendButton() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ boolean canMoveWhenProcessing() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkDragBurstEnable(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean checkSnapClickValid() {
        return true;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getCaptureStartTime() {
        return -1L;
    }

    @Override // com.android.camera.module.BaseModule
    @NonNull
    public a.j getColorSpaceDescriptionInner() {
        return getTexP3DpyP3ColorSpaceDescription();
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ long getDismissPureBlurDelayTime() {
        return 0L;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ o getModuleDeviceParam() {
        return null;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ int getSnapCondition() {
        return 0;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0, com.android.camera.module.J
    public boolean isDoingAction() {
        return isStopping();
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isDolbyVisionPreview() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isDownCapturing() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMiLiveRecording() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isMultiSnapStarted() {
        return false;
    }

    @Override // com.android.camera.module.BaseModule
    public boolean isNeedMute() {
        return Z.a.i().f21938H;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPendingMultiCapture() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isPrepareRecording() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isPurePreview() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.R0
    public /* bridge */ /* synthetic */ boolean isRecordingPaused() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase
    public boolean isShooting() {
        return this.mPanoState.f15674a != d.f15676a;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean isTemporary() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onActivityResult(K k10, int i10, int i11, Intent intent) {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onCameraPickerClicked(View view) {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void onDrawBlackFrameChanged(boolean z4) {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, F3.r.b
    public /* bridge */ /* synthetic */ void onFocusReset() {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ void onFocusSnapCanceled() {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonCancel(boolean z4) {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonFocus(boolean z4, int i10) {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterButtonLongClick() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onShutterButtonLongClickCancel(boolean z4) {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ boolean onShutterDragging() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void onTouchDownEvent() {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, F3.r.b
    @JacocoForceIgnore
    public /* bridge */ /* synthetic */ boolean onWaitingFocusFinishedFailed() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase
    public /* bridge */ /* synthetic */ void performKeyLongPress(int i10, boolean z4, @Nullable KeyEvent keyEvent, boolean z7) {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase
    @MainThread
    public void startShooting() {
        if (isShooting()) {
            Log.d(TAG, "startShooting: shooting on progress", new Object[0]);
            return;
        }
        C1439d.f().r();
        playCameraSound(2);
        W3.a.impl().ifPresent(new A.G(7));
        lockScreenOrientation(true);
        O0.impl().ifPresent(new C0591m(this, 17));
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase
    @MainThread
    public void stopShooting(boolean z4, boolean z7) {
        Xb.G.a();
        if (!isShooting() || isStopping()) {
            Log.w(TAG, "stopShooting: not shooting or isStopping", new Object[0]);
            return;
        }
        if (z4 && isShootingTooShort()) {
            Log.w(TAG, "stopShooting: panorama shooting is too short, ignore this click", new Object[0]);
            return;
        }
        C1439d.f().r();
        playCameraSound(3);
        LogK.v(TAG, "stopShooting: start, isRelease=" + z7);
        keepScreenOnAwhile();
        lockScreenOrientation(false);
        this.mRoundDetector.stop();
        this.mPanoState.b(d.f15678f);
        synchronized (this.mCameraManager.N0()) {
            try {
                if (this.mCameraManager.r() != null) {
                    if (z7) {
                        H0.impl().ifPresent(new s(10, (byte) 0));
                    }
                    this.mCameraManager.r().e();
                    this.mCameraManager.r().l1(z7);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        onStopShooting(this.mCanSavePanorama);
        this.mShutterEndTime = createDateStringForAppSeg(System.currentTimeMillis());
        startSaveTask();
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ boolean supportEvOverlap() {
        return false;
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateColorSpace(a.j jVar) {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, com.android.camera.module.J
    public /* bridge */ /* synthetic */ void updateSATZooming(int i10) {
    }

    @Override // com.android.camera.module.pano.PanoramaModuleBase, V3.InterfaceC1088p
    public /* bridge */ /* synthetic */ void updateSnapCondition(int i10) {
    }
}
