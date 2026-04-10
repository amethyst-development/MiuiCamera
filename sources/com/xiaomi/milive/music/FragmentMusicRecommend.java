package com.xiaomi.milive.music;

import A.W;
import A.X;
import A.b4;
import A3.C0680f;
import A3.D2;
import A3.Q;
import A3.n2;
import E2.e;
import Eh.a;
import Fc.g;
import Pc.d;
import Pc.f;
import Qc.m;
import Qc.n;
import Qc.o;
import Qc.p;
import Qc.q;
import Qc.w;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import b3.C1341a;
import c4.r;
import c4.t;
import com.android.camera.R;
import com.android.camera.data.data.s;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.log.Log;
import com.xiaomi.milive.data.MusicItem;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentMusicRecommend extends FragmentLiveBaseMusic {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f19237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public VMResource f19238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f19239o;

    public static /* synthetic */ void Yf(FragmentMusicRecommend fragmentMusicRecommend, Throwable th2) {
        fragmentMusicRecommend.ah();
        Log.e(fragmentMusicRecommend.TAG, X.j(th2, new StringBuilder("PullNewError: ")), new Object[0]);
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final void Ac(MusicItem musicItem) {
        if (musicItem.getCurrentState() != 0) {
            return;
        }
        if (!a.d()) {
            Log.d(this.TAG, "check network", new Object[0]);
            b4.c(getContext(), R.string.fqc, false);
            return;
        }
        this.f19194h = musicItem;
        Rc.a.impl().ifPresent(new C0680f(15));
        w.f8082a = musicItem;
        w.b = 0;
        s.e(0L, null, null);
        if (this.f19238n == null) {
            VMResource vMResource = (VMResource) Z.a.d().a(VMResource.class);
            this.f19238n = vMResource;
            vMResource.startObservable(this, new e(this, 1));
        }
        this.f19196j.add(Observable.create(new o(this, musicItem, new WeakReference(getContext()))).map(new p()).observeOn(AndroidSchedulers.mainThread()).subscribe(new g(this, 2), new q(this, 0)));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Eg() {
        Log.d(this.TAG, "initList: ", new Object[0]);
        ArrayList arrayList = this.f19239o;
        arrayList.clear();
        if (this.f19237m.b.size() > 0) {
            for (int i10 = 0; i10 < this.f19237m.b.size(); i10++) {
                arrayList.add(this.f19237m.b(i10));
            }
        }
        this.b.setVisibility(8);
        MusicItem musicItemA = w.a();
        if (arrayList.contains(musicItemA)) {
            this.d.scrollToPosition(arrayList.indexOf(musicItemA));
        }
        LiveMasterMusicAdapter liveMasterMusicAdapter = this.f19192f;
        if (liveMasterMusicAdapter != null) {
            liveMasterMusicAdapter.notifyDataSetChanged();
        } else {
            ud(arrayList);
            this.d.setAdapter(this.f19192f);
        }
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final void Gd() {
        int i10 = 0;
        f fVar = (f) Z.a.d().a(f.class);
        d dVar = fVar.f7932a;
        if (dVar == null) {
            dVar = null;
        }
        this.f19237m = dVar;
        if (dVar == null || dVar.f11664c || fVar.b) {
            String strH = W.h(new StringBuilder(), Oc.a.e, "music.json");
            String strH2 = W.h(new StringBuilder(), Oc.a.f6185f, "music.json");
            String str = Pc.e.f7931a;
            String strH3 = W.h(new StringBuilder("https://cdn.cnbj1.fds.api.mi-img.com/cloud/music/"), Pc.e.f7931a, "music.json");
            File file = new File(strH);
            boolean zExists = file.exists();
            this.b.setVisibility(0);
            this.f19191c.setText(R.string.fq4);
            if (file.exists() && System.currentTimeMillis() - file.lastModified() < DateUtil.DAY_MILLISECONDS) {
                ah();
            } else if (a.d()) {
                fVar.b = false;
                this.f19196j.add(new t(strH3, strH2).h(strH2).subscribe(new m(this, strH2, file, i10), new Q(this, 4)));
            } else {
                Log.d(this.TAG, "pullNewList: network is unavailable", new Object[0]);
                ah();
                fVar.b = true;
                if (!zExists) {
                    b4.c(getContext(), R.string.fqc, false);
                }
            }
        } else {
            Eg();
        }
        MusicItem musicItemA = w.a();
        String str2 = s.a()[1];
        if (this.f19237m != null) {
            if ((musicItemA == null || !musicItemA.f15870id.equals(str2)) && !TextUtils.isEmpty(str2)) {
                for (int i11 = 0; i11 < this.f19237m.b.size(); i11++) {
                    MusicItem musicItemB = this.f19237m.b(i11);
                    if (str2.equals(musicItemB.f15870id)) {
                        this.f19194h = musicItemB;
                        w.f8082a = musicItemB;
                        w.b = 0;
                    }
                }
            }
        }
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final String Zc() {
        return this.TAG;
    }

    public final void ah() {
        f fVar = (f) Z.a.d().a(f.class);
        String str = Oc.a.e;
        fVar.getClass();
        this.f19196j.add(new r("music.json", str, "music_version").g(d.class).map(new D2(fVar, 1)).subscribeOn(Schedulers.io()).map(new n()).observeOn(AndroidSchedulers.mainThread()).subscribe(new n2(this, 3), new C1341a(0)));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 222;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentMusicRecommend";
    }

    @Override // com.xiaomi.milive.music.FragmentLiveBaseMusic
    public final int getType() {
        return 0;
    }
}
