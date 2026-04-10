package com.xiaomi.milive.music;

import A.B2;
import A.C0555e3;
import A.C0563g1;
import A.C0622s1;
import A.C0644w3;
import A.F;
import A.G;
import A.N2;
import A.RunnableC0621s0;
import A.X3;
import A3.C0665b0;
import A3.C0740x0;
import A3.H2;
import Bg.l;
import Fc.e;
import M.j;
import Qc.a;
import Qc.v;
import Qc.w;
import Qc.x;
import Rc.h;
import Rc.i;
import S3.f;
import S3.g;
import V3.InterfaceC1065d0;
import V3.Y;
import Xb.t;
import a4.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.animation.AnimationSet;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import o3.o;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentLiveMasterMusicCut extends BaseFragment implements View.OnClickListener, h, Y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RecyclerView f19201c;
    public LiveMusicFrameAdapter d;
    public MusicItem e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f19202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LiveMusicOperation f19203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f19205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f19206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f19207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f19208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CheckBox f19209m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f19210n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f19211o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19212p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19213q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f19214r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f19215s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Handler f19217u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f19218w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19200a = 0;
    public long b = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f19216t = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b f19219x = new b();

    public class a extends LinearLayoutManager {
        public a(Context context) {
            super(context, 0, false);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean canScrollHorizontally() {
            return FragmentLiveMasterMusicCut.this.d.f19247i > 1.0f;
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            a aVar;
            int iFindFirstVisibleItemPosition;
            Pair pair;
            View viewFindViewByPosition;
            FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut = FragmentLiveMasterMusicCut.this;
            Log.d(((BaseFragmentV2) fragmentLiveMasterMusicCut).TAG, C0644w3.i("onScrollStateChanged newState = ", i10), new Object[0]);
            LiveMusicFrameAdapter liveMusicFrameAdapter = fragmentLiveMasterMusicCut.d;
            float f10 = liveMusicFrameAdapter.f19247i;
            Float fValueOf = Float.valueOf(1.0f);
            Float fValueOf2 = Float.valueOf(0.0f);
            if (f10 <= 1.0f || (iFindFirstVisibleItemPosition = (aVar = liveMusicFrameAdapter.f19242a).findFirstVisibleItemPosition()) == -1 || iFindFirstVisibleItemPosition == 2 || (viewFindViewByPosition = aVar.findViewByPosition(iFindFirstVisibleItemPosition)) == null) {
                pair = new Pair(fValueOf2, fValueOf);
            } else {
                int i11 = -(viewFindViewByPosition.getLeft() - liveMusicFrameAdapter.e);
                if (iFindFirstVisibleItemPosition > 0) {
                    i11 = i11 + liveMusicFrameAdapter.f19243c + ((iFindFirstVisibleItemPosition - 1) * liveMusicFrameAdapter.b);
                }
                int i12 = liveMusicFrameAdapter.d + i11;
                Log.d("MusicFrameAdapter", B2.e(i11, i12, "trimIn: ", " , trimOut: "), new Object[0]);
                pair = new Pair(Float.valueOf((i11 * 1.0f) / liveMusicFrameAdapter.f19248j), Float.valueOf((i12 * 1.0f) / liveMusicFrameAdapter.f19248j));
            }
            long jFloatValue = (long) (((Float) pair.first).floatValue() * fragmentLiveMasterMusicCut.e.getDuration());
            fragmentLiveMasterMusicCut.b = jFloatValue;
            if (i10 == 0) {
                fragmentLiveMasterMusicCut.b = 0L;
                fragmentLiveMasterMusicCut.f19200a = jFloatValue;
                fragmentLiveMasterMusicCut.d.f19246h.setScrollStateXChanged(0);
                fragmentLiveMasterMusicCut.f19204h = 0;
                fragmentLiveMasterMusicCut.ud();
                ((FragmentLiveBaseMusic) fragmentLiveMasterMusicCut.f19205i).Td(fragmentLiveMasterMusicCut.e, fragmentLiveMasterMusicCut.f19200a);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(@NonNull RecyclerView recyclerView, int i10, int i11) {
            super.onScrolled(recyclerView, i10, i11);
            FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut = FragmentLiveMasterMusicCut.this;
            fragmentLiveMasterMusicCut.f19213q += i10;
            fragmentLiveMasterMusicCut.d.f19246h.setScrollStateXChanged(i10);
        }
    }

    public interface c {
    }

    public FragmentLiveMasterMusicCut() {
        v vVar = new v();
        vVar.f8081a = 1;
        this.f19202f = vVar;
    }

    public static long Zc() {
        long totalDuration = (((LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class)).getCurrentWorkspaceItem().getTotalDuration() / 1000) * 1000;
        if (totalDuration == 0 || totalDuration >= 60000) {
            return 60000L;
        }
        return totalDuration;
    }

    @Override // Rc.h
    public final void cf(c cVar) {
        this.f19205i = cVar;
    }

    @Override // X3.a
    public final boolean dismiss(int i10, int i11) {
        Log.d(this.TAG, "dismiss", new Object[0]);
        if (!isShowing()) {
            return false;
        }
        this.f19216t = -1;
        this.f19218w = false;
        MusicItem musicItem = this.e;
        if (musicItem == null || musicItem.getPlayState() != 1) {
            x xVar = ((FragmentLiveBaseMusic) this.f19205i).f19197k;
            if (xVar != null) {
                xVar.f8094j = 10;
                xVar.f8092h.obtainMessage(2).sendToTarget();
            }
        } else {
            ((FragmentLiveBaseMusic) this.f19205i).Td(this.e, this.f19200a);
        }
        o oVar = new o();
        oVar.c(6, 1, 20);
        oVar.f27103c = new o3.x();
        InterfaceC1065d0.impl().ifPresent(new e(oVar, 1));
        d.impl().ifPresent(new G(27));
        g.a.f8386a.d(i.class).ifPresent(new C0563g1(25));
        LiveMusicOperation liveMusicOperation = this.f19203g;
        liveMusicOperation.getClass();
        l.u(CameraSchedulers.sSDKScheduler, new X3(liveMusicOperation, 5));
        this.f19201c.scrollToPosition(0);
        Qc.b bVar = this.d.f19246h;
        if (bVar != null) {
            bVar.f8054k = 0;
        }
        AnimationSet animationSetA = j.a(168);
        this.f19206j.setAnimation(animationSetA);
        this.f19206j.setVisibility(8);
        animationSetA.setDuration(250L);
        animationSetA.start();
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 221;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eg3;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentLiveMasterMusicCut";
    }

    @Override // Rc.h
    public final void ih(String str) {
        if (isAdded()) {
            Log.d(this.TAG, N2.g("updatePlayTime:currentPosition ", str), new Object[0]);
            this.f19207k.setText(str);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f19206j = view;
        view.setVisibility(8);
        this.f19206j.setOnClickListener(this);
        this.f19207k = (TextView) view.findViewById(R.id.cut_real_time_view);
        this.f19208l = (TextView) view.findViewById(R.id.cut_total_time_view);
        this.f19211o = (TextView) view.findViewById(R.id.music_cut_name);
        this.f19201c = (RecyclerView) view.findViewById(R.id.live_recycler_view);
        ImageView imageView = (ImageView) view.findViewById(R.id.music_cut_cancel);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.music_cut_save);
        this.f19209m = (CheckBox) view.findViewById(R.id.music_loop_play_view);
        this.f19210n = (TextView) view.findViewById(R.id.music_cut_tip);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        LiveMusicOperation liveMusicOperation = new LiveMusicOperation();
        this.f19203g = liveMusicOperation;
        getLifecycle().addObserver(liveMusicOperation);
        a aVar = new a(getContext());
        this.d = new LiveMusicFrameAdapter(getContext(), aVar);
        this.f19201c.setLayoutManager(aVar);
        this.f19201c.setOverScrollMode(2);
        this.f19201c.setAdapter(this.d);
        this.f19201c.addOnScrollListener(this.f19219x);
        this.f19209m.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Qc.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut = this.f8060a;
                MusicItem musicItem = fragmentLiveMasterMusicCut.e;
                if (musicItem != null) {
                    musicItem.setLoop(z4);
                }
                if (fragmentLiveMasterMusicCut.d == null || !fragmentLiveMasterMusicCut.isShowing()) {
                    return;
                }
                fragmentLiveMasterMusicCut.f19212p = z4;
                fragmentLiveMasterMusicCut.d.f(z4);
                fragmentLiveMasterMusicCut.d.e(fragmentLiveMasterMusicCut.e.getDuration(), FragmentLiveMasterMusicCut.Zc());
                fragmentLiveMasterMusicCut.f19204h = 0;
                fragmentLiveMasterMusicCut.ud();
                ((FragmentLiveBaseMusic) fragmentLiveMasterMusicCut.f19205i).Td(fragmentLiveMasterMusicCut.e, fragmentLiveMasterMusicCut.f19200a);
                if (z4) {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_milive_music";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c("attr_loop_music", "attr_feature_name");
                    iVar.d();
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment, V3.InterfaceC1069f0
    public final boolean isShowing() {
        return (isAdded() && this.f19206j.getVisibility() == 0) || this.f19218w;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.f19217u = new Handler(context.getMainLooper());
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (!isShowing()) {
            return false;
        }
        dismiss(2, 6);
        return true;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        String string;
        int id2 = view.getId();
        if (id2 == R.id.music_cut_cancel) {
            LogU.i(this.TAG, "onClick: music_cut_cancel");
            dismiss(2, 6);
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_milive_music";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("edit_music_quit", "attr_feature_name");
            iVar.d();
            return;
        }
        if (id2 != R.id.music_cut_save) {
            return;
        }
        if (this.f19215s) {
            Log.w(this.TAG, "onClick:ignore isCutProcessing", new Object[0]);
            return;
        }
        this.f19215s = true;
        dismiss(2, 6);
        MusicItem musicItem = null;
        this.f19217u.removeCallbacksAndMessages(null);
        long j10 = this.b;
        if (j10 != 0) {
            this.f19200a = j10;
        } else {
            j10 = this.f19200a;
        }
        MusicItem musicItemCopy = this.e;
        if (new File(musicItemCopy.getMusicPath()).exists()) {
            if (j10 == 0 || musicItemCopy.getCutStartTime() != j10) {
                long jZc = Zc();
                if (musicItemCopy.getDuration() > jZc || this.f19212p) {
                    if (((Boolean) Rc.j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue()) {
                        StringBuilder sb2 = new StringBuilder();
                        String str = Oc.a.f6189j;
                        sb2.append(str);
                        sb2.append(t.d(musicItemCopy.getName(), musicItemCopy.getFormat()));
                        string = sb2.toString();
                        t.j(str);
                        musicItemCopy = musicItemCopy.copy();
                        w.f8083c = musicItemCopy;
                    } else {
                        string = Oc.a.f6188i + t.d(musicItemCopy.getName(), musicItemCopy.getFormat());
                    }
                    String str2 = string;
                    musicItem = musicItemCopy;
                    musicItem.setScrollX(this.f19213q);
                    try {
                        int iCeil = this.f19212p ? (int) Math.ceil(jZc / musicItem.getDuration()) : 1;
                        v vVar = this.f19202f;
                        vVar.f8081a = iCeil;
                        int i10 = iCeil;
                        if (vVar.a(musicItem.getMusicPath(), str2, j10, j10 + jZc)) {
                            musicItem.setCut(true);
                            musicItem.setLoop(this.f19212p);
                            musicItem.setCutMusicPath(str2);
                            if (musicItem.getDuration() < jZc && i10 == 1) {
                                jZc = musicItem.getDuration();
                            }
                            musicItem.setCutDuration(jZc);
                            musicItem.setCutStartTime(j10);
                        }
                    } catch (Exception unused) {
                        Log.e(this.TAG, "music editing failed", new Object[0]);
                    }
                } else {
                    musicItemCopy.setCut(false);
                    musicItem = musicItemCopy;
                }
            } else {
                musicItem = musicItemCopy;
            }
        }
        LogU.i(this.TAG, "onClick: music_cut_save , musicInfo=" + musicItem);
        if (musicItem != null) {
            FragmentLiveBaseMusic fragmentLiveBaseMusic = (FragmentLiveBaseMusic) this.f19205i;
            fragmentLiveBaseMusic.getClass();
            fragmentLiveBaseMusic.f19198l = musicItem.getCutStartTime();
            fragmentLiveBaseMusic.We(musicItem);
        }
        Ib.i iVar2 = new Ib.i();
        iVar2.f3746a = "key_milive_music";
        Ib.g gVar2 = new Ib.g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar2.b = gVar2;
        iVar2.c("edit_music_done", "attr_feature_name");
        iVar2.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f19201c.removeOnScrollListener(this.f19219x);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f19218w = false;
        this.f19216t = -1;
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f19216t = 1;
        if (!isShowing() || this.e == null) {
            return;
        }
        ud();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4) {
            o oVar = new o();
            oVar.c(6, 1, 20);
            oVar.f27103c = new o3.x();
            InterfaceC1065d0.impl().ifPresent(new C0740x0(oVar, 7));
            d.impl().ifPresent(new C0622s1(19));
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void register(f fVar) {
        super.register(fVar);
        Log.d(this.TAG, "register", new Object[0]);
        ((g) fVar).a(h.class, this);
        registerBackStack(this);
    }

    @Override // X3.a
    public final void show() {
        if (isAdded()) {
            this.f19215s = false;
            this.f19216t = 1;
            AnimationSet animationSetA = j.a(161, 167);
            this.f19206j.setAnimation(animationSetA);
            this.f19206j.setVisibility(0);
            animationSetA.setDuration(250L);
            animationSetA.start();
            o oVar = new o();
            oVar.c(6, 1, 21);
            oVar.f27103c = new o3.x();
            InterfaceC1065d0.impl().ifPresent(new Qc.g(oVar, 0));
            d.impl().ifPresent(new F(29));
        }
    }

    public final void ud() {
        long j10 = this.d.f19253o;
        this.f19214r = j10;
        if (j10 == 0 || this.f19216t == -1) {
            return;
        }
        this.f19217u.removeCallbacksAndMessages(null);
        long jZc = Zc();
        if (!this.f19212p) {
            jZc = Math.min(jZc, this.e.getDuration());
        }
        float f10 = jZc;
        float f11 = (f10 * 1.0f) / this.f19214r;
        long totalDuration = ((LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class)).getCurrentWorkspaceItem().getTotalDuration();
        if (totalDuration != 0 && totalDuration < jZc) {
            this.f19214r = (long) (((totalDuration * 1.0f) / f10) * this.f19214r);
        }
        this.f19217u.postDelayed(new RunnableC0621s0(this, 10), (long) f11);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @CallSuper
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        Log.d(this.TAG, "unRegister", new Object[0]);
        ((g) fVar).b(h.class, this);
        unRegisterBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        if (C3290b.L()) {
            view.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_music_select_grey, null));
        } else {
            view.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.bg_music_select_black, null));
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        }
        layoutParams.gravity = 80;
        view.setPadding(0, 0, 0, C3294f.i());
    }

    @Override // Rc.h
    @SuppressLint({"CheckResult"})
    public final void w5(final MusicItem musicItem) {
        if (!isAdded() || musicItem == null || this.f19218w) {
            return;
        }
        this.f19218w = true;
        Log.d(this.TAG, "selectMusicCut music= " + musicItem.getMusicPath(), new Object[0]);
        Single.just(musicItem.getMusicPath()).observeOn(Schedulers.io()).map(new Function() { // from class: Qc.h
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) throws IOException {
                MusicItem musicItem2 = musicItem;
                String soundFramePath = musicItem2.getSoundFramePath();
                if (TextUtils.isEmpty(soundFramePath) || !H2.l(soundFramePath)) {
                    return a.b.f8046a.a(musicItem2);
                }
                a aVar = a.b.f8046a;
                String name = musicItem2.getName();
                ConcurrentHashMap<String, double[]> concurrentHashMap = aVar.f8044c;
                double[] dArr = concurrentHashMap.containsKey(name) ? concurrentHashMap.get(name) : null;
                if (dArr != null) {
                    return dArr;
                }
                File file = new File(soundFramePath);
                if (!file.exists()) {
                    return null;
                }
                String strL = Xb.t.l(file);
                return !C0555e3.a(strL) ? aVar.a(musicItem2) : (double[]) C0555e3.b(double[].class, strL);
            }
        }).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Qc.i(this, musicItem, 0), new E2.g(this, 1));
    }
}
