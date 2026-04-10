package vb;

import A.C0589l2;
import A.N2;
import A.W;
import V1.A;
import android.media.AudioManager;
import android.media.MediaFormat;
import android.os.SystemProperties;
import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import p9.C3147a;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class w {
    public static ByteBuffer a(int i10, int i11) {
        int i12;
        switch (i10) {
            case 11025:
                i12 = 10;
                break;
            case 12000:
                i12 = 9;
                break;
            case AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND /* 16000 */:
                i12 = 8;
                break;
            case 22050:
                i12 = 7;
                break;
            case 24000:
                i12 = 6;
                break;
            case 32000:
                i12 = 5;
                break;
            case 44100:
                i12 = 4;
                break;
            case OpusUtil.SAMPLE_RATE /* 48000 */:
                i12 = 3;
                break;
            case 64000:
                i12 = 2;
                break;
            case 88200:
                i12 = 1;
                break;
            case 96000:
                i12 = 0;
                break;
            default:
                i12 = 15;
                break;
        }
        short s9 = (short) (((i12 & 255) << 7) | 4096 | (((i11 != 1 ? i11 != 2 ? 0 : 2 : 1) & 255) << 3));
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[]{(byte) (s9 >> 8), (byte) s9});
        Log.d("CED_RecorderUtils", "csd_0 = " + byteBufferWrap + ", " + byteBufferWrap.limit(), new Object[0]);
        return byteBufferWrap;
    }

    public static int b(int[] iArr) {
        Log.i("CED_RecorderUtils", A.g(new StringBuilder("getAudioConfig getChannelMask "), iArr), new Object[0]);
        if (!g(iArr) || iArr == null || iArr.length < 3) {
            return -1;
        }
        return iArr[2];
    }

    public static long c(MediaFormat mediaFormat) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLimit = 0;
        for (String str : mediaFormat.getKeys()) {
            if (5 == mediaFormat.getValueTypeForKey(str)) {
                jLimit += (long) mediaFormat.getByteBuffer(str).limit();
            }
        }
        Log.d("CED_RecorderUtils", W.a(jCurrentTimeMillis, "Ms", C0589l2.c(jLimit, "getSizeFromFormat size = ", ", ")), new Object[0]);
        return jLimit;
    }

    public static long d() {
        return (System.nanoTime() / 1000) / 1000;
    }

    public static long e() {
        return System.nanoTime() / 1000;
    }

    public static String f(int i10) {
        switch (i10) {
            case 1:
                return MimeTypes.VIDEO_H263;
            case 2:
                return MimeTypes.VIDEO_H264;
            case 3:
                return MimeTypes.VIDEO_MP4V;
            case 4:
                return MimeTypes.VIDEO_VP8;
            case 5:
            default:
                return MimeTypes.VIDEO_H265;
            case 6:
                return MimeTypes.VIDEO_VP9;
            case 7:
                return MimeTypes.VIDEO_DOLBY_VISION;
            case 8:
                return MimeTypes.VIDEO_AV1;
        }
    }

    public static boolean g(int[] iArr) {
        Log.d("CED_RecorderUtils", "isAPMUnit audioConfig = " + iArr, new Object[0]);
        return iArr != null && SystemProperties.getInt("ro.vendor.audio.unite.record.type", 0) == 1;
    }

    @JacocoForceIgnore
    public static boolean h(int i10, int i11) {
        if (i11 > 2) {
            return false;
        }
        if (!SystemProperties.getBoolean("ro.miui.support_audiorecord_compress", false)) {
            Log.i("CED_RecorderUtils", "AudioRecord FrameWork not support compress-input", new Object[0]);
            return false;
        }
        if (!C3594c.f29865k) {
            return SystemProperties.getBoolean("vendor.audio.compress_capture.enabled", false) && SystemProperties.getBoolean("vendor.audio.compress_capture.aac", false) && i10 <= 48000;
        }
        String parameters = ((AudioManager) C3147a.f27471a.getSystemService("audio")).getParameters("USB_AUDIO_OFFLOAD_STATE");
        Log.d("CED_RecorderUtils", N2.g("getAudioConfig USB_AUDIO_OFFLOAD_STATE: ", parameters), new Object[0]);
        return !(TextUtils.isEmpty(parameters) ? false : parameters.contains(SessionDescription.SUPPORTED_SDP_VERSION));
    }
}
