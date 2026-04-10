package F1;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.ClipDrawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.features.mode.polaroid.ui.CenterGradientView;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class E {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f2557A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f2558B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Pair<Integer, Float> f2559C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public G1.l f2560D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f2561a;
    public AnimatorSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObjectAnimator f2562c;
    public View d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f2563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f2564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f2565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f2566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ClipDrawable f2567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bitmap f2568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f2569l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f2570m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Bitmap f2571n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObjectAnimator f2572o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CenterGradientView f2573p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f2574q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ViewGroup f2575r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LottieAnimationView f2576s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LottieAnimationView f2577t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LottieAnimationView f2578u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public LottieAnimationView f2579v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public LottieAnimationView f2580w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public LottieAnimationView f2581x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C f2582y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2583z;

    public class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2584a;
        public final /* synthetic */ float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f2585c;
        public final /* synthetic */ View d;
        public final /* synthetic */ float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f2586f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ View f2587g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ float f2588h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ float f2589i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ View f2590j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ float f2591k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ float f2592l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ View f2593m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final /* synthetic */ float f2594n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final /* synthetic */ float f2595o;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(View view, float f10, float f11, View view2, float f12, float f13, View view3, float f14, float f15, View view4, float f16, float f17, View view5, float f18, float f19) {
            this.f2584a = view;
            this.b = f10;
            this.f2585c = f11;
            this.d = view2;
            this.e = f12;
            this.f2586f = f13;
            this.f2587g = view3;
            this.f2588h = f14;
            this.f2589i = f15;
            this.f2590j = view4;
            this.f2591k = f16;
            this.f2592l = f17;
            this.f2593m = view5;
            this.f2594n = f18;
            this.f2595o = f19;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NonNull Animator animator) {
            E.b(E.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NonNull Animator animator) {
            E e = E.this;
            E.b(e);
            E.a(e, this.f2584a, this.b, this.f2585c);
            E.a(e, this.d, this.e, this.f2586f);
            E.a(e, this.f2587g, this.f2588h, this.f2589i);
            E.a(e, this.f2590j, this.f2591k, this.f2592l);
            E.a(e, this.f2593m, this.f2594n, this.f2595o);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NonNull Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NonNull Animator animator) {
        }
    }

    public static void a(E e, View view, float f10, float f11) {
        e.getClass();
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setX(f10);
        view.setY(f11);
    }

    public static void b(E e) {
        e.f2575r.setVisibility(8);
        e.f2573p.setVisibility(8);
        e.f2581x.setVisibility(0);
        e.f2581x.playAnimation();
        e.f2581x.addAnimatorListener(new D(e));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void c(E e, int i10) {
        ImageView imageView;
        synchronized (e) {
            try {
                Log.d("PrintingAnimationManager", "statusCode: " + i10 + ",lastStatusCode:" + e.f2583z, new Object[0]);
                if (i10 == e.f2583z) {
                    return;
                }
                ClipDrawable clipDrawable = null;
                switch (i10) {
                    case 1:
                        e.f2561a.setText(R.string.g4m);
                        e.h();
                        e.f2576s.playAnimation();
                        e.f2564g.setVisibility(4);
                        e.f2565h.setVisibility(4);
                        e.f2566i.setVisibility(4);
                        e.f2563f.setVisibility(0);
                        e.e.setVisibility(4);
                        imageView = null;
                        break;
                    case 2:
                        e.f2561a.setText(R.string.g4n);
                        e.h();
                        e.f2577t.playAnimation();
                        e.f2564g.setVisibility(0);
                        e.f2565h.setVisibility(4);
                        e.f2566i.setVisibility(4);
                        e.f2563f.setVisibility(0);
                        CenterGradientView centerGradientView = e.f2573p;
                        centerGradientView.d = -2039793;
                        centerGradientView.invalidate();
                        imageView = e.f2564g;
                        break;
                    case 3:
                        e.f2561a.setText(R.string.g4k);
                        e.h();
                        e.f2578u.playAnimation();
                        e.f2577t.pauseAnimation();
                        e.f2564g.setVisibility(0);
                        e.f2565h.setVisibility(0);
                        e.f2566i.setVisibility(4);
                        e.f2563f.setVisibility(0);
                        CenterGradientView centerGradientView2 = e.f2573p;
                        centerGradientView2.d = -53385;
                        centerGradientView2.invalidate();
                        imageView = e.f2565h;
                        break;
                    case 4:
                        e.f2561a.setText(R.string.g4i);
                        e.h();
                        e.f2579v.playAnimation();
                        e.f2564g.setVisibility(0);
                        e.f2565h.setVisibility(0);
                        e.f2566i.setVisibility(0);
                        e.f2563f.setVisibility(0);
                        CenterGradientView centerGradientView3 = e.f2573p;
                        centerGradientView3.d = -16720933;
                        centerGradientView3.invalidate();
                        imageView = e.f2566i;
                        break;
                    case 5:
                        e.f2561a.setText(R.string.g4l);
                        e.h();
                        e.f2580w.playAnimation();
                        e.f2564g.setVisibility(4);
                        e.f2565h.setVisibility(4);
                        e.f2563f.setVisibility(4);
                        e.e.setVisibility(0);
                        CenterGradientView centerGradientView4 = e.f2573p;
                        centerGradientView4.d = 0;
                        centerGradientView4.invalidate();
                        imageView = e.e;
                        break;
                    case 6:
                        e.f2561a.setText(R.string.g4j);
                        e.h();
                        e.f(e.f2576s, e.f2577t, e.f2578u, e.f2579v, e.f2580w);
                        imageView = null;
                        break;
                    default:
                        imageView = null;
                        break;
                }
                if (i10 == 5 || i10 == 2 || i10 == 3 || i10 == 4) {
                    e.e();
                    if (imageView != null) {
                        clipDrawable = (ClipDrawable) imageView.getDrawable();
                    }
                    e.f2567j = clipDrawable;
                    e.f2561a.setVisibility(0);
                    e.g(imageView);
                }
                e.f2583z = i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(int i10) {
        if (this.f2582y.hasMessages(i10)) {
            this.f2582y.removeMessages(i10);
        }
    }

    public final void e() {
        if (this.f2567j != null) {
            ObjectAnimator objectAnimator = this.f2572o;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.f2572o.end();
            }
            if (this.f2562c != null) {
                this.f2572o.cancel();
                this.f2572o.end();
            }
            this.f2573p.setVisibility(8);
        }
    }

    public final void f(View view, View view2, View view3, View view4, View view5) {
        int width = (view3.getWidth() / 2) + view3.getLeft();
        int height = (view3.getHeight() / 2) + view3.getTop();
        float x2 = view.getX();
        float y10 = view.getY();
        float x6 = view2.getX();
        float y11 = view2.getY();
        float x10 = view3.getX();
        float y12 = view3.getY();
        float x11 = view4.getX();
        float y13 = view4.getY();
        float x12 = view5.getX();
        float y14 = view5.getY();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "x", x2, width - (view.getWidth() / 2)), ObjectAnimator.ofFloat(view, "y", y10, height - (view.getHeight() / 2)), ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f), ObjectAnimator.ofFloat(view2, "x", x6, width - (view2.getWidth() / 2)), ObjectAnimator.ofFloat(view2, "y", y11, height - (view2.getHeight() / 2)), ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, 0.0f), ObjectAnimator.ofFloat(view3, "x", x10, width - (view3.getWidth() / 2)), ObjectAnimator.ofFloat(view3, "y", y12, height - (view3.getHeight() / 2)), ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.0f), ObjectAnimator.ofFloat(view4, "x", x11, width - (view4.getWidth() / 2)), ObjectAnimator.ofFloat(view4, "y", y13, height - (view4.getHeight() / 2)), ObjectAnimator.ofFloat(view4, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(view4, "scaleY", 1.0f, 0.0f), ObjectAnimator.ofFloat(view5, "x", x12, width - (view5.getWidth() / 2)), ObjectAnimator.ofFloat(view5, "y", y14, height - (view5.getHeight() / 2)), ObjectAnimator.ofFloat(view5, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(view5, "scaleY", 1.0f, 0.0f));
        animatorSet.setDuration(500L);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        animatorSet.start();
        animatorSet.addListener(new a(view, x2, y10, view2, x6, y11, view3, x10, y12, view4, x11, y13, view5, x12, y14));
    }

    public final void g(ImageView imageView) {
        float height = imageView.getHeight();
        this.f2573p.setVisibility(0);
        this.f2572o = ObjectAnimator.ofFloat(this.f2573p, "translationY", 0.0f, -height);
        this.f2562c = ObjectAnimator.ofInt(this.f2567j, com.xiaomi.onetrack.b.a.d, 0, 10000);
        ArrayList arrayList = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        arrayList.add(this.f2572o);
        arrayList.add(this.f2562c);
        this.f2572o.addListener(new F(this));
        animatorSet.setDuration(RtspMediaSource.DEFAULT_TIMEOUT_MS);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    public final void h() {
        this.f2576s.cancelAnimation();
        this.f2576s.setFrame(0);
        this.f2577t.cancelAnimation();
        this.f2577t.setFrame(0);
        this.f2578u.cancelAnimation();
        this.f2578u.setFrame(0);
        this.f2579v.cancelAnimation();
        this.f2579v.setFrame(0);
        this.f2580w.cancelAnimation();
        this.f2580w.setFrame(0);
    }

    public final void i(boolean z4) {
        this.f2561a.setVisibility(z4 ? 0 : 8);
        this.f2575r.setVisibility(z4 ? 0 : 8);
        this.d.setVisibility(z4 ? 0 : 8);
        this.f2574q.setVisibility(z4 ? 0 : 8);
    }
}
