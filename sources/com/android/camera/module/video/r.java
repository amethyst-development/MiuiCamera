package com.android.camera.module.video;

import A.C0557f0;
import A.C0557f0.a;
import A.N3;
import A.O;
import S3.g;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioTrack;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.xiaomi.camera.basic.Global;
import j4.C2792a;
import j6.C2796a;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Optional;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends BroadcastReceiver implements S3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15788a;
    public C0557f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15789c;
    public WeakReference<ActivityBase> d;

    @Override // S3.e
    public final void E4(Context context, int i10) {
        N3.e(i10, true);
        boolean zG = Z.a.f().g("pref_karaoke_key", false);
        Optional<S3.e> optionalImpl = S3.e.impl();
        if ((!optionalImpl.isPresent() || optionalImpl.get().tc()) && N3.b(i10)) {
            Log.d("SoundSetting", O.b("Karaoke state = ", zG), new Object[0]);
        } else {
            zG = false;
        }
        if (zG) {
            Log.d("KaraokeController", "openKaraoke", new Object[0]);
            if (this.b == null) {
                C0557f0 c0557f0 = new C0557f0();
                c0557f0.f296f = c0557f0.new a();
                c0557f0.f294a = null;
                c0557f0.d = false;
                int minBufferSize = AudioTrack.getMinBufferSize(OpusUtil.SAMPLE_RATE, 4, 2);
                c0557f0.b = minBufferSize;
                if (minBufferSize > 0) {
                    short[] sArr = new short[minBufferSize];
                    c0557f0.f295c = sArr;
                    Arrays.fill(sArr, (short) 0);
                } else {
                    Log.e("MiuiAudioMonitor", "AudioTrack.getMinBufferSize is error when init audio:", Integer.valueOf(minBufferSize));
                }
                this.b = c0557f0;
            }
            if (N3.b(i10)) {
                Log.d("SoundSetting", "openKaraokeEquipment ->:enable", new Object[0]);
                C2792a.a().setParameters("audio_karaoke_ktvmode=".concat("enable"));
            }
            this.f15788a = true;
            C0557f0 c0557f02 = this.b;
            if (c0557f02 != null && !c0557f02.d) {
                c0557f02.d = true;
                try {
                    Log.w("MiuiAudioMonitor", "startThread ...", new Object[0]);
                    Thread thread = c0557f02.e;
                    if (thread != null && Thread.State.RUNNABLE == thread.getState()) {
                        try {
                            c0557f02.e.interrupt();
                        } catch (Exception e) {
                            Log.w("MiuiAudioMonitor", e);
                        }
                    }
                    Thread thread2 = c0557f02.e;
                    if (thread2 == null || !thread2.isAlive()) {
                        c0557f02.e = new Thread(c0557f02.f296f);
                    }
                    c0557f02.e.start();
                } catch (Exception e2) {
                    Log.w("MiuiAudioMonitor", e2);
                }
            }
            C2792a.a().setParameters("audio_karaoke_volume=15");
            boolean zG2 = Z.a.f().g("pref_karaoke_key", false);
            Log.d("SoundSetting", O.b("openKaraokeState  = ", zG2), new Object[0]);
            if (N3.b(i10) && zG2) {
                C2792a.a().setParameters("audio_karaoke_enable=1");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.HEADSET_PLUG") && intent.hasExtra("state")) {
            Log.d("KaraokeController", "karaoke get  = " + intent.getIntExtra("state", 0), new Object[0]);
            if (intent.getIntExtra("state", 0) == 0) {
                this.f15789c = false;
                rd(context, this.d.get().Zh());
            } else if (intent.getIntExtra("state", 0) == 1) {
                this.f15789c = true;
                J j10 = this.d.get().Si().f18266i;
                if (j10 == null || !j10.isRecording()) {
                    return;
                }
                E4(context, this.d.get().Zh());
            }
        }
    }

    @Override // S3.e
    public final void rd(Context context, int i10) {
        N3.e(i10, false);
        Log.d("KaraokeController", "closeKaraoke", new Object[0]);
        if (this.f15788a) {
            this.f15788a = false;
            C0557f0 c0557f0 = this.b;
            if (c0557f0 != null && c0557f0.d) {
                c0557f0.d = false;
                try {
                    Log.w("MiuiAudioMonitor", "destroyThread ...", new Object[0]);
                    Thread thread = c0557f0.e;
                    if (thread != null && Thread.State.RUNNABLE == thread.getState()) {
                        try {
                            c0557f0.e.interrupt();
                        } catch (Exception e) {
                            Log.w("MiuiAudioMonitor", e);
                        }
                    }
                    AudioTrack audioTrack = c0557f0.f294a;
                    if (audioTrack != null) {
                        int state = audioTrack.getState();
                        AudioTrack audioTrack2 = c0557f0.f294a;
                        if (state == 1) {
                            audioTrack2.stop();
                        }
                        Log.w("MiuiAudioMonitor", "RELEASE AUDIO TRACK ...", new Object[0]);
                        c0557f0.f294a.release();
                        c0557f0.f294a = null;
                    }
                } catch (Exception e2) {
                    Log.e("MiuiAudioMonitor", "exception when stop audio :", e2);
                }
            }
            boolean zG = Z.a.f().g("pref_karaoke_key", false);
            Log.d("SoundSetting", "closeKaraoke", new Object[0]);
            if (N3.b(i10) && zG) {
                Log.d("SoundSetting", "closeKaraokeState  =  0", new Object[0]);
                C2792a.a().setParameters("audio_karaoke_enable=0");
            }
            if (N3.b(i10)) {
                Log.d("SoundSetting", "closeKaraokeEquipment  = disabled", new Object[0]);
                C2792a.a().setParameters("audio_karaoke_ktvmode=".concat("disable"));
            }
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(S3.e.class, this);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C2792a.d()) {
            Log.d("KaraokeController", "Karaoke is not supported", new Object[0]);
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        Global.getApplication().registerReceiver(this, intentFilter, C2796a.d());
    }

    @Override // S3.e
    public final boolean tc() {
        return this.f15789c;
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(S3.e.class, this);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C2792a.d()) {
            Global.getApplication().unregisterReceiver(this);
        } else {
            Log.d("KaraokeController", "Karaoke is not supported", new Object[0]);
        }
    }
}
