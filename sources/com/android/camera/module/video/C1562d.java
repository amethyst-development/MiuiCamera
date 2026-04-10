package com.android.camera.module.video;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import com.android.camera.log.Log;
import j4.C2792a;

/* JADX INFO: renamed from: com.android.camera.module.video.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1562d extends AudioDeviceCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f15757a;

    /* JADX INFO: renamed from: com.android.camera.module.video.d$a */
    public interface a {
        void b();
    }

    public final void a(AudioDeviceInfo[] audioDeviceInfoArr, boolean z4) {
        a aVar;
        if (this.f15757a == null) {
            return;
        }
        boolean z7 = true;
        boolean z10 = z4 || !C2792a.j();
        int length = audioDeviceInfoArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z7 = false;
                break;
            }
            AudioDeviceInfo audioDeviceInfo = audioDeviceInfoArr[i10];
            Log.d("AudioManagerAudioDeviceCallback", "Audio device added or removed: " + ((Object) audioDeviceInfo.getProductName()) + " type: " + audioDeviceInfo.getType() + " isAdd: " + z4 + " canBreakFlag: " + z10, new Object[0]);
            if (C2792a.f(audioDeviceInfo) && z10) {
                break;
            } else {
                i10++;
            }
        }
        C2792a.j();
        Log.d("AudioManagerAudioDeviceCallback", "onAudioDevicesAddedOrRemoved: " + z7 + ", isWiredHeadsetOn = " + C2792a.g(), new Object[0]);
        if (!z7 || (aVar = this.f15757a) == null) {
            return;
        }
        aVar.b();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        a(audioDeviceInfoArr, true);
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        a(audioDeviceInfoArr, false);
    }
}
