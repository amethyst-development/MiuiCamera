package androidx.profileinstaller;

import androidx.annotation.RestrictTo;
import java.util.Arrays;
import org.apache.poi.hslf.model.PPFont;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ProfileVersion {
    public static final int MAX_SUPPORTED_SDK = 34;
    public static final int MIN_SUPPORTED_SDK = 24;
    static final byte[] V015_S = {PPFont.FF_MODERN, 49, 53, 0};
    static final byte[] V010_P = {PPFont.FF_MODERN, 49, PPFont.FF_MODERN, 0};
    static final byte[] V009_O_MR1 = {PPFont.FF_MODERN, PPFont.FF_MODERN, 57, 0};
    static final byte[] V005_O = {PPFont.FF_MODERN, PPFont.FF_MODERN, 53, 0};
    static final byte[] V001_N = {PPFont.FF_MODERN, PPFont.FF_MODERN, 49, 0};
    static final byte[] METADATA_V001_N = {PPFont.FF_MODERN, PPFont.FF_MODERN, 49, 0};
    static final byte[] METADATA_V002 = {PPFont.FF_MODERN, PPFont.FF_MODERN, 50, 0};

    private ProfileVersion() {
    }

    public static String dexKeySeparator(byte[] bArr) {
        return (Arrays.equals(bArr, V001_N) || Arrays.equals(bArr, V005_O)) ? ":" : "!";
    }
}
