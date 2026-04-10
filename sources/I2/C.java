package I2;

import androidx.exifinterface.media.ExifInterface;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.ui.PreviewListPreference;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3652a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f3652a = i10;
        this.b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Object obj3 = this.b;
        switch (this.f3652a) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                int i10 = WmSettingFragment.f15131B0;
                WmSettingFragment wmSettingFragment = (WmSettingFragment) obj3;
                wmSettingFragment.getClass();
                String strSubstring = str.substring(str.lastIndexOf(95) + 1);
                strSubstring.getClass();
                PreviewListPreference previewListPreference = !strSubstring.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? !strSubstring.equals(ExifInterface.GPS_MEASUREMENT_2D) ? null : (PreviewListPreference) wmSettingFragment.findPreference("pref_watermark_mix_text_2_key") : (PreviewListPreference) wmSettingFragment.findPreference("pref_watermark_mix_text_1_key");
                if (previewListPreference != null) {
                    if (!wmSettingFragment.f15146q0 && (str2.equals("off") || str2.equals("location_latlng") || str2.equals("location_address"))) {
                        previewListPreference.setValue(SessionDescription.SUPPORTED_SDP_VERSION);
                        wmSettingFragment.f15145p0.i(strSubstring, false);
                        break;
                    } else {
                        str2.getClass();
                        switch (str2) {
                            case "custom_text":
                                previewListPreference.setValue(ExifInterface.GPS_MEASUREMENT_3D);
                                break;
                            case "location_latlng":
                                previewListPreference.setValue(ExifInterface.GPS_MEASUREMENT_2D);
                                break;
                            case "exif":
                                previewListPreference.setValue("4");
                                break;
                            case "time":
                                previewListPreference.setValue(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                                break;
                            default:
                                previewListPreference.setValue(SessionDescription.SUPPORTED_SDP_VERSION);
                                break;
                        }
                    }
                }
                break;
            default:
                OfflineImageDataZipper.lambda$getParallelTaskSize$0((AtomicInteger) obj3, (Long) obj, (P9.o) obj2);
                break;
        }
    }
}
