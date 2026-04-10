package com.android.camera.fragment;

import android.graphics.Rect;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.ui.ColorImageView;

/* JADX INFO: loaded from: classes2.dex */
public class Fragment3DEffectComparision extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f13301a;
    public LottieAnimationView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LottieAnimationView f13302c;
    public TextView d;
    public TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorImageView f13303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaPlayer f13304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaPlayer f13305h;

    public class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            if (view.isClickable()) {
                accessibilityNodeInfo.setClassName(Button.class.getName());
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Fragment3DEffectComparision.Ma(Fragment3DEffectComparision.this.d);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Fragment3DEffectComparision.Ma(Fragment3DEffectComparision.this.e);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Fragment3DEffectComparision.Ma(Fragment3DEffectComparision.this.d);
        }
    }

    static {
        new a();
    }

    public static void Ma(View view) {
        if (!view.isShown()) {
            if (View.class.isInstance(view.getParent())) {
                ((View) view.getParent()).setTouchDelegate(null);
                return;
            }
            return;
        }
        view.setEnabled(true);
        view.measure(0, 0);
        int measuredWidth = view.getMeasuredWidth() / 2;
        int measuredHeight = view.getMeasuredHeight() / 2;
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= measuredHeight;
        rect.bottom += measuredHeight;
        rect.left -= measuredWidth;
        rect.right += measuredWidth;
        TouchDelegate touchDelegate = new TouchDelegate(rect, view);
        if (View.class.isInstance(view.getParent())) {
            ((View) view.getParent()).setTouchDelegate(touchDelegate);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Log.d("Fragment3DEffectComparision", "current id = " + view.getId(), new Object[0]);
        int id2 = view.getId();
        if (id2 == R.id.image_back) {
            if (getActivity() != null) {
                getActivity().finish();
                return;
            }
            return;
        }
        if (id2 == R.id.text_3d) {
            MediaPlayer mediaPlayer = this.f13305h;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                MediaPlayer mediaPlayer2 = this.f13304g;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.release();
                    this.f13304g = null;
                }
                this.f13301a.post(new d());
                this.b.clearAnimation();
                this.b.setVisibility(8);
                LottieAnimationView lottieAnimationView = this.f13302c;
                lottieAnimationView.setAnimation(R.raw.effect_comparision_3d);
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.playAnimation();
                MediaPlayer mediaPlayerCreate = MediaPlayer.create(getContext(), R.raw.effect_comparision_3d_sound);
                this.f13305h = mediaPlayerCreate;
                mediaPlayerCreate.setLooping(true);
                this.f13305h.start();
                this.e.setAlpha(1.0f);
                this.d.setAlpha(0.5f);
                this.e.setSelected(true);
                this.d.setSelected(false);
                return;
            }
            return;
        }
        if (id2 != R.id.text_original) {
            return;
        }
        MediaPlayer mediaPlayer3 = this.f13304g;
        if (mediaPlayer3 == null || !mediaPlayer3.isPlaying()) {
            MediaPlayer mediaPlayer4 = this.f13305h;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
                this.f13305h = null;
            }
            this.f13301a.post(new c());
            this.f13302c.clearAnimation();
            this.f13302c.setVisibility(8);
            LottieAnimationView lottieAnimationView2 = this.b;
            lottieAnimationView2.setAnimation(R.raw.effect_comparision_original);
            lottieAnimationView2.setRepeatCount(-1);
            lottieAnimationView2.setVisibility(0);
            lottieAnimationView2.playAnimation();
            MediaPlayer mediaPlayerCreate2 = MediaPlayer.create(getContext(), R.raw.effect_comparision_original_sound);
            this.f13304g = mediaPlayerCreate2;
            mediaPlayerCreate2.setLooping(true);
            this.f13304g.start();
            this.d.setAlpha(1.0f);
            this.e.setAlpha(0.5f);
            this.e.setSelected(false);
            this.d.setSelected(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.e9m, viewGroup, false);
        this.f13301a = viewInflate.findViewById(R.id.relative_layout);
        this.b = (LottieAnimationView) viewInflate.findViewById(R.id.video_original);
        this.f13302c = (LottieAnimationView) viewInflate.findViewById(R.id.video_3d);
        this.d = (TextView) viewInflate.findViewById(R.id.text_original);
        this.e = (TextView) viewInflate.findViewById(R.id.text_3d);
        this.f13303f = (ColorImageView) viewInflate.findViewById(R.id.image_back);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f13303f.setOnClickListener(this);
        this.f13303f.setColor(getResources().getColor(R.color.white_80));
        this.d.getPaint().setFakeBoldText(true);
        this.e.getPaint().setFakeBoldText(true);
        this.e.setSelected(true);
        M.i.n(this.f13303f);
        View[] viewArr = {this.d, this.e};
        for (int i10 = 0; i10 < 2; i10++) {
            M.i.n(viewArr[i10]);
        }
        this.f13301a.post(new b());
        LottieAnimationView lottieAnimationView = this.f13302c;
        lottieAnimationView.setAnimation(R.raw.effect_comparision_3d);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.playAnimation();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        MediaPlayer mediaPlayer = this.f13304g;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f13304g.release();
            this.f13304g = null;
        }
        MediaPlayer mediaPlayer2 = this.f13305h;
        if (mediaPlayer2 != null) {
            mediaPlayer2.stop();
            this.f13305h.release();
            this.f13305h = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f13304g = MediaPlayer.create(getContext(), R.raw.effect_comparision_original_sound);
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(getContext(), R.raw.effect_comparision_3d_sound);
        this.f13305h = mediaPlayerCreate;
        mediaPlayerCreate.setLooping(true);
        this.f13305h.start();
    }
}
