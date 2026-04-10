package com.android.camera.preferences;

import A.B2;
import A.N;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.VideoView;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.preferences.SuspendShutterButtonPreference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/android/camera/preferences/SuspendShutterButtonPreference;", "Lcom/android/camera/preferences/VerticalCheckBoxPreference;", "context", "Landroid/content/Context;", "videoResId", "", "<init>", "(Landroid/content/Context;I)V", "videoView", "Landroid/widget/VideoView;", "frameLayout", "Landroid/widget/FrameLayout;", "videoViewBackground", "Landroid/widget/ImageView;", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "preparedVideos", "onResume", "onPause", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SuspendShutterButtonPreference extends VerticalCheckBoxPreference {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final FragmentActivity f15855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f15856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VideoView f15857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ImageView f15858j;

    public static final class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            l.f(host, "host");
            l.f(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.setVisibleToUser(false);
            info.setImportantForAccessibility(false);
            info.setParent(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendShutterButtonPreference(FragmentActivity context) {
        super(context, null);
        l.f(context, "context");
        this.f15855g = context;
        this.f15856h = R.raw.capture_mode_suspend_shutter_button;
        setWidgetLayoutResource(R.layout.elo);
    }

    public final void i() {
        VideoView videoView = this.f15857i;
        if (videoView != null) {
            videoView.setAudioFocusRequest(0);
            StringBuilder sbI = N.i("android.resource://", this.f15855g.getPackageName(), "/");
            sbI.append(this.f15856h);
            videoView.setVideoURI(Uri.parse(sbI.toString()));
            videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: O3.f
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    mediaPlayer.setLooping(true);
                    final SuspendShutterButtonPreference suspendShutterButtonPreference = this.f5974a;
                    mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: O3.g
                        @Override // android.media.MediaPlayer.OnInfoListener
                        public final boolean onInfo(MediaPlayer mediaPlayer2, int i10, int i11) {
                            ImageView imageView;
                            Log.d("VideoViewCheckBoxPreference", B2.e(i10, i11, "onBindViewHolder: what: ", ", extra: "), new Object[0]);
                            if (i10 != 3 || (imageView = suspendShutterButtonPreference.f15858j) == null) {
                                return true;
                            }
                            imageView.setVisibility(4);
                            return true;
                        }
                    });
                }
            });
            videoView.start();
        }
    }

    @Override // com.android.camera.preferences.VerticalCheckBoxPreference, miuix.preference.CheckBoxPreference, miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        View viewFindViewById = holder.findViewById(android.R.id.widget_frame);
        if (viewFindViewById != null) {
            viewFindViewById.setImportantForAccessibility(4);
            viewFindViewById.setContentDescription(null);
            viewFindViewById.setFocusable(false);
            viewFindViewById.setClickable(false);
            viewFindViewById.setAccessibilityDelegate(new a());
        }
        this.f15858j = (ImageView) holder.itemView.findViewById(R.id.video_view_background);
        VideoView videoView = (VideoView) holder.itemView.findViewById(R.id.video_view);
        this.f15857i = videoView;
        int i10 = this.f15856h;
        if (videoView != null ? l.a(videoView.getTag(), Integer.valueOf(i10)) : false) {
            return;
        }
        i();
        VideoView videoView2 = this.f15857i;
        if (videoView2 != null) {
            videoView2.setTag(Integer.valueOf(i10));
        }
    }
}
