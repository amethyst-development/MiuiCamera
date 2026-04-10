package com.android.camera.features.mode.capture;

import A.C0597n0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.MiThemeCompat;
import f0.u0;
import j6.C2800e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;
import p2.C3132a;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class A {

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f13040a;

        public a(ArrayList arrayList) {
            this.f13040a = arrayList;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            Iterator it = this.f13040a.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setTranslationX(0.0f);
            }
        }
    }

    public static int a() {
        if (C3290b.U()) {
            return R.drawable.ic_button_bg_pad;
        }
        int i10 = ((u0) Z.a.i().v(u0.class)).b.e;
        return C3290b.Y() ? (i10 == 4 || i10 == 3) ? R.drawable.ic_button_bg : R.drawable.ic_button_white_bg : (i10 == 0 || i10 == 4) ? R.drawable.ic_button_white_bg : R.drawable.ic_button_bg;
    }

    public static void b() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        if (c3593b.x() || !((Boolean) C2800e.f23013a.getValue()).booleanValue()) {
            return;
        }
        Optional.ofNullable(u9.a.b()).map(new C0597n0(1)).filter(new He.b(4)).ifPresent(new V1.x(6));
    }

    public static boolean c() {
        if (C3290b.Y()) {
            u0 u0Var = (u0) Z.a.i().v(u0.class);
            return (u0Var == null || u0Var.b() == 4 || u0Var.b() == 3) ? false : true;
        }
        if (C3290b.P() || C3290b.Q()) {
            return true;
        }
        u0 u0Var2 = (u0) Z.a.i().v(u0.class);
        return (u0Var2 == null || u0Var2.b() != 4 || C3290b.V()) ? false : true;
    }

    @JacocoForceIgnore
    public static void d(final RecyclerView recyclerView) {
        if (((e0.p) Z.a.f().v(e0.p.class)).v(L.f15593a) || recyclerView == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(100, 0);
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.setInterpolator(new Ui.j());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.camera.features.mode.capture.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i10 = 0;
                while (true) {
                    RecyclerView recyclerView2 = recyclerView;
                    if (i10 >= recyclerView2.getChildCount()) {
                        return;
                    }
                    int i11 = i10 + 1;
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue() * i11;
                    View childAt = recyclerView2.getChildAt(i10);
                    childAt.setTranslationX(iIntValue);
                    ArrayList arrayList2 = arrayList;
                    if (!arrayList2.contains(childAt)) {
                        arrayList2.add(childAt);
                    }
                    i10 = i11;
                }
            }
        });
        valueAnimatorOfInt.addListener(new a(arrayList));
        valueAnimatorOfInt.start();
    }

    public static void e(View view) {
        Drawable drawable;
        e0.q qVarF = Z.a.f();
        if (L.m(qVarF.B(qVarF.f21573r))) {
            drawable = ResourcesCompat.getDrawable(view.getResources(), R.drawable.bg_panle_entrance_selected_street, null);
        } else if (C3290b.U()) {
            drawable = ResourcesCompat.getDrawable(view.getResources(), R.drawable.bg_panle_entrance_pad, null);
        } else if (!c() || Y.a.f10219f.h()) {
            drawable = ResourcesCompat.getDrawable(view.getResources(), C3290b.Y() ? R.drawable.bg_panle_entrance_second_screen_black : R.drawable.bg_panle_entrance, null);
        } else {
            drawable = ResourcesCompat.getDrawable(view.getResources(), C3290b.Y() ? R.drawable.bg_panle_entrance_second_screen : R.drawable.bg_panle_entrance_selected_mm, null);
        }
        Drawable drawable2 = drawable;
        Resources resources = view.getResources();
        boolean zY = C3290b.Y();
        int i10 = R.dimen.d88;
        int dimensionPixelSize = resources.getDimensionPixelSize(zY ? R.dimen.dfd : R.dimen.d88);
        Resources resources2 = view.getResources();
        if (C3290b.Y()) {
            i10 = R.dimen.dfd;
        }
        int dimensionPixelSize2 = resources2.getDimensionPixelSize(i10);
        MiThemeCompat.getImpl().getOperationNewTopMenu().updateBottomPopBackground(view, new InsetDrawable(drawable2, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize));
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public static void f(ImageView imageView, C3132a c3132a) {
        int i10;
        imageView.setSelected(c3132a.f27385m);
        e(imageView);
        int i11 = c3132a.f27378f;
        int i12 = c3132a.f27380h;
        if (!c3132a.f27385m && (i10 = c3132a.f27379g) > 0) {
            i11 = i10;
        }
        boolean zI = Y.a.f10219f.i();
        if (i11 != 0) {
            Drawable drawable = imageView.getResources().getDrawable(i11, null);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            if (c3132a.f27385m || zI) {
                imageView.setImageDrawable(drawable);
                int iA = Y.d.f10231c.a(R.color.top_config_color_mm, true);
                if (c3132a.f27385m) {
                    iA = com.android.camera.data.data.o.x();
                }
                imageView.setColorFilter(Y.a.c(iA, true));
                return;
            }
            imageView.clearColorFilter();
            if (i12 != 0) {
                Drawable drawable2 = imageView.getResources().getDrawable(i12, null);
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                drawable = new LayerDrawable(new Drawable[]{drawable2, drawable});
            }
            imageView.setImageDrawable(drawable);
        }
    }

    public static void g(ImageView imageView, boolean z4) {
        boolean zH = Y.a.f10219f.h();
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            if (!z4 && !zH) {
                imageView.clearColorFilter();
                imageView.setImageDrawable(drawable);
                return;
            }
            imageView.setImageDrawable(drawable);
            int iA = Y.d.f10231c.a(R.color.top_config_color_mm, true);
            if (z4) {
                iA = com.android.camera.data.data.o.x();
            }
            imageView.setColorFilter(Y.a.c(iA, true));
        }
    }
}
