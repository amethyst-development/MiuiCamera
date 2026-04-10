package A;

import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;

/* JADX INFO: loaded from: classes.dex */
public final class R3 {
    public static boolean a() {
        String strB = Wb.f.b("persist.sys.invisible_mode", "");
        Log.d("SystemSettingsUtils", N2.g("isTurnOnInvisibleMode: ", strB), new Object[0]);
        return TextUtils.equals(strB, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }
}
