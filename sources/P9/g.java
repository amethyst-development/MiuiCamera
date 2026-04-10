package P9;

import A.C0589l2;
import A.N;
import A.S;
import P9.r;
import android.annotation.SuppressLint;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.Image;
import android.media.ImageReader;
import android.os.Parcelable;
import android.util.Size;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.FrameData;
import com.xiaomi.engine.TaskSession;
import com.xiaomi.protocol.ICustomCaptureResult;
import d6.I;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import v9.b;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends AbstractC1038b {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f7703C;

    public class a implements FrameData.FrameStatusCallback {
        public a() {
        }

        @Override // com.xiaomi.engine.FrameData.FrameStatusCallback
        public final void onFrameImageClosed(Image image) {
            Log.d("DualCameraProcessor", "onFrameImageClosed: " + image, new Object[0]);
            r.e eVar = g.this.f7713j;
            if (eVar != null) {
                eVar.d(image);
            }
            ImagePool.getInstance().releaseImage(image);
        }
    }

    public class b implements TaskSession.FrameCallback {
        @Override // com.xiaomi.engine.TaskSession.FrameCallback
        public final void onFrameProcessed(int i10, String str, Object obj) {
            Locale locale = Locale.ENGLISH;
            LogK.i("DualCameraProcessor", "onFrameProcessed: [" + i10 + "]:{" + str + "}");
        }
    }

    public g(r.e eVar, BufferFormat bufferFormat) {
        super(eVar, bufferFormat);
        int cameraCombinationMode = bufferFormat.getCameraCombinationMode();
        this.f7703C = cameraCombinationMode == 516 || cameraCombinationMode == 514;
    }

    @Override // P9.AbstractC1038b
    public final void C(v9.h hVar) {
        ArrayList<b.a> arrayList = hVar.f29240a;
        if (arrayList.size() == 0) {
            Log.w("DualCameraProcessor", "processImage: dataBeans is empty!", new Object[0]);
            return;
        }
        if (hVar.b) {
            this.f7678r.getAndIncrement();
        }
        v9.d dVar = hVar.f29243g;
        if (dVar.d() == 0 || dVar.b() == dVar.c()) {
            for (b.a aVar : arrayList) {
                Image image = aVar.d;
                if (l.m(image)) {
                    Image image2 = aVar.e;
                    if (l.m(image2)) {
                        ICustomCaptureResult iCustomCaptureResult = aVar.f29173c;
                        K(iCustomCaptureResult, image, 0, hVar.d);
                        K(iCustomCaptureResult, image2, 1, hVar.d);
                    } else {
                        Log.e("DualCameraProcessor", "processImage: invalid sub image: " + image2, new Object[0]);
                    }
                } else {
                    Log.e("DualCameraProcessor", "processImage: invalid main image: " + image, new Object[0]);
                }
            }
            return;
        }
        for (b.a aVar2 : arrayList) {
            Image image3 = aVar2.d;
            Image image4 = aVar2.e;
            boolean zM = l.m(image3);
            boolean zM2 = l.m(image4);
            if (zM || zM2) {
                ICustomCaptureResult iCustomCaptureResult2 = aVar2.f29173c;
                if (zM) {
                    Log.d("DualCameraProcessor", "processCaptureResult: main", new Object[0]);
                    K(iCustomCaptureResult2, image3, 0, hVar.d);
                }
                if (zM2) {
                    Log.d("DualCameraProcessor", "processCaptureResult: sub", new Object[0]);
                    K(iCustomCaptureResult2, image4, 1, hVar.d);
                }
            } else {
                Log.e("DualCameraProcessor", "processImage: neither main image nor sub image is valid", new Object[0]);
            }
        }
    }

    public final void K(ICustomCaptureResult iCustomCaptureResult, Image image, int i10, int i11) {
        TaskSession taskSession;
        Parcelable results = iCustomCaptureResult.getResults();
        Log.d("DualCameraProcessor", "processCaptureResult: cameraMetadataNative = " + results, new Object[0]);
        Log.d("DualCameraProcessor", "processCaptureResult: image flag = " + i10, new Object[0]);
        StringBuilder sbJ = N.j("DualCameraProcessor", "processCaptureResult: image = " + image, new Object[0], "processCaptureResult: timestamp = ");
        sbJ.append(image.getTimestamp());
        Log.d("DualCameraProcessor", sbJ.toString(), new Object[0]);
        FrameData frameData = new FrameData(i10, iCustomCaptureResult.getSequenceId(), iCustomCaptureResult.getFrameNumber(), results, iCustomCaptureResult.getParcelRequest(), image);
        Parcelable mainPhysicalResult = i10 == 0 ? iCustomCaptureResult.getMainPhysicalResult() : iCustomCaptureResult.getSubPhysicalResult();
        if (mainPhysicalResult != null) {
            if (this.f7703C) {
                try {
                    ((CameraMetadataNative) mainPhysicalResult).set(I.f20822n1.a(), Byte.valueOf((byte) i10));
                    Log.d("DualCameraProcessor", "processImage: update metadata with image flag: " + i10, new Object[0]);
                } catch (Exception e) {
                    Log.e("DualCameraProcessor", S.h(e, new StringBuilder("processImage: Exception： ")), new Object[0]);
                }
            }
            frameData.setPhysicalResultMetadata(mainPhysicalResult);
        }
        frameData.setFrameCallback(new a());
        Log.d("DualCameraProcessor", "E:processFrame", new Object[0]);
        synchronized (this.f7676A) {
            try {
                taskSession = i11 != 1 ? this.f7681u : this.f7682v.f29246a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (taskSession == null) {
            Log.e("DualCameraProcessor", "processCaptureResult: session has died", new Object[0]);
        } else {
            taskSession.processFrame(frameData, new b());
            Log.d("DualCameraProcessor", "X:processFrame", new Object[0]);
        }
    }

    @Override // P9.l
    @SuppressLint({"WrongConstant"})
    public final ArrayList b(BufferFormat bufferFormat) {
        ArrayList arrayList = new ArrayList();
        ImageReader imageReaderNewInstance = ImageReader.newInstance(bufferFormat.getBufferWidth(), bufferFormat.getBufferHeight(), bufferFormat.getBufferFormat(), this.e);
        this.f7683w = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(new d(this), this.f7680t);
        arrayList.add(new OutputConfiguration(0, this.f7683w.getSurface()));
        if (!this.f7703C && !com.android.camera.data.data.v.D()) {
            ImageReader imageReaderNewInstance2 = ImageReader.newInstance(bufferFormat.getBufferWidth(), bufferFormat.getBufferHeight(), bufferFormat.getBufferFormat(), this.e);
            this.f7684x = imageReaderNewInstance2;
            imageReaderNewInstance2.setOnImageAvailableListener(new e(this), this.f7680t);
            arrayList.add(new OutputConfiguration(1, this.f7684x.getSurface()));
            Size depthBufferSize = bufferFormat.getDepthBufferSize();
            boolean z4 = depthBufferSize != null && depthBufferSize.getWidth() > 0 && depthBufferSize.getHeight() > 0;
            int width = z4 ? depthBufferSize.getWidth() : bufferFormat.getBufferWidth();
            int height = z4 ? depthBufferSize.getHeight() : bufferFormat.getBufferHeight();
            Locale locale = Locale.ENGLISH;
            StringBuilder sbB = C0589l2.b(width, height, "configOutputConfigurations: depthSize: ", "x", ", isValid: ");
            sbB.append(z4);
            Log.d("DualCameraProcessor", sbB.toString(), new Object[0]);
            ImageReader imageReaderNewInstance3 = ImageReader.newInstance(width, height, 540422489, this.e);
            this.f7685y = imageReaderNewInstance3;
            imageReaderNewInstance3.setOnImageAvailableListener(new f(this), this.f7680t);
            arrayList.add(new OutputConfiguration(2, this.f7685y.getSurface()));
        }
        return arrayList;
    }

    @Override // P9.l
    public final String g() {
        return "D";
    }

    @Override // P9.l
    public final boolean l() {
        AtomicInteger atomicInteger = this.b;
        if (!this.f7703C) {
            Log.d("DualCameraProcessor", "isIdle: taskNum = " + atomicInteger.get(), new Object[0]);
            return atomicInteger.get() == 0 && this.f7708c.get() == 0 && this.d.get() == 0;
        }
        r.e eVar = this.f7713j;
        boolean z4 = eVar != null && eVar.a(this);
        Log.d("DualCameraProcessor", "isIdle: taskNum = " + atomicInteger.get() + ", anyFrontTask = " + z4, new Object[0]);
        return atomicInteger.get() == 0 && !z4;
    }
}
