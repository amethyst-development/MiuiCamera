package vb;

import A.B2;
import A.C0644w3;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Process;
import android.os.SystemProperties;
import android.util.Pair;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.gms.common.Scopes;
import java.util.concurrent.Callable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Callable<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f29260a;

    public g(k kVar) {
        this.f29260a = kVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final Boolean call() throws Exception {
        int i10;
        int i11;
        float f10;
        Pair<Integer, Integer> pair;
        Process.setThreadPriority(-19);
        k kVar = this.f29260a;
        String str = kVar.f29289f;
        Log.d(str, "initVideo()", new Object[0]);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(w.f(kVar.e.f29343g), kVar.e.f29347k.getWidth(), kVar.e.f29347k.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", kVar.e.f29346j);
        mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, kVar.e.f29344h);
        int i12 = 1;
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        mediaFormatCreateVideoFormat.setInteger("priority", 0);
        q qVar = kVar.e;
        if (qVar != null) {
            Pair<Integer, Integer> pair2 = qVar.f29345i;
            if (pair2 != null) {
                mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, ((Integer) pair2.first).intValue());
                mediaFormatCreateVideoFormat.setInteger(com.xiaomi.onetrack.b.a.d, ((Integer) kVar.e.f29345i.second).intValue());
            }
            double d = kVar.e.f29349m;
            if (d > 0.0d) {
                mediaFormatCreateVideoFormat.setFloat("capture-rate", (float) d);
                Log.d(str, "setMediaFormatParams setCaptureRate = " + ((float) kVar.e.f29349m), new Object[0]);
            }
            for (String str2 : kVar.e.f29354r) {
                String[] strArrSplit = str2.split("=");
                Log.d(str, "setMediaFormatParams " + strArrSplit[0] + ":" + strArrSplit[i12], new Object[0]);
                if (str2.startsWith("video-param-i-frames-interval=")) {
                    mediaFormatCreateVideoFormat.setFloat("i-frame-interval", Float.valueOf(strArrSplit[i12]).floatValue());
                }
                if (str2.startsWith("video-param-encoding-bframe=") && i12 == Integer.valueOf(strArrSplit[i12]).intValue() && !C3594c.f29863i) {
                    mediaFormatCreateVideoFormat.setString("ts-schema", "android.generic.1+1");
                }
                if (str2.startsWith("vendor.qti-ext-enc-entropy-mode.value") && Integer.valueOf(strArrSplit[i12]).intValue() != i12) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-entropy-mode.value", Integer.valueOf(strArrSplit[i12]).intValue());
                }
                if (SystemProperties.getInt("debug.sfr.enable.nall", 0) == i12 && str2.startsWith("vendor.mtk.venc.nal.length.prefer")) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.mtk.venc.nal.length.prefer", Integer.valueOf(strArrSplit[i12]).intValue());
                }
                if (SystemProperties.getInt("debug.sfr.enable.nall", 0) == 1 && str2.startsWith("vendor.mtk.venc.nal.length.bytes")) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.mtk.venc.nal.length.bytes", Integer.valueOf(strArrSplit[1]).intValue());
                }
                if (str2.startsWith("video-param-mirror-state")) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-preprocess-mirror.flip", Integer.valueOf(strArrSplit[1]).intValue());
                }
                if (str2.startsWith("vendor.qti-ext-enc-chroma-qp-offset.value")) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-chroma-qp-offset.value", Integer.valueOf(strArrSplit[1]).intValue());
                }
                if (str2.startsWith("vendor.qti-ext-enc-content-adaptive-mode.value")) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-content-adaptive-mode.value", Integer.valueOf(strArrSplit[1]).intValue());
                }
                i12 = 1;
            }
            if (C3594c.f29863i) {
                q qVar2 = kVar.e;
                if (qVar2.f29355s && (pair = qVar2.f29345i) != null && (((Integer) pair.first).intValue() == 4096 || ((Integer) kVar.e.f29345i.first).intValue() == 2)) {
                    Log.d(str, "mtk sethdr10", new Object[0]);
                    if (Build.VERSION.SDK_INT > 34) {
                        mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, 8192);
                    } else {
                        mediaFormatCreateVideoFormat.setInteger("vendor.mtk.ext.venc.hdr.feature-on", 1);
                    }
                }
            }
        }
        float fFloatValue = mediaFormatCreateVideoFormat.getNumber("frame-rate").floatValue();
        float fFloatValue2 = mediaFormatCreateVideoFormat.getNumber("capture-rate", 0).floatValue();
        if (fFloatValue2 > 0.0f) {
            mediaFormatCreateVideoFormat.setFloat("operating-rate", fFloatValue2);
            if (fFloatValue / fFloatValue2 >= 1.9d) {
                i11 = 0;
                f10 = fFloatValue;
                i10 = 2;
            } else if (fFloatValue2 > fFloatValue) {
                mediaFormatCreateVideoFormat.setInteger("high-frame-rate", 1);
                i11 = 0;
                f10 = fFloatValue2;
                i10 = 1;
            } else {
                f10 = fFloatValue;
                i10 = 1;
                i11 = 1;
            }
            Log.d(str, "setTsLayers mFrameRate = " + fFloatValue + ",mCaptureFps = " + fFloatValue2, new Object[0]);
            fFloatValue = f10;
        } else {
            i10 = 1;
            i11 = 1;
        }
        float f11 = Float.parseFloat(SystemProperties.get("ro.media.recorder-max-base-layer-fps", SessionDescription.SUPPORTED_SDP_VERSION));
        Log.d(str, "setTsLayers maxBaseLayerFps = " + f11 + ",maxPlaybackFps = " + fFloatValue, new Object[0]);
        if (f11 < ((double) 60.0f) / 0.9d) {
            f11 = 66.66667f;
        }
        for (int i13 = 1; i13 <= 8; i13++) {
            if (i13 > i10) {
                i10 = i13;
            }
            if (fFloatValue / (1 << (i13 - 1)) < f11) {
                break;
            }
        }
        Log.i(str, C0644w3.i("setTsLayers tsLayers = ", i10), new Object[0]);
        float fFloatValue3 = mediaFormatCreateVideoFormat.getNumber("i-frame-interval").floatValue();
        if (i10 > 1 && fFloatValue3 != 0.0f) {
            int iMin = Math.min(2, i10 - 1);
            mediaFormatCreateVideoFormat.setString("ts-schema", B2.e(i10 - iMin, iMin, "android.generic.", "+"));
            mediaFormatCreateVideoFormat.setInteger("android._prefer-b-frames", i11);
        }
        Log.i(str, "setVideoNalParams", new Object[0]);
        q qVar3 = kVar.e;
        if (qVar3.f29361y && qVar3.f29348l == 2 && qVar3.f29343g != 7) {
            mediaFormatCreateVideoFormat.setInteger("feature-nal-length-bitstream", 1);
            mediaFormatCreateVideoFormat.setInteger("nal-length-in-bytes", 4);
            mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-nal-length-bs.num-bytes", 4);
        }
        if (C3594c.f29864j && kVar.e.f29362z) {
            Log.d(str, "setVideoCAC 0", new Object[0]);
            mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-enc-content-adaptive-mode.value", 0);
        }
        yb.h hVar = new yb.h("Video");
        kVar.f29294k = hVar;
        hVar.f30376r = kVar.f29304u;
        hVar.e = kVar.f29266C;
        hVar.o(mediaFormatCreateVideoFormat);
        return Boolean.TRUE;
    }
}
