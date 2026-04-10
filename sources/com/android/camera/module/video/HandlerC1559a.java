package com.android.camera.module.video;

import D.a;
import android.graphics.Rect;
import android.media.AudioParaManger;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.VideoModule;
import w7.C3593b;

/* JADX INFO: renamed from: com.android.camera.module.video.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerC1559a extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1560b f15732a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1559a(C1560b c1560b, Looper looper) {
        super(looper);
        this.f15732a = c1560b;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        AudioParaManger audioParaManger;
        int i10 = message.what;
        C1560b c1560b = this.f15732a;
        if (i10 == 1) {
            double dDoubleValue = ((Double) message.obj).doubleValue();
            Log.d("AiAudioController", "setAudioZoomLevel = " + dDoubleValue, new Object[0]);
            D.a aVar = c1560b.b;
            if (aVar == null || (audioParaManger = aVar.f1835a) == null) {
                return;
            }
            audioParaManger.setAudioZoomLevel(dDoubleValue);
            Log.d("AiAudioParameterManager", "setAudioZoomLevel: " + dDoubleValue, new Object[0]);
            return;
        }
        if (i10 == 3) {
            Y1.e eVar = c1560b.d;
            if (eVar != null) {
                ((VideoModule.d) eVar).a(((Boolean) message.obj).booleanValue());
                return;
            }
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                if (i10 != 6) {
                    return;
                }
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.a0();
                return;
            }
            float fFloatValue = ((Float) message.obj).floatValue();
            D.a aVar2 = c1560b.b;
            if (aVar2 != null) {
                double d = fFloatValue;
                if (((Integer) D.a.f1834c.d()).intValue() < 3) {
                    Log.d("AiAudioParameterManager", "setAiAudioGainValue: mSupportedVersion is not 3.0", new Object[0]);
                    return;
                }
                AudioParaManger audioParaManger2 = aVar2.f1835a;
                if (audioParaManger2 == null) {
                    Log.d("AiAudioParameterManager", "setAiAudioGainValue: mAudioParaManager is null", new Object[0]);
                    return;
                }
                Log.d("AiAudioParameterManager", "setAiAudioGainValue: " + d, new Object[0]);
                audioParaManger2.setUserGain(d);
                return;
            }
            return;
        }
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.d0()) {
            Bundle data = message.getData();
            double[] doubleArray = data.getDoubleArray("tracker");
            int i11 = data.getInt("type");
            D.a aVar3 = c1560b.b;
            if (aVar3 != null) {
                double d10 = doubleArray[0];
                AudioParaManger audioParaManger3 = aVar3.f1835a;
                if (audioParaManger3 != null) {
                    LogC.v("AiAudioParameterManager", "setAudioFocusAzimuth: " + d10 + ", type = " + i11, new Object[0]);
                    audioParaManger3.setAudioFocusAzimuth(d10, i11);
                }
                D.a aVar4 = c1560b.b;
                double d11 = doubleArray[1];
                AudioParaManger audioParaManger4 = aVar4.f1835a;
                if (audioParaManger4 != null) {
                    LogC.v("AiAudioParameterManager", "setAudioFocusElevation: " + d11 + ", type = " + i11, new Object[0]);
                    audioParaManger4.setAudioFocusElevation(d11, i11);
                    return;
                }
                return;
            }
            return;
        }
        if (D.a.b()) {
            int i12 = message.arg1;
            Rect rect = (Rect) message.obj;
            D.a aVar5 = c1560b.b;
            aVar5.getClass();
            a.C0017a c0017a = D.a.f1834c;
            if (((Integer) c0017a.d()).intValue() < 2) {
                Log.d("AiAudioParameterManager", "setViewRegion: mSupportedVersion is not 2.0", new Object[0]);
            } else {
                AudioParaManger audioParaManger5 = aVar5.f1835a;
                if (audioParaManger5 == null) {
                    Log.d("AiAudioParameterManager", "setViewRegion: mAudioParaManager is null", new Object[0]);
                } else {
                    audioParaManger5.setViewRegion(0, 0, 1080, 1920, i12);
                }
            }
            D.a aVar6 = c1560b.b;
            int i13 = rect.left;
            int i14 = rect.top;
            int i15 = rect.right;
            int i16 = rect.bottom;
            aVar6.getClass();
            if (((Integer) c0017a.d()).intValue() < 2) {
                Log.d("AiAudioParameterManager", "setFocusRegion: mSupportedVersion is not 2.0", new Object[0]);
            } else {
                AudioParaManger audioParaManger6 = aVar6.f1835a;
                if (audioParaManger6 == null) {
                    Log.d("AiAudioParameterManager", "setFocusRegion: mAudioParaManager is null", new Object[0]);
                } else {
                    audioParaManger6.setFocusRegion(i13, i14, i15, i16, i12);
                }
            }
            Log.d("AiAudioController", "setTrackRect rect = " + rect + ", type = " + i12, new Object[0]);
        }
    }
}
