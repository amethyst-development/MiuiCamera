package com.android.camera.fragment.music;

import A.B2;
import A.C0644w3;
import A.O;
import A.W;
import A.X;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.google.android.exoplayer2.C;
import java.io.File;
import miuix.appcompat.app.AlertController;
import miuix.appcompat.app.AlertDialog;
import oh.C3113a;
import s0.C3294f;
import s2.C3302a;
import s2.f;
import s2.h;
import s2.j;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentLiveMusicCut extends AlertDialog implements View.OnClickListener {
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f14467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RecyclerView f14468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MusicFrameAdapter f14469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f14470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f14471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ImageView f14472l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f14473m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public h f14474n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14475o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public FragmentLiveMusicPager f14476p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f14477q;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            C3302a c3302a;
            int iFindFirstVisibleItemPosition;
            Pair pair;
            View viewFindViewByPosition;
            Log.d("FragmentLiveMusicCut", C0644w3.i("onScrollStateChanged newState = ", i10), new Object[0]);
            FragmentLiveMusicCut fragmentLiveMusicCut = FragmentLiveMusicCut.this;
            if (i10 == 1 && fragmentLiveMusicCut.f14475o == 2) {
                fragmentLiveMusicCut.f14476p.Fb(fragmentLiveMusicCut.f14473m, 3);
            }
            if (i10 == 0) {
                MusicFrameAdapter musicFrameAdapter = fragmentLiveMusicCut.f14469i;
                float f10 = musicFrameAdapter.e;
                Float fValueOf = Float.valueOf(1.0f);
                Float fValueOf2 = Float.valueOf(0.0f);
                if (f10 <= 1.0f || (iFindFirstVisibleItemPosition = (c3302a = musicFrameAdapter.b).findFirstVisibleItemPosition()) == -1 || iFindFirstVisibleItemPosition == musicFrameAdapter.d + 1 || (viewFindViewByPosition = c3302a.findViewByPosition(iFindFirstVisibleItemPosition)) == null) {
                    pair = new Pair(fValueOf2, fValueOf);
                } else {
                    int i11 = -(viewFindViewByPosition.getLeft() - musicFrameAdapter.f14508j);
                    if (iFindFirstVisibleItemPosition > 0) {
                        i11 = i11 + musicFrameAdapter.f14505g + ((iFindFirstVisibleItemPosition - 1) * musicFrameAdapter.f14503c);
                    }
                    int i12 = musicFrameAdapter.f14507i + i11;
                    Log.d("MusicFrameAdapter", B2.e(i11, i12, "trimIn: ", " , trimOut: "), new Object[0]);
                    pair = new Pair(Float.valueOf((i11 * 1.0f) / musicFrameAdapter.f14504f), Float.valueOf((i12 * 1.0f) / musicFrameAdapter.f14504f));
                }
                long jFloatValue = (long) (((Float) pair.first).floatValue() * fragmentLiveMusicCut.f14473m.e);
                fragmentLiveMusicCut.f14466f = jFloatValue;
                fragmentLiveMusicCut.f14476p.Cb(jFloatValue);
            }
        }
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        Log.d("FragmentLiveMusicCut", "dismiss", new Object[0]);
        this.f14468h.removeOnScrollListener(this.f14477q);
        this.f14476p.Fb(this.f14473m, 1);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.iv_music_play) {
            int scrollState = this.f14468h.getScrollState();
            X.k(scrollState, "onClick: iv_music_play , isMusicScroll=", "FragmentLiveMusicCut");
            if (scrollState == 0) {
                if (this.f14475o == 2) {
                    this.f14476p.Fb(this.f14473m, 3);
                    return;
                } else {
                    this.f14476p.Fb(this.f14473m, 2);
                    return;
                }
            }
            if (scrollState != 1 && scrollState == 2) {
                this.f14468h.stopScroll();
                return;
            }
            return;
        }
        if (id2 == R.id.music_cut_cancel) {
            LogU.i("FragmentLiveMusicCut", "onClick: music_cut_cancel");
            dismiss();
            return;
        }
        if (id2 != R.id.music_cut_save) {
            return;
        }
        f fVarQ = q(this.f14473m, this.f14466f, this.e);
        LogU.i("FragmentLiveMusicCut", "onClick: music_cut_save , musicInfo=" + fVarQ);
        if (fVarQ != null) {
            FragmentLiveMusicPager fragmentLiveMusicPager = this.f14476p;
            fragmentLiveMusicPager.f14489n.a();
            fragmentLiveMusicPager.vb(fVarQ);
        }
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        Log.d("FragmentLiveMusicCut", "onCreate", new Object[0]);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C3113a.m.AlertDialog, android.R.attr.alertDialogStyle, 0);
        View viewInflate = layoutInflaterFrom.inflate(R.layout.eg4, (ViewGroup) null);
        this.f14467g = (LinearLayout) viewInflate.findViewById(R.id.live_music_edit_content);
        this.f14468h = (RecyclerView) viewInflate.findViewById(R.id.live_recycler_view);
        this.f14471k = (ImageView) viewInflate.findViewById(R.id.iv_music_play);
        this.f14470j = (ImageView) viewInflate.findViewById(R.id.music_cut_cancel);
        this.f14472l = (ImageView) viewInflate.findViewById(R.id.music_cut_save);
        this.f14471k.setOnClickListener(this);
        this.f14470j.setOnClickListener(this);
        this.f14472l.setOnClickListener(this);
        C3302a c3302a = new C3302a(this, getContext());
        Context context = getContext();
        MusicFrameAdapter musicFrameAdapter = new MusicFrameAdapter();
        musicFrameAdapter.f14502a = context;
        musicFrameAdapter.b = c3302a;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d27);
        musicFrameAdapter.f14503c = dimensionPixelSize;
        musicFrameAdapter.f14506h = dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d28);
        musicFrameAdapter.f14505g = dimensionPixelSize2;
        musicFrameAdapter.f14507i = C3294f.f28101g - (dimensionPixelSize2 * 2);
        musicFrameAdapter.f14508j = context.getResources().getDimensionPixelOffset(R.dimen.d29);
        this.f14469i = musicFrameAdapter;
        this.f14468h.setLayoutManager(c3302a);
        this.f14468h.setOverScrollMode(2);
        this.f14468h.setAdapter(this.f14469i);
        setTitle(R.string.fpz);
        AlertController alertController = this.f24554a;
        alertController.f24530o = viewInflate;
        alertController.f24532p = 0;
        typedArrayObtainStyledAttributes.recycle();
        super.onCreate(bundle);
    }

    public final f q(f fVar, long j10, long j11) {
        if (!new File(fVar.f28133g).exists()) {
            return null;
        }
        String strH = W.h(new StringBuilder(), Oc.a.f6188i, "LIVE_MUSIC_CUT.mp3");
        try {
            int iCeil = ((int) Math.ceil(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS / j11)) + 1;
            h hVar = this.f14474n;
            hVar.f28140a = iCeil;
            if (hVar.a(fVar.f28133g, strH, j10, j10 + j11)) {
                fVar.f28133g = strH;
                fVar.e = ((long) this.f14474n.f28140a) * j11;
                fVar.f28132f = j.a(j11);
            }
        } catch (Exception unused) {
            Log.e("FragmentLiveMusicCut", "Music editing failed", new Object[0]);
        }
        return fVar;
    }

    public final void r(boolean z4) {
        Log.d("FragmentLiveMusicCut", O.b("onMusicCutStartOrStopPlay isPlaying=", z4), new Object[0]);
        if (this.f14471k.isSelected() != z4) {
            this.f14471k.setSelected(z4);
            ImageView imageView = this.f14471k;
            imageView.setContentDescription(imageView.getResources().getString(z4 ? R.string.esi : R.string.esj));
        }
    }
}
