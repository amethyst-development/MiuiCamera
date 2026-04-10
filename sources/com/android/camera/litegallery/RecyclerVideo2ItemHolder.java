package com.android.camera.litegallery;

import Cg.p;
import O1.s;
import V3.R0;
import a2.t;
import android.annotation.SuppressLint;
import android.graphics.Color;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import m3.C2947C;
import m3.RunnableC2948D;
import m3.g;
import m3.u;
import m3.v;
import m3.x;
import miuix.miuixbasewidget.widget.HyperProgressSeekBar;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u001cH\u0016J\b\u0010%\u001a\u00020\u001cH\u0016J\b\u0010&\u001a\u00020\u001cH\u0002J\b\u0010'\u001a\u00020\u001cH\u0002J\b\u0010(\u001a\u00020\u001cH\u0002J\u0010\u0010)\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010*\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010+\u001a\u00020,H\u0017J \u0010-\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020#H\u0016J\u0010\u00102\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020.H\u0016J\u0010\u00103\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020.H\u0016J\u0018\u00104\u001a\u0002052\u0006\u00106\u001a\u0002002\u0006\u00107\u001a\u000200H\u0002J\u0014\u00108\u001a\u00020\u001c*\u00020\u00162\u0006\u00109\u001a\u000205H\u0002J\b\u0010:\u001a\u00020#H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/android/camera/litegallery/RecyclerVideo2ItemHolder;", "Lcom/android/camera/litegallery/RecyclerBaseItemHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnTouchListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "camera", "Landroid/content/Context;", "v", "Landroid/view/View;", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "playerView", "Lcom/android/camera/ui/TextureVideoView;", "playerButton", "Landroid/widget/ImageButton;", "coverView", "Landroid/widget/ImageView;", "seekBar", "Lmiuix/miuixbasewidget/widget/HyperProgressSeekBar;", "pauseButton", "muteButton", "timeLine", "Landroid/widget/TextView;", "updateHandler", "Landroid/os/Handler;", "updateProgressRunnable", "Ljava/lang/Runnable;", "onBindViewHolder", "", "innerItemPara", "Lcom/android/camera/litegallery/GalleryInnerItemPara;", "initPlayer", "resetPlayer", "pauseVideoPlay", "isPlaying", "", "onViewRecycled", "onDataReleased", "resetAll", "onPlayerStateReady", "onPlayerStateEnded", "onClick", "onTouch", "event", "Landroid/view/MotionEvent;", "onProgressChanged", "Landroid/widget/SeekBar;", "progress", "", "fromUser", "onStartTrackingTouch", "onStopTrackingTouch", "getTimeLineText", "", "current", "duration", "setTimeLineText", "text", "isRecording", "litegallery_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecyclerVideo2ItemHolder extends RecyclerBaseItemHolder implements View.OnClickListener, View.OnTouchListener, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f15522o = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextureVideoView f15523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageButton f15524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f15525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HyperProgressSeekBar f15526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageButton f15527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageButton f15528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f15529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f15530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final RunnableC2948D f15531n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerVideo2ItemHolder(View v2, FragmentActivity camera) {
        super(v2);
        l.f(camera, "camera");
        l.f(v2, "v");
        this.f15530m = new Handler(Looper.getMainLooper());
        this.f15531n = new RunnableC2948D(this, 0);
        this.b = camera;
        View viewFindViewById = v2.findViewById(v.playerView);
        l.e(viewFindViewById, "findViewById(...)");
        this.f15523f = (TextureVideoView) viewFindViewById;
        View viewFindViewById2 = v2.findViewById(v.playerButton);
        l.e(viewFindViewById2, "findViewById(...)");
        ImageButton imageButton = (ImageButton) viewFindViewById2;
        this.f15524g = imageButton;
        View viewFindViewById3 = v2.findViewById(v.pauseButton);
        l.e(viewFindViewById3, "findViewById(...)");
        ImageButton imageButton2 = (ImageButton) viewFindViewById3;
        this.f15527j = imageButton2;
        View viewFindViewById4 = v2.findViewById(v.muteButton);
        l.e(viewFindViewById4, "findViewById(...)");
        ImageButton imageButton3 = (ImageButton) viewFindViewById4;
        this.f15528k = imageButton3;
        View viewFindViewById5 = v2.findViewById(v.timeLine);
        l.e(viewFindViewById5, "findViewById(...)");
        this.f15529l = (TextView) viewFindViewById5;
        View viewFindViewById6 = v2.findViewById(v.seekbar);
        HyperProgressSeekBar hyperProgressSeekBar = (HyperProgressSeekBar) viewFindViewById6;
        hyperProgressSeekBar.setOnTouchListener(this);
        hyperProgressSeekBar.setOnSeekBarChangeListener(this);
        l.e(viewFindViewById6, "apply(...)");
        this.f15526i = (HyperProgressSeekBar) viewFindViewById6;
        View viewFindViewById7 = v2.findViewById(v.cover);
        l.e(viewFindViewById7, "findViewById(...)");
        this.f15525h = (ImageView) viewFindViewById7;
        imageButton.setOnClickListener(this);
        imageButton2.setOnClickListener(this);
        imageButton3.setOnClickListener(this);
        imageButton.setAccessibilityDelegate(RecyclerBaseItemHolder.e);
        v2.setContentDescription(this.b.getString(x.gallery_title));
    }

    public static void g(TextView textView, String str) {
        SpannableString spannableString = new SpannableString(str);
        int iV = p.V(str, '/', 0, false, 6) + 1;
        spannableString.setSpan(new ForegroundColorSpan(Color.argb(204, 0, 0, 0)), 0, iV, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.argb(102, 0, 0, 0)), iV, str.length(), 33);
        textView.setText(spannableString);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder, com.android.camera.litegallery.a.InterfaceC0215a
    public final void a() {
        Log.d(RecyclerBaseItemHolder.d, "pauseVideoPlay", new Object[0]);
        f();
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder, com.android.camera.litegallery.a.InterfaceC0215a
    public final void b() {
        super.b();
        f();
        this.f15525h.setImageBitmap(null);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    public final void c(a aVar) {
        super.c(aVar);
        Log.d(RecyclerBaseItemHolder.d, "initPlayer", new Object[0]);
        Uri uri = aVar.f15538c;
        TextureVideoView textureVideoView = this.f15523f;
        textureVideoView.setVideoURI(uri);
        textureVideoView.setLoop(false);
        textureVideoView.setMediaPlayerCallback(new C2947C(this));
        String str = g.f24032a;
        HyperProgressSeekBar hyperProgressSeekBar = this.f15526i;
        hyperProgressSeekBar.setMax((int) (0 / ((long) 1000)));
        hyperProgressSeekBar.setProgress(0);
        this.f15524g.setVisibility(0);
        b.g(this.f15513a, this.f15525h);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder
    public final void e() {
        f();
        this.f15525h.setImageBitmap(null);
        super.e();
    }

    public final void f() {
        Log.d(RecyclerBaseItemHolder.d, "onPlayerStateEnded", new Object[0]);
        this.f15523f.j();
        this.f15530m.removeCallbacks(this.f15531n);
        this.f15525h.setVisibility(0);
        this.f15524g.setVisibility(0);
        HyperProgressSeekBar hyperProgressSeekBar = this.f15526i;
        hyperProgressSeekBar.setVisibility(4);
        hyperProgressSeekBar.setProgress(0);
        ImageButton imageButton = this.f15527j;
        imageButton.setVisibility(4);
        imageButton.setImageResource(u.gallery2_pause);
        ImageButton imageButton2 = this.f15528k;
        imageButton2.setVisibility(4);
        imageButton2.setImageResource(u.gallery2_mute);
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder, com.android.camera.litegallery.a.InterfaceC0215a
    public final boolean isPlaying() {
        return this.f15523f.c();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v2) {
        l.f(v2, "v");
        int id2 = v2.getId();
        int i10 = v.playerButton;
        Handler handler = this.f15530m;
        RunnableC2948D runnableC2948D = this.f15531n;
        TextureVideoView textureVideoView = this.f15523f;
        if (id2 == i10) {
            Object objOrElse = R0.impl().map(new t(new s(3), 2)).orElse(Boolean.FALSE);
            Log.d(RecyclerBaseItemHolder.d, "isRecording: " + ((Boolean) objOrElse), new Object[0]);
            l.e(objOrElse, "also(...)");
            if (((Boolean) objOrElse).booleanValue()) {
                return;
            }
            textureVideoView.h(this.f15513a.f15539f.getWidth(), this.f15513a.f15539f.getHeight());
            textureVideoView.i();
            textureVideoView.f16651m.obtainMessage(5).sendToTarget();
            handler.post(runnableC2948D);
            return;
        }
        if (id2 == v.pauseButton) {
            boolean zC = textureVideoView.c();
            ImageButton imageButton = this.f15527j;
            if (zC) {
                imageButton.setImageResource(u.gallery2_play);
                handler.removeCallbacks(runnableC2948D);
                textureVideoView.e();
                return;
            } else {
                imageButton.setImageResource(u.gallery2_pause);
                textureVideoView.g();
                handler.post(runnableC2948D);
                return;
            }
        }
        if (id2 == v.muteButton) {
            boolean z4 = textureVideoView.f16652n;
            ImageButton imageButton2 = this.f15528k;
            if (z4) {
                textureVideoView.f16651m.obtainMessage(6).sendToTarget();
                imageButton2.setImageResource(u.gallery2_unmute);
            } else {
                textureVideoView.f16651m.obtainMessage(5).sendToTarget();
                imageButton2.setImageResource(u.gallery2_mute);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        l.f(seekBar, "seekBar");
        Log.d(RecyclerBaseItemHolder.d, "onProgressChanged progress: " + progress + ", fromUser: " + fromUser, new Object[0]);
        TextView textView = this.f15529l;
        if (textView.getVisibility() == 0) {
            int max = seekBar.getMax();
            g(textView, g.a(progress) + " / " + g.a(max));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        l.f(seekBar, "seekBar");
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        l.f(seekBar, "seekBar");
        int progress = seekBar.getProgress();
        String str = g.f24032a;
        this.f15523f.f16651m.obtainMessage(7, Integer.valueOf(progress * 1000)).sendToTarget();
    }

    @Override // com.android.camera.litegallery.RecyclerBaseItemHolder, android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouch(View v2, MotionEvent event) {
        l.f(v2, "v");
        l.f(event, "event");
        v2.getParent().requestDisallowInterceptTouchEvent(true);
        int action = event.getAction();
        Handler handler = this.f15530m;
        TextView textView = this.f15529l;
        ImageButton imageButton = this.f15528k;
        ImageButton imageButton2 = this.f15527j;
        RunnableC2948D runnableC2948D = this.f15531n;
        TextureVideoView textureVideoView = this.f15523f;
        if (action == 0) {
            if (textureVideoView.c()) {
                handler.removeCallbacks(runnableC2948D);
                textureVideoView.e();
                textureVideoView.setTag(Boolean.TRUE);
            }
            imageButton2.setVisibility(4);
            imageButton.setVisibility(4);
            textView.setVisibility(0);
            HyperProgressSeekBar hyperProgressSeekBar = this.f15526i;
            int progress = hyperProgressSeekBar.getProgress();
            int max = hyperProgressSeekBar.getMax();
            g(textView, g.a(progress) + " / " + g.a(max));
        } else if (action == 1 || action == 3) {
            Object tag = textureVideoView.getTag();
            if (l.a(tag instanceof Boolean ? (Boolean) tag : null, Boolean.TRUE)) {
                textureVideoView.g();
                textureVideoView.setTag(Boolean.FALSE);
                handler.post(runnableC2948D);
            }
            imageButton2.setVisibility(0);
            imageButton.setVisibility(0);
            textView.setVisibility(4);
        }
        return super.onTouch(v2, event);
    }
}
