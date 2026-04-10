package net.majorkernelpanic.streaming.hw;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"InlinedApi"})
public class CodecManager {
    public static final String TAG = "CodecManager";
    public static final int[] SUPPORTED_COLOR_FORMATS = {21, 39, 19, 20, 2130706688};
    private static Codec[] sEncoders = null;
    private static Codec[] sDecoders = null;

    public static class Codec {
        public Integer[] formats;
        public boolean isHardwareAccelerated;
        public String name;

        public Codec(String str, Integer[] numArr, boolean z4) {
            this.name = str;
            this.formats = numArr;
            this.isHardwareAccelerated = z4;
        }
    }

    @SuppressLint({"NewApi"})
    public static synchronized Codec[] findDecodersForMimeType(String str) {
        try {
            Codec[] codecArr = sDecoders;
            if (codecArr != null) {
                return codecArr;
            }
            ArrayList arrayList = new ArrayList();
            for (int codecCount = MediaCodecList.getCodecCount() - 1; codecCount >= 0; codecCount--) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(codecCount);
                if (!codecInfoAt.isEncoder()) {
                    for (String str2 : codecInfoAt.getSupportedTypes()) {
                        if (str2.equalsIgnoreCase(str)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                                HashSet hashSet = new HashSet();
                                int i10 = 0;
                                while (true) {
                                    int[] iArr = capabilitiesForType.colorFormats;
                                    if (i10 >= iArr.length) {
                                        break;
                                    }
                                    int i11 = iArr[i10];
                                    for (int i12 : SUPPORTED_COLOR_FORMATS) {
                                        if (i11 == i12) {
                                            hashSet.add(Integer.valueOf(i11));
                                        }
                                    }
                                    i10++;
                                }
                                arrayList.add(new Codec(codecInfoAt.getName(), (Integer[]) hashSet.toArray(new Integer[0]), isHardwareAccelerated(codecInfoAt)));
                            } catch (Exception e) {
                                Log.wtf(TAG, e);
                            }
                        }
                    }
                }
            }
            sDecoders = (Codec[]) arrayList.toArray(new Codec[0]);
            int i13 = 0;
            while (true) {
                Codec[] codecArr2 = sDecoders;
                if (i13 >= codecArr2.length) {
                    return codecArr2;
                }
                if (codecArr2[i13].name.equalsIgnoreCase("omx.google.h264.decoder")) {
                    Codec[] codecArr3 = sDecoders;
                    Codec codec = codecArr3[0];
                    codecArr3[0] = codecArr3[i13];
                    codecArr3[i13] = codec;
                }
                i13++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @SuppressLint({"NewApi"})
    public static synchronized Codec[] findEncodersForMimeType(String str) {
        try {
            Codec[] codecArr = sEncoders;
            if (codecArr != null) {
                return codecArr;
            }
            ArrayList arrayList = new ArrayList();
            for (int codecCount = MediaCodecList.getCodecCount() - 1; codecCount >= 0; codecCount--) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(codecCount);
                if (codecInfoAt.isEncoder()) {
                    for (String str2 : codecInfoAt.getSupportedTypes()) {
                        if (str2.equalsIgnoreCase(str)) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                                HashSet hashSet = new HashSet();
                                int i10 = 0;
                                while (true) {
                                    int[] iArr = capabilitiesForType.colorFormats;
                                    if (i10 >= iArr.length) {
                                        break;
                                    }
                                    int i11 = iArr[i10];
                                    for (int i12 : SUPPORTED_COLOR_FORMATS) {
                                        if (i11 == i12) {
                                            hashSet.add(Integer.valueOf(i11));
                                        }
                                    }
                                    i10++;
                                }
                                arrayList.add(new Codec(codecInfoAt.getName(), (Integer[]) hashSet.toArray(new Integer[0]), isHardwareAccelerated(codecInfoAt)));
                            } catch (Exception e) {
                                Log.wtf(TAG, e);
                            }
                        }
                    }
                }
            }
            Codec[] codecArr2 = (Codec[]) arrayList.toArray(new Codec[0]);
            sEncoders = codecArr2;
            return codecArr2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static boolean isHardwareAccelerated(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }
}
