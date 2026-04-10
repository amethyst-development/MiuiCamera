package V2;

import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.MarketDownloadInfo;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.MarketFontText;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.MarketResponse;
import kotlin.Metadata;
import okhttp3.CacheControl;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import z8.C3763c;
import zj.s;
import zj.x;
import zj.y;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH'J\u001e\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u00032\b\b\u0001\u0010\f\u001a\u00020\u0007H'J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u0007H'¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/mark/FontMarketApiService;", "", "requestMarketFontList", "Lcom/miui/mediaeditor/apiservice/ApiObservable;", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/mark/MarketResponse;", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/mark/MarketFontText;", IjkMediaMeta.IJKM_KEY_LANGUAGE, "", "cacheControl", "Lokhttp3/CacheControl;", "requestMarketFont", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/mark/MarketDownloadInfo;", "url", "downloadMarketFont", "Lokhttp3/ResponseBody;", "downloadUrl", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @zj.f("/thm/page/v3/album-font-{lang}")
    C3763c<MarketResponse<MarketFontText>> a(@s("lang") String str, @x CacheControl cacheControl);

    @zj.f
    C3763c<MarketResponse<MarketDownloadInfo>> b(@y String str);
}
