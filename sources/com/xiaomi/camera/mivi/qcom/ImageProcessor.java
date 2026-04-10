package com.xiaomi.camera.mivi.qcom;

import P9.i;
import P9.o;
import P9.p;
import android.media.Image;
import android.util.Size;
import com.android.camera.log.Log;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.bean.ResultImageData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import com.xiaomi.gl.texture.CameraNativeTool;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class ImageProcessor extends IProcessor {
    private static final String TAG = "ImageProcessor";
    protected i mFilterProcessor = new i();

    private int optResultType(int i10) {
        return (i10 != 0 && i10 == 1) ? 1 : 0;
    }

    @Override // com.xiaomi.camera.mivi.qcom.IProcessor
    public void process(ResultImageData resultImageData) {
        String prefix = LogPrefixUtil.getPrefix(resultImageData.getPictureName());
        o parallelTaskData = resultImageData.getParallelTaskData();
        if (parallelTaskData == null) {
            StringBuilder sbG = androidx.constraintlayout.core.a.g(prefix);
            Locale locale = Locale.ENGLISH;
            sbG.append("process:  no ParallelTaskData found in MIVICaptureManager,frame number is " + resultImageData.getFrameNumber());
            Log.w(TAG, sbG.toString(), new Object[0]);
            return;
        }
        Log.d(TAG, androidx.concurrent.futures.a.g(prefix, "process: E"), new Object[0]);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(prefix);
        Locale locale2 = Locale.ENGLISH;
        sb2.append("process: mFrameNumber: " + resultImageData.getFrameNumber());
        Log.d(TAG, sb2.toString(), new Object[0]);
        for (int i10 = 0; i10 < resultImageData.getImages().length; i10++) {
            Image image = resultImageData.getImages()[i10];
            if (image != null && image.getFormat() == 35) {
                p pVar = parallelTaskData.f7788r;
                int width = image.getWidth();
                int height = image.getHeight();
                pVar.getClass();
                pVar.f7844j = new Size(width, height);
                p pVar2 = parallelTaskData.f7788r;
                int width2 = resultImageData.getOutputSize().getWidth();
                int height2 = resultImageData.getOutputSize().getHeight();
                pVar2.getClass();
                pVar2.f7812I = new Size(width2, height2);
                int iOptResultType = optResultType(i10);
                StringBuilder sbG2 = androidx.constraintlayout.core.a.g(prefix);
                Locale locale3 = Locale.ENGLISH;
                sbG2.append("process: resultType: " + iOptResultType + ", index: " + i10);
                Log.d(TAG, sbG2.toString(), new Object[0]);
                this.mFilterProcessor.a(parallelTaskData, image, iOptResultType, r9.e.j() != CameraNativeTool.isNv21(image.getHardwareBuffer()), MIVICaptureManager.getImageProcessorListener().getYuvProcessor());
            }
        }
        Log.d(TAG, androidx.concurrent.futures.a.g(prefix, "process: X"), new Object[0]);
    }
}
