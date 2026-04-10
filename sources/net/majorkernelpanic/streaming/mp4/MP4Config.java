package net.majorkernelpanic.streaming.mp4;

import A.N2;
import android.util.Base64;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes7.dex */
public class MP4Config {
    public static final String TAG = "MP4Config";
    private final String mPPS;
    private final String mProfileLevel;
    private final String mSPS;
    private final String mVPS;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MP4Config(String str, String str2, String str3, String str4) {
        this.mProfileLevel = str;
        this.mSPS = str2;
        this.mPPS = str3;
        this.mVPS = str4;
    }

    public String getB64PPS() {
        return this.mPPS;
    }

    public String getB64SPS() {
        return this.mSPS;
    }

    public String getB64VPS() {
        return this.mVPS;
    }

    public String getProfileLevel() {
        return this.mProfileLevel;
    }

    public MP4Config(String str, String str2, String str3) {
        this.mSPS = str;
        this.mPPS = str2;
        this.mVPS = str3;
        String hexString = MP4Parser.toHexString(Base64.decode(str, 2), 1, 3);
        this.mProfileLevel = hexString;
        Log.d(TAG, N2.g("MP4Config: mProfileLevel = ", hexString), new Object[0]);
    }

    public MP4Config(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.mSPS = Base64.encodeToString(bArr, 0, bArr.length, 2);
        this.mPPS = Base64.encodeToString(bArr2, 0, bArr2.length, 2);
        this.mVPS = bArr3 == null ? null : Base64.encodeToString(bArr3, 0, bArr3.length, 2);
        this.mProfileLevel = MP4Parser.toHexString(bArr, 1, 3);
    }
}
