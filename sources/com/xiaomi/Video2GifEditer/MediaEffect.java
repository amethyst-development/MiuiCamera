package com.xiaomi.Video2GifEditer;

import A.C0542c0;
import A.N;
import A3.H2;
import android.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MediaEffect {
    private static String TAG = "MediaEffect";

    public static long CreateEffect(EffectType effectType) {
        long jCreateEffectJni = CreateEffectJni(effectType.ordinal());
        Log.d(TAG, "create effect, type id: " + effectType + ", effect id:" + jCreateEffectJni);
        return jCreateEffectJni;
    }

    public static native long CreateEffectJni(int i10);

    public static long CreateSegmentEffect(String str) {
        if (H2.l(str)) {
            long jCreateSegmentEffectJni = CreateSegmentEffectJni(str);
            Log.d(TAG, "create video segment effect, type modelPath: " + str);
            return jCreateSegmentEffectJni;
        }
        Log.e(TAG, "modelPath:  " + str + " not exists!");
        return 0L;
    }

    public static native long CreateSegmentEffectJni(String str);

    public static void DestoryEffect(long j10) {
        DestoryEffectJni(j10);
        C0542c0.o(j10, "destory effect id: ", TAG);
    }

    public static native void DestoryEffectJni(long j10);

    public static void SetCoverCallback(long j10, EffectCoverNotifier effectCoverNotifier) {
        Log.d(TAG, "set EffectCoverCallback");
        SetCoverCallbackJni(j10, effectCoverNotifier);
    }

    public static native void SetCoverCallbackJni(long j10, EffectCoverNotifier effectCoverNotifier);

    public static void SetFilterCallback(long j10, EffectNotifier effectNotifier) {
        Log.d(TAG, "Register filter callback");
        SetFilterCallbackJni(j10, effectNotifier);
    }

    public static native void SetFilterCallbackJni(long j10, EffectNotifier effectNotifier);

    public static boolean SetParamsForAudioTrack(long j10, Map<String, String> map) {
        String[] strArr;
        C0542c0.o(j10, "set param for audio track  id: ", TAG);
        int i10 = 0;
        if (map == null || map.size() == 0) {
            Log.d(TAG, "Param Map: <null, null>");
            strArr = new String[0];
        } else {
            strArr = new String[map.size() * 2];
            for (String str : map.keySet()) {
                String str2 = TAG;
                StringBuilder sbI = N.i("Param Map: <", str, ", ");
                sbI.append(map.get(str));
                sbI.append(">");
                Log.d(str2, sbI.toString());
                int i11 = i10 * 2;
                strArr[i11] = str.toLowerCase();
                strArr[i11 + 1] = map.get(str);
                i10++;
            }
        }
        return SetParamsForAudioTrackJni(j10, strArr);
    }

    public static native boolean SetParamsForAudioTrackJni(long j10, String[] strArr);

    public static boolean SetParamsForEffect(EffectType effectType, long j10, Map<String, String> map) {
        String[] strArr;
        Log.d(TAG, "set param for effect, effect type: " + effectType + ", effect id: " + j10);
        int i10 = 0;
        if (map == null || map.size() == 0) {
            Log.d(TAG, "Param Map: <null, null>");
            strArr = new String[0];
        } else {
            strArr = new String[map.size() * 2];
            for (String str : map.keySet()) {
                String str2 = TAG;
                StringBuilder sbI = N.i("Param Map: <", str, ", ");
                sbI.append(map.get(str));
                sbI.append(">");
                Log.d(str2, sbI.toString());
                int i11 = i10 * 2;
                strArr[i11] = str.toLowerCase();
                strArr[i11 + 1] = map.get(str);
                i10++;
            }
        }
        return SetParamsForEffectJni(effectType.ordinal(), j10, strArr);
    }

    public static native boolean SetParamsForEffectJni(int i10, long j10, String[] strArr);
}
