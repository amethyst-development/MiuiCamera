package com.xiaomi.inceptionmediaprocess;

import A.C0542c0;
import A.C0589l2;
import A.N;
import android.util.Log;
import androidx.appcompat.widget.a;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MediaEffectGraph {
    private static String TAG = "MediaEffectGraph";
    private long mGraphLine;

    public MediaEffectGraph() {
        Log.d(TAG, " ");
        this.mGraphLine = 0L;
    }

    private static native long AddAudioTrackJni(String str, boolean z4);

    private static native boolean AddEffectJni(long j10, long j11);

    private static native void AddSourceAndEffectByTemplateJni(String[] strArr, String str);

    private static native void AddSourcesAndEffectBySourcesPathJni(String[] strArr, float[] fArr);

    private static native boolean AddTransitionEffectJni(long j10, long j11, long j12);

    private static native boolean AddVideoBackGroudJni(String str);

    private static native long AddVideoSourceJni(String str);

    private static native long ConstructMediaEffectGraphJni();

    private static native void DestructMediaEffectGraphJni();

    private static native boolean RemoveAudioTrackJni(long j10);

    private static native boolean RemoveEffectJni(long j10, long j11);

    private static native boolean RemoveTransitionEffectJni(long j10, long j11, long j12);

    private static native boolean RemoveVideoBackGroudJni();

    private static native boolean RemoveVideoSourceJni(long j10);

    private static native void SetAudioMuteJni(boolean z4);

    private static native void SetCurrentSourceJni(long j10);

    private static native boolean SetParamsForVideoSourceJni(long j10, String[] strArr);

    private static native boolean SwapVideoSourceJni(long j10, long j11);

    public long AddAudioTrack(String str, boolean z4) {
        Log.d(TAG, "add video source: " + str + " play loop: " + z4);
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null, failed add audio source: " + str);
            return 0L;
        }
        long jAddAudioTrackJni = AddAudioTrackJni(str, z4);
        Log.d(TAG, "add audio source: " + jAddAudioTrackJni + "--" + str);
        return jAddAudioTrackJni;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean AddEffect(long j10, long j11) {
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null, add effect failed!");
            return false;
        }
        a.j(j11, TAG, C0589l2.c(j10, "add effect: ", ", "));
        return AddEffectJni(j10, j11);
    }

    public void AddSourceAndEffectByTemplate(String[] strArr, String str) {
        AddSourceAndEffectByTemplateJni(strArr, str);
    }

    public void AddSourcesAndEffectBySourcesPath(String[] strArr, float[] fArr) {
        AddSourcesAndEffectBySourcesPathJni(strArr, fArr);
    }

    public boolean AddVideoBackGroud(String str) {
        Log.d(TAG, "add video backgroud: " + str);
        if (this.mGraphLine != 0) {
            return AddVideoBackGroudJni(str);
        }
        Log.e(TAG, "GraphLine is null, failed add video backgroud: " + str);
        return false;
    }

    public long AddVideoSource(String str) {
        Log.d(TAG, "add video source: " + str);
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null, failed add video source: " + str);
            return 0L;
        }
        long jAddVideoSourceJni = AddVideoSourceJni(str);
        Log.d(TAG, "add video source: " + jAddVideoSourceJni + "--" + str);
        return jAddVideoSourceJni;
    }

    public void ConstructMediaEffectGraph() {
        this.mGraphLine = ConstructMediaEffectGraphJni();
        Log.d(TAG, "Construct: ");
    }

    public void DestructMediaEffectGraph() {
        Log.d(TAG, "Destruct");
        this.mGraphLine = 0L;
        DestructMediaEffectGraphJni();
    }

    public long GetGraphLine() {
        return this.mGraphLine;
    }

    public boolean RemoveAudioTrack(long j10) {
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null , failed remove video source!");
            return false;
        }
        C0542c0.o(j10, "remove video source: ", TAG);
        return RemoveAudioTrackJni(j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean RemoveEffect(long j10, long j11) {
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null, remove effect failed!");
            return false;
        }
        a.j(j11, TAG, C0589l2.c(j10, "remove effect: ", ", "));
        return RemoveEffectJni(j10, j11);
    }

    public boolean RemoveVideoBackGroud() {
        Log.d(TAG, "remove video backgroud");
        if (this.mGraphLine != 0) {
            return RemoveVideoBackGroudJni();
        }
        Log.e(TAG, "GraphLine is null , failed remove video backgroud!");
        return false;
    }

    public boolean RemoveVideoSource(long j10) {
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null , failed remove video source!");
            return false;
        }
        C0542c0.o(j10, "remove video source: ", TAG);
        return RemoveVideoSourceJni(j10);
    }

    public void SetAudioMute(boolean z4) {
        Log.d(TAG, "SetAudioMute: " + z4);
        SetAudioMuteJni(z4);
    }

    public void SetCurrentSource(long j10) {
        C0542c0.o(j10, "set current source id: ", TAG);
        SetCurrentSourceJni(j10);
    }

    public boolean SetParamsForVideoSource(long j10, Map<String, String> map) {
        String[] strArr;
        C0542c0.o(j10, "set param for source, source id: ", TAG);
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
        return SetParamsForVideoSourceJni(j10, strArr);
    }

    public boolean SwapVideoSource(long j10, long j11) {
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null , failed Swap video source!");
            return false;
        }
        a.j(j11, TAG, C0589l2.c(j10, "Swap video source: ", ", "));
        return SwapVideoSourceJni(j10, j11);
    }

    public boolean AddEffect(long j10, long j11, long j12) {
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null, add effect failed! ");
            return false;
        }
        String str = TAG;
        StringBuilder sbC = C0589l2.c(j10, "add effect: ", ", ");
        sbC.append(j11);
        sbC.append(", ");
        sbC.append(j12);
        Log.d(str, sbC.toString());
        return AddTransitionEffectJni(j10, j11, j12);
    }

    public boolean RemoveEffect(long j10, long j11, long j12) {
        if (this.mGraphLine == 0) {
            Log.e(TAG, "GraphLine is null, remove effect failed!");
            return false;
        }
        String str = TAG;
        StringBuilder sbC = C0589l2.c(j10, "remove effect: ", ", ");
        sbC.append(j11);
        sbC.append(", ");
        sbC.append(j12);
        Log.d(str, sbC.toString());
        return RemoveTransitionEffectJni(j10, j11, j12);
    }
}
