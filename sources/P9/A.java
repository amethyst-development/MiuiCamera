package P9;

import A.C0594m2;
import A.N;
import P9.r;
import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.Image;
import android.media.ImageReader;
import android.os.Parcelable;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ImageReaderHelper;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.FrameData;
import com.xiaomi.engine.TaskSession;
import com.xiaomi.protocol.ICustomCaptureResult;
import d6.K;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import v9.b;

/* JADX INFO: loaded from: classes4.dex */
public final class A extends AbstractC1038b {
    @Override // P9.AbstractC1038b
    public final void C(v9.h hVar) {
        ArrayList<b.a> arrayList = hVar.f29240a;
        if (arrayList.size() == 0) {
            Log.w("SingleCameraProcessor", "processImage: dataBeans is empty!", new Object[0]);
            return;
        }
        if (hVar.b) {
            this.f7678r.getAndIncrement();
        }
        Log.d("SingleCameraProcessor", C0594m2.i(arrayList, new StringBuilder("processImage: dataBeans size = ")), new Object[0]);
        boolean z4 = ((b.a) arrayList.get(0)).f29177i;
        for (b.a aVar : arrayList) {
            Image image = aVar.d;
            if (l.m(image)) {
                ICustomCaptureResult iCustomCaptureResult = aVar.f29173c;
                if (z4) {
                    Integer num = (Integer) iCustomCaptureResult.getRequest().get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION);
                    Boolean bool = (Boolean) K.i(aVar.f29173c.getRequest(), d6.s.f21433u, 47806);
                    Log.d("SingleCameraProcessor", "processImage: ev = " + num + ", sr = " + bool, new Object[0]);
                    K(iCustomCaptureResult, image, (num == null || num.intValue() == hVar.f29242f || Boolean.TRUE.equals(bool)) ? 0 : 1, hVar.d);
                } else {
                    K(iCustomCaptureResult, image, 0, hVar.d);
                }
                AbstractC1038b.E(aVar.e, this.f7713j);
            } else {
                Log.e("SingleCameraProcessor", "processImage: invalid image: " + image, new Object[0]);
            }
        }
    }

    public final void K(ICustomCaptureResult iCustomCaptureResult, Image image, int i10, int i11) {
        TaskSession taskSession;
        Parcelable results = iCustomCaptureResult.getResults();
        Log.d("SingleCameraProcessor", "processCaptureResult: cameraMetadataNative = " + results, new Object[0]);
        StringBuilder sbJ = N.j("SingleCameraProcessor", "processCaptureResult: image = " + image, new Object[0], "processCaptureResult: timestamp = ");
        sbJ.append(image.getTimestamp());
        sbJ.append(", target = ");
        sbJ.append(i10);
        LogK.i("SingleCameraProcessor", sbJ.toString());
        FrameData frameData = new FrameData(i10, iCustomCaptureResult.getSequenceId(), iCustomCaptureResult.getFrameNumber(), results, iCustomCaptureResult.getParcelRequest(), image);
        Parcelable mainPhysicalResult = iCustomCaptureResult.getMainPhysicalResult();
        if (mainPhysicalResult != null) {
            frameData.setPhysicalResultMetadata(mainPhysicalResult);
        }
        frameData.setFrameCallback(new y(this));
        Log.d("SingleCameraProcessor", "E:processFrame", new Object[0]);
        synchronized (this.f7676A) {
            try {
                if (i11 != 1) {
                    taskSession = this.f7681u;
                } else {
                    Log.d("SingleCameraProcessor", "use task session2", new Object[0]);
                    taskSession = this.f7682v.f29246a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (taskSession == null) {
            Log.e("SingleCameraProcessor", "processCaptureResult: session has died", new Object[0]);
        } else {
            taskSession.processFrame(frameData, new z());
            Log.d("SingleCameraProcessor", "X:processFrame", new Object[0]);
        }
    }

    @Override // P9.l
    @SuppressLint({"WrongConstant"})
    public final ArrayList b(BufferFormat bufferFormat) {
        ArrayList arrayList = new ArrayList();
        ImageReader imageReaderNewInstance = ImageReader.newInstance(bufferFormat.getBufferWidth(), bufferFormat.getBufferHeight(), bufferFormat.getBufferFormat(), this.e);
        this.f7683w = imageReaderNewInstance;
        ImageReaderHelper.setImageReaderNameDepends(imageReaderNewInstance, ImageReaderHelper.ImageReaderType.EFFECT, true);
        this.f7683w.setOnImageAvailableListener(new v(this, bufferFormat), this.f7680t);
        arrayList.add(new OutputConfiguration(0, this.f7683w.getSurface()));
        if (this.f7716m) {
            ImageReader imageReaderNewInstance2 = ImageReader.newInstance(bufferFormat.getBufferWidth(), bufferFormat.getBufferHeight(), bufferFormat.getBufferFormat(), this.e);
            this.f7684x = imageReaderNewInstance2;
            imageReaderNewInstance2.setOnImageAvailableListener(new w(this), this.f7680t);
            arrayList.add(new OutputConfiguration(1, this.f7684x.getSurface()));
            ImageReader imageReaderNewInstance3 = ImageReader.newInstance(bufferFormat.getBufferWidth() / 2, bufferFormat.getBufferHeight() / 2, 540422489, this.e);
            this.f7685y = imageReaderNewInstance3;
            imageReaderNewInstance3.setOnImageAvailableListener(new x(this), this.f7680t);
            arrayList.add(new OutputConfiguration(2, this.f7685y.getSurface()));
        }
        return arrayList;
    }

    @Override // P9.l
    public final String g() {
        return ExifInterface.LATITUDE_SOUTH;
    }

    @Override // P9.l
    public final boolean l() {
        AtomicInteger atomicInteger = this.b;
        if (this.f7716m) {
            Log.d("SingleCameraProcessor", "isIdle: taskNum = " + atomicInteger.get(), new Object[0]);
            return atomicInteger.get() == 0 && this.f7708c.get() == 0 && this.d.get() == 0;
        }
        r.e eVar = this.f7713j;
        boolean z4 = eVar != null && eVar.a(this);
        Log.d("SingleCameraProcessor", "isIdle: taskNum = " + atomicInteger.get() + ", anyFrontTask = " + z4, new Object[0]);
        return atomicInteger.get() == 0 && !z4;
    }
}
