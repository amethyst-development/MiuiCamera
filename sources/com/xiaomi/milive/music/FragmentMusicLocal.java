package com.xiaomi.milive.music;

import I2.q;
import Lc.a;
import androidx.annotation.NonNull;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentMusicLocal extends FragmentLiveBaseMusic {
    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final void Gd() {
        this.f19196j.add(Observable.create(new q(this)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribeOn(Schedulers.io()).subscribe(new a(this, 1)));
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final String Zc() {
        return this.TAG;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 3536;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMusicLocal";
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final int getType() {
        return 2;
    }
}
