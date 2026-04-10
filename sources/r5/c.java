package r5;

import A.b4;
import Ih.k;
import K2.j;
import Ui.g;
import V.e;
import Xb.C1116f;
import Y.d;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.VectorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import defpackage.C0471;
import defpackage.C0491;
import l5.C2882b;
import l5.h;
import l5.i;
import l5.q;
import l5.w;
import l5.x;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static void a(int i10, View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = i10;
        layoutParams.width = C3290b.l();
        layoutParams.gravity = 81;
        view.setLayoutParams(layoutParams);
    }

    public static void b(View view) {
        if (view == null) {
            Log.e("ViewUtil", "alignPopupBottom: view is null", new Object[0]);
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = C3290b.z();
        layoutParams.width = C3290b.l();
        layoutParams.gravity = 81;
        view.setLayoutParams(layoutParams);
    }

    public static void c(int i10, View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = i10 - view.getResources().getDimensionPixelSize(R.dimen.dhw);
        layoutParams.width = C3290b.l();
        layoutParams.gravity = 81;
        view.setLayoutParams(layoutParams);
    }

    public static void d(Context context, View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams.gravity = 8388627;
                layoutParams.setMarginStart(context.getResources().getDimensionPixelSize(R.dimen.bez));
                layoutParams.setMarginEnd(0);
                view.setLayoutParams(layoutParams);
            }
        }
    }

    public static void e(Context context, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 8388629;
            layoutParams.setMarginStart(0);
            layoutParams.setMarginEnd(context.getResources().getDimensionPixelSize(R.dimen.beg));
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean f(Activity activity) {
        Intent intent = activity.getIntent();
        boolean z4 = C1116f.j(intent) || C1116f.t(intent) || C1116f.u(intent);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if (!(c0491 instanceof C0471) && activity.isInMultiWindowMode() && C1116f.n(intent) && !k.h(activity.getApplicationContext())) {
            return true;
        }
        C0491 c04912 = c3593b.e;
        c04912.getClass();
        if (c04912 instanceof C0471) {
            if (!C3294f.q(C3294f.f28104j, C3294f.f28105k)) {
                int i10 = C3294f.f28104j;
                int i11 = C3294f.f28105k;
                if (i10 < i11) {
                    i11 = i10;
                    i10 = i11;
                }
                if (Math.abs((((double) i10) / ((double) i11)) - 1.125d) < 0.03d) {
                }
            } else if (z4 || k.h(activity.getApplicationContext())) {
            }
        } else if (activity.isInMultiWindowMode() && !C3294f.o(activity.getApplicationContext())) {
            b4.c(activity, R.string.g23, false);
            Log.d("ViewUtil", "checkMultiWindowSupport call finish", new Object[0]);
            activity.finish();
            return false;
        }
        return true;
    }

    public static void g(View view, boolean z4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(z4 ? 1 : 0, z4 ? 1 : 0, z4 ? 1 : 0, z4 ? 1 : 0);
        }
    }

    public static int h(int i10) {
        Application application = Global.getApplication();
        if (application == null) {
            return C3294f.f28101g;
        }
        return ((i10 + 1) * application.getResources().getDimensionPixelSize(R.dimen.ddi)) + (application.getResources().getDimensionPixelOffset(R.dimen.bv5) * i10);
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static int i() {
        if (C3290b.a0(1.0f, 0, Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bex), false)) {
            return C3294f.f28108n ? (androidx.constraintlayout.core.a.d(1, C3290b.p(0).height(), 2) - Global.getApplication().getResources().getDimensionPixelSize(R.dimen.e16)) / 2 : (j.b(1, C3290b.p(0).width(), 2) - Global.getApplication().getResources().getDimensionPixelSize(R.dimen.e16)) / 2;
        }
        return 0;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static int j() {
        return C3294f.f28108n ? (androidx.constraintlayout.core.a.d(1, C3290b.p(0).height(), 2) - Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bv3)) / 2 : (j.b(1, C3290b.p(0).width(), 2) - Global.getApplication().getResources().getDimensionPixelSize(R.dimen.bv3)) / 2;
    }

    public static int k(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.cv_);
    }

    public static int l(Context context, int i10) {
        return (((C3290b.g(1).width() - context.getResources().getDimensionPixelSize(R.dimen.bex)) / 2) - i10) - context.getResources().getDimensionPixelSize(R.dimen.bez);
    }

    public static int m(Context context, int i10) {
        return (((C3290b.g(1).width() - context.getResources().getDimensionPixelSize(R.dimen.bex)) / 2) - i10) - context.getResources().getDimensionPixelSize(R.dimen.beg);
    }

    public static int n(Context context, int i10) {
        return (m(context, context.getResources().getDimensionPixelSize(R.dimen.bed)) - i10) / 2;
    }

    public static void o(View view, boolean z4) {
        view.setAlpha(z4 ? 0.0f : 1.0f);
        ViewCompat.animate(view).setDuration(200L).alpha(z4 ? 1.0f : 0.0f).setInterpolator(new g()).setListener(new b(z4)).start();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSpeechShutter", type = 0)
    public static void p(C2882b c2882b, boolean z4, boolean z7) {
        Bitmap bitmapO;
        float fMax;
        Bitmap bitmap;
        x xVar;
        int i10 = 1;
        if (c2882b == null) {
            return;
        }
        if (!z4) {
            w wVar = c2882b.d;
            if (wVar.f23789T == null) {
                return;
            }
            if (!z7) {
                wVar.o();
                c2882b.invalidateSelf();
                return;
            }
            ValueAnimator valueAnimator = c2882b.f23672t;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                c2882b.f23672t.cancel();
            }
            x xVar2 = c2882b.d.f23789T;
            if (xVar2 != null) {
                xVar2.f23806h = 255;
                xVar2.f23808j = 0;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            c2882b.f23672t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(200L);
            c2882b.f23672t.setInterpolator(new i(c2882b));
            c2882b.f23672t.addListener(new l5.j(c2882b));
            c2882b.f23672t.start();
            return;
        }
        int i11 = c2882b.k() ? R.drawable.ic_speech_shutter_button_full_mm : R.drawable.ic_speech_shutter_button_half_mm;
        int iA = Y.a.f10219f.l() ? d.f10231c.a(R.color.flash_halo_color_mm, true) : 0;
        Application application = Global.getApplication();
        ValueAnimator valueAnimator2 = c2882b.f23672t;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            c2882b.f23672t.cancel();
        }
        w wVar2 = c2882b.d;
        x xVar3 = wVar2.f23789T;
        if (xVar3 == null || (bitmap = xVar3.b) == null || bitmap.isRecycled() || wVar2.f23791V != i11 || (xVar = c2882b.d.f23789T) == null || xVar.f23809k != iA) {
            c2882b.d.o();
            w wVar3 = c2882b.d;
            wVar3.f23791V = i11;
            wVar3.f23790U = true;
            Drawable drawable = ContextCompat.getDrawable(application, i11);
            if (drawable instanceof BitmapDrawable) {
                bitmapO = BitmapFactory.decodeResource(application.getResources(), i11);
                fMax = (Math.max(wVar3.f23794Y, wVar3.f22348g) * (wVar3.f22337A * 2.0f)) / drawable.getIntrinsicWidth();
            } else {
                bitmapO = ((drawable instanceof VectorDrawable) || (drawable instanceof LayerDrawable)) ? q.o(drawable) : null;
                fMax = 1.0f;
            }
            x xVar4 = new x(wVar3);
            xVar4.f23810l = 1.0f;
            Paint paint = new Paint();
            xVar4.d = paint;
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            xVar4.f23809k = iA;
            xVar4.b = bitmapO;
            wVar3.f23789T = xVar4;
            xVar4.f23810l = fMax;
            x xVar5 = c2882b.d.f23789T;
            if (xVar5 != null) {
                xVar5.f23806h = 1;
                xVar5.f23808j = 255;
            }
            if (!z7) {
                if (xVar5 != null) {
                    xVar5.b();
                }
                c2882b.invalidateSelf();
            } else {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                c2882b.f23672t = valueAnimatorOfFloat2;
                valueAnimatorOfFloat2.setDuration(200L);
                c2882b.f23672t.setInterpolator(new e(c2882b, i10));
                c2882b.f23672t.addListener(new h(c2882b));
                c2882b.f23672t.start();
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static void q(View view, Rect rect) {
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.setMarginStart(rect.left);
        layoutParams.topMargin = rect.top;
        layoutParams.width = rect.width();
        layoutParams.height = rect.height();
        view.setLayoutParams(layoutParams);
    }
}
