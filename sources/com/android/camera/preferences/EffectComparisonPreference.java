package com.android.camera.preferences;

import D.a;
import M.i;
import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.cardview.widget.CardView;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import j4.C2792a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class EffectComparisonPreference extends VerticalCheckBoxPreference implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VideoView f15838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VideoView f15839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f15840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f15841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f15842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f15843l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15844m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f15845n;

    @JacocoForceIgnore
    public EffectComparisonPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.op, 0);
        this.f15844m = false;
        this.f15845n = false;
        setWidgetLayoutResource(R.layout.eks);
    }

    public final void i(final VideoView videoView, final View view, int i10) {
        videoView.setVideoURI(Uri.parse("android.resource://" + getContext().getPackageName() + "/" + i10));
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: O3.b
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                final VideoView videoView2 = videoView;
                videoView2.seekTo(0);
                mediaPlayer.setLooping(true);
                final View view2 = view;
                mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: O3.c
                    @Override // android.media.MediaPlayer.OnInfoListener
                    public final boolean onInfo(MediaPlayer mediaPlayer2, int i11, int i12) {
                        if (i11 != 3) {
                            return true;
                        }
                        videoView2.setAlpha(1.0f);
                        view2.setVisibility(8);
                        return true;
                    }
                });
            }
        });
    }

    public final void j() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (!a.b()) {
            c3593b.getClass();
            if (!C2792a.e()) {
                i(this.f15838g, this.f15841j, R.raw.effect_comparison_noise_en);
                i(this.f15839h, this.f15843l, R.raw.effect_comparison_silence_en);
                return;
            }
        }
        i(this.f15838g, this.f15841j, R.raw.effect_comparison_ai_audio_noise_en);
        i(this.f15839h, this.f15843l, R.raw.effect_comparison_ai_audio_silence_en);
    }

    @Override // com.android.camera.preferences.VerticalCheckBoxPreference, miuix.preference.CheckBoxPreference, miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        ((TextView) preferenceViewHolder.findViewById(R.id.effect_comparison_text_os)).setSelected(true);
        ((TextView) preferenceViewHolder.findViewById(R.id.effect_comparison_text_ns)).setSelected(true);
        this.f15838g = (VideoView) preferenceViewHolder.findViewById(R.id.open_os_video);
        this.f15839h = (VideoView) preferenceViewHolder.findViewById(R.id.open_ns_video);
        this.f15840i = preferenceViewHolder.findViewById(R.id.effect_comparison_os_cover);
        this.f15842k = preferenceViewHolder.findViewById(R.id.effect_comparison_ns_cover);
        this.f15841j = preferenceViewHolder.findViewById(R.id.effect_comparison_os_play);
        this.f15843l = preferenceViewHolder.findViewById(R.id.effect_comparison_ns_play);
        CardView cardView = (CardView) preferenceViewHolder.findViewById(R.id.card_os);
        CardView cardView2 = (CardView) preferenceViewHolder.findViewById(R.id.card_ns);
        cardView.setOnClickListener(this);
        cardView2.setOnClickListener(this);
        cardView.setContentDescription(getContext().getString(R.string.gds));
        cardView2.setContentDescription(getContext().getString(R.string.ge1));
        i.i(cardView);
        i.i(cardView2);
        j();
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        switch (view.getId()) {
            case R.id.card_ns /* 2131427647 */:
                if (!this.f15845n) {
                    this.f15838g.pause();
                    this.f15838g.seekTo(0);
                    this.f15839h.start();
                    this.f15842k.setVisibility(8);
                    this.f15843l.setVisibility(8);
                    this.f15840i.setVisibility(0);
                    this.f15841j.setVisibility(0);
                    this.f15845n = true;
                    this.f15844m = false;
                    G4.a.b(1, "attr_wind_denoise_demo");
                } else {
                    this.f15839h.pause();
                    this.f15839h.seekTo(0);
                    this.f15840i.setVisibility(0);
                    this.f15842k.setVisibility(0);
                    this.f15843l.setVisibility(0);
                    this.f15845n = false;
                }
                break;
            case R.id.card_os /* 2131427648 */:
                if (!this.f15844m) {
                    this.f15839h.pause();
                    this.f15839h.seekTo(0);
                    this.f15838g.start();
                    this.f15840i.setVisibility(8);
                    this.f15841j.setVisibility(8);
                    this.f15842k.setVisibility(0);
                    this.f15843l.setVisibility(0);
                    this.f15844m = true;
                    this.f15845n = false;
                    G4.a.b(0, "attr_wind_denoise_demo");
                } else {
                    this.f15838g.pause();
                    this.f15838g.seekTo(0);
                    this.f15840i.setVisibility(0);
                    this.f15842k.setVisibility(0);
                    this.f15841j.setVisibility(0);
                    this.f15844m = false;
                }
                break;
        }
    }
}
