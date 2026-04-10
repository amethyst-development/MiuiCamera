package P5;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.Nullable;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import com.xiaomi.camera.mivi.util.ImageFormatUtil;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class R0 implements MIVICaptureManager.FinalPictureListener {
    public static void a(P9.o oVar, @Nullable TotalCaptureResult totalCaptureResult, @Nullable CameraCharacteristics cameraCharacteristics, String str) {
        P9.m parallelCallback = MIVICaptureManager.getParallelCallback();
        Object obj = parallelCallback;
        if (parallelCallback == null) {
            Log.w("PassedProcessPictureListener", "handleImageData: null parallel callback. ", new Object[0]);
            l4.j jVarJ = l4.j.j();
            jVarJ.getClass();
            jVarJ.f23566a = new WeakReference<>(null);
            jVarJ.b = false;
            MIVICaptureManager.setParallelCallback(jVarJ);
            obj = jVarJ;
        }
        Log.i("PassedProcessPictureListener", LogPrefixUtil.getPrefix("CAPTURE", 17, oVar.f7753W) + "handleImageData: final image saving", new Object[0]);
        ((l4.j) obj).p(oVar, totalCaptureResult, cameraCharacteristics, str, null);
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
    public final void onCaptureCompleted() {
        Log.d("PassedProcessPictureListener", "onCaptureCompleted ", new Object[0]);
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
    public final void onCaptureFailed(String str) {
        Log.d("PassedProcessPictureListener", "onCaptureFailed ", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x03a9  */
    @Override // com.xiaomi.camera.mivi.MIVICaptureManager.FinalPictureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onImageReceived(ResultOutputData resultOutputData) {
        byte[] bArr;
        ResultOutputData.OutputData outputData;
        ResultOutputData.OutputData outputData2;
        boolean zF;
        String metadata;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(LogPrefixUtil.getPrefix("CAPTURE", 16, resultOutputData.getPictureName()));
        sb2.append("onImageReceived: final image timestamp: " + resultOutputData.getTimestamp());
        Log.i("PassedProcessPictureListener", sb2.toString(), new Object[0]);
        P9.o parallelTaskData = resultOutputData.getParallelTaskData();
        if (parallelTaskData == null) {
            Log.w("PassedProcessPictureListener", "onImageReceived, something wrong happened when image received.", new Object[0]);
            return;
        }
        String prefix = LogPrefixUtil.getPrefix(parallelTaskData.f7753W);
        if (parallelTaskData.f7738G) {
            Log.d("PassedProcessPictureListener", androidx.concurrent.futures.a.g(prefix, "onImageReceived, return because the task is abandoned"), new Object[0]);
            return;
        }
        L3.l.g().m("algo_image_save_" + parallelTaskData.e);
        if (parallelTaskData.f7768h == null) {
            parallelTaskData.f7768h = resultOutputData.getCaptureResult();
        }
        v9.f fVar = parallelTaskData.f7788r.f7815M;
        TotalCaptureResult captureResult = resultOutputData.getCaptureResult();
        if (captureResult != null) {
            Boolean bool = (Boolean) d6.K.j(captureResult, d6.I.f20825o0, 47806);
            Boolean bool2 = (Boolean) d6.K.j(captureResult, d6.I.f20829p0, 47806);
            Boolean bool3 = (Boolean) d6.K.j(captureResult, d6.I.f20833q0, 47806);
            Boolean bool4 = (Boolean) d6.K.j(captureResult, d6.I.f20837r0, 47806);
            boolean z4 = (bool != null && bool.booleanValue()) || (bool3 != null && bool3.booleanValue()) || ((bool4 != null && bool4.booleanValue()) || (bool2 != null && bool2.booleanValue()));
            fVar.f29199F = z4;
            Float f10 = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
            if (f10 == null) {
                Log.w("PassedProcessPictureListener", androidx.concurrent.futures.a.g(prefix, "updatePictureInfoIfNeed: aperture is null"), new Object[0]);
            } else {
                fVar.f29223t = f10.floatValue();
                StringBuilder sbG = androidx.constraintlayout.core.a.g(prefix);
                sbG.append("updatePictureInfoIfNeed: aperture: " + f10);
                Log.w("PassedProcessPictureListener", sbG.toString(), new Object[0]);
            }
            fVar.f29201H = (String) d6.K.j(captureResult, d6.I.f20736N0, 47806);
            StringBuilder sbG2 = androidx.constraintlayout.core.a.g(prefix);
            sbG2.append("updatePictureInfoIfNeed: hdrEnable: " + z4);
            Log.w("PassedProcessPictureListener", sbG2.toString(), new Object[0]);
        }
        if (resultOutputData.needWriteExif() && (metadata = resultOutputData.getMetadata()) != null) {
            fVar.f29197D = metadata;
        }
        Log.d("PassedProcessPictureListener", prefix + "onImageReceived resultOutputData: " + resultOutputData, new Object[0]);
        TotalCaptureResult captureResult2 = resultOutputData.getCaptureResult();
        C0996g c0996gO = F3.f.T().O(parallelTaskData.f7739H);
        CameraCharacteristics cameraCharacteristics = c0996gO == null ? null : c0996gO.d;
        if (parallelTaskData.f7792t != 171) {
            if (resultOutputData.isUltraRawType()) {
                ResultOutputData.OutputData outputData3 = resultOutputData.getOutputData()[0];
                int i10 = 256;
                if (!resultOutputData.isRgb16ForUltraRaw()) {
                    ResultOutputData.OutputData[] outputData4 = resultOutputData.getOutputData();
                    int length = outputData4.length;
                    int i11 = 0;
                    ResultOutputData.OutputData outputData5 = outputData3;
                    outputData = null;
                    while (i11 < length) {
                        ResultOutputData.OutputData outputData6 = outputData4[i11];
                        int i12 = outputData6.format;
                        if (i12 == i10) {
                            outputData5 = outputData6;
                        } else if (i12 == 32) {
                            outputData = outputData6;
                        }
                        i11++;
                        i10 = 256;
                    }
                    outputData2 = outputData5;
                } else if (resultOutputData.getOutputData()[0].width > resultOutputData.getOutputData()[1].width) {
                    outputData = resultOutputData.getOutputData()[0];
                    outputData2 = resultOutputData.getOutputData()[1];
                } else {
                    outputData = resultOutputData.getOutputData()[1];
                    outputData2 = resultOutputData.getOutputData()[0];
                }
                if (C0998h.D2(c0996gO)) {
                    TotalCaptureResult captureResult3 = resultOutputData.getCaptureResult();
                    if (outputData == null || outputData.data == null || outputData2 == null || outputData2.data == null || captureResult3 == null || cameraCharacteristics == null) {
                        Log.d("PassedProcessPictureListener", "handleUltraRawImageDataIfNeed: no image: " + outputData + ", jpegData: " + outputData2 + ", result: " + captureResult3 + ", characteristics: " + cameraCharacteristics + ", data: " + parallelTaskData, new Object[0]);
                    } else if (parallelTaskData.f7738G) {
                        Log.w("PassedProcessPictureListener", androidx.concurrent.futures.a.g(prefix, "handleUltraRawImageDataIfNeed: return because the task is abandoned"), new Object[0]);
                    } else {
                        P9.o oVar = new P9.o(parallelTaskData);
                        oVar.a(0, outputData2.data);
                        oVar.a(3, outputData.data);
                        if (outputData.format == 256) {
                            Log.d("PassedProcessPictureListener", "handleUltraRawImageDataIfNeed : size = " + outputData.width + "x" + outputData.height, new Object[0]);
                            oVar.f7794u = true;
                            int i13 = outputData.width;
                            int i14 = outputData.height;
                            oVar.f7748R = i13;
                            oVar.f7749S = i14;
                        }
                        oVar.f7760c = 20;
                        Log.d("PassedProcessPictureListener", androidx.concurrent.futures.a.g(prefix, "handleUltraRawImageDataIfNeed: start to save raw data + jpeg data"), new Object[0]);
                        oVar.f7791s0 = Eg.E0.e();
                        oVar.l(EffectController.q().c());
                        oVar.m(EffectController.q().w());
                        a(oVar, captureResult3, cameraCharacteristics, "RAW");
                    }
                } else {
                    TotalCaptureResult captureResult4 = resultOutputData.getCaptureResult();
                    if (outputData == null || outputData.data == null || captureResult4 == null) {
                        Log.d("PassedProcessPictureListener", "handleUltraRawImageDataIfNeed: no image: " + outputData + ", result: " + captureResult4 + ", data: " + parallelTaskData, new Object[0]);
                    } else if (parallelTaskData.f7738G) {
                        Log.w("PassedProcessPictureListener", androidx.concurrent.futures.a.g(prefix, "handleUltraRawImageDataIfNeed: return because the task is abandoned"), new Object[0]);
                    } else {
                        P9.o oVar2 = new P9.o(parallelTaskData);
                        oVar2.a(3, outputData.data);
                        oVar2.f7760c = 20;
                        Log.d("PassedProcessPictureListener", androidx.concurrent.futures.a.g(prefix, "handleUltraRawImageDataIfNeed: start to save raw data"), new Object[0]);
                        oVar2.f7791s0 = Eg.E0.e();
                        oVar2.l(EffectController.q().c());
                        oVar2.m(EffectController.q().w());
                        a(oVar2, captureResult4, cameraCharacteristics, "RAW");
                    }
                }
                bArr = outputData2.data;
            } else {
                bArr = resultOutputData.getOutputData()[0].data;
            }
            parallelTaskData.j(bArr);
            String str = parallelTaskData.f7760c == 20 ? "JPEG" : null;
            zF = parallelTaskData.f();
            Log.d("PassedProcessPictureListener", prefix + "onImageReceived: isJpegDataReady: " + zF + ", shotType: " + parallelTaskData.f7760c, new Object[0]);
            if (zF) {
                a(parallelTaskData, captureResult2, cameraCharacteristics, str);
            }
            MIVICaptureManager.releaseData(resultOutputData);
        }
        int i15 = 0;
        for (ResultOutputData.OutputData outputData7 : resultOutputData.getOutputData()) {
            Log.d("PassedProcessPictureListener", prefix + "onImageReceived: outputData: " + outputData7 + ", index: " + i15, new Object[0]);
            if (outputData7 == null) {
                Log.w("PassedProcessPictureListener", androidx.concurrent.futures.a.g(prefix, "onImageReceived: with null outputData"), new Object[0]);
            } else {
                int optResultType = ImageFormatUtil.getOptResultType(outputData7.format, i15);
                Log.d("PassedProcessPictureListener", A.P.c(optResultType, prefix, "onImageReceived: result type: "), new Object[0]);
                parallelTaskData.i(optResultType, outputData7.data);
                i15++;
            }
        }
        zF = parallelTaskData.f();
        Log.d("PassedProcessPictureListener", prefix + "onImageReceived: isJpegDataReady: " + zF + ", shotType: " + parallelTaskData.f7760c, new Object[0]);
        if (zF) {
        }
        MIVICaptureManager.releaseData(resultOutputData);
    }
}
