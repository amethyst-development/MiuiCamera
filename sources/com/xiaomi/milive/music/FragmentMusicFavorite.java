package com.xiaomi.milive.music;

import F1.z;
import I2.p;
import Qc.x;
import androidx.annotation.NonNull;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentMusicFavorite extends FragmentLiveBaseMusic {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f19222m;

    public FragmentMusicFavorite(x xVar) {
        super(xVar);
        this.f19222m = new ArrayList();
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final void Gd() {
        this.f19196j.add(Observable.create(new p(this, 3)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribeOn(Schedulers.io()).subscribe(new z(this, 2)));
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final String Zc() {
        return this.TAG;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 223;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMusicFavorite";
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final int getType() {
        return 1;
    }
}
