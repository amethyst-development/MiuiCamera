package com.xiaomi.milive.music;

import A.C0563g1;
import A.C0644w3;
import A.E;
import A3.B;
import A3.C0737w0;
import A3.C0741x1;
import A3.H2;
import A3.R0;
import E3.b;
import Qc.e;
import Qc.w;
import Qc.x;
import Rc.h;
import V1.A;
import V3.c1;
import V3.e1;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.s;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import d0.C2188a;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.function.Consumer;
import s0.C3290b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FragmentLiveBaseMusic extends BaseFragment implements FragmentLiveMasterMusicCut.c {
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f19191c;
    public RecyclerView d;
    public Handler e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LiveMasterMusicAdapter f19192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f19193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MusicItem f19194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19195i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f19197k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f19198l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19190a = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CompositeDisposable f19196j = new CompositeDisposable();

    public class a {
        public a() {
        }
    }

    public FragmentLiveBaseMusic(x xVar) {
        this.f19197k = xVar;
    }

    public void Ac(MusicItem musicItem) {
    }

    public abstract void Gd();

    public final void Td(MusicItem musicItem, long j10) {
        Log.d(Zc(), A.c(j10, "selectMusicPlayStartTime  startTime="), new Object[0]);
        this.f19198l = j10;
        mf(musicItem);
        this.f19197k.f8092h.obtainMessage(5, Long.valueOf(j10)).sendToTarget();
    }

    public final void We(MusicItem musicItem) {
        LogU.i(Zc(), "startMusic");
        if (musicItem != null) {
            if (musicItem.getPlayState() != 1 || musicItem.isCut()) {
                this.f19194h = musicItem;
                final String cutMusicPath = musicItem.isCut() ? musicItem.getCutMusicPath() : musicItem.getMusicPath();
                final long cutDuration = musicItem.isCut() ? musicItem.getCutDuration() : musicItem.getDuration();
                String name = musicItem.getName();
                int iA = Oc.a.a(musicItem.getCodeName());
                if (iA != 0) {
                    name = getResources().getString(iA);
                }
                if (TextUtils.isEmpty(cutMusicPath) || this.f19195i) {
                    return;
                }
                MusicItem musicItem2 = w.f8083c;
                final boolean zEquals = musicItem.equals(musicItem2);
                if (zEquals) {
                    cutMusicPath = musicItem2.getCutMusicPath();
                }
                s.e(cutDuration, cutMusicPath, name);
                int type = getType();
                w.f8082a = musicItem;
                w.b = type;
                sf(musicItem, 1);
                String musicPath = musicItem.getMusicPath();
                x xVar = this.f19197k;
                xVar.getClass();
                Log.d("LiveMediaPlayer", "setAudioSource: " + musicPath, new Object[0]);
                xVar.f8093i = musicPath;
                int i10 = xVar.f8094j;
                if (musicItem.isCut() || zEquals) {
                    if (zEquals) {
                        this.f19198l = musicItem2.getCutStartTime();
                    }
                    if (i10 == 11) {
                        xVar.f8092h.obtainMessage(5, Long.valueOf(this.f19198l)).sendToTarget();
                    } else {
                        boolean zB = xVar.b();
                        Handler handler = xVar.f8092h;
                        if (zB) {
                            handler.obtainMessage(3).sendToTarget();
                        }
                        xVar.f8094j = 11;
                        handler.sendEmptyMessage(1);
                        xVar.f8092h.obtainMessage(5, Long.valueOf(this.f19198l)).sendToTarget();
                    }
                } else {
                    boolean zB2 = xVar.b();
                    Handler handler2 = xVar.f8092h;
                    if (zB2) {
                        handler2.obtainMessage(3).sendToTarget();
                    }
                    xVar.f8094j = 11;
                    handler2.sendEmptyMessage(1);
                }
                mf(musicItem);
                if (H2.l(musicItem.isCut() ? musicItem.getCutMusicPath() : musicItem.getMusicPath())) {
                    Rc.a.impl().ifPresent(new Consumer() { // from class: Qc.d
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((Rc.a) obj).h0(cutDuration, cutMusicPath, zEquals);
                        }
                    });
                    e1.impl().ifPresent(new E(25));
                }
            }
        }
    }

    public abstract String Zc();

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eb8;
    }

    public abstract int getType();

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void ie() {
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.cgw) - getContext().getResources().getDimensionPixelOffset(R.dimen.d2n);
        this.d.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        View viewFindViewById = view.findViewById(R.id.rl_pic_empty);
        this.b = viewFindViewById;
        this.f19191c = (TextView) viewFindViewById.findViewById(R.id.tv_empty_albums);
        Long.parseLong(((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(183));
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.music_recycler_view);
        this.d = recyclerView;
        recyclerView.setFocusable(false);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "music_recycler_view");
        linearLayoutManagerWrapper.setOrientation(1);
        this.d.setLayoutManager(linearLayoutManagerWrapper);
        this.d.setItemAnimator(new DefaultItemAnimator());
        new LiveMusicOperation();
        if (C3290b.b()) {
            ie();
        }
        this.f19193g = (LinearLayout) view.findViewById(R.id.music_updating_layout);
        Long.parseLong("60000");
        this.f19193g.setVisibility(8);
        this.d.setVisibility(0);
        provideAnimateElement(this.mCurrentMode, null, 2);
        this.f19197k.f8090f = new a();
        MusicItem musicItemA = w.a();
        int i10 = w.b;
        if (musicItemA == null || i10 != getType()) {
            return;
        }
        We(musicItemA);
    }

    public final void ke() {
        LogU.i(Zc(), "resumeMusic");
        x xVar = this.f19197k;
        if (xVar != null) {
            xVar.f8094j = 11;
            xVar.f8092h.obtainMessage(4).sendToTarget();
            sf(this.f19194h, 1);
        }
    }

    public final void mf(MusicItem musicItem) {
        Handler handler = this.e;
        if (handler == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
        if (this.f19190a == -1) {
            return;
        }
        long totalDuration = ((LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class)).getCurrentWorkspaceItem().getTotalDuration();
        boolean zBooleanValue = ((Boolean) h.impl().map(new C0737w0(11)).orElse(Boolean.FALSE)).booleanValue();
        if (totalDuration <= 0 || totalDuration >= 60000 || zBooleanValue) {
            return;
        }
        this.e.postDelayed(new R0(4, this, musicItem), totalDuration);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.e = new Handler(context.getMainLooper());
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (C3290b.b()) {
            ie();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        Log.d(Zc(), "onDestroy: " + getType(), new Object[0]);
        super.onDestroy();
        this.f19196j.clear();
        this.f19195i = true;
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f19196j.clear();
        sf(this.f19194h, 0);
        x xVar = this.f19197k;
        if (xVar != null) {
            xVar.e();
            this.f19194h = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f19190a = -1;
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f19190a = 1;
        this.f19194h = w.a();
        Gd();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (w.b != getType()) {
            return;
        }
        h.impl().ifPresent(new C0741x1(this, 7));
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 != 4) {
            c1.impl().ifPresent(new C0563g1(24));
            this.f19194h = w.a();
            h.impl().ifPresent(new B(this, 7));
            Gd();
            int i12 = w.b;
            MusicItem musicItem = this.f19194h;
            if (musicItem == null || musicItem.getCurrentState() != 7 || this.f19194h.getPlayState() == 1 || i12 != getType()) {
                return;
            }
            h.impl().ifPresent(new b(this, 6));
        }
    }

    public final void rf() {
        LogU.i(Zc(), "stopMusic");
        x xVar = this.f19197k;
        if (xVar != null) {
            this.e.removeCallbacksAndMessages(null);
            xVar.e();
            sf(this.f19194h, 0);
            this.f19194h = null;
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void sf(MusicItem musicItem, int i10) {
        if (musicItem == null) {
            return;
        }
        MusicItem musicItem2 = w.f8083c;
        if (musicItem.equals(musicItem2)) {
            musicItem = musicItem2;
        }
        if (this.f19192f != null) {
            musicItem.setPlayState(i10);
            this.f19192f.notifyDataSetChanged();
        }
    }

    @SuppressLint({"NotifyDataSetChanged", "NonConstantResourceId"})
    public final void ud(List<MusicItem> list) {
        Context context = getContext();
        LiveMasterMusicAdapter liveMasterMusicAdapter = new LiveMasterMusicAdapter();
        liveMasterMusicAdapter.b = context;
        liveMasterMusicAdapter.f19240a = list;
        liveMasterMusicAdapter.d = new RequestOptions().transform(new MultiTransformation(new CenterCrop(), new RoundedCorners(context.getResources().getDimensionPixelSize(R.dimen.c32))));
        this.f19192f = liveMasterMusicAdapter;
        liveMasterMusicAdapter.f19241c = new e(this, list);
    }

    public final boolean wc(MusicItem musicItem) {
        int currentState = musicItem.getCurrentState();
        Log.d(Zc(), C0644w3.i("checkDownloadState: ", currentState), new Object[0]);
        if (currentState != 0) {
            return currentState == 2;
        }
        rf();
        sf(this.f19194h, 0);
        Ac(musicItem);
        return true;
    }
}
