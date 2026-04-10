package com.android.camera.fragment.top;

import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f14831a;
    public final RecordingTimeView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f14832c;
    public final FragmentTopAlert d;
    public final FrameLayout.LayoutParams e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObjectAnimator f14833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObjectAnimator f14834g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14835a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f14836c;
        public static final a d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f14837f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f14838g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f14839h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ a[] f14840i;

        static {
            a aVar = new a("NONE_ROTATE_LAYOUT", 0);
            f14835a = aVar;
            a aVar2 = new a("SIMPLE_FLIP_ROTATE_LAYOUT", 1);
            b = aVar2;
            a aVar3 = new a("NORMAL_PORTRAIT_ROTATE_LAYOUT", 2);
            f14836c = aVar3;
            a aVar4 = new a("NORMAL_LANDSCAPE_ROTATE_LAYOUT", 3);
            d = aVar4;
            a aVar5 = new a("NORMAL_FLIP_PORTRAIT_ROTATE_LAYOUT", 4);
            e = aVar5;
            a aVar6 = new a("NORMAL_FLIP_LANDSCAPE_ROTATE_LAYOUT", 5);
            f14837f = aVar6;
            a aVar7 = new a("REVERSE_FLIP_PORTRAIT_ROTATE_LAYOUT", 6);
            f14838g = aVar7;
            a aVar8 = new a("REVERSE_FLIP_LANDSCAPE_ROTATE_LAYOUT", 7);
            f14839h = aVar8;
            f14840i = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f14840i.clone();
        }
    }

    public L(FragmentTopAlert fragmentTopAlert, FrameLayout.LayoutParams layoutParams, View view) {
        this.d = fragmentTopAlert;
        this.e = layoutParams;
        this.f14831a = (FrameLayout) view;
        this.b = (RecordingTimeView) view.findViewById(R.id.ll_alert_recording_time_view);
        this.f14832c = (TextView) view.findViewById(R.id.alert_recording_time_view);
    }

    public static boolean a(int i10) {
        return i10 == 90 || i10 == 270;
    }

    public static boolean b(int i10) {
        return i10 == 180 || i10 == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(b bVar) {
        FragmentTopAlert fragmentTopAlert;
        AlphaAnimation alphaAnimation;
        a aVar = a.f14835a;
        boolean z4 = bVar.f14842c;
        int i10 = bVar.f14841a;
        if (z4) {
            if (C3294f.t()) {
                aVar = a.b;
            } else {
                boolean zS = C3290b.S();
                a aVar2 = a.f14836c;
                if (zS && a(i10)) {
                    int i11 = bVar.d;
                    if (i11 != 185 && i11 != 189 && i11 != 217 && i11 != 207 && i11 != 208 && i11 != 212 && i11 != 213) {
                        aVar = a.d;
                    }
                } else if (C3290b.S() && b(i10)) {
                    aVar = aVar2;
                } else if (C3290b.Q() && a(i10)) {
                    aVar = a.f14837f;
                } else if (C3290b.Q() && b(i10)) {
                    aVar = a.e;
                } else if (C3290b.V() && a(i10)) {
                    aVar = a.f14839h;
                } else if (C3290b.V() && b(i10)) {
                    aVar = a.f14838g;
                }
            }
        }
        Log.d("RecordingTimeLayoutManager", "setRotateLayout: " + aVar.name(), new Object[0]);
        int iOrdinal = aVar.ordinal();
        FragmentTopAlert fragmentTopAlert2 = this.d;
        FrameLayout frameLayout = this.f14831a;
        View view = this.b;
        FrameLayout.LayoutParams layoutParams = this.e;
        TextView textView = this.f14832c;
        if (iOrdinal == 1) {
            if (b(i10)) {
                if (bVar.e) {
                    ObjectAnimator objectAnimator = this.f14833f;
                    fragmentTopAlert = fragmentTopAlert2;
                    if (objectAnimator == null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
                        this.f14833f = objectAnimatorOfFloat;
                        objectAnimatorOfFloat.setDuration(200L);
                    } else {
                        objectAnimator.cancel();
                    }
                    this.f14833f.addListener(new K(this, bVar));
                    this.f14833f.start();
                    ObjectAnimator objectAnimator2 = this.f14834g;
                    if (objectAnimator2 == null) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
                        this.f14834g = objectAnimatorOfFloat2;
                        objectAnimatorOfFloat2.setStartDelay(200L);
                        this.f14834g.setDuration(200L);
                    } else {
                        objectAnimator2.cancel();
                    }
                    this.f14834g.start();
                } else {
                    fragmentTopAlert = fragmentTopAlert2;
                    textView.setRotation(i10);
                }
            }
            alphaAnimation = bVar.b;
            if (alphaAnimation != null && alphaAnimation.hasStarted() && !alphaAnimation.hasEnded()) {
                alphaAnimation.cancel();
                textView.startAnimation(alphaAnimation);
            }
            view.setRotation(0.0f);
            if ((view.getParent() instanceof FrameLayout) && layoutParams != null) {
                layoutParams.width = -2;
                layoutParams.height = C3290b.E();
                layoutParams.topMargin = C3290b.n().b.G(view.getContext());
                layoutParams.gravity = 1;
                layoutParams.setMarginStart(0);
                layoutParams.setMarginEnd(0);
                view.setLayoutParams(layoutParams);
            }
            if (C3290b.S()) {
                if (C3290b.Y()) {
                    layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.dg1);
                    Rect rectH = C3294f.h(0);
                    layoutParams.gravity = 49;
                    view.setLayoutParams(layoutParams);
                    view.setTranslationX(((rectH.width() / 2) + rectH.left) - (C3294f.f28104j / 2));
                    return;
                }
                if (C3290b.Z()) {
                    int dimensionPixelSize = (C3294f.f28101g / 2) - view.getResources().getDimensionPixelSize(R.dimen.dhd);
                    int dimensionPixelSize2 = (C3294f.f28101g / 2) - view.getResources().getDimensionPixelSize(R.dimen.dhe);
                    if (C3290b.T()) {
                        layoutParams.gravity = GravityCompat.START;
                        if (!Xb.I.b(view.getContext())) {
                            dimensionPixelSize = dimensionPixelSize2;
                        }
                        layoutParams.setMarginStart(dimensionPixelSize);
                    } else {
                        layoutParams.gravity = GravityCompat.END;
                        if (!Xb.I.b(view.getContext())) {
                            dimensionPixelSize = dimensionPixelSize2;
                        }
                        layoutParams.setMarginEnd(dimensionPixelSize);
                    }
                    layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.dhf);
                    view.setLayoutParams(layoutParams);
                    return;
                }
                if (!C3290b.V() || !a(i10)) {
                    if (C3290b.V() && b(i10)) {
                        return;
                    }
                    if (C3290b.L() && a(i10)) {
                        return;
                    }
                    if (!(C3290b.L() && b(i10)) && C3290b.P()) {
                        layoutParams.topMargin = view.getResources().getDimensionPixelSize(R.dimen.dmn);
                        return;
                    }
                    return;
                }
                if (layoutParams != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams2.height = -1;
                    frameLayout.setLayoutParams(layoutParams2);
                    Rect rectP = C3290b.p(1);
                    layoutParams.topMargin = ((rectP.height() / 2) + rectP.top) - (view.getHeight() / 2);
                    if (fragmentTopAlert.isLeftLandScape()) {
                        layoutParams.gravity = GravityCompat.END;
                        layoutParams.setMarginEnd(rectP.left - ((view.getWidth() - layoutParams.height) / 2));
                    } else {
                        layoutParams.gravity = GravityCompat.START;
                        layoutParams.setMarginStart(rectP.left - ((view.getWidth() - layoutParams.height) / 2));
                    }
                    view.setRotation(fragmentTopAlert.getDegree());
                    view.setLayoutParams(layoutParams);
                    return;
                }
                return;
            }
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) {
            if (frameLayout.indexOfChild(view) != -1) {
                frameLayout.removeView(view);
            }
            if (view != null) {
                view.setTag(2);
            }
            this.d.addViewToTipLayout(this.b, false, 0, 0, null, 0);
            fragmentTopAlert2.updateTopAlertLayout();
        } else {
            if (view != null) {
                view.setTag(1);
            }
            fragmentTopAlert2.removeViewToTipLayout(view, false);
            if (frameLayout.indexOfChild(view) == -1) {
                frameLayout.addView(view, 0);
                view.setLayoutParams(layoutParams);
            }
        }
        fragmentTopAlert = fragmentTopAlert2;
        alphaAnimation = bVar.b;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
            textView.startAnimation(alphaAnimation);
        }
        view.setRotation(0.0f);
        if (view.getParent() instanceof FrameLayout) {
            layoutParams.width = -2;
            layoutParams.height = C3290b.E();
            layoutParams.topMargin = C3290b.n().b.G(view.getContext());
            layoutParams.gravity = 1;
            layoutParams.setMarginStart(0);
            layoutParams.setMarginEnd(0);
            view.setLayoutParams(layoutParams);
        }
        if (C3290b.S()) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14841a;
        public final AlphaAnimation b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f14842c;
        public final int d;
        public final boolean e = true;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b(int i10, AlphaAnimation alphaAnimation, boolean z4, int i11) {
            this.f14841a = i10;
            this.b = alphaAnimation;
            this.f14842c = z4;
            this.d = i11;
        }

        public b(int i10, AlphaAnimation alphaAnimation, boolean z4, int i11, int i12) {
            this.f14841a = i10;
            this.b = alphaAnimation;
            this.f14842c = z4;
            this.d = i11;
        }
    }
}
