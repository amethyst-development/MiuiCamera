package com.android.camera.preferences;

import Fc.a;
import Xb.I;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.VideoView;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import miuix.visual.check.VisualCheckedTextView;
import s0.C3290b;
import vi.q;

/* JADX INFO: loaded from: classes2.dex */
public class MoreModeTypePreference extends Preference implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VideoView f15848a;
    public VideoView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VisualCheckedTextView f15849c;
    public VisualCheckedTextView d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f15850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15851g;

    @JacocoForceIgnore
    public MoreModeTypePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, R.attr.amj);
        setLayoutResource(R.layout.ejw);
    }

    @Override // vi.InterfaceC3562b
    public final boolean a() {
        return false;
    }

    @Override // vi.q
    public final boolean f() {
        return false;
    }

    public final void h() {
        this.f15849c.setTextColor(getContext().getColor(R.color.more_mode_type_setting_text_color_normal));
        this.d.setTextColor(getContext().getColor(R.color.more_mode_type_setting_text_color_checked));
        this.b.start();
        this.f15848a.pause();
        this.f15848a.seekTo(0);
        this.f15851g = 1;
    }

    public final void i() {
        this.f15849c.setTextColor(getContext().getColor(R.color.more_mode_type_setting_text_color_checked));
        this.d.setTextColor(getContext().getColor(R.color.more_mode_type_setting_text_color_normal));
        this.b.pause();
        this.b.seekTo(0);
        this.f15848a.start();
        this.f15851g = 0;
    }

    public final void j(final VideoView videoView, final View view, int i10) {
        videoView.setVideoURI(Uri.parse("android.resource://" + getContext().getPackageName() + "/" + i10));
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: O3.d
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                mediaPlayer.setLooping(true);
                final VideoView videoView2 = videoView;
                final View view2 = view;
                mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: O3.e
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

    public final void k() {
        int[] iArrB = C3290b.n().b.b(I.c(getContext()));
        j(this.f15848a, this.e, iArrB[0]);
        j(this.b, this.f15850f, iArrB[1]);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        this.f15848a = (VideoView) preferenceViewHolder.findViewById(R.id.preference_more_mode_tab_video);
        this.b = (VideoView) preferenceViewHolder.findViewById(R.id.preference_more_mode_popup_video);
        VisualCheckGroup visualCheckGroup = (VisualCheckGroup) preferenceViewHolder.findViewById(R.id.preference_more_mode_group);
        VisualCheckBox visualCheckBox = (VisualCheckBox) preferenceViewHolder.findViewById(R.id.preference_more_mode_tab_check_box);
        VisualCheckBox visualCheckBox2 = (VisualCheckBox) preferenceViewHolder.findViewById(R.id.preference_more_mode_popup_check_box);
        this.f15849c = (VisualCheckedTextView) preferenceViewHolder.findViewById(R.id.preference_more_mode_tab_title);
        this.d = (VisualCheckedTextView) preferenceViewHolder.findViewById(R.id.preference_more_mode_popup_title);
        this.e = preferenceViewHolder.findViewById(R.id.preference_more_mode_tab_cover);
        this.f15850f = preferenceViewHolder.findViewById(R.id.preference_more_mode_popup_cover);
        k();
        this.f15851g = h.C();
        Log.d("MoreModeStylePreference", "the currently selected value is " + this.f15851g, new Object[0]);
        int i10 = this.f15851g;
        if (i10 == 0) {
            visualCheckBox.setChecked(true);
            i();
        } else if (1 == i10) {
            visualCheckBox2.setChecked(true);
            h();
        }
        visualCheckGroup.setOnCheckedChangeListener(new a(this, 2));
    }
}
