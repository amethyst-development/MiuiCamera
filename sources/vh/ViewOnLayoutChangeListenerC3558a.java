package vh;

import A.C0542c0;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import miuix.animation.utils.SpringInterpolator;

/* JADX INFO: renamed from: vh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnLayoutChangeListenerC3558a extends ValueAnimator implements View.OnLayoutChangeListener, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f29613h = !Lh.a.k();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SpringInterpolator f29614i = new SpringInterpolator(0.95f, 0.4f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Object> f29615a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29616c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29618g;

    public ViewOnLayoutChangeListenerC3558a(Fragment fragment, boolean z4, boolean z7) {
        Context context = fragment.getContext();
        boolean z10 = false;
        if (context != null && context.getResources().getConfiguration().getLayoutDirection() == 1) {
            z10 = true;
        }
        boolean z11 = f29613h;
        if (z4) {
            if (!z7) {
                if (z10) {
                    this.b = 0.0f;
                    this.f29616c = 0.25f;
                } else {
                    this.b = 0.0f;
                    this.f29616c = -0.25f;
                }
                if (z11) {
                    this.f29618g = Math.round(76.5f);
                }
            } else if (z10) {
                this.b = -1.0f;
                this.f29616c = 0.0f;
            } else {
                this.b = 1.0f;
                this.f29616c = 0.0f;
            }
        } else if (z7) {
            if (z10) {
                this.b = 0.25f;
                this.f29616c = 0.0f;
            } else {
                this.b = -0.25f;
                this.f29616c = 0.0f;
            }
            if (z11) {
                this.f29617f = Math.round(76.5f);
            }
        } else if (z10) {
            this.b = 0.0f;
            this.f29616c = -1.0f;
        } else {
            this.b = 0.0f;
            this.f29616c = 1.0f;
        }
        addListener(this);
        addUpdateListener(this);
        setFloatValues(0.0f, 1.0f);
        SpringInterpolator springInterpolator = f29614i;
        setInterpolator(springInterpolator);
        setDuration(springInterpolator.getDuration());
    }

    @RequiresApi(api = 23)
    public static void b(int i10, View view) {
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 > 255) {
            i10 = 255;
        }
        Drawable foreground = view.getForeground();
        if (foreground == null) {
            foreground = new ColorDrawable(ViewCompat.MEASURED_STATE_MASK);
            view.setForeground(foreground);
        }
        foreground.setAlpha(i10);
    }

    @Nullable
    public final Object a() {
        WeakReference<Object> weakReference = this.f29615a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void d() {
        Object objA = a();
        float width = objA instanceof View ? ((View) objA).getWidth() : 0;
        this.d = this.b * width;
        this.e = this.f29616c * width;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NonNull Animator animator) {
        if (a() instanceof View) {
            View view = (View) a();
            view.removeOnLayoutChangeListener(this);
            view.setTranslationX(0.0f);
            if (this.f29617f != this.f29618g) {
                view.setForeground(null);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NonNull Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NonNull Animator animator) {
        if (a() instanceof View) {
            View view = (View) a();
            d();
            view.addOnLayoutChangeListener(this);
            view.setTranslationX(this.d);
            int i10 = this.f29618g;
            int i11 = this.f29617f;
            if (i11 != i10) {
                b(i11, view);
            }
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        if (a() instanceof View) {
            View view = (View) a();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float fD = this.d;
            float f10 = this.e;
            if (fD != f10) {
                fD = C0542c0.d(f10, fD, fFloatValue, fD);
            }
            view.setTranslationX(fD);
            int i10 = this.f29617f;
            if (i10 != this.f29618g) {
                b(Math.round(((r4 - i10) * fFloatValue) + i10), view);
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        d();
        if (isRunning()) {
            onAnimationUpdate(this);
        }
    }

    @Override // android.animation.Animator
    public final void setTarget(@Nullable Object obj) {
        Object objA = a();
        if (objA != obj) {
            if (isStarted()) {
                cancel();
            }
            if (objA instanceof View) {
                ((View) objA).removeOnLayoutChangeListener(this);
            }
            this.f29615a = obj == null ? null : new WeakReference<>(obj);
        }
    }
}
