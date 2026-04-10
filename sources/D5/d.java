package D5;

import P9.o;
import P9.p;
import com.camera.heif.Heif;
import com.camera.heif.HeifImage;
import com.camera.heif.HeifMetadata;
import com.camera.heif.meta.water.LensMetaData;
import com.camera.heif.meta.water.SubMetaData;
import com.camera.heif.meta.water.TimeMetaData;
import com.camera.heif.meta.water.UserSettingMetaData;
import com.xiaomi.cam.watermark.WatermarkRemover;
import com.xiaomi.camera.bean.CloudWmAttribute;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static void a(Heif heif, byte[] bArr, Class cls) {
        HeifMetadata waterUserSetting;
        HeifImage primaryImage = heif.getPrimaryImage();
        if (SubMetaData.class.equals(cls)) {
            waterUserSetting = primaryImage.getWaterSub();
            if (waterUserSetting == null) {
                waterUserSetting = new SubMetaData();
                primaryImage.addMetadata(waterUserSetting);
            }
        } else if (LensMetaData.class.equals(cls)) {
            waterUserSetting = primaryImage.getWaterLens();
            if (waterUserSetting == null) {
                waterUserSetting = new LensMetaData();
                primaryImage.addMetadata(waterUserSetting);
            }
        } else if (TimeMetaData.class.equals(cls)) {
            waterUserSetting = primaryImage.getWaterTime();
            if (waterUserSetting == null) {
                waterUserSetting = new TimeMetaData();
                primaryImage.addMetadata(waterUserSetting);
            }
        } else {
            waterUserSetting = primaryImage.getWaterUserSetting();
            if (waterUserSetting == null) {
                waterUserSetting = new UserSettingMetaData();
                primaryImage.addMetadata(waterUserSetting);
            }
        }
        if (bArr != null) {
            waterUserSetting.setData(bArr);
        }
    }

    public static HashMap b(WatermarkRemover.b bVar, o oVar) {
        byte[] bArr;
        HashMap map = new HashMap();
        p pVar = oVar.f7788r;
        if (bVar != null) {
            byte[] bArr2 = bVar.b;
            if (bArr2 != null) {
                map.put("subImage", bArr2);
            }
            byte[] bArr3 = bVar.d;
            if (bArr3 != null) {
                map.put("lensWatermark", bArr3);
            }
            byte[] bArr4 = bVar.f18234f;
            if (bArr4 != null) {
                map.put("timeWatermark", bArr4);
            }
        }
        CloudWmAttribute cloudWmAttribute = pVar.f7851m0;
        if (cloudWmAttribute != null && (bArr = cloudWmAttribute.mUserConfigData) != null && bArr.length > 0) {
            map.put("userSettingData", bArr);
        }
        return map;
    }
}
