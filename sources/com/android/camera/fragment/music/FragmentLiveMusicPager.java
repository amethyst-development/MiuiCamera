package com.android.camera.fragment.music;

import A.Q;
import A.X;
import A3.H2;
import Fc.g;
import S3.g;
import V3.InterfaceC1077j0;
import V3.e1;
import android.content.Context;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.s;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.fragment.music.FragmentLiveMusicCut.a;
import com.android.camera.fragment.music.FragmentLiveMusicPager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.rx.CameraSchedulers;
import d0.C2188a;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.Timer;
import s0.C3290b;
import s2.d;
import s2.f;
import s2.h;
import s2.i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentLiveMusicPager extends Fragment implements View.OnClickListener, View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f14479a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f14480c;
    public ImageView d;
    public FragmentLiveMusicCut e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f14482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Disposable f14483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f14484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediaPlayer f14485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f14486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14487l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public i f14489n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public MusicAdapter f14490o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f14491p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AudioManager f14492q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f14493r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14481f = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f14488m = new CompositeDisposable();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f14494s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a f14495t = new a();

    public class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        @JacocoForceIgnore
        public final void onAudioFocusChange(int i10) {
            MediaPlayer mediaPlayer;
            if (i10 == -3 && (mediaPlayer = FragmentLiveMusicPager.this.f14485j) != null) {
                mediaPlayer.setVolume(0.2f, 0.2f);
            }
        }
    }

    public class b implements MediaPlayer.OnPreparedListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) {
            FragmentLiveMusicPager fragmentLiveMusicPager = FragmentLiveMusicPager.this;
            if (fragmentLiveMusicPager.f14481f) {
                fragmentLiveMusicPager.e.r(true);
                fragmentLiveMusicPager.Zb();
            } else {
                f fVar = fragmentLiveMusicPager.f14486k;
                if (fVar != null) {
                    fVar.f28136j = true;
                    fVar.f28137k = false;
                    fragmentLiveMusicPager.f14490o.notifyDataSetChanged();
                }
            }
            i iVar = fragmentLiveMusicPager.f14489n;
            mediaPlayer.getDuration();
            iVar.getClass();
            iVar.f28141a = System.currentTimeMillis();
            mediaPlayer.start();
        }
    }

    public final void Cb(long j10) {
        Log.d("FragmentLiveMusicPager", "selectMusicPlayStartTime  currentTime=" + this.f14485j.getCurrentPosition() + ", startTime=" + j10, new Object[0]);
        i iVar = this.f14489n;
        iVar.f28142c = j10;
        iVar.f28143f = 0L;
        this.f14485j.seekTo(j10, 3);
        this.e.f14475o = 2;
    }

    public final void Db(f fVar) {
        f fVar2 = this.f14486k;
        if (fVar2 == null || !fVar2.equals(fVar)) {
            fVar.f28137k = true;
            if (TextUtils.isEmpty(fVar.f28133g)) {
                return;
            }
            hb(fVar);
            return;
        }
        if (this.f14485j.isPlaying()) {
            LogU.i("FragmentLiveMusicPager", "startPlayOrStopMusic: stop");
            this.f14485j.pause();
            i iVar = this.f14489n;
            if (iVar.f28141a != 0) {
                iVar.f28141a = 0L;
            }
            Ma(fVar);
            return;
        }
        LogU.i("FragmentLiveMusicPager", "startPlayOrStopMusic: play");
        i iVar2 = this.f14489n;
        iVar2.getClass();
        iVar2.f28141a = System.currentTimeMillis();
        this.f14485j.start();
        if (fVar != null) {
            fVar.f28136j = true;
            fVar.f28137k = false;
            this.f14490o.notifyDataSetChanged();
        }
    }

    public final void Fb(f fVar, int i10) {
        this.e.f14475o = i10;
        f fVar2 = this.f14486k;
        if (fVar2 == null || !fVar2.equals(fVar)) {
            if (fVar == null || TextUtils.isEmpty(fVar.f28133g)) {
                return;
            }
            hb(fVar);
            return;
        }
        boolean zIsPlaying = this.f14485j.isPlaying();
        if (i10 == 1) {
            Log.d("FragmentLiveMusicPager", "startPlayOrStopMusicByTime: stop", new Object[0]);
            this.f14489n.a();
            this.f14489n.f28143f = 0L;
            this.f14481f = false;
            this.f14485j.stop();
            this.f14485j.reset();
            this.f14486k = null;
            this.e.r(false);
            return;
        }
        if (i10 != 2) {
            if (i10 == 3 && zIsPlaying) {
                Log.d("FragmentLiveMusicPager", "startPlayOrStopMusicByTime: pause", new Object[0]);
                this.f14489n.a();
                this.f14485j.pause();
                this.e.r(false);
                return;
            }
            return;
        }
        if (zIsPlaying) {
            return;
        }
        Log.d("FragmentLiveMusicPager", "startPlayOrStopMusicByTime: play", new Object[0]);
        i iVar = this.f14489n;
        if (iVar.f28143f == 0) {
            Cb(iVar.f28142c);
            return;
        }
        this.f14485j.start();
        Zb();
        this.e.r(true);
    }

    public final void Ma(f fVar) {
        if (this.d != null) {
            fVar.f28136j = false;
            this.f14490o.notifyDataSetChanged();
        }
    }

    public final void Zb() {
        i iVar = this.f14489n;
        d dVar = new d(this);
        iVar.getClass();
        Timer timer = new Timer();
        iVar.b = timer;
        long j10 = iVar.f28143f;
        long j11 = iVar.d;
        timer.schedule(dVar, j11 - j10);
        iVar.e = System.currentTimeMillis();
        Log.d("MusicOperation", Q.d(j11, iVar.f28143f, new StringBuilder("startTimer remainingTime=")), new Object[0]);
    }

    public final void hb(final f fVar) {
        String str = fVar.f28133g;
        if (TextUtils.isEmpty(str) || this.f14487l) {
            return;
        }
        if (this.f14492q == null) {
            this.f14492q = (AudioManager) getContext().getSystemService("audio");
        }
        this.f14492q.requestAudioFocus(this.f14495t, 3, 1);
        fVar.f28137k = true;
        MediaPlayer mediaPlayer = this.f14485j;
        if (mediaPlayer != null && this.f14486k != null) {
            mediaPlayer.stop();
            this.f14485j.reset();
            this.f14486k.f28136j = false;
        }
        this.f14486k = fVar;
        try {
            this.f14485j.setDataSource(str);
            this.f14485j.prepareAsync();
            this.f14485j.setOnPreparedListener(new b());
            this.f14485j.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: s2.b
                @Override // android.media.MediaPlayer.OnSeekCompleteListener
                public final void onSeekComplete(MediaPlayer mediaPlayer2) {
                    FragmentLiveMusicPager fragmentLiveMusicPager = this.f28126a;
                    fragmentLiveMusicPager.getClass();
                    Log.d("FragmentLiveMusicPager", "OnSeekCompleteListener", new Object[0]);
                    if (fragmentLiveMusicPager.f14481f) {
                        fragmentLiveMusicPager.f14485j.start();
                        fragmentLiveMusicPager.Zb();
                        fragmentLiveMusicPager.e.r(true);
                    }
                }
            });
            this.f14485j.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: s2.c
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    FragmentLiveMusicPager fragmentLiveMusicPager = this.f28127a;
                    fragmentLiveMusicPager.getClass();
                    Log.d("FragmentLiveMusicPager", "OnCompletionListener", new Object[0]);
                    if (fragmentLiveMusicPager.f14481f) {
                        fragmentLiveMusicPager.e.r(false);
                    } else {
                        fragmentLiveMusicPager.Ma(fVar);
                    }
                    fragmentLiveMusicPager.f14485j.stop();
                    fragmentLiveMusicPager.f14485j.reset();
                    fragmentLiveMusicPager.f14486k = null;
                }
            });
        } catch (IOException e) {
            Log.e("FragmentLiveMusicPager", X.h(e, new StringBuilder("mediaplayer play failed ")), new Object[0]);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.music_cut) {
            if (id2 != R.id.music_layout) {
                return;
            }
            LogU.i("FragmentLiveMusicPager", "onClick: music_layout");
            vb((f) view.getTag());
            return;
        }
        LogU.i("FragmentLiveMusicPager", "onClick: music_cut");
        if (this.f14485j.isPlaying()) {
            Db(this.f14486k);
        }
        boolean z4 = true;
        this.f14481f = true;
        f fVar = (f) view.getTag();
        FragmentLiveMusicCut fragmentLiveMusicCut = this.e;
        f fVar2 = this.f14486k;
        if (fVar2 != null && fVar2.f28131c == fVar.f28131c) {
            z4 = false;
        }
        fragmentLiveMusicCut.getClass();
        Log.d("FragmentLiveMusicCut", "selectMusicCut music= " + fVar.f28133g, new Object[0]);
        fragmentLiveMusicCut.show();
        fragmentLiveMusicCut.f14473m = fVar;
        long j10 = fVar.e;
        fragmentLiveMusicCut.f14467g.setVisibility(0);
        MusicFrameAdapter musicFrameAdapter = fragmentLiveMusicCut.f14469i;
        musicFrameAdapter.getClass();
        float fMax = Math.max(j10 / fragmentLiveMusicCut.e, 1.0f);
        musicFrameAdapter.e = fMax;
        int i10 = (int) (musicFrameAdapter.f14507i * fMax);
        musicFrameAdapter.f14504f = i10;
        int i11 = musicFrameAdapter.f14503c;
        int i12 = i10 / i11;
        int i13 = i10 % i11;
        musicFrameAdapter.f14506h = i13;
        if (i13 == 0) {
            musicFrameAdapter.f14506h = i11;
        } else {
            i12++;
        }
        musicFrameAdapter.d = i12;
        musicFrameAdapter.notifyDataSetChanged();
        fragmentLiveMusicCut.f14468h.scrollToPosition(0);
        fragmentLiveMusicCut.f14468h.scrollBy(0, 0);
        fragmentLiveMusicCut.f14468h.addOnScrollListener(fragmentLiveMusicCut.f14477q);
        if (z4) {
            fragmentLiveMusicCut.f14476p.Fb(fragmentLiveMusicCut.f14473m, 2);
        } else {
            fragmentLiveMusicCut.f14476p.Cb(0L);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (C3290b.b()) {
            tb();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ebb, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.secondary_title);
        this.f14493r = textView;
        textView.setText(this.f14494s);
        this.f14484i = new Handler(getActivity().getMainLooper());
        this.f14482g = Long.parseLong(((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(183)) + 100;
        Context context = getContext();
        long j10 = this.f14482g;
        FragmentLiveMusicCut fragmentLiveMusicCut = new FragmentLiveMusicCut(context, 0);
        fragmentLiveMusicCut.f14466f = 0L;
        fragmentLiveMusicCut.f14477q = fragmentLiveMusicCut.new a();
        fragmentLiveMusicCut.e = j10;
        h hVar = new h();
        hVar.f28140a = 1;
        fragmentLiveMusicCut.f14474n = hVar;
        this.e = fragmentLiveMusicCut;
        fragmentLiveMusicCut.f14476p = this;
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.music_recycler_view);
        this.f14479a = recyclerView;
        recyclerView.setFocusable(false);
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(getContext(), "music_recycler_view");
        linearLayoutManagerWrapper.setOrientation(1);
        this.f14479a.setLayoutManager(linearLayoutManagerWrapper);
        this.f14479a.setItemAnimator(new DefaultItemAnimator());
        if (C3290b.b()) {
            tb();
        }
        this.b = (LinearLayout) viewInflate.findViewById(R.id.music_updating_layout);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.music_network_exception);
        this.f14480c = linearLayout;
        linearLayout.setOnClickListener(this);
        this.f14485j = new MediaPlayer();
        long j11 = this.f14482g;
        i iVar = new i();
        iVar.d = j11;
        this.f14489n = iVar;
        this.f14480c.setVisibility(8);
        this.b.setVisibility(8);
        this.f14479a.setVisibility(0);
        this.f14483h = Observable.create(new W1.f(this)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribeOn(Schedulers.io()).subscribe(new g(this, 6));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        Log.d("FragmentLiveMusicPager", "onDestroy", new Object[0]);
        super.onDestroy();
        this.f14487l = true;
        AudioManager audioManager = this.f14492q;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.f14495t);
        }
        MediaPlayer mediaPlayer = this.f14485j;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        RecyclerView recyclerView = this.f14479a;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        Disposable disposable = this.f14483h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f14488m.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.f14481f) {
            this.e.dismiss();
        } else if (this.f14485j.isPlaying()) {
            Ma(this.f14491p);
            this.f14485j.stop();
            this.f14485j.reset();
            this.f14486k = null;
        }
    }

    @Override // android.view.View.OnTouchListener
    @JacocoForceIgnore
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            vb((f) view.getTag());
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    public final void setUserVisibleHint(boolean z4) {
        MediaPlayer mediaPlayer;
        super.setUserVisibleHint(z4);
        if (z4 || (mediaPlayer = this.f14485j) == null || !mediaPlayer.isPlaying()) {
            return;
        }
        this.f14485j.pause();
        Ma(this.f14491p);
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void tb() {
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.cgw) - getContext().getResources().getDimensionPixelOffset(R.dimen.d2n);
        this.f14479a.setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
    }

    public final void vb(f fVar) {
        MediaPlayer mediaPlayer = this.f14485j;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.f14485j.stop();
            this.f14485j.reset();
            fVar.f28136j = false;
            MusicAdapter musicAdapter = this.f14490o;
            if (musicAdapter != null) {
                musicAdapter.notifyDataSetChanged();
            }
        }
        if (H2.l(fVar.f28133g)) {
            long j10 = fVar.e;
            if (j10 < C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
                this.e.q(fVar, 0L, j10);
            }
            String str = fVar.f28133g;
            InterfaceC1077j0 interfaceC1077j0 = (InterfaceC1077j0) g.a.f8386a.c(InterfaceC1077j0.class);
            if (interfaceC1077j0 != null) {
                interfaceC1077j0.A0(str);
            }
            String str2 = fVar.b + "-" + fVar.f28130a;
            LogU.i("FragmentLiveMusicPager", "onMusicSelectedToUse: musicHint=" + str2);
            s.e(fVar.e, str, str2);
            e1 e1VarA = e1.a();
            if (e1VarA != null) {
                e1VarA.updateConfigItem(245);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
