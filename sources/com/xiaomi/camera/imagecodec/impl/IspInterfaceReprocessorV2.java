package com.xiaomi.camera.imagecodec.impl;

import A.C0589l2;
import android.content.Context;
import android.media.Image;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.xiaomi.camera.imagecodec.BaseReprocessor;
import com.xiaomi.camera.imagecodec.FeatureSetting;
import com.xiaomi.camera.imagecodec.QueryFeatureSettingParameter;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.imagecodec.Reprocessor;
import com.xiaomi.camera.isp.IspInterface;
import com.xiaomi.camera.isp.IspInterfaceIO;
import com.xiaomi.engine.Log;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class IspInterfaceReprocessorV2 extends BaseReprocessor {
    public static final int ISP_REPROCESSOR_TYPE_RAW2YUV = 1;
    public static final int ISP_REPROCESSOR_TYPE_YUV2JPEG = 2;
    public static final String TAG = "IspInterfaceV2";
    public static Reprocessor.Singleton<IspInterfaceReprocessorV2> sInstance = new Reprocessor.Singleton<IspInterfaceReprocessorV2>() { // from class: com.xiaomi.camera.imagecodec.impl.IspInterfaceReprocessorV2.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: create()Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.xiaomi.camera.imagecodec.Reprocessor.Singleton
        public IspInterfaceReprocessorV2 create() {
            return new IspInterfaceReprocessorV2();
        }
    };
    private BaseReprocessor mRaw2YuvReprocessor = new IspInterfaceReprocessor();
    private BaseReprocessor mYuv2JpegReprocessor = new IspInterfaceReprocessor();

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    public void customize(HashMap map) {
        this.mRaw2YuvReprocessor.customize(map);
        map.remove(101);
        this.mYuv2JpegReprocessor.customize(map);
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void deInit() {
        this.mRaw2YuvReprocessor.deInit();
        this.mYuv2JpegReprocessor.deInit();
    }

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    public int getVersionCode() {
        return IspInterface.getVersionCode();
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void init(Context context) {
        this.mRaw2YuvReprocessor.init(context);
        this.mYuv2JpegReprocessor.init(context);
    }

    @Override // com.xiaomi.camera.imagecodec.BaseReprocessor, com.xiaomi.camera.imagecodec.Reprocessor
    public FeatureSetting queryFeatureSetting(@NonNull IspInterfaceIO ispInterfaceIO, @NonNull Parcelable parcelable, @NonNull QueryFeatureSettingParameter queryFeatureSettingParameter, boolean z4) {
        Log.i(TAG, "raw2yuv queryFeatureSetting");
        return this.mRaw2YuvReprocessor.queryFeatureSetting(ispInterfaceIO, parcelable, queryFeatureSettingParameter, z4);
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void setOutputPictureSpec(int i10, int i11, int i12) {
        this.mRaw2YuvReprocessor.setOutputPictureSpec(i10, i11, i12);
        this.mYuv2JpegReprocessor.setOutputPictureSpec(i10, i11, i12);
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void submit(ReprocessData reprocessData) {
        int format;
        ArrayList<Image> mainImage = reprocessData.getMainImage();
        int i10 = 0;
        if (mainImage == null || mainImage.size() <= 0) {
            Log.e(TAG, "input image is null, could not get format");
            format = 0;
        } else {
            format = mainImage.get(0).getFormat();
        }
        int reprocessFunctionType = reprocessData.getReprocessFunctionType();
        int outputFormat = ((format == 32 || format == 37) && (ReprocessData.REPROCESS_FUNCTION_RAW_MFNR == reprocessFunctionType || ReprocessData.REPROCESS_FUNCTION_RAW_SUPERNIGHT == reprocessFunctionType)) ? 35 : reprocessData.getOutputFormat();
        if ((format == 32 || format == 37) && outputFormat == 35) {
            i10 = 1;
        } else if (format == 35 && (outputFormat == 256 || outputFormat == 1212500294)) {
            i10 = 2;
        }
        StringBuilder sbB = C0589l2.b(i10, format, "reprocess data type is: ", " inputFormat: ", " outputFormat: ");
        sbB.append(outputFormat);
        Log.i(TAG, sbB.toString());
        if (i10 == 1) {
            this.mRaw2YuvReprocessor.submit(reprocessData);
        } else {
            if (i10 != 2) {
                return;
            }
            this.mYuv2JpegReprocessor.submit(reprocessData);
        }
    }
}
