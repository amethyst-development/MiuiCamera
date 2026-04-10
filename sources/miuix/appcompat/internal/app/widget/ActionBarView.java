package miuix.appcompat.internal.app.widget;

import A.A1;
import A.RunnableC0532a0;
import A.RunnableC0657z1;
import A3.B2;
import A3.C2;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.CollapsibleActionView;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Scroller;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.view.LifecycleOwner;
import dc.RunnableC2236a;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import miuix.animation.Folme;
import miuix.animation.IHoverStyle;
import miuix.animation.IStateStyle;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ViewProperty;
import miuix.appcompat.app.A;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.internal.app.widget.ActionBarView;
import miuix.appcompat.internal.app.widget.b;
import miuix.appcompat.internal.view.menu.action.ResponsiveActionMenuView;
import miuix.appcompat.internal.view.menu.action.a;
import oh.C3113a;
import vh.C3559b;
import wh.C3607a;
import wh.C3608b;
import xh.C3643a;
import yh.C3726a;

/* JADX INFO: loaded from: classes6.dex */
public class ActionBarView extends miuix.appcompat.internal.app.widget.b implements miuix.view.a {

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final /* synthetic */ int f24997b2 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    @Nullable
    public FrameLayout f24998A0;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public miuix.appcompat.internal.app.widget.h f24999A1;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    @Nullable
    public FrameLayout f25000B0;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public boolean f25001B1;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    @Nullable
    public C3607a f25002C0;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public c f25003C1;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    @Nullable
    public C3608b f25004D0;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public float f25005D1;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f25006E0;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    public boolean f25007E1;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public FrameLayout f25008F0;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public final j f25009F1;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public miuix.appcompat.internal.app.widget.l f25010G0;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public final k f25011G1;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public miuix.appcompat.internal.app.widget.n f25012H0;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public final l f25013H1;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public ViewGroup f25014I0;
    public final m I1;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public ViewGroup f25015J0;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public final a f25016J1;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public View f25017K0;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public boolean f25018K1;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public ProgressBar f25019L0;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public int f25020L1;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public View f25021M0;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public int f25022M1;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public View f25023N0;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public int f25024N1;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.action.b f25025O0;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public int f25026O1;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.action.c f25027P0;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public int f25028P1;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public AnimConfig f25029Q0;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    public int f25030Q1;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public Gh.b f25031R0;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    @NonNull
    public final b.C0345b f25032R1;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public boolean f25033S0;

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    @NonNull
    public final b.C0345b f25034S1;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public boolean f25035T0;

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    public boolean f25036T1;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final int f25037U0;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    public boolean f25038U1;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f25039V0;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    @NonNull
    public final Scroller f25040V1;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f25041W0;

    /* JADX INFO: renamed from: W1, reason: collision with root package name */
    public boolean f25042W1;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public int f25043X0;

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    public boolean f25044X1;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public int f25045Y0;

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    public boolean f25046Y1;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public int f25047Z0;

    /* JADX INFO: renamed from: Z1, reason: collision with root package name */
    public final IStateStyle f25048Z1;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f25049a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public final e f25050a2;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f25051b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public int f25052c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f25053d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public boolean f25054e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f25055f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f25056f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f25057g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f25058g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f25059h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f25060h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public CharSequence f25061i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final boolean f25062i1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public CharSequence f25063j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public final boolean f25064j1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public CharSequence f25065k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final boolean f25066k1;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f25067l0;
    public int l1;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Drawable f25068m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public boolean f25069m1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Drawable f25070n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public boolean f25071n1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final Context f25072o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.d f25073o1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public LifecycleOwner f25074p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.d f25075p1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final int f25076q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public final boolean f25077q1;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public View f25078r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public final Ah.a f25079r1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f25080s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public final Ah.a f25081s1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public Drawable f25082t0;
    public SpinnerAdapter t1;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f25083u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public ActionBar.OnNavigationListener f25084u1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public HomeView f25085v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public n f25086v1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public HomeView f25087w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public View f25088w1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final FrameLayout f25089x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public Window.Callback f25090x1;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final FrameLayout f25091y0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public Runnable f25092y1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public FrameLayout f25093z0;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public OnBackInvokedDispatcher f25094z1;

    public static class HomeView extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ImageView f25095a;
        public ImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25096c;
        public Drawable d;
        public final int e;

        public HomeView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.e = context.getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_view_padding_horizontal);
        }

        public final void a(Drawable drawable) {
            this.b.setImageDrawable(drawable);
        }

        public final void b(int i10) {
            this.f25096c = i10;
            this.f25095a.setImageDrawable(i10 != 0 ? getResources().getDrawable(i10) : null);
        }

        @Override // android.view.View
        public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            CharSequence contentDescription = getContentDescription();
            if (TextUtils.isEmpty(contentDescription)) {
                return true;
            }
            accessibilityEvent.getText().add(contentDescription);
            return true;
        }

        @Override // android.view.View
        public final void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
            int i10 = this.f25096c;
            if (i10 != 0) {
                b(i10);
            }
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            this.f25095a = (ImageView) findViewById(C3113a.h.up);
            this.b = (ImageView) findViewById(C3113a.h.home);
            ImageView imageView = this.f25095a;
            if (imageView != null) {
                this.d = imageView.getDrawable();
                Folme.useAt(this.f25095a).hover().setFeedbackRadius(60.0f);
                Folme.useAt(this.f25095a).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(this.f25095a, new AnimConfig[0]);
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
            int i14 = (i13 - i11) / 2;
            int i15 = 0;
            boolean z7 = getLayoutDirection() == 1;
            if (this.f25095a.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f25095a.getLayoutParams();
                int measuredHeight = this.f25095a.getMeasuredHeight();
                int measuredWidth = this.f25095a.getMeasuredWidth();
                int i16 = i14 - (measuredHeight / 2);
                Zh.h.e(this, this.f25095a, 0, i16, measuredWidth, i16 + measuredHeight);
                i15 = layoutParams.leftMargin + measuredWidth + layoutParams.rightMargin;
                if (z7) {
                    i12 -= i15;
                } else {
                    i10 += i15;
                }
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            int measuredHeight2 = this.b.getMeasuredHeight();
            int measuredWidth2 = this.b.getMeasuredWidth();
            int iMax = Math.max(layoutParams2.getMarginStart(), (((i12 - i10) - this.e) / 2) - (measuredWidth2 / 2)) + i15;
            int iMax2 = Math.max(layoutParams2.topMargin, i14 - (measuredHeight2 / 2));
            Zh.h.e(this, this.b, iMax, iMax2, iMax + measuredWidth2, iMax2 + measuredHeight2);
        }

        @Override // android.widget.FrameLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            measureChildWithMargins(this.f25095a, i10, 0, i11, 0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f25095a.getLayoutParams();
            int measuredWidth = this.f25095a.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            if (this.f25095a.getVisibility() == 8) {
                measuredWidth = 0;
            }
            int measuredHeight = layoutParams.bottomMargin + this.f25095a.getMeasuredHeight() + layoutParams.topMargin;
            measureChildWithMargins(this.b, i10, measuredWidth, i11, 0);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            int measuredWidth2 = measuredWidth + (this.b.getVisibility() != 8 ? this.b.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin : 0);
            if (measuredWidth2 > 0) {
                measuredWidth2 += this.e;
            }
            int iMax = Math.max(measuredHeight, this.b.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin);
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i10);
            int size2 = View.MeasureSpec.getSize(i11);
            if (mode == Integer.MIN_VALUE) {
                measuredWidth2 = Math.min(measuredWidth2, size);
            } else if (mode == 1073741824) {
                measuredWidth2 = size;
            }
            if (mode2 == Integer.MIN_VALUE) {
                iMax = Math.min(iMax, size2);
            } else if (mode2 == 1073741824) {
                iMax = size2;
            }
            setMeasuredDimension(measuredWidth2, iMax);
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ActionBarView actionBarView = ActionBarView.this;
            if (!charSequence.equals(actionBarView.f25061i0)) {
                actionBarView.f25065k0 = charSequence;
            }
            C3608b c3608b = actionBarView.f25004D0;
            if (c3608b != null) {
                c3608b.b(charSequence);
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f25102a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(boolean z4) {
            this.f25102a = z4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarView actionBarView = ActionBarView.this;
            actionBarView.M(this.f25102a);
            miuix.appcompat.internal.view.menu.action.b bVar = actionBarView.f25227g;
            if (bVar != null) {
                bVar.setVisibility(0);
            }
        }
    }

    public class c extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActionBarOverlayLayout f25103a;
        public final /* synthetic */ int b;

        public c(ActionBarOverlayLayout actionBarOverlayLayout, int i10) {
            this.f25103a = actionBarOverlayLayout;
            this.b = i10;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            ActionBarView actionBarView = ActionBarView.this;
            if (actionBarView.f25035T0) {
                return;
            }
            actionBarView.f25035T0 = true;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            ActionBarView.this.f25035T0 = false;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, View.TRANSLATION_Y.getName());
            if (updateInfoFindByName == null) {
                return;
            }
            this.f25103a.k((int) (this.b - updateInfoFindByName.getFloatValue()), 0);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f25105a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public d(boolean z4) {
            this.f25105a = z4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarView actionBarView = ActionBarView.this;
            actionBarView.M(this.f25105a);
            miuix.appcompat.internal.view.menu.action.b bVar = actionBarView.f25227g;
            if (bVar != null) {
                bVar.setVisibility(0);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarView actionBarView = ActionBarView.this;
            if (actionBarView.f25040V1.computeScrollOffset()) {
                actionBarView.f25022M1 = (actionBarView.f25040V1.getCurrY() - actionBarView.f25024N1) + actionBarView.f25028P1;
                actionBarView.requestLayout();
                if (!actionBarView.f25040V1.isFinished()) {
                    actionBarView.postOnAnimation(this);
                    return;
                }
                if (actionBarView.f25040V1.getCurrY() == actionBarView.f25024N1) {
                    actionBarView.setExpandState(0);
                    return;
                }
                if (actionBarView.f25040V1.getCurrY() == actionBarView.f25091y0.getMeasuredHeight() + actionBarView.f25024N1) {
                    actionBarView.setExpandState(1);
                }
            }
        }
    }

    public class f extends TransitionListener {
        public f() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            super.onBegin(obj);
            b.C0345b c0345b = ActionBarView.this.f25032R1;
            if (c0345b != null) {
                c0345b.e();
            }
        }
    }

    public class g extends TransitionListener {
        public g() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            b.C0345b c0345b = ActionBarView.this.f25032R1;
            if (c0345b != null) {
                c0345b.d();
            }
        }
    }

    public class h extends TransitionListener {
        public h() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj, Collection<UpdateInfo> collection) {
            super.onBegin(obj, collection);
            ActionBarView actionBarView = ActionBarView.this;
            FrameLayout frameLayout = actionBarView.f25091y0;
            if (frameLayout == null || frameLayout.getVisibility() == 0) {
                return;
            }
            actionBarView.f25034S1.h(0);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            ActionBarView actionBarView = ActionBarView.this;
            if (actionBarView.f25007E1) {
                actionBarView.requestLayout();
            }
            actionBarView.f25007E1 = false;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            super.onUpdate(obj, collection);
            ActionBarView actionBarView = ActionBarView.this;
            if (actionBarView.f25007E1) {
                actionBarView.requestLayout();
            }
        }
    }

    public class i extends TransitionListener {
        public i() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            ActionBarView actionBarView = ActionBarView.this;
            if (actionBarView.f25091y0.getAlpha() != 0.0f) {
                if (actionBarView.f25091y0.getVisibility() != 0) {
                    actionBarView.f25034S1.h(0);
                    return;
                }
                return;
            }
            int i10 = actionBarView.f25238r;
            if (i10 == 0) {
                if (actionBarView.f25091y0.getVisibility() != 8) {
                    actionBarView.f25034S1.h(8);
                }
            } else if (i10 == 2 && actionBarView.f25091y0.getVisibility() != 4) {
                actionBarView.f25034S1.h(4);
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            miuix.appcompat.internal.view.menu.f fVar = ActionBarView.this.f25086v1.b;
            if (fVar != null) {
                fVar.collapseActionView();
            }
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ActionBarView actionBarView = ActionBarView.this;
            actionBarView.f25090x1.onMenuItemSelected(0, actionBarView.f25079r1);
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ActionBarView actionBarView = ActionBarView.this;
            actionBarView.f25090x1.onMenuItemSelected(0, actionBarView.f25081s1);
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener onClickListener = ActionBarView.this.f25225e0;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public class n implements miuix.appcompat.internal.view.menu.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public miuix.appcompat.internal.view.menu.d f25115a;
        public miuix.appcompat.internal.view.menu.f b;

        public n() {
        }

        @Override // miuix.appcompat.internal.view.menu.h
        public final void a(miuix.appcompat.internal.view.menu.d dVar, boolean z4) {
        }

        @Override // miuix.appcompat.internal.view.menu.h
        public final void b() {
            if (this.b != null) {
                miuix.appcompat.internal.view.menu.d dVar = this.f25115a;
                if (dVar != null) {
                    int size = dVar.f25419f.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f25115a.getItem(i10) == this.b) {
                            return;
                        }
                    }
                }
                h(this.b);
            }
        }

        /* JADX WARN: Type inference failed for: r5v10, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        /* JADX WARN: Type inference failed for: r5v9, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        @Override // miuix.appcompat.internal.view.menu.h
        public final boolean c(miuix.appcompat.internal.view.menu.f fVar) {
            View view = fVar.f25455t;
            if (view == null) {
                view = null;
            }
            ActionBarView actionBarView = ActionBarView.this;
            actionBarView.f25088w1 = view;
            if (actionBarView.f25087w0 == null) {
                HomeView homeView = (HomeView) LayoutInflater.from(actionBarView.f25072o0).inflate(actionBarView.f25080s0, (ViewGroup) actionBarView, false);
                actionBarView.f25087w0 = homeView;
                homeView.f25095a.setVisibility(0);
                actionBarView.f25087w0.setOnClickListener(actionBarView.f25009F1);
            }
            actionBarView.f25087w0.a(actionBarView.getIcon().getConstantState().newDrawable(actionBarView.getResources()));
            this.b = fVar;
            if (actionBarView.f25088w1.getParent() != actionBarView) {
                actionBarView.addView(actionBarView.f25088w1);
            }
            if (actionBarView.f25087w0.getParent() != actionBarView) {
                actionBarView.addView(actionBarView.f25087w0);
            }
            HomeView homeView2 = actionBarView.f25085v0;
            if (homeView2 != null) {
                homeView2.setVisibility(8);
            }
            if (actionBarView.f25002C0 != null) {
                actionBarView.setTitleVisibility(false);
            }
            miuix.appcompat.internal.app.widget.l lVar = actionBarView.f25010G0;
            if (lVar != null) {
                lVar.setVisibility(8);
            }
            miuix.appcompat.internal.app.widget.n nVar = actionBarView.f25012H0;
            if (nVar != null) {
                nVar.setVisibility(8);
            }
            ?? r52 = actionBarView.f25014I0;
            if (r52 != 0) {
                r52.f().setVisibility(8);
            }
            ?? r53 = actionBarView.f25015J0;
            if (r53 != 0) {
                r53.f().setVisibility(8);
            }
            View view2 = actionBarView.f25017K0;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            actionBarView.requestLayout();
            fVar.f25459x = true;
            fVar.f25450o.p(false);
            KeyEvent.Callback callback = actionBarView.f25088w1;
            if (callback instanceof CollapsibleActionView) {
                ((CollapsibleActionView) callback).onActionViewExpanded();
            }
            actionBarView.V();
            return true;
        }

        @Override // miuix.appcompat.internal.view.menu.h
        public final void d(Context context, miuix.appcompat.internal.view.menu.d dVar) {
            miuix.appcompat.internal.view.menu.f fVar;
            miuix.appcompat.internal.view.menu.d dVar2 = this.f25115a;
            if (dVar2 != null && (fVar = this.b) != null) {
                dVar2.e(fVar);
            }
            this.f25115a = dVar;
        }

        @Override // miuix.appcompat.internal.view.menu.h
        public final boolean flagActionItems() {
            return false;
        }

        /* JADX WARN: Type inference failed for: r2v7, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        @Override // miuix.appcompat.internal.view.menu.h
        public final boolean h(miuix.appcompat.internal.view.menu.f fVar) {
            ActionBarView actionBarView = ActionBarView.this;
            KeyEvent.Callback callback = actionBarView.f25088w1;
            if (callback instanceof CollapsibleActionView) {
                ((CollapsibleActionView) callback).onActionViewCollapsed();
            }
            actionBarView.removeView(actionBarView.f25088w1);
            actionBarView.removeView(actionBarView.f25087w0);
            actionBarView.f25088w1 = null;
            if ((actionBarView.f25059h0 & 2) != 0) {
                actionBarView.f25085v0.setVisibility(0);
            }
            if ((actionBarView.f25059h0 & 8) != 0) {
                if (actionBarView.f25002C0 == null) {
                    actionBarView.H();
                } else {
                    actionBarView.setTitleVisibility(true);
                }
            }
            miuix.appcompat.internal.app.widget.l lVar = actionBarView.f25010G0;
            if (lVar != null && actionBarView.f25057g0 == 2) {
                lVar.setVisibility(0);
            }
            miuix.appcompat.internal.app.widget.n nVar = actionBarView.f25012H0;
            if (nVar != null && actionBarView.f25057g0 == 2) {
                nVar.setVisibility(0);
            }
            ?? r22 = actionBarView.f25014I0;
            if (r22 != 0 && actionBarView.f25057g0 == 2) {
                r22.f().setVisibility(0);
            }
            ?? r23 = actionBarView.f25015J0;
            if (r23 != 0 && actionBarView.f25057g0 == 2) {
                r23.f().setVisibility(0);
            }
            View view = actionBarView.f25017K0;
            if (view != null && (actionBarView.f25059h0 & 16) != 0) {
                view.setVisibility(0);
            }
            actionBarView.f25087w0.a(null);
            this.b = null;
            actionBarView.requestLayout();
            fVar.f25459x = false;
            fVar.f25450o.p(false);
            actionBarView.V();
            return true;
        }

        @Override // miuix.appcompat.internal.view.menu.h
        public final boolean i(miuix.appcompat.internal.view.menu.j jVar) {
            return false;
        }
    }

    public ActionBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25059h0 = -1;
        this.f25074p0 = null;
        this.f25006E0 = false;
        this.f25033S0 = true;
        this.f25054e1 = false;
        this.f25062i1 = true;
        this.f25064j1 = true;
        this.f25071n1 = false;
        this.f25001B1 = true;
        this.f25005D1 = 0.0f;
        this.f25007E1 = false;
        f fVar = new f();
        g gVar = new g();
        h hVar = new h();
        i iVar = new i();
        this.f25009F1 = new j();
        this.f25011G1 = new k();
        this.f25013H1 = new l();
        this.I1 = new m();
        this.f25016J1 = new a();
        this.f25018K1 = false;
        this.f25020L1 = 0;
        b.C0345b c0345b = new b.C0345b();
        this.f25032R1 = c0345b;
        b.C0345b c0345b2 = new b.C0345b();
        this.f25034S1 = c0345b2;
        this.f25036T1 = false;
        this.f25038U1 = false;
        this.f25042W1 = false;
        this.f25044X1 = false;
        this.f25046Y1 = false;
        this.f25050a2 = new e();
        this.f25072o0 = context;
        this.f25040V1 = new Scroller(context);
        this.f25042W1 = false;
        this.f25044X1 = false;
        Resources resources = context.getResources();
        this.f25055f0 = resources.getDisplayMetrics().density;
        this.f25043X0 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_horizontal_padding);
        this.f25045Y0 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_tab_horizontal_padding);
        this.f25047Z0 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_top_padding);
        this.f25049a1 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_bottom_padding);
        this.f25051b1 = context.getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_subtitle_bottom_padding);
        this.f25052c1 = context.getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_secondary_tab_vertical_padding);
        this.f25053d1 = context.getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_up_view_margin_start);
        this.f25041W0 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_padding_gap);
        this.e.addListeners(hVar);
        this.f25226f.addListeners(iVar);
        this.f25219a.addListeners(fVar);
        this.b.addListeners(gVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f25089x0 = frameLayout;
        frameLayout.setId(C3113a.h.action_bar_collapse_container);
        frameLayout.setForegroundGravity(17);
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(this.f25238r == 0 ? 1.0f : 0.0f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.f25091y0 = frameLayout2;
        frameLayout2.setId(C3113a.h.action_bar_movable_container);
        int i10 = this.f25043X0;
        frameLayout2.setPaddingRelative(i10, this.f25047Z0, i10, this.f25049a1);
        frameLayout2.setVisibility(0);
        frameLayout2.setAlpha(this.f25238r != 0 ? 1.0f : 0.0f);
        c0345b.b(frameLayout);
        c0345b2.b(frameLayout2);
        setBackgroundResource(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.ActionBar, R.attr.actionBarStyle, 0);
        this.f25057g0 = typedArrayObtainStyledAttributes.getInt(C3113a.m.ActionBar_android_navigationMode, 0);
        this.f25061i0 = typedArrayObtainStyledAttributes.getText(C3113a.m.ActionBar_android_title);
        this.f25063j0 = typedArrayObtainStyledAttributes.getText(C3113a.m.ActionBar_android_subtitle);
        this.f25066k1 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.ActionBar_titleCenter, false);
        this.f25070n0 = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionBar_android_logo);
        this.f25068m0 = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionBar_android_icon);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f25076q0 = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionBar_navigatorSwitchLayout, C3113a.j.miuix_appcompat_action_bar_navigator_switch);
        this.f25080s0 = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionBar_android_homeLayout, C3113a.j.miuix_appcompat_action_bar_home);
        typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionBar_android_titleTextStyle, 0);
        typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionBar_android_subtitleTextStyle, 0);
        this.f25037U0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C3113a.m.ActionBar_android_progressBarPadding, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelOffset(C3113a.m.ActionBar_android_itemPadding, 0);
        setDisplayOptions(typedArrayObtainStyledAttributes.getInt(C3113a.m.ActionBar_android_displayOptions, 0));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionBar_android_customNavigationLayout, 0);
        if (resourceId != 0) {
            View viewInflate = layoutInflaterFrom.inflate(resourceId, (ViewGroup) this, false);
            this.f25017K0 = viewInflate;
            viewInflate.setLayoutParams(new ActionBar.LayoutParams(-1, -2, 8388627));
            this.f25057g0 = 0;
        }
        this.f25235o = typedArrayObtainStyledAttributes.getLayoutDimension(C3113a.m.ActionBar_android_minHeight, 0);
        this.f25236p = typedArrayObtainStyledAttributes.getLayoutDimension(C3113a.m.ActionBar_android_maxHeight, 0);
        this.f25236p = (Zh.d.d(context, C3113a.c.actionBarTitleAdaptLargeFont, true) && (Ih.k.e(context) == 2)) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.ActionBar_actionBarMaxSizeInLargeFont, context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_large_font_max_height)) : this.f25236p;
        this.f25077q1 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.ActionBar_showOptionIcons, false);
        typedArrayObtainStyledAttributes.recycle();
        CharSequence charSequence = this.f25061i0;
        this.f25079r1 = new Ah.a(context, R.id.home, charSequence);
        this.f25081s1 = new Ah.a(context, R.id.title, charSequence);
        post(new RunnableC2236a(this, 4));
    }

    public static boolean E(FrameLayout frameLayout) {
        return frameLayout != null && frameLayout.getChildCount() == 1 && (frameLayout.getChildAt(0) instanceof ScrollingTabContainerView);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r4 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return androidx.core.view.GravityCompat.END;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return androidx.core.view.GravityCompat.START;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r4 != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int O(int i10, boolean z4) {
        int i11 = 8388615 & i10;
        if ((i10 & 8388608) != 0) {
            return i11;
        }
        if (i11 != 3) {
            if (i11 != 5) {
                return i11;
            }
        }
    }

    public static void Q(View view) {
        ViewGroup viewGroup;
        if (view == null || (viewGroup = (ViewGroup) view.getParent()) == null) {
            return;
        }
        viewGroup.removeView(view);
    }

    public static void R(int i10, View view, ViewGroup viewGroup) {
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        if (viewGroup != null) {
            viewGroup.addView(view, i10);
        }
    }

    private ProgressBar getCircularProgressBar() {
        ProgressBar progressBar = this.f25019L0;
        if (progressBar != null) {
            progressBar.setVisibility(4);
        }
        return progressBar;
    }

    private ProgressBar getHorizontalProgressBar() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable getIcon() {
        if ((this.f25067l0 & 1) != 1) {
            Context context = this.f25072o0;
            if (context instanceof Activity) {
                try {
                    this.f25068m0 = context.getPackageManager().getActivityIcon(((Activity) context).getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.e("ActionBarView", "Activity component name not found!", e2);
                }
            }
            if (this.f25068m0 == null) {
                this.f25068m0 = context.getApplicationInfo().loadIcon(context.getPackageManager());
            }
            this.f25067l0 |= 1;
        }
        return this.f25068m0;
    }

    private Drawable getLogo() {
        if ((this.f25067l0 & 2) != 2) {
            Context context = this.f25072o0;
            if (context instanceof Activity) {
                try {
                    this.f25070n0 = context.getPackageManager().getActivityLogo(((Activity) context).getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.e("ActionBarView", "Activity component name not found!", e2);
                }
            }
            if (this.f25070n0 == null) {
                this.f25070n0 = context.getApplicationInfo().loadLogo(context.getPackageManager());
            }
            this.f25067l0 |= 2;
        }
        return this.f25070n0;
    }

    public static /* synthetic */ void p(ActionBarView actionBarView) {
        actionBarView.P();
        actionBarView.setTitleVisibility(actionBarView.T());
        actionBarView.c0();
    }

    private void setTitleImpl(CharSequence charSequence) {
        boolean zT = T();
        this.f25061i0 = charSequence;
        if (((this.f25059h0 & 16) == 0 || this.f25017K0 == null) ? false : Z()) {
            return;
        }
        X();
        Y();
        boolean zT2 = T();
        setTitleVisibility(zT2);
        Ah.a aVar = this.f25079r1;
        if (aVar != null) {
            aVar.b = charSequence;
        }
        Ah.a aVar2 = this.f25081s1;
        if (aVar2 != null) {
            aVar2.b = charSequence;
        }
        if (zT && !zT2) {
            if ((getNavigationMode() == 2) || K()) {
                x();
                return;
            }
            return;
        }
        if (zT || !zT2) {
            return;
        }
        if ((getNavigationMode() == 2) && K()) {
            return;
        }
        C3607a c3607a = this.f25002C0;
        if (c3607a != null && c3607a.b.getParent() == null) {
            z = true;
        }
        C3608b c3608b = this.f25004D0;
        if ((c3608b == null || z || c3608b.b.getParent() != null) ? z : true) {
            D();
            C3607a c3607a2 = this.f25002C0;
            if (c3607a2 != null) {
                R(-1, c3607a2.b, this.f25089x0);
            }
            C3608b c3608b2 = this.f25004D0;
            if (c3608b2 != null) {
                R(-1, c3608b2.b, this.f25091y0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitleVisibility(boolean z4) {
        C3607a c3607a = this.f25002C0;
        if (c3607a != null) {
            int i10 = z4 ? 0 : 8;
            if (c3607a.e || i10 != 0) {
                c3607a.b.setVisibility(i10);
            } else {
                c3607a.b.setVisibility(4);
            }
        }
        C3608b c3608b = this.f25004D0;
        if (c3608b != null) {
            c3608b.c(z4 ? 0 : 4);
        }
        if (this.f25008F0 != null && (getDisplayOptions() & 32) == 0) {
            int i11 = this.f25059h0;
            boolean z7 = (i11 & 4) != 0;
            this.f25008F0.setVisibility((i11 & 2) != 0 ? 8 : z7 ? 0 : 4);
        }
        int i12 = TextUtils.isEmpty(this.f25063j0) ? this.f25049a1 : this.f25051b1;
        FrameLayout frameLayout = this.f25091y0;
        frameLayout.setPaddingRelative(frameLayout.getPaddingStart(), frameLayout.getPaddingTop(), frameLayout.getPaddingEnd(), i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(boolean z4) {
        boolean z7;
        View view;
        if (this.f25004D0 == null) {
            Context context = getContext();
            C3608b c3608b = new C3608b();
            c3608b.e = true;
            c3608b.f29960h = new C3608b.a();
            c3608b.f29956a = context;
            c3608b.f29958f = C3113a.l.Miuix_AppCompat_TextAppearance_WindowTitle_Expand;
            c3608b.f29959g = C3113a.l.Miuix_AppCompat_TextAppearance_WindowTitle_Subtitle_Expand;
            LinearLayout linearLayout = new LinearLayout(context);
            c3608b.b = linearLayout;
            linearLayout.setImportantForAccessibility(2);
            c3608b.b.setOrientation(1);
            c3608b.b.post(new miuix.appcompat.internal.app.widget.g(c3608b, 2));
            yh.d dVar = new yh.d(context, C3113a.c.expandTitleTheme);
            c3608b.f29957c = dVar;
            dVar.setId(C3113a.h.action_bar_title_expand);
            c3608b.f29957c.setVerticalScrollBarEnabled(false);
            c3608b.f29957c.setHorizontalScrollBarEnabled(false);
            c3608b.f29957c.setFocusableInTouchMode(false);
            if (Ec.a.j() <= 1) {
                Ag.c.l(c3608b.f29957c);
            }
            c3608b.b.addView(c3608b.f29957c, new LinearLayout.LayoutParams(-2, -2));
            yh.d dVar2 = new yh.d(context, C3113a.c.expandSubtitleTheme);
            c3608b.d = dVar2;
            dVar2.setId(C3113a.h.action_bar_subtitle_expand);
            c3608b.d.setVisibility(8);
            c3608b.d.setVerticalScrollBarEnabled(false);
            c3608b.d.setHorizontalScrollBarEnabled(false);
            c3608b.b.addView(c3608b.d, new LinearLayout.LayoutParams(-2, -2));
            Resources resources = context.getResources();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c3608b.d.getLayoutParams();
            layoutParams.topMargin = resources.getDimensionPixelOffset(C3113a.f.action_bar_subtitle_top_margin);
            layoutParams.bottomMargin = resources.getDimensionPixelOffset(C3113a.f.action_bar_subtitle_bottom_margin);
            this.f25004D0 = c3608b;
            boolean z10 = c3608b.e;
            boolean z11 = this.f25064j1;
            if (z10 != z11) {
                c3608b.e = z11;
                c3608b.b.setVisibility(z11 ? 0 : 4);
            }
            this.f25004D0.getClass();
            C3608b c3608b2 = this.f25004D0;
            boolean z12 = this.f25243x;
            yh.d dVar3 = c3608b2.f29957c;
            if (dVar3 != null) {
                dVar3.setClickable(z12);
            }
            yh.d dVar4 = c3608b2.d;
            if (dVar4 != null) {
                dVar4.setClickable(z12);
            }
            CharSequence charSequence = this.f25061i0;
            if (!z4 || (this.f25059h0 & 16) == 0 || (view = this.f25017K0) == null) {
                z7 = false;
            } else {
                FrameLayout frameLayout = (FrameLayout) view.findViewById(C3113a.h.action_bar_expand_container);
                if ((frameLayout != null ? (TextView) frameLayout.findViewById(R.id.title) : null) != null && !TextUtils.isEmpty(this.f25065k0)) {
                    charSequence = this.f25065k0;
                    z7 = true;
                }
            }
            this.f25004D0.b(charSequence);
            C3608b c3608b3 = this.f25004D0;
            boolean z13 = this.f25243x;
            c3608b3.f29957c.setOnClickListener(this.f25013H1);
            c3608b3.f29957c.post(new C2(c3608b3, 22));
            c3608b3.f29957c.setClickable(z13);
            C3608b c3608b4 = this.f25004D0;
            boolean z14 = this.f25225e0 != null;
            yh.d dVar5 = c3608b4.d;
            if (dVar5 != null) {
                dVar5.setOnClickListener(this.I1);
                c3608b4.d.setClickable(z14);
                c3608b4.d.setOnTouchListener(c3608b4.f29960h);
            }
            if (z7) {
                this.f25004D0.a(null);
            } else {
                this.f25004D0.a(this.f25063j0);
            }
            FrameLayout frameLayout2 = this.f25091y0;
            if (!z4) {
                R(-1, this.f25004D0.b, frameLayout2);
                return;
            }
            if ((this.f25059h0 & 8) != 0) {
                if (getNavigationMode() == 2 && K()) {
                    return;
                }
                if (E(frameLayout2)) {
                    u();
                }
                frameLayout2.removeAllViews();
                R(-1, this.f25004D0.b, frameLayout2);
            }
        }
    }

    public final FrameLayout B(int i10) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(i10);
        frameLayout.setPaddingRelative(frameLayout.getPaddingStart(), frameLayout.getPaddingTop(), frameLayout.getPaddingEnd(), this.f25052c1);
        frameLayout.setVisibility(0);
        return frameLayout;
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0006 */
    public final ActionBarOverlayLayout C() {
        Object parent = getParent();
        while (true) {
            View view = (View) parent;
            if (view instanceof ActionBarOverlayLayout) {
                return (ActionBarOverlayLayout) view;
            }
            if (!(view.getParent() instanceof View)) {
                throw new IllegalStateException("ActionBarOverlayLayout not found");
            }
            parent = view.getParent();
        }
    }

    public final void D() {
        FrameLayout frameLayout = this.f25089x0;
        if (E(frameLayout)) {
            t();
        }
        FrameLayout frameLayout2 = this.f25091y0;
        if (E(frameLayout2)) {
            u();
        }
        frameLayout.removeAllViews();
        frameLayout2.removeAllViews();
    }

    public final boolean F() {
        return !((this.f25059h0 & 8) == 0 || I()) || getNavigationMode() == 2;
    }

    public final void G() {
        ProgressBar progressBar = new ProgressBar(this.f25072o0, null, C3113a.c.actionBarIndeterminateProgressStyle);
        this.f25019L0 = progressBar;
        progressBar.setId(C3113a.h.progress_circular);
        this.f25019L0.setVisibility(8);
        this.f25019L0.setIndeterminate(true);
        addView(this.f25019L0);
    }

    public final void H() {
        this.f25054e1 = false;
        if (this.f25008F0 == null) {
            Context context = getContext();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_view_padding_horizontal);
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.post(new RunnableC0657z1(frameLayout, dimensionPixelOffset, 1));
            frameLayout.setId(C3113a.h.up);
            frameLayout.setVisibility(8);
            frameLayout.setContentDescription(context.getResources().getString(C3113a.k.actionbar_button_up_description));
            ViewCompat.setAccessibilityDelegate(frameLayout, new C3643a());
            frameLayout.setClipChildren(false);
            AppCompatImageView appCompatImageView = new AppCompatImageView(context);
            appCompatImageView.setDuplicateParentStateEnabled(true);
            appCompatImageView.post(new A1(14, appCompatImageView, context));
            frameLayout.addView(appCompatImageView, new FrameLayout.LayoutParams(-2, -2));
            this.f25008F0 = frameLayout;
            frameLayout.setOnClickListener(this.f25011G1);
        }
        int i10 = this.f25059h0;
        boolean z4 = (i10 & 4) != 0;
        this.f25008F0.setVisibility((i10 & 2) != 0 ? 8 : z4 ? 0 : 4);
        this.f25008F0.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        R(-1, this.f25008F0, this);
        if (this.f25057g0 == 2) {
            D();
        }
        int i11 = this.f25238r;
        if (i11 == 1) {
            if (this.f25004D0 == null) {
                A(false);
            }
            b.C0345b c0345b = this.f25032R1;
            if (c0345b != null) {
                c0345b.d();
            }
        } else if (i11 == 0 && this.f25002C0 == null) {
            z(false);
        }
        c0();
        post(new com.google.android.material.search.k(this, 15));
        if (this.f25088w1 != null || I()) {
            setTitleVisibility(false);
        }
        R(-1, this.f25089x0, this);
        R(0, this.f25091y0, this);
    }

    public final boolean I() {
        return TextUtils.isEmpty(this.f25061i0) && TextUtils.isEmpty(this.f25063j0);
    }

    public final boolean J() {
        return this.f25089x0.getChildCount() > 0 || !(this.f25017K0 == null || this.f25093z0 == null);
    }

    public final boolean K() {
        if (this.f25058g1) {
            return Zh.d.d(C3726a.a(this.f25072o0).f30515a, C3113a.c.actionBarTightTitle, false);
        }
        return false;
    }

    public final boolean L() {
        if (!this.f25066k1) {
            return false;
        }
        View view = this.f25017K0;
        if (view != null && view.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams = this.f25017K0.getLayoutParams();
            ActionBar.LayoutParams layoutParams2 = layoutParams instanceof ActionBar.LayoutParams ? (ActionBar.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                return false;
            }
            if (O(layoutParams2.gravity, getLayoutDirection() == 1) != 8388613) {
                return false;
            }
        }
        HomeView homeView = this.f25085v0;
        return homeView == null || homeView.getVisibility() == 8;
    }

    public final void M(boolean z4) {
        if (this.f25230j && z4 != this.f25033S0) {
            if (this.f25227g == null) {
                this.f25092y1 = new d(z4);
                return;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f25229i.getParent();
            int collapsedHeight = this.f25227g.getCollapsedHeight();
            this.f25227g.setTranslationY(z4 ? 0.0f : collapsedHeight);
            if (!z4) {
                collapsedHeight = 0;
            }
            actionBarOverlayLayout.b(collapsedHeight);
            this.f25033S0 = z4;
            miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
            if (bVar instanceof ResponsiveActionMenuView) {
                ((ResponsiveActionMenuView) bVar).setHidden(!z4);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void N(boolean z4) {
        int i10;
        int i11;
        if (z4 == this.f25033S0) {
            return;
        }
        miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
        if (bVar == null) {
            this.f25092y1 = new b(z4);
            return;
        }
        this.f25033S0 = z4;
        this.f25035T0 = false;
        if (this.f25230j) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) getParent().getParent();
            int collapsedHeight = bVar.getCollapsedHeight();
            if (z4) {
                i11 = 0;
                i10 = collapsedHeight;
            } else {
                i10 = 0;
                i11 = collapsedHeight;
            }
            if (this.f25029Q0 == null) {
                this.f25029Q0 = new AnimConfig().setEase(-2, 0.95f, 0.25f);
            }
            c cVar = this.f25003C1;
            if (cVar != null) {
                this.f25029Q0.removeListeners(cVar);
            }
            AnimConfig animConfig = this.f25029Q0;
            c cVar2 = new c(actionBarOverlayLayout, collapsedHeight);
            this.f25003C1 = cVar2;
            animConfig.addListeners(cVar2);
            bVar.setTranslationY(i10);
            Folme.useAt(bVar).state().to(new AnimState("menu_end_state").add(ViewProperty.TRANSLATION_Y, i11), this.f25029Q0);
            if (bVar instanceof ResponsiveActionMenuView) {
                ((ResponsiveActionMenuView) bVar).setHidden(!this.f25033S0);
            }
        }
    }

    public final void P() {
        if (this.f25054e1) {
            return;
        }
        this.f25054e1 = true;
        if ((this.f25059h0 & 8) != 0) {
            if (this.f25004D0 == null) {
                A(true);
                Y();
            }
            if (this.f25002C0 == null) {
                z(true);
            }
            X();
        }
        C3607a c3607a = this.f25002C0;
        if (c3607a != null) {
            Rect rect = new Rect();
            c3607a.b.getHitRect(rect);
            rect.left -= Zh.d.f(getContext(), C3113a.c.actionBarPaddingStart);
            setTouchDelegate(new TouchDelegate(rect, this.f25002C0.b));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: miuix.appcompat.internal.app.widget.q */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: miuix.appcompat.internal.app.widget.q */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public final void S(miuix.appcompat.internal.app.widget.l lVar, miuix.appcompat.internal.app.widget.n nVar, q qVar, q qVar2) {
        boolean z4 = lVar != null;
        this.f25058g1 = z4;
        if (z4) {
            this.f25010G0 = lVar;
            this.f25012H0 = nVar;
            this.f25014I0 = (ViewGroup) qVar;
            this.f25015J0 = (ViewGroup) qVar2;
            if (qVar != 0) {
                qVar.setParentBlurEnabled(this.f25071n1);
            }
            ?? r22 = this.f25015J0;
            if (r22 != 0) {
                r22.setParentBlurEnabled(this.f25071n1);
            }
            if (this.f25057g0 == 2) {
                w();
            }
        }
    }

    public final boolean T() {
        return (this.f25088w1 != null || (this.f25059h0 & 8) == 0 || I()) ? false : true;
    }

    public final void U() {
        int expandState = getExpandState();
        b.C0345b c0345b = this.f25032R1;
        if (expandState == 0) {
            c0345b.a(1.0f, 0, this.f25226f);
        } else if (getExpandState() == 1) {
            c0345b.f();
            c0345b.h(0);
            this.f25034S1.a(1.0f, 0, this.e);
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [miuix.appcompat.internal.app.widget.h] */
    public final void V() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = findOnBackInvokedDispatcher();
            n nVar = this.f25086v1;
            boolean z4 = (nVar == null || nVar.b == null || onBackInvokedDispatcherFindOnBackInvokedDispatcher == null || !ViewCompat.isAttachedToWindow(this)) ? false : true;
            if (z4 && this.f25094z1 == null) {
                if (this.f24999A1 == null) {
                    this.f24999A1 = new OnBackInvokedCallback() { // from class: miuix.appcompat.internal.app.widget.h
                        public final void onBackInvoked() {
                            ActionBarView.n nVar2 = this.f25252a.f25086v1;
                            miuix.appcompat.internal.view.menu.f fVar = nVar2 == null ? null : nVar2.b;
                            if (fVar != null) {
                                fVar.collapseActionView();
                            }
                        }
                    };
                }
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, this.f24999A1);
                this.f25094z1 = onBackInvokedDispatcherFindOnBackInvokedDispatcher;
                return;
            }
            if (z4 || (onBackInvokedDispatcher = this.f25094z1) == null) {
                return;
            }
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f24999A1);
            this.f25094z1 = null;
        }
    }

    public final void W() {
        miuix.appcompat.internal.view.menu.f fVar;
        miuix.appcompat.internal.view.menu.action.c cVar = this.f25027P0;
        if (cVar == null) {
            return;
        }
        Iterator<miuix.appcompat.internal.view.menu.f> it = cVar.f25293c.m().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        miuix.appcompat.internal.view.menu.action.c cVar2 = this.f25027P0;
        if (cVar2 == null || (fVar = cVar2.f25392V) == null) {
            return;
        }
        if (!fVar.f25447l) {
            fVar.f25447l = true;
        }
        fVar.a();
    }

    public final void X() {
        C3607a c3607a = this.f25002C0;
        if (c3607a != null) {
            if (c3607a.f29948c.getVisibility() != 0) {
                this.f25002C0.f29948c.setVisibility(0);
            }
            this.f25002C0.c(this.f25061i0);
            this.f25002C0.b(this.f25063j0);
            post(new i1.f(this, 2));
        }
    }

    public final void Y() {
        if (this.f25004D0 != null) {
            boolean Z10 = ((this.f25059h0 & 16) == 0 || this.f25017K0 == null) ? false : Z();
            this.f25004D0.f29957c.setVisibility(0);
            if (!Z10) {
                this.f25004D0.b(this.f25061i0);
            }
            this.f25004D0.a(this.f25063j0);
        }
    }

    public final boolean Z() {
        FrameLayout frameLayout = (FrameLayout) this.f25017K0.findViewById(C3113a.h.action_bar_expand_container);
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.title) : null;
        if (textView == null) {
            return false;
        }
        if (this.f25004D0 == null) {
            return true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f25065k0);
        a aVar = this.f25016J1;
        if (zIsEmpty) {
            this.f25004D0.b(this.f25061i0);
            textView.removeTextChangedListener(aVar);
            textView.setText(this.f25061i0);
            textView.addTextChangedListener(aVar);
        } else {
            if (!this.f25065k0.equals(textView.getText())) {
                textView.removeTextChangedListener(aVar);
                textView.setText(this.f25065k0);
                textView.addTextChangedListener(aVar);
            }
            this.f25004D0.b(this.f25065k0);
        }
        if (this.f25004D0.b.getVisibility() != 0) {
            this.f25004D0.c(0);
        }
        this.f25004D0.d.setVisibility(8);
        return true;
    }

    @Override // miuix.view.a
    public final void a(boolean z4) {
        this.f25046Y1 = false;
        if (z4) {
            this.f25032R1.h(4);
            this.f25034S1.h(4);
        } else {
            if (!this.f25006E0) {
                U();
            }
            this.f25006E0 = false;
        }
    }

    public final void a0(int i10) {
        ProgressBar circularProgressBar = getCircularProgressBar();
        ProgressBar horizontalProgressBar = getHorizontalProgressBar();
        if (i10 == -1) {
            if (horizontalProgressBar != null) {
                horizontalProgressBar.setVisibility((horizontalProgressBar.isIndeterminate() || horizontalProgressBar.getProgress() < 10000) ? 0 : 4);
            }
            if (circularProgressBar != null) {
                circularProgressBar.setVisibility(0);
                return;
            }
            return;
        }
        if (i10 == -2) {
            if (horizontalProgressBar != null) {
                horizontalProgressBar.setVisibility(8);
            }
            if (circularProgressBar != null) {
                circularProgressBar.setVisibility(8);
                return;
            }
            return;
        }
        if (i10 == -3) {
            if (horizontalProgressBar != null) {
                horizontalProgressBar.setIndeterminate(true);
                return;
            }
            return;
        }
        if (i10 == -4) {
            if (horizontalProgressBar != null) {
                horizontalProgressBar.setIndeterminate(false);
                return;
            }
            return;
        }
        if (i10 < 0 || i10 > 10000 || horizontalProgressBar == null) {
            return;
        }
        horizontalProgressBar.setProgress(i10);
        if (i10 < 10000) {
            if (circularProgressBar != null && circularProgressBar.getVisibility() == 4) {
                circularProgressBar.setVisibility(0);
            }
            if (horizontalProgressBar.getProgress() < 10000) {
                horizontalProgressBar.setVisibility(0);
                return;
            }
            return;
        }
        if (circularProgressBar != null && circularProgressBar.getVisibility() == 0) {
            circularProgressBar.setVisibility(4);
        }
        if (horizontalProgressBar.getVisibility() == 0) {
            horizontalProgressBar.setVisibility(4);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public final void b0() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        miuix.appcompat.internal.app.widget.l lVar = this.f25010G0;
        if (lVar != null && (layoutParams4 = lVar.getLayoutParams()) != null) {
            layoutParams4.width = -2;
            layoutParams4.height = -1;
        }
        miuix.appcompat.internal.app.widget.n nVar = this.f25012H0;
        if (nVar != null && (layoutParams3 = nVar.getLayoutParams()) != null) {
            layoutParams3.width = -2;
            layoutParams3.height = -2;
        }
        ?? r02 = this.f25014I0;
        if (r02 != 0 && (layoutParams2 = r02.f().getLayoutParams()) != null) {
            layoutParams2.width = -1;
            layoutParams2.height = -1;
        }
        ?? r32 = this.f25015J0;
        if (r32 == 0 || (layoutParams = r32.f().getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = -1;
        layoutParams.height = -1;
    }

    public final void c0() {
        boolean z4 = K() && TextUtils.isEmpty(this.f25061i0);
        boolean zIsEmpty = TextUtils.isEmpty(this.f25063j0);
        int i10 = (!zIsEmpty || (!z4 && this.f25001B1)) ? 0 : 8;
        C3607a c3607a = this.f25002C0;
        if (c3607a != null) {
            c3607a.f29948c.setVisibility(i10);
        }
        int i11 = zIsEmpty ? 8 : 0;
        C3607a c3607a2 = this.f25002C0;
        if (c3607a2 != null) {
            c3607a2.d.setVisibility(i11);
        }
    }

    @Override // miuix.view.a
    public final void d(float f10, boolean z4) {
        if (this.f25006E0 || z4 || f10 <= 0.8f) {
            return;
        }
        this.f25006E0 = true;
        U();
    }

    @Override // miuix.view.a
    public final void g(boolean z4) {
        this.f25046Y1 = true;
        if (z4) {
            this.f25006E0 = false;
            return;
        }
        int expandState = getExpandState();
        b.C0345b c0345b = this.f25034S1;
        b.C0345b c0345b2 = this.f25032R1;
        if (expandState == 0) {
            c0345b2.h(0);
            c0345b2.f();
            c0345b.h(8);
        } else if (getExpandState() == 1) {
            c0345b2.h(4);
            c0345b.h(0);
            c0345b.f();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ActionBar.LayoutParams(8388627);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ActionBar.LayoutParams(getContext(), attributeSet);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ miuix.appcompat.internal.view.menu.action.b getActionMenuView() {
        return super.getActionMenuView();
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    public int getBottomMenuCustomViewOffset() {
        miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
        if (bVar instanceof ResponsiveActionMenuView) {
            return ((ResponsiveActionMenuView) bVar).getBottomMenuCustomViewOffset();
        }
        return 0;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public C3607a getCollapseTitle() {
        if (this.f25002C0 == null) {
            z(true);
        }
        return this.f25002C0;
    }

    public int getCollapsedHeight() {
        return this.f25024N1;
    }

    public View getCustomNavigationView() {
        return this.f25017K0;
    }

    public int getDisplayOptions() {
        return this.f25059h0;
    }

    public SpinnerAdapter getDropdownAdapter() {
        return this.t1;
    }

    public int getDropdownSelectedPosition() {
        throw null;
    }

    public int getEndActionMenuItemLimit() {
        return this.l1;
    }

    @Nullable
    public miuix.appcompat.internal.view.menu.d getEndMenu() {
        return this.f25075p1;
    }

    public View getEndView() {
        return this.f25023N0;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ int getExpandState() {
        return super.getExpandState();
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public C3608b getExpandTitle() {
        if (this.f25004D0 == null) {
            A(true);
        }
        return this.f25004D0;
    }

    public int getExpandedHeight() {
        return this.f25026O1;
    }

    public Map<Integer, Boolean> getHyperMenuPrimaryCheckedData() {
        miuix.appcompat.internal.view.menu.action.c cVar = this.f25027P0;
        if (cVar instanceof miuix.appcompat.internal.view.menu.action.d) {
            return ((miuix.appcompat.internal.view.menu.action.d) cVar).f25394W;
        }
        return null;
    }

    public Map<Integer, Boolean[]> getHyperMenuSecondaryCheckedData() {
        miuix.appcompat.internal.view.menu.action.c cVar = this.f25027P0;
        if (cVar instanceof miuix.appcompat.internal.view.menu.action.d) {
            return ((miuix.appcompat.internal.view.menu.action.d) cVar).f25395Y;
        }
        return null;
    }

    @Nullable
    public Map<Integer, Boolean> getHyperSplitMenuPrimaryCheckedData() {
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar instanceof miuix.appcompat.internal.view.menu.action.e) {
            return ((miuix.appcompat.internal.view.menu.action.e) aVar).f25398V;
        }
        return null;
    }

    @Nullable
    public Map<Integer, Boolean[]> getHyperSplitMenuSecondaryCheckedData() {
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar instanceof miuix.appcompat.internal.view.menu.action.e) {
            return ((miuix.appcompat.internal.view.menu.action.e) aVar).f25399W;
        }
        return null;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ miuix.appcompat.internal.view.menu.action.b getMenuView() {
        return super.getMenuView();
    }

    public int getNavigationMode() {
        return this.f25057g0;
    }

    public View getStartView() {
        return this.f25021M0;
    }

    public CharSequence getSubtitle() {
        return this.f25063j0;
    }

    public CharSequence getTitle() {
        return this.f25061i0;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public final void j(int i10, int i11) {
        if (i10 == 2) {
            this.f25022M1 = 0;
            Scroller scroller = this.f25040V1;
            if (!scroller.isFinished()) {
                scroller.forceFinished(true);
            }
        }
        b.C0345b c0345b = this.f25034S1;
        if (i11 == 2 && c0345b != null) {
            c0345b.h(0);
        }
        b.C0345b c0345b2 = this.f25032R1;
        if (i11 == 1) {
            if (this.f25091y0.getAlpha() > 0.0f) {
                if (c0345b2 != null) {
                    c0345b2.g(0.0f, 20, true);
                }
                if (c0345b != null) {
                    c0345b.g(1.0f, 0, true);
                }
            }
            if (c0345b != null) {
                c0345b.h(0);
            }
        }
        if (i11 == 0) {
            if (c0345b2 != null && !this.f25042W1) {
                c0345b2.g(1.0f, 0, true);
                c0345b2.h(0);
                c0345b2.e();
            }
            if (c0345b != null) {
                c0345b.h(8);
            }
        } else {
            this.f25022M1 = (getHeight() - this.f25024N1) + this.f25028P1;
        }
        if (this.f25237q.size() > 0) {
            if (this.f25239s == i11 && this.f25241u == i11) {
                return;
            }
            for (miuix.appcompat.app.e eVar : this.f25237q) {
                if (i11 == 1) {
                    eVar.a(1);
                } else if (i11 == 0) {
                    eVar.a(0);
                }
            }
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public final void m() {
        if (!this.f25230j || this.f25228h == null) {
            return;
        }
        v();
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public final void n(int i10, boolean z4) {
        P();
        super.n(i10, z4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25032R1.f25247c = false;
        this.f25034S1.f25247c = false;
        V();
    }

    @Override // miuix.appcompat.internal.app.widget.b, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        C3608b c3608b;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C3113a.m.ActionBar, getActionBarStyle(), 0);
        this.f25235o = typedArrayObtainStyledAttributes.getLayoutDimension(C3113a.m.ActionBar_android_minHeight, 0);
        this.f25236p = typedArrayObtainStyledAttributes.getLayoutDimension(C3113a.m.ActionBar_android_maxHeight, 0);
        int i10 = C3113a.m.ActionBar_actionBarMaxSizeInLargeFont;
        Context context = this.f25072o0;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(i10, context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_large_font_max_height));
        boolean zD = Zh.d.d(context, C3113a.c.actionBarTitleAdaptLargeFont, true);
        boolean z4 = Ih.k.e(context) == 2;
        if (!zD || !z4) {
            dimensionPixelSize = this.f25236p;
        }
        this.f25236p = dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        getResources().getConfiguration();
        this.f25001B1 = true;
        c0();
        if ((getDisplayOptions() & 8) != 0 && (c3608b = this.f25004D0) != null) {
            c3608b.f29957c.setTextAppearance(c3608b.f29958f);
            c3608b.d.setTextAppearance(c3608b.f29959g);
            if (Ec.a.j() <= 1) {
                Ag.c.l(c3608b.f29957c);
            }
        }
        Resources resources = context.getResources();
        float f10 = resources.getDisplayMetrics().density;
        if (f10 != this.f25055f0) {
            this.f25055f0 = f10;
            this.f25045Y0 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_tab_horizontal_padding);
            this.f25047Z0 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_top_padding);
            this.f25049a1 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_bottom_padding);
            this.f25051b1 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_subtitle_bottom_padding);
            this.f25053d1 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_up_view_margin_start);
            this.f25041W0 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_padding_gap);
        }
        this.f25043X0 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_horizontal_padding);
        this.f25091y0.setPaddingRelative(this.f25043X0, getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_top_padding), this.f25043X0, TextUtils.isEmpty(this.f25063j0) ? this.f25049a1 : this.f25051b1);
        this.f25052c1 = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_secondary_tab_vertical_padding);
        FrameLayout frameLayout = this.f24998A0;
        if (frameLayout != null) {
            frameLayout.setPaddingRelative(frameLayout.getPaddingStart(), this.f24998A0.getPaddingTop(), this.f24998A0.getPaddingEnd(), this.f25052c1);
        }
        FrameLayout frameLayout2 = this.f25000B0;
        if (frameLayout2 != null) {
            frameLayout2.setPaddingRelative(frameLayout2.getPaddingStart(), this.f25000B0.getPaddingTop(), this.f25000B0.getPaddingEnd(), this.f25052c1);
        }
        setPaddingRelative(Zh.d.f(getContext(), C3113a.c.actionBarPaddingStart), getPaddingTop(), Zh.d.f(getContext(), C3113a.c.actionBarPaddingEnd), getPaddingBottom());
        if (this.f25058g1) {
            b0();
        }
        post(new C2(this, 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2;
        super.onDetachedFromWindow();
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar != null) {
            aVar.n(false);
            a.C0346a c0346a = this.f25228h.f25379t;
            if (c0346a != null && (alertDialog2 = c0346a.b) != null) {
                alertDialog2.dismiss();
                c0346a.b = null;
            }
        }
        miuix.appcompat.internal.view.menu.action.c cVar = this.f25027P0;
        if (cVar != null) {
            cVar.n(false);
            a.C0346a c0346a2 = this.f25027P0.f25379t;
            if (c0346a2 != null && (alertDialog = c0346a2.b) != null) {
                alertDialog.dismiss();
                c0346a2.b = null;
            }
        }
        b.C0345b c0345b = this.f25032R1;
        c0345b.f25247c = true;
        Iterator it = c0345b.f25246a.iterator();
        while (it.hasNext()) {
            Folme.clean((View) it.next());
        }
        b.C0345b c0345b2 = this.f25034S1;
        c0345b2.f25247c = true;
        Iterator it2 = c0345b2.f25246a.iterator();
        while (it2.hasNext()) {
            Folme.clean((View) it2.next());
        }
        V();
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0160  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14;
        FrameLayout frameLayout;
        int i15;
        FrameLayout frameLayout2;
        int i16;
        float f10;
        boolean z7;
        int i17;
        int i18;
        int iK;
        int iK2;
        View view;
        int i19;
        int width;
        int i20;
        int i21;
        int iO;
        int i22;
        int paddingBottom;
        FrameLayout frameLayout3;
        int marginStart;
        boolean z10;
        int measuredWidth;
        int measuredWidth2;
        int i23;
        int i24;
        int i25;
        int i26;
        int measuredWidth3;
        int i27;
        int i28 = this.f25235o;
        FrameLayout frameLayout4 = this.f25089x0;
        int iMax = Math.max(i28, frameLayout4.getMeasuredHeight());
        View view2 = this.f25017K0;
        if (view2 != null && view2.getParent() == this) {
            iMax = Math.max(iMax, this.f25017K0.getMeasuredHeight());
        }
        int i29 = iMax;
        int i30 = this.f25028P1;
        FrameLayout frameLayout5 = this.f25091y0;
        int measuredHeight = frameLayout5.getMeasuredHeight();
        int i31 = this.f25030Q1;
        int i32 = this.f25238r;
        int i33 = (i13 - i11) - i31;
        int i34 = i33 - (i32 == 2 ? this.f25022M1 : i32 == 1 ? measuredHeight + i31 : 0);
        float fMin = (F() || measuredHeight != 0) ? Math.min(1.0f, ((measuredHeight + i31) - r1) / measuredHeight) : 1.0f;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        FrameLayout frameLayout6 = this.f24998A0;
        boolean z11 = getLayoutDirection() == 1;
        int paddingTop2 = (i29 - getPaddingTop()) - getPaddingBottom();
        if (paddingTop2 <= 0) {
            i17 = i33;
            i19 = 2;
            i14 = i31;
            f10 = fMin;
        } else {
            int paddingEnd = (i12 - i10) - getPaddingEnd();
            miuix.appcompat.internal.view.menu.action.b bVar = this.f25025O0;
            i14 = i31;
            if (bVar != null && bVar.getParent() == this && this.f25025O0.getVisibility() != 8) {
                l(paddingEnd, this.f25025O0);
                paddingEnd -= this.f25025O0.getMeasuredWidth();
            }
            View view3 = this.f25023N0;
            if (view3 != null && view3.getVisibility() != 8) {
                l(paddingEnd, this.f25023N0);
                paddingEnd -= this.f25023N0.getMeasuredWidth();
            }
            ProgressBar progressBar = this.f25019L0;
            if (progressBar == null || progressBar.getVisibility() == 8) {
                frameLayout = frameLayout6;
                i15 = 2;
            } else {
                ProgressBar progressBar2 = this.f25019L0;
                int i35 = this.f25037U0;
                frameLayout = frameLayout6;
                l(paddingEnd - i35, progressBar2);
                i15 = 2;
                paddingEnd -= this.f25019L0.getMeasuredWidth() - (i35 * 2);
            }
            View view4 = this.f25078r0;
            if (view4 == null || view4.getVisibility() == 8) {
                frameLayout2 = frameLayout;
                i16 = paddingTop;
                f10 = fMin;
                z7 = z11;
                i17 = i33;
                i18 = i15;
                iK = 0;
            } else {
                frameLayout2 = frameLayout;
                i16 = paddingTop;
                f10 = fMin;
                z7 = z11;
                i17 = i33;
                i18 = i15;
                iK = k(this.f25078r0, paddingStart, i16, paddingTop2, false);
            }
            HomeView homeView = this.f25088w1 != null ? this.f25087w0 : this.f25085v0;
            if (homeView == null || homeView.getVisibility() != 0) {
                View view5 = this.f25021M0;
                if (view5 != null && view5.getVisibility() != 8) {
                    iK2 = k(this.f25021M0, paddingStart, i16, paddingTop2, false);
                }
                if (this.f25088w1 == null) {
                    boolean zJ = J();
                    if ((zJ || (getDisplayOptions() & 32) != 0) && (frameLayout3 = this.f25008F0) != null && frameLayout3.getVisibility() == 0) {
                        paddingStart += k(this.f25008F0, paddingStart, i16, paddingTop2, false);
                    }
                    if (zJ) {
                        int i36 = paddingStart + iK;
                        if (L()) {
                            if (frameLayout4.getVisibility() != 8) {
                                int width2 = (getWidth() - frameLayout4.getMeasuredWidth()) / i18;
                                ViewGroup.LayoutParams layoutParams = frameLayout4.getLayoutParams();
                                marginStart = width2 - (layoutParams instanceof LinearLayout.LayoutParams ? ((LinearLayout.LayoutParams) layoutParams).getMarginStart() : 0);
                            } else {
                                marginStart = i36;
                            }
                            if (this.f25002C0 == null || TextUtils.isEmpty(this.f25061i0)) {
                                z10 = false;
                            } else {
                                C3607a c3607a = this.f25002C0;
                                String string = this.f25061i0.toString();
                                TextPaint paint = c3607a.f29948c.getPaint();
                                float f11 = c3607a.f29951h;
                                if (f11 == -1.0f || f11 != paint.getTextSize()) {
                                    c3607a.f29951h = paint.getTextSize();
                                    c3607a.f29950g = true;
                                }
                                if (c3607a.f29950g) {
                                    c3607a.f29952i = c3607a.f29948c.getPaint().measureText(string);
                                    c3607a.f29950g = false;
                                }
                                z10 = c3607a.f29948c.getMeasuredWidth() == 0 || c3607a.f29952i <= ((float) c3607a.f29948c.getMeasuredWidth());
                                if (Zh.d.d(C3726a.a(this.f25072o0).f30515a, C3113a.c.actionBarTitleEnableEllipsis, false) && !z10) {
                                    z10 = true;
                                }
                            }
                            this.f25001B1 = z10;
                            c0();
                            int measuredWidth4 = frameLayout4.getMeasuredWidth() + marginStart;
                            if (frameLayout4.getMeasuredWidth() + i36 > paddingEnd) {
                                measuredWidth2 = i36;
                            } else if (measuredWidth4 > paddingEnd) {
                                measuredWidth2 = paddingEnd - frameLayout4.getMeasuredWidth();
                            } else {
                                if (marginStart < i36) {
                                    measuredWidth = frameLayout4.getMeasuredWidth() + i36;
                                    measuredWidth2 = i36;
                                } else {
                                    measuredWidth = measuredWidth4;
                                    measuredWidth2 = marginStart;
                                }
                                int measuredHeight2 = frameLayout4.getMeasuredHeight();
                                int iB = androidx.appcompat.widget.a.b(paddingTop2, measuredHeight2, 2, i16);
                                paddingStart = i36;
                                Zh.h.e(this, frameLayout4, measuredWidth2, iB, measuredWidth, iB + measuredHeight2);
                            }
                            measuredWidth = paddingEnd;
                            int measuredHeight22 = frameLayout4.getMeasuredHeight();
                            int iB2 = androidx.appcompat.widget.a.b(paddingTop2, measuredHeight22, 2, i16);
                            paddingStart = i36;
                            Zh.h.e(this, frameLayout4, measuredWidth2, iB2, measuredWidth, iB2 + measuredHeight22);
                        } else {
                            paddingStart = i36 + k(frameLayout4, i36 + this.f25041W0, i16, paddingTop2, true);
                        }
                    }
                }
                view = this.f25088w1;
                if (view == null && ((this.f25059h0 & 16) == 0 || (view = this.f25017K0) == null)) {
                    view = null;
                }
                if (view != null || view.getVisibility() == 8) {
                    i19 = 2;
                } else {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    ActionBar.LayoutParams layoutParams3 = layoutParams2 instanceof ActionBar.LayoutParams ? (ActionBar.LayoutParams) layoutParams2 : null;
                    int i37 = layoutParams3 != null ? layoutParams3.gravity : 8388627;
                    int measuredWidth5 = view.getMeasuredWidth();
                    if (layoutParams3 != null) {
                        int marginStart2 = layoutParams3.getMarginStart() + paddingStart;
                        paddingEnd -= layoutParams3.getMarginEnd();
                        i20 = ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin;
                        i21 = ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin;
                        width = marginStart2;
                    } else {
                        width = paddingStart;
                        i20 = 0;
                        i21 = 0;
                    }
                    int i38 = 8388615 & i37;
                    if (i38 == 1) {
                        int width3 = (getWidth() - measuredWidth5) / 2;
                        if (width3 < width) {
                            i38 = GravityCompat.START;
                        } else if (width3 + measuredWidth5 > paddingEnd) {
                            i38 = GravityCompat.END;
                        }
                        int paddingStart2 = getPaddingStart();
                        boolean z12 = z7;
                        iO = O(i38, z12);
                        if (iO != 1) {
                            width = (getWidth() - measuredWidth5) / 2;
                        } else if (iO != 8388611) {
                            width = iO != 8388613 ? paddingStart2 : paddingEnd - measuredWidth5;
                        }
                        i22 = i37 & 112;
                        if (i37 == -1) {
                            i22 = 16;
                        }
                        if (i22 == 16) {
                            paddingBottom = i22 != 48 ? i22 != 80 ? 0 : (((this.f25024N1 - i30) - getPaddingBottom()) - view.getMeasuredHeight()) - i21 : getPaddingTop() + i20;
                            i19 = 2;
                        } else {
                            i19 = 2;
                            paddingBottom = ((((this.f25024N1 - i30) - getPaddingBottom()) - getPaddingTop()) - view.getMeasuredHeight()) / 2;
                        }
                        int measuredWidth6 = view.getMeasuredWidth();
                        view.layout(!z12 ? (getWidth() - width) - measuredWidth6 : width, paddingBottom, !z12 ? getWidth() - width : measuredWidth6 + width, view.getMeasuredHeight() + paddingBottom);
                    } else {
                        if (i37 == -1) {
                        }
                        int paddingStart22 = getPaddingStart();
                        boolean z122 = z7;
                        iO = O(i38, z122);
                        if (iO != 1) {
                        }
                        i22 = i37 & 112;
                        if (i37 == -1) {
                        }
                        if (i22 == 16) {
                        }
                        int measuredWidth62 = view.getMeasuredWidth();
                        view.layout(!z122 ? (getWidth() - width) - measuredWidth62 : width, paddingBottom, !z122 ? getWidth() - width : measuredWidth62 + width, view.getMeasuredHeight() + paddingBottom);
                    }
                }
                if (i30 > 0) {
                    int i39 = this.f25045Y0 + this.f25039V0;
                    Zh.h.e(this, frameLayout2, i39, i29, frameLayout2.getMeasuredWidth() + i39, i29 + i30);
                }
            } else {
                iK2 = k(homeView, paddingStart, i16, paddingTop2, false);
            }
            paddingStart += iK2;
            if (this.f25088w1 == null) {
            }
            view = this.f25088w1;
            if (view == null) {
                view = null;
            }
            if (view != null) {
                i19 = 2;
                if (i30 > 0) {
                }
            }
        }
        if (F()) {
            FrameLayout frameLayout7 = this.f25000B0;
            int i40 = 1.0f - Math.min(1.0f, f10 * 3.0f) <= 0.0f ? this.f25028P1 : 0;
            int measuredHeight3 = frameLayout5.getVisibility() == 0 ? frameLayout5.getMeasuredHeight() : 0;
            int i41 = this.f25030Q1;
            int i42 = (((i34 + measuredHeight3) + i41) - i17) + i40;
            if (frameLayout5.getVisibility() != 0 || this.f25238r == 0) {
                i23 = i12;
                i24 = i17;
                i25 = i10;
            } else {
                int i43 = i17 - measuredHeight3;
                i24 = i17;
                i25 = i10;
                i23 = i12;
                frameLayout5.layout(i25, i43, i23, i24);
                ScrollingTabContainerView scrollingTabContainerView = E(frameLayout5) ? (ScrollingTabContainerView) frameLayout5.getChildAt(0) : null;
                if (scrollingTabContainerView != null) {
                    int measuredWidth7 = this.f25043X0;
                    if (getLayoutDirection() == 1) {
                        measuredWidth7 = (i23 - this.f25043X0) - scrollingTabContainerView.getMeasuredWidth();
                    }
                    scrollingTabContainerView.layout(measuredWidth7, this.f25047Z0, scrollingTabContainerView.getMeasuredWidth() + measuredWidth7, scrollingTabContainerView.getMeasuredHeight() + this.f25047Z0);
                }
                Rect rect = new Rect();
                rect.set(i25, i42, i23, measuredHeight3 + i41);
                frameLayout5.setClipBounds(rect);
            }
            if (i41 <= 0 || this.f25238r == 0) {
                i26 = 2;
            } else {
                int i44 = this.f25045Y0 + this.f25039V0 + i25;
                int i45 = i24 + i14;
                i26 = 2;
                Zh.h.e(this, frameLayout7, i44, i45 - i41, frameLayout7.getMeasuredWidth() + i44, i45);
                ScrollingTabContainerView scrollingTabContainerView2 = E(frameLayout7) ? (ScrollingTabContainerView) frameLayout7.getChildAt(0) : null;
                if (scrollingTabContainerView2 != null) {
                    int measuredWidth8 = scrollingTabContainerView2.getMeasuredWidth();
                    if (getLayoutDirection() == 1) {
                        measuredWidth3 = (i23 - (this.f25045Y0 * 2)) - scrollingTabContainerView2.getMeasuredWidth();
                        measuredWidth8 = i23 - (this.f25045Y0 * 2);
                    } else {
                        measuredWidth3 = 0;
                    }
                    scrollingTabContainerView2.layout(measuredWidth3, 0, measuredWidth8, scrollingTabContainerView2.getMeasuredHeight());
                }
                int i46 = measuredHeight3 >= i41 ? i42 - (measuredHeight3 - i41) : i42 - measuredHeight3;
                Rect rect2 = new Rect();
                rect2.set(i25, i46, i23, measuredHeight3 + i41);
                frameLayout7.setClipBounds(rect2);
            }
        } else {
            i26 = i19;
        }
        if (this.f25230j && this.f25227g != null) {
            ((ActionBarOverlayLayout) this.f25229i.getParent()).k((int) (this.f25227g.getCollapsedHeight() - this.f25227g.getTranslationY()), 0);
        }
        if (!this.f25042W1 && !this.f25046Y1) {
            float fMin2 = 1.0f - Math.min(1.0f, f10 * 3.0f);
            int i47 = this.f25238r;
            AnimConfig animConfig = this.f25226f;
            AnimConfig animConfig2 = this.f25219a;
            AnimConfig animConfig3 = this.b;
            b.C0345b c0345b = this.f25034S1;
            b.C0345b c0345b2 = this.f25032R1;
            if (i47 == i26) {
                if (this.f25218W == f10) {
                    this.f25005D1 = fMin2;
                } else {
                    if (fMin2 <= 0.0f) {
                        i27 = 0;
                        if (!this.f25018K1) {
                            this.f25018K1 = true;
                            c0345b2.a(1.0f, 0, animConfig2);
                            if (this.f25237q.size() > 0) {
                                Folme.useValue(TypedValues.AttributesType.S_TARGET, 0).setFlags(1L).setup(0).setTo("collapse", Integer.valueOf(this.f25020L1)).to("collapse", 0, this.f25222c);
                            }
                            i27 = 0;
                            c0345b2.h(0);
                        }
                    } else if (this.f25018K1) {
                        this.f25018K1 = false;
                        c0345b2.a(0.0f, 20, animConfig3);
                        if (this.f25237q.size() > 0) {
                            Folme.useValue(TypedValues.AttributesType.S_TARGET, 0).setFlags(1L).setup(1).setTo("expand", Integer.valueOf(this.f25020L1)).to("expand", 20, this.d);
                        }
                        i27 = 0;
                        c0345b.h(0);
                    } else {
                        i27 = 0;
                    }
                    if (this.f25005D1 != fMin2) {
                        c0345b.a(fMin2, i27, animConfig);
                        this.f25005D1 = fMin2;
                    }
                }
            } else if (i47 == 1) {
                this.f25007E1 = this.f25005D1 == 0.0f;
                this.f25020L1 = 20;
                this.f25005D1 = 1.0f;
                this.f25018K1 = false;
                if (this.f25218W != f10) {
                    c0345b2.a(0.0f, 20, animConfig3);
                    c0345b.a(1.0f, 0, this.e);
                }
            } else if (i47 == 0) {
                this.f25007E1 = false;
                this.f25020L1 = 0;
                this.f25005D1 = 0.0f;
                this.f25018K1 = true;
                if (this.f25218W != f10) {
                    c0345b2.a(1.0f, 0, animConfig2);
                    c0345b.a(0.0f, 0, animConfig);
                }
            }
        }
        this.f25218W = f10;
        W();
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x047d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        int iMax;
        int iMax2;
        int iMax3;
        int i12;
        boolean z4;
        int i13;
        int i14;
        int i15;
        int iMax4;
        boolean z7;
        int iMax5;
        FrameLayout frameLayout;
        boolean z10;
        boolean z11;
        Gh.b bVar;
        int i16;
        int i17;
        int measuredHeight;
        int measuredHeight2;
        int i18;
        int i19;
        int i20;
        FrameLayout frameLayout2;
        C3607a c3607a;
        miuix.appcompat.internal.view.menu.action.b bVar2;
        int childCount = getChildCount();
        int i21 = 0;
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt = getChildAt(i22);
            if (childAt.getVisibility() != 8 && (childAt != (bVar2 = this.f25227g) || bVar2.getChildCount() != 0)) {
                i21++;
            }
        }
        if (i21 == 0) {
            setMeasuredDimension(0, 0);
            this.f25060h1 = true;
            return;
        }
        this.f25060h1 = false;
        int size = View.MeasureSpec.getSize(i10);
        int i23 = this.f25236p;
        int i24 = this.f25235o;
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingStart = getPaddingStart();
        int paddingEnd = getPaddingEnd();
        int size2 = (i23 > 0 ? i23 : View.MeasureSpec.getSize(i11)) - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE);
        int measuredWidth = (size - paddingStart) - paddingEnd;
        int iMax6 = measuredWidth / 2;
        boolean zF = F();
        View view = this.f25021M0;
        if (view == null || view.getVisibility() == 8) {
            iMax = 0;
        } else {
            measuredWidth = miuix.appcompat.internal.app.widget.b.i(this.f25021M0, measuredWidth, iMakeMeasureSpec, 0);
            paddingStart += this.f25021M0.getMeasuredWidth();
            iMax = this.f25021M0.getMeasuredHeight() + paddingBottom;
        }
        View view2 = this.f25023N0;
        if (view2 != null && view2.getVisibility() != 8) {
            measuredWidth = miuix.appcompat.internal.app.widget.b.i(this.f25023N0, measuredWidth, iMakeMeasureSpec, 0);
            paddingEnd += this.f25023N0.getMeasuredWidth();
            iMax = Math.max(iMax, this.f25023N0.getMeasuredHeight() + paddingBottom);
        }
        View view3 = this.f25078r0;
        if (view3 != null) {
            C3559b c3559b = (C3559b) view3.getTag(C3113a.h.miuix_appcompat_navigator_switch_presenter);
            c3559b.f29619a.setVisibility(c3559b.b);
            if (this.f25078r0.getVisibility() != 8) {
                measuredWidth = miuix.appcompat.internal.app.widget.b.i(this.f25078r0, measuredWidth, iMakeMeasureSpec, 0);
                paddingStart += this.f25078r0.getMeasuredWidth();
                iMax = Math.max(iMax, this.f25078r0.getMeasuredHeight() + paddingBottom);
            }
        }
        View view4 = this.f25021M0;
        if (view4 != null) {
            view4.getVisibility();
        }
        View view5 = this.f25078r0;
        if (view5 != null) {
            view5.getVisibility();
        }
        HomeView homeView = this.f25088w1 != null ? this.f25087w0 : this.f25085v0;
        if (this.f25021M0 != null && homeView != null) {
            homeView.setVisibility(8);
        }
        if (homeView == null || homeView.getVisibility() == 8) {
            iMax2 = size2;
            iMax3 = iMax6;
        } else {
            int i25 = homeView.getLayoutParams().width;
            homeView.measure(i25 < 0 ? View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(i25, 1073741824), iMakeMeasureSpec);
            int measuredWidth2 = homeView.getMeasuredWidth();
            measuredWidth = Math.max(0, measuredWidth - measuredWidth2);
            iMax2 = size2;
            iMax3 = Math.max(0, measuredWidth - measuredWidth2);
            paddingStart += measuredWidth2;
            iMax = Math.max(iMax, homeView.getMeasuredHeight() + paddingBottom);
        }
        miuix.appcompat.internal.view.menu.action.b bVar3 = this.f25025O0;
        if (bVar3 != null && bVar3.getParent() == this && this.f25025O0.getVisibility() != 8) {
            measuredWidth = miuix.appcompat.internal.app.widget.b.i(this.f25025O0, measuredWidth, iMakeMeasureSpec, 0);
            iMax6 = Math.max(0, iMax6 - this.f25025O0.getMeasuredWidth());
            paddingEnd += this.f25025O0.getMeasuredWidth();
            iMax = Math.max(iMax, this.f25025O0.getMeasuredHeight() + paddingBottom);
        }
        ProgressBar progressBar = this.f25019L0;
        if (progressBar != null && progressBar.getVisibility() != 8) {
            ProgressBar progressBar2 = this.f25019L0;
            int i26 = this.f25037U0 * 2;
            measuredWidth = miuix.appcompat.internal.app.widget.b.i(progressBar2, measuredWidth, iMakeMeasureSpec, i26);
            iMax6 = Math.max(0, (iMax6 - this.f25019L0.getMeasuredWidth()) - i26);
            paddingEnd += this.f25019L0.getMeasuredWidth();
            iMax = Math.max(iMax, this.f25019L0.getMeasuredHeight() + paddingBottom);
        }
        boolean zJ = J();
        if (!zJ || (c3607a = this.f25002C0) == null) {
            i12 = size;
            z4 = zF;
        } else {
            boolean zL = L();
            ViewGroup viewGroup = (ViewGroup) c3607a.f29948c.getParent();
            z4 = zF;
            boolean z12 = viewGroup instanceof LinearLayout;
            int i27 = GravityCompat.START;
            if (z12) {
                ((LinearLayout) viewGroup).setGravity((zL ? 1 : 8388611) | 16);
            }
            c3607a.f29948c.setGravity((zL ? 1 : 8388611) | 16);
            yh.c cVar = c3607a.f29948c;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            cVar.setEllipsize(truncateAt);
            yh.d dVar = c3607a.d;
            if (zL) {
                i12 = size;
                i27 = 1;
            } else {
                i12 = size;
            }
            dVar.setGravity(i27 | 16);
            c3607a.d.setEllipsize(truncateAt);
        }
        if (this.f25088w1 == null && ((zJ || (getDisplayOptions() & 32) != 0) && (frameLayout2 = this.f25008F0) != null && frameLayout2.getVisibility() == 0)) {
            measuredWidth = miuix.appcompat.internal.app.widget.b.i(this.f25008F0, measuredWidth, iMakeMeasureSpec, 0);
            paddingStart += this.f25008F0.getMeasuredWidth();
            Math.max(iMax, this.f25008F0.getMeasuredHeight() + paddingBottom);
        }
        View view6 = this.f25088w1;
        if (view6 == null && ((this.f25059h0 & 16) == 0 || (view6 = this.f25017K0) == null)) {
            view6 = null;
        }
        if ((this.f25021M0 == null && this.f25023N0 == null) || view6 == null) {
            i13 = 8;
        } else {
            i13 = 8;
            view6.setVisibility(8);
        }
        if (view6 == null || view6.getVisibility() == i13) {
            i14 = paddingStart;
            i15 = paddingEnd;
            miuix.appcompat.internal.app.widget.l lVar = this.f25010G0;
            if (lVar != null) {
                miuix.appcompat.internal.app.widget.b.i(lVar, measuredWidth, iMakeMeasureSpec, 0);
                iMax4 = Math.max(i24, this.f25010G0.getMeasuredHeight());
            } else {
                if (view6 != null && view6.getVisibility() == 8 && !zJ) {
                    iMax4 = i24;
                    z7 = true;
                    if (this.f25088w1 == null || !zJ) {
                        iMax5 = i24;
                    } else {
                        boolean zL2 = L();
                        FrameLayout frameLayout3 = this.f25089x0;
                        if (zL2) {
                            int i28 = i14;
                            if (i28 > i15) {
                                measuredWidth = i12 - (i28 * 2);
                            }
                            frameLayout3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, measuredWidth), Integer.MIN_VALUE), iMakeMeasureSpec);
                            frameLayout3.getMeasuredWidth();
                        } else {
                            miuix.appcompat.internal.app.widget.b.i(frameLayout3, measuredWidth, iMakeMeasureSpec, 0);
                        }
                        iMax5 = Math.max(i24, frameLayout3.getMeasuredHeight());
                    }
                    frameLayout = this.f25091y0;
                    int i29 = i12;
                    if (frameLayout.getChildCount() != 0) {
                        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(i29, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, z4 ? 0 : 1073741824));
                    }
                    FrameLayout frameLayout4 = this.f24998A0;
                    z10 = frameLayout4 == null && frameLayout4.getParent() == this && this.f24998A0.getChildCount() != 0;
                    FrameLayout frameLayout5 = this.f25000B0;
                    z11 = frameLayout5 == null && frameLayout5.getParent() == this && this.f25000B0.getChildCount() != 0;
                    this.f25030Q1 = 0;
                    float f10 = getResources().getConfiguration().densityDpi / 160.0f;
                    bVar = this.f25031R0;
                    if (bVar == null && bVar.f3199a) {
                        this.f25039V0 = (int) (bVar.a() * f10);
                        i16 = 0;
                    } else {
                        i16 = 0;
                        this.f25039V0 = 0;
                    }
                    int iMax7 = Math.max(i16, i29 - ((this.f25045Y0 + this.f25039V0) * 2));
                    int i30 = i29 - ((this.f25045Y0 + this.f25039V0) * 2);
                    if (z11) {
                        i17 = 1073741824;
                        measuredHeight = i16;
                    } else {
                        i17 = 1073741824;
                        this.f25000B0.measure(View.MeasureSpec.makeMeasureSpec(iMax7, 1073741824), View.MeasureSpec.makeMeasureSpec(i16, i16));
                        measuredHeight = this.f25000B0.getMeasuredHeight();
                        this.f25030Q1 = measuredHeight;
                    }
                    this.f25028P1 = i16;
                    if (z10) {
                        measuredHeight2 = 0;
                    } else {
                        this.f24998A0.measure(View.MeasureSpec.makeMeasureSpec(i30, i17), View.MeasureSpec.makeMeasureSpec(i16, i16));
                        measuredHeight2 = this.f24998A0.getMeasuredHeight();
                        this.f25028P1 = measuredHeight2;
                    }
                    int measuredHeight3 = !z4 ? frameLayout.getMeasuredHeight() : 0;
                    int iMax8 = Math.max(iMax4, iMax5 + measuredHeight2);
                    this.f25024N1 = iMax8;
                    this.f25024N1 = Math.max(i24, iMax8);
                    int iMax9 = Math.max(iMax4, iMax5) + measuredHeight3 + measuredHeight;
                    this.f25026O1 = iMax9;
                    if (!z7) {
                        setMeasuredDimension(i29, 0);
                        this.f25060h1 = true;
                        return;
                    }
                    int i31 = this.f25238r;
                    if (i31 == 2) {
                        int i32 = this.f25024N1;
                        setMeasuredDimension(i29, Math.max((i32 - measuredHeight2) + this.f25022M1, i32));
                        return;
                    } else if (i31 == 1) {
                        setMeasuredDimension(i29, iMax9);
                        return;
                    } else {
                        setMeasuredDimension(i29, this.f25024N1);
                        return;
                    }
                }
                iMax4 = i24;
            }
        } else {
            FrameLayout frameLayout6 = this.f25008F0;
            int measuredWidth3 = (frameLayout6 == null || frameLayout6.getVisibility() != 4) ? 0 : this.f25008F0.getMeasuredWidth();
            ViewGroup.LayoutParams layoutParamsGenerateLayoutParams = generateLayoutParams(view6.getLayoutParams());
            ActionBar.LayoutParams layoutParams = layoutParamsGenerateLayoutParams instanceof ActionBar.LayoutParams ? (ActionBar.LayoutParams) layoutParamsGenerateLayoutParams : null;
            if (layoutParams != null) {
                i19 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                i18 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            } else {
                i18 = 0;
                i19 = 0;
            }
            if (i23 <= 0) {
                i14 = paddingStart;
                i20 = Integer.MIN_VALUE;
            } else {
                i20 = layoutParamsGenerateLayoutParams.height >= 0 ? 1073741824 : Integer.MIN_VALUE;
                i14 = paddingStart;
            }
            int iMin = layoutParamsGenerateLayoutParams.height;
            i15 = paddingEnd;
            if (iMin < 0) {
                if (iMin == -1) {
                    iMax2 = Math.max(i24, i23);
                }
                iMin = iMax2 - i18;
            } else if (i23 > 0) {
                iMin = Math.min(iMin, i23);
            }
            int i33 = layoutParamsGenerateLayoutParams.width;
            int i34 = i33 != -2 ? 1073741824 : Integer.MIN_VALUE;
            int iMax10 = Math.max(0, (i33 >= 0 ? Math.min(i33, measuredWidth + measuredWidth3) : measuredWidth + measuredWidth3) - i19);
            if (((layoutParams != null ? layoutParams.gravity : 8388627) & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK) == 1 && layoutParamsGenerateLayoutParams.width == -1) {
                iMax10 = Math.min(iMax3, iMax6) * 2;
            }
            View view7 = this.f25078r0;
            if (view7 != null && view7.getVisibility() == 0) {
                iMax10 = (int) ((((1.0f - this.f25078r0.getAlpha()) * this.f25078r0.getMeasuredWidth()) - (this.f25078r0.getAlpha() * this.f25053d1)) + iMax10);
            }
            view6.measure(View.MeasureSpec.makeMeasureSpec(iMax10, i34), View.MeasureSpec.makeMeasureSpec(iMin, i20));
            measuredWidth -= (view6.getMeasuredWidth() + i19) - measuredWidth3;
            iMax4 = Math.max(i24, view6.getMeasuredHeight());
        }
        z7 = false;
        if (this.f25088w1 == null) {
            iMax5 = i24;
        }
        frameLayout = this.f25091y0;
        int i292 = i12;
        if (frameLayout.getChildCount() != 0) {
        }
        FrameLayout frameLayout42 = this.f24998A0;
        if (frameLayout42 == null) {
        }
        FrameLayout frameLayout52 = this.f25000B0;
        if (frameLayout52 == null) {
        }
        this.f25030Q1 = 0;
        float f102 = getResources().getConfiguration().densityDpi / 160.0f;
        bVar = this.f25031R0;
        if (bVar == null) {
            i16 = 0;
            this.f25039V0 = 0;
        }
        int iMax72 = Math.max(i16, i292 - ((this.f25045Y0 + this.f25039V0) * 2));
        int i302 = i292 - ((this.f25045Y0 + this.f25039V0) * 2);
        if (z11) {
        }
        this.f25028P1 = i16;
        if (z10) {
        }
        if (!z4) {
        }
        int iMax82 = Math.max(iMax4, iMax5 + measuredHeight2);
        this.f25024N1 = iMax82;
        this.f25024N1 = Math.max(i24, iMax82);
        int iMax92 = Math.max(iMax4, iMax5) + measuredHeight3 + measuredHeight;
        this.f25026O1 = iMax92;
        if (!z7) {
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        miuix.appcompat.internal.view.menu.d dVar;
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            Log.w("ActionBarView", "Wrong state class, expecting SavedState! This usually happens when two views of different type have the same id in the same hierarchy.");
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.f25097a;
        if (i10 != 0 && this.f25086v1 != null && (dVar = this.f25073o1) != null && (menuItemFindItem = dVar.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.b) {
            post(new miuix.appcompat.internal.app.widget.a(this, 0));
        }
        if (savedState.f25098c) {
            post(new RunnableC0532a0(this, 27));
        }
        if (this.f25217V == -1) {
            boolean z4 = savedState.e;
            this.f25244y = z4;
            int i11 = savedState.f25099f;
            this.f25217V = i11;
            if (!z4) {
                i11 = savedState.d;
            }
            n(i11, false);
        }
        if (savedState.f25100g) {
            setApplyBgBlur(this.f25071n1);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        miuix.appcompat.internal.view.menu.f fVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        n nVar = this.f25086v1;
        if (nVar == null || (fVar = nVar.b) == null) {
            savedState.f25097a = 0;
        } else {
            savedState.f25097a = fVar.f25439a;
        }
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        savedState.b = aVar != null && aVar.p();
        miuix.appcompat.internal.view.menu.action.c cVar = this.f25027P0;
        savedState.f25098c = cVar != null && cVar.p();
        int i10 = this.f25238r;
        if (i10 == 2) {
            savedState.d = 0;
        } else {
            savedState.d = i10;
        }
        savedState.e = this.f25244y;
        savedState.f25099f = this.f25217V;
        savedState.f25100g = this.f25071n1;
        return savedState;
    }

    public final void s() {
        FrameLayout frameLayout = (FrameLayout) this.f25017K0.findViewById(C3113a.h.action_bar_expand_container);
        TextView textView = frameLayout != null ? (TextView) frameLayout.findViewById(R.id.title) : null;
        if (textView != null) {
            this.f25065k0 = textView.getText();
            D();
            this.f25093z0 = frameLayout;
            this.f25032R1.b(frameLayout);
            C3608b c3608b = this.f25004D0;
            if (c3608b != null) {
                c3608b.b(this.f25065k0);
                this.f25004D0.f29957c.setVisibility(0);
                this.f25004D0.c(0);
                this.f25004D0.d.setVisibility(8);
                FrameLayout frameLayout2 = this.f25091y0;
                if (frameLayout2 != this.f25004D0.b.getParent()) {
                    R(-1, this.f25004D0.b, frameLayout2);
                }
            }
            textView.addTextChangedListener(this.f25016J1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public void setApplyBgBlur(boolean z4) {
        if (this.f25071n1 != z4) {
            this.f25071n1 = z4;
            ?? r02 = this.f25014I0;
            if (r02 != 0) {
                r02.setParentBlurEnabled(z4);
            }
            ?? r12 = this.f25015J0;
            if (r12 != 0) {
                r12.setParentBlurEnabled(z4);
            }
        }
    }

    public void setBottomMenuCustomView(View view) {
        ViewGroup viewGroup;
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar != null) {
            View view2 = aVar.f25383y;
            if (view2 != null && view2 != view && (viewGroup = (ViewGroup) view2.getParent()) != null) {
                viewGroup.removeView(aVar.f25383y);
            }
            aVar.f25383y = view;
            if (view.getParent() == null) {
                miuix.appcompat.internal.view.menu.i iVar = aVar.f25296h;
                if (iVar instanceof ResponsiveActionMenuView) {
                    ResponsiveActionMenuView responsiveActionMenuView = (ResponsiveActionMenuView) iVar;
                    responsiveActionMenuView.f25338f0 = view;
                    responsiveActionMenuView.addView(view);
                }
            }
        }
    }

    public void setBottomMenuCustomViewTranslationYWithPx(int i10) {
        miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
        if (bVar instanceof ResponsiveActionMenuView) {
            ((ResponsiveActionMenuView) bVar).setBottomMenuCustomViewTranslationYWithPx(i10);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setBottomMenuMode(int i10) {
        super.setBottomMenuMode(i10);
    }

    public void setCallback(ActionBar.OnNavigationListener onNavigationListener) {
        this.f25084u1 = onNavigationListener;
    }

    public void setCollapsable(boolean z4) {
    }

    public void setCustomNavigationView(View view) {
        boolean z4 = (this.f25059h0 & 16) != 0;
        View view2 = this.f25017K0;
        if (view2 != null && z4) {
            removeView(view2);
        }
        this.f25017K0 = view;
        if (view == null || !z4) {
            this.f25032R1.b(this.f25089x0);
        } else {
            addView(view);
            s();
        }
    }

    public void setDisplayOptions(int i10) {
        View view;
        int i11 = this.f25059h0;
        int i12 = i11 == -1 ? -1 : i11 ^ i10;
        this.f25059h0 = i10;
        int i13 = i12 & 8223;
        Context context = this.f25072o0;
        if (i13 != 0) {
            boolean z4 = (i10 & 2) != 0;
            if (z4) {
                if (this.f25085v0 == null) {
                    HomeView homeView = (HomeView) LayoutInflater.from(context).inflate(this.f25080s0, (ViewGroup) this, false);
                    this.f25085v0 = homeView;
                    homeView.setOnClickListener(this.f25011G1);
                    this.f25085v0.setClickable(true);
                    this.f25085v0.setFocusable(true);
                    int i14 = this.f25083u0;
                    if (i14 != 0) {
                        this.f25085v0.b(i14);
                        this.f25083u0 = 0;
                    }
                    Drawable drawable = this.f25082t0;
                    if (drawable != null) {
                        HomeView homeView2 = this.f25085v0;
                        homeView2.f25095a.setImageDrawable(drawable);
                        homeView2.f25096c = 0;
                        this.f25082t0 = null;
                    }
                    addView(this.f25085v0);
                }
                this.f25085v0.setVisibility(this.f25088w1 == null ? 0 : 8);
                if ((i12 & 4) != 0) {
                    boolean z7 = (i10 & 4) != 0;
                    this.f25085v0.f25095a.setVisibility(z7 ? 0 : 8);
                    if (z7) {
                        setHomeButtonEnabled(true);
                    }
                }
                if ((i12 & 1) != 0) {
                    Drawable logo = getLogo();
                    boolean z10 = (logo == null || (i10 & 1) == 0) ? false : true;
                    HomeView homeView3 = this.f25085v0;
                    if (!z10) {
                        logo = getIcon();
                    }
                    homeView3.a(logo);
                }
            } else {
                HomeView homeView4 = this.f25085v0;
                if (homeView4 != null) {
                    removeView(homeView4);
                }
            }
            if ((i12 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    if (getNavigationMode() == 2) {
                        D();
                    }
                    H();
                } else {
                    C3607a c3607a = this.f25002C0;
                    if (c3607a != null) {
                        this.f25089x0.removeView(c3607a.b);
                    }
                    C3608b c3608b = this.f25004D0;
                    if (c3608b != null) {
                        this.f25091y0.removeView(c3608b.b);
                    }
                    this.f25002C0 = null;
                    this.f25004D0 = null;
                    if ((getDisplayOptions() & 32) == 0) {
                        removeView(this.f25008F0);
                        this.f25008F0 = null;
                    }
                    if (getNavigationMode() == 2) {
                        x();
                    }
                }
            }
            if ((i12 & 6) != 0) {
                boolean z11 = (this.f25059h0 & 4) != 0;
                C3607a c3607a2 = this.f25002C0;
                boolean z12 = c3607a2 != null && c3607a2.b.getVisibility() == 0;
                C3608b c3608b2 = this.f25004D0;
                boolean z13 = (c3608b2 == null || c3608b2.b.getVisibility() != 0) ? z12 : true;
                if (this.f25008F0 != null && (z13 || (getDisplayOptions() & 32) != 0)) {
                    this.f25008F0.setVisibility(z4 ? 8 : z11 ? 0 : 4);
                }
            }
            if ((i12 & 16) != 0 && (view = this.f25017K0) != null) {
                if ((i10 & 16) != 0) {
                    R(-1, view, this);
                    s();
                } else {
                    removeView(view);
                }
            }
            if ((i12 & 8192) != 0) {
                if ((i10 & 8192) != 0) {
                    View viewInflate = LayoutInflater.from(context).inflate(this.f25076q0, (ViewGroup) this, false);
                    this.f25078r0 = viewInflate;
                    viewInflate.setTag(C3113a.h.miuix_appcompat_navigator_switch_presenter, new C3559b(viewInflate));
                    Folme.useAt(this.f25078r0).hover().setFeedbackRadius(60.0f);
                    Folme.useAt(this.f25078r0).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(this.f25078r0, new AnimConfig[0]);
                    addView(this.f25078r0);
                } else {
                    removeView(this.f25078r0);
                    this.f25078r0 = null;
                }
            }
            requestLayout();
        } else {
            invalidate();
        }
        HomeView homeView5 = this.f25085v0;
        if (homeView5 != null) {
            if (!homeView5.isEnabled()) {
                this.f25085v0.setContentDescription(null);
            } else if ((i10 & 4) != 0) {
                this.f25085v0.setContentDescription(context.getResources().getText(C3113a.k.abc_action_bar_up_description));
            } else {
                this.f25085v0.setContentDescription(context.getResources().getText(C3113a.k.abc_action_bar_home_description));
            }
        }
    }

    public void setDropdownAdapter(SpinnerAdapter spinnerAdapter) {
        this.t1 = spinnerAdapter;
    }

    public void setDropdownSelectedPosition(int i10) {
        throw null;
    }

    public void setEndActionMenuEnable(boolean z4) {
        this.f25231k = z4;
    }

    public void setEndActionMenuItemLimit(int i10) {
        this.l1 = i10;
        miuix.appcompat.internal.view.menu.action.c cVar = this.f25027P0;
        if (cVar != null) {
            cVar.q(i10);
        }
    }

    public void setEndView(View view) {
        View view2 = this.f25023N0;
        if (view2 != null) {
            removeView(view2);
        }
        this.f25023N0 = view;
        if (view != null) {
            addView(view);
            Folme.useAt(this.f25023N0).touch().setScale(1.0f, new ITouchStyle.TouchType[0]).setAlpha(0.6f, new ITouchStyle.TouchType[0]).handleTouchOf(view, new AnimConfig[0]);
            Folme.useAt(this.f25023N0).hover().setFeedbackRadius(60.0f);
            Folme.useAt(this.f25023N0).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(this.f25023N0, new AnimConfig[0]);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setExpandState(int i10) {
        super.setExpandState(i10);
    }

    public void setExtraPaddingPolicy(Gh.b bVar) {
        this.f25031R0 = bVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setHomeAsUpIndicator(Drawable drawable) {
        HomeView homeView = this.f25085v0;
        if (homeView == null) {
            this.f25082t0 = drawable;
            this.f25083u0 = 0;
            return;
        }
        ImageView imageView = homeView.f25095a;
        if (drawable == null) {
            drawable = homeView.d;
        }
        imageView.setImageDrawable(drawable);
        homeView.f25096c = 0;
    }

    public void setHomeButtonEnabled(boolean z4) {
        HomeView homeView = this.f25085v0;
        if (homeView != null) {
            homeView.setEnabled(z4);
            this.f25085v0.setFocusable(z4);
            if (!z4) {
                this.f25085v0.setContentDescription(null);
                return;
            }
            int i10 = this.f25059h0 & 4;
            Context context = this.f25072o0;
            if (i10 != 0) {
                this.f25085v0.setContentDescription(context.getResources().getText(C3113a.k.abc_action_bar_up_description));
            } else {
                this.f25085v0.setContentDescription(context.getResources().getText(C3113a.k.abc_action_bar_home_description));
            }
        }
    }

    public void setHyperActionMenuEnable(boolean z4) {
        this.f25232l = z4;
    }

    public void setHyperMenuSaveStatusByIdEnabled(boolean z4) {
        miuix.appcompat.internal.view.menu.action.c cVar = this.f25027P0;
        if (cVar instanceof miuix.appcompat.internal.view.menu.action.d) {
            ((miuix.appcompat.internal.view.menu.action.d) cVar).f25396Z = z4;
        }
    }

    public void setHyperSplitMenuEnabled(boolean z4) {
        this.f25233m = z4;
    }

    public void setHyperSplitMenuSaveStatusByIdEnabled(boolean z4) {
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar instanceof miuix.appcompat.internal.view.menu.action.e) {
            ((miuix.appcompat.internal.view.menu.action.e) aVar).f25400Y = z4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setIcon(Drawable drawable) {
        HomeView homeView;
        this.f25068m0 = drawable;
        this.f25067l0 |= 1;
        if (drawable != null && (((this.f25059h0 & 1) == 0 || getLogo() == null) && (homeView = this.f25085v0) != null)) {
            homeView.a(drawable);
        }
        if (this.f25088w1 != null) {
            this.f25087w0.a(this.f25068m0.getConstantState().newDrawable(getResources()));
        }
    }

    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.f25074p0 = lifecycleOwner;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setLogo(Drawable drawable) {
        HomeView homeView;
        this.f25070n0 = drawable;
        this.f25067l0 |= 2;
        if (drawable == null || (this.f25059h0 & 1) == 0 || (homeView = this.f25085v0) == null) {
            return;
        }
        homeView.a(drawable);
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r1v8, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public void setNavigationMode(int i10) {
        if (i10 != this.f25057g0) {
            if (i10 != 0) {
                if (i10 == 1) {
                    throw new UnsupportedOperationException("MIUIX Deleted");
                }
                if (i10 == 2 && this.f25058g1) {
                    w();
                }
            } else if (this.f25058g1) {
                FrameLayout frameLayout = this.f24998A0;
                if (frameLayout != null) {
                    if (frameLayout.getParent() != null) {
                        removeView(this.f24998A0);
                        this.f25032R1.c(this.f24998A0);
                    }
                    this.f24998A0.removeAllViews();
                    this.f24998A0 = null;
                }
                FrameLayout frameLayout2 = this.f25000B0;
                if (frameLayout2 != null) {
                    if (frameLayout2.getParent() != null) {
                        removeView(this.f25000B0);
                        this.f25034S1.c(this.f25000B0);
                    }
                    this.f25000B0.removeAllViews();
                    this.f25000B0 = null;
                }
                ?? r12 = this.f25014I0;
                if (r12 != 0 && r12.f().getParent() != null) {
                    removeView(this.f25014I0.f());
                }
                ?? r13 = this.f25015J0;
                if (r13 != 0 && r13.f().getParent() != null) {
                    removeView(this.f25015J0.f());
                }
                Scroller scroller = this.f25040V1;
                if (!scroller.isFinished()) {
                    scroller.forceFinished(true);
                }
                removeCallbacks(this.f25050a2);
                setExpandState(this.f25240t);
            }
            this.f25057g0 = i10;
            requestLayout();
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setPendingInset(Rect rect) {
        super.setPendingInset(rect);
    }

    public void setProgress(int i10) {
        a0(i10);
    }

    public void setProgressBarIndeterminate(boolean z4) {
        a0(z4 ? -3 : -4);
    }

    public void setProgressBarIndeterminateVisibility(boolean z4) {
        a0(z4 ? -1 : -2);
    }

    public void setProgressBarVisibility(boolean z4) {
        a0(z4 ? -1 : -2);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setResizable(boolean z4) {
        super.setResizable(z4);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public void setSplitActionBar(boolean z4) {
        if (this.f25230j != z4) {
            miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
            if (bVar != null) {
                Q(bVar);
                if (z4) {
                    ActionBarContainer actionBarContainer = this.f25229i;
                    if (actionBarContainer != null) {
                        actionBarContainer.addView(this.f25227g);
                    }
                    this.f25227g.getLayoutParams().width = -1;
                } else {
                    addView(this.f25227g);
                    this.f25227g.getLayoutParams().width = -2;
                }
                this.f25227g.requestLayout();
            }
            ActionBarContainer actionBarContainer2 = this.f25229i;
            if (actionBarContainer2 != null) {
                actionBarContainer2.setVisibility(z4 ? 0 : 8);
            }
            miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
            if (aVar != null) {
                if (z4) {
                    int i10 = getContext().getResources().getDisplayMetrics().widthPixels;
                    aVar.getClass();
                } else {
                    getResources().getBoolean(C3113a.d.abc_action_bar_expanded_action_views_exclusive);
                }
            }
            super.setSplitActionBar(z4);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setSplitView(ActionBarContainer actionBarContainer) {
        super.setSplitView(actionBarContainer);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setSplitWhenNarrow(boolean z4) {
        super.setSplitWhenNarrow(z4);
    }

    public void setStartView(View view) {
        View view2 = this.f25021M0;
        if (view2 != null) {
            removeView(view2);
        }
        this.f25021M0 = view;
        if (view != null) {
            addView(view);
            Folme.useAt(view).touch().setScale(1.0f, new ITouchStyle.TouchType[0]).setAlpha(0.6f, new ITouchStyle.TouchType[0]).handleTouchOf(view, new AnimConfig[0]);
            Folme.useAt(this.f25021M0).hover().setFeedbackRadius(60.0f);
            Folme.useAt(this.f25021M0).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(this.f25021M0, new AnimConfig[0]);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public void setSubTitleClickListener(View.OnClickListener onClickListener) {
        super.setSubTitleClickListener(onClickListener);
        C3607a c3607a = this.f25002C0;
        if (c3607a != null) {
            boolean z4 = onClickListener != null;
            yh.d dVar = c3607a.d;
            if (dVar != null) {
                dVar.setClickable(z4);
            }
        }
        C3608b c3608b = this.f25004D0;
        if (c3608b != null) {
            boolean z7 = onClickListener != null;
            yh.d dVar2 = c3608b.d;
            if (dVar2 != null) {
                dVar2.setClickable(z7);
            }
        }
    }

    public void setSubTitleDrawable(A a10) {
        C3607a c3607a = this.f25002C0;
        if (c3607a == null) {
            return;
        }
        c3607a.getClass();
        throw null;
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f25063j0 = charSequence;
        C3607a c3607a = this.f25002C0;
        if (c3607a != null) {
            c3607a.b(charSequence);
        }
        C3608b c3608b = this.f25004D0;
        if (c3608b != null) {
            c3608b.a(charSequence);
        }
        setTitleVisibility(T());
        c0();
        post(new miuix.appcompat.internal.app.widget.g(this, 0));
    }

    public void setTitle(CharSequence charSequence) {
        this.f25056f1 = true;
        setTitleImpl(charSequence);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public void setTitleClickable(boolean z4) {
        yh.d dVar;
        yh.c cVar;
        super.setTitleClickable(z4);
        C3607a c3607a = this.f25002C0;
        if (c3607a != null && (cVar = c3607a.f29948c) != null) {
            cVar.setClickable(z4);
        }
        C3608b c3608b = this.f25004D0;
        if (c3608b == null || (dVar = c3608b.f29957c) == null) {
            return;
        }
        dVar.setClickable(z4);
    }

    public void setUserSetEndActionMenuItemLimit(boolean z4) {
        this.f25069m1 = z4;
    }

    @Override // miuix.appcompat.internal.app.widget.b, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public void setWindowCallback(Window.Callback callback) {
        this.f25090x1 = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        if (this.f25056f1) {
            return;
        }
        setTitleImpl(charSequence);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public final void t() {
        if (this.f25014I0 != null) {
            FrameLayout frameLayout = this.f24998A0;
            if (frameLayout == null) {
                FrameLayout frameLayoutB = B(C3113a.h.action_bar_collapse_tab_container);
                this.f24998A0 = frameLayoutB;
                if (this.f25238r == 1) {
                    frameLayoutB.setAlpha(0.0f);
                }
            } else {
                frameLayout.removeAllViews();
            }
            this.f24998A0.addView(this.f25014I0.f(), new FrameLayout.LayoutParams(-1, -2, 1));
            if (this.f24998A0.getParent() == null) {
                addView(this.f24998A0, new FrameLayout.LayoutParams(-1, -2));
                if (this.f25238r == 1) {
                    this.f24998A0.setVisibility(8);
                }
                this.f25032R1.b(this.f24998A0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public final void u() {
        if (this.f25015J0 != null) {
            FrameLayout frameLayout = this.f25000B0;
            if (frameLayout == null) {
                FrameLayout frameLayoutB = B(C3113a.h.action_bar_movable_tab_container);
                this.f25000B0 = frameLayoutB;
                if (this.f25238r == 0) {
                    frameLayoutB.setAlpha(0.0f);
                }
            } else {
                frameLayout.removeAllViews();
            }
            this.f25000B0.addView(this.f25015J0.f(), new FrameLayout.LayoutParams(-1, -2, 1));
            if (this.f25000B0.getParent() == null) {
                addView(this.f25000B0, new FrameLayout.LayoutParams(-1, -2));
                if (this.f25238r == 0) {
                    this.f25000B0.setVisibility(8);
                }
                this.f25034S1.b(this.f25000B0);
            }
        }
    }

    public final void v() {
        miuix.appcompat.internal.view.menu.action.b bVar = (miuix.appcompat.internal.view.menu.action.b) this.f25228h.j(this);
        this.f25227g = bVar;
        if (bVar != null && this.f25092y1 != null) {
            bVar.setVisibility(4);
            this.f25227g.post(this.f25092y1);
            this.f25092y1 = null;
        }
        boolean z4 = false;
        boolean z7 = this.f25220a0 == 3;
        this.f25228h.getClass();
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        int i10 = getContext().getResources().getDisplayMetrics().widthPixels;
        aVar.getClass();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 1;
        if (z7) {
            layoutParams.bottomMargin = Ih.k.c(getContext(), 16.0f);
        }
        Rect rect = this.f25223c0;
        if (rect != null) {
            if (z7) {
                layoutParams.bottomMargin += rect.bottom;
                Zh.h.f(0, this.f25227g);
            } else {
                Zh.h.f(rect.bottom, this.f25227g);
            }
        }
        if (this.f25229i == null) {
            this.f25227g.setLayoutParams(layoutParams);
            return;
        }
        Q(this.f25227g);
        ActionBarContainer actionBarContainer = this.f25229i;
        miuix.appcompat.internal.view.menu.action.b bVar2 = this.f25227g;
        if (actionBarContainer.f24787w == bVar2) {
            actionBarContainer.f24787w = null;
        }
        if (bVar2 instanceof ResponsiveActionMenuView) {
            ResponsiveActionMenuView responsiveActionMenuView = (ResponsiveActionMenuView) bVar2;
            responsiveActionMenuView.setSuspendEnabled(z7);
            responsiveActionMenuView.setHidden(!this.f25033S0);
        }
        this.f25229i.addView(this.f25227g, 0, layoutParams);
        ActionBarContainer actionBarContainer2 = this.f25229i;
        miuix.appcompat.internal.view.menu.action.b bVar3 = this.f25227g;
        actionBarContainer2.f24787w = bVar3;
        if (bVar3 != null) {
            miuix.view.i iVar = actionBarContainer2.f24781p;
            if (iVar == null ? false : iVar.d) {
                bVar3.setSupportBlur(iVar == null ? false : iVar.d);
                bVar3.setEnableBlur(actionBarContainer2.m());
                Boolean bool = actionBarContainer2.f24786u;
                if ((bool != null ? bool.booleanValue() : actionBarContainer2.m()) && actionBarContainer2.getMeasuredWidth() > 0 && actionBarContainer2.getMeasuredHeight() > 0) {
                    z4 = true;
                }
                bVar3.i(z4);
            }
        }
        View viewFindViewById = this.f25227g.findViewById(C3113a.h.expanded_menu);
        if (viewFindViewById != null) {
            viewFindViewById.requestLayout();
        }
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w() {
        FrameLayout frameLayout;
        LinearLayout linearLayout;
        boolean z4;
        View view;
        int i10 = this.f25238r;
        FrameLayout frameLayout2 = this.f25089x0;
        FrameLayout frameLayout3 = this.f25091y0;
        if (i10 == 1) {
            C3608b c3608b = this.f25004D0;
            if (c3608b != null) {
                linearLayout = c3608b.b;
                frameLayout = frameLayout3;
            } else {
                frameLayout = frameLayout3;
                linearLayout = null;
            }
        } else {
            C3607a c3607a = this.f25002C0;
            if (c3607a != null) {
                linearLayout = c3607a.b;
                frameLayout = frameLayout2;
            } else {
                frameLayout = frameLayout2;
                linearLayout = null;
            }
        }
        if ((this.f25059h0 & 16) == 0 || (view = this.f25017K0) == null) {
            z4 = false;
        } else {
            FrameLayout frameLayout4 = (FrameLayout) view.findViewById(C3113a.h.action_bar_expand_container);
            if ((frameLayout4 != null ? (TextView) frameLayout4.findViewById(R.id.title) : null) != null) {
                z4 = true;
            }
        }
        boolean z7 = ((this.f25059h0 & 8) == 0 || I()) ? false : true;
        if ((frameLayout.getChildCount() == 0 && !z4) || !z7) {
            x();
        } else if (z4) {
            t();
            u();
        } else if (linearLayout != null && linearLayout.getParent() == frameLayout) {
            if (Zh.d.d(C3726a.a(this.f25072o0).f30515a, C3113a.c.actionBarTightTitle, false) || E(frameLayout)) {
                x();
            } else {
                t();
                u();
            }
        }
        if (frameLayout2.getParent() != this) {
            R(-1, frameLayout2, this);
        }
        if (frameLayout3.getParent() != this) {
            R(0, frameLayout3, this);
        }
        b0();
        c0();
    }

    public final void x() {
        FrameLayout frameLayout = this.f24998A0;
        if (frameLayout != null) {
            if (frameLayout.getParent() == this) {
                removeView(this.f24998A0);
                this.f25032R1.c(this.f24998A0);
            }
            this.f24998A0.removeAllViews();
            this.f24998A0 = null;
        }
        FrameLayout frameLayout2 = this.f25000B0;
        if (frameLayout2 != null) {
            if (frameLayout2.getParent() == this) {
                removeView(this.f25000B0);
                this.f25034S1.c(this.f25000B0);
            }
            this.f25000B0.removeAllViews();
            this.f25000B0 = null;
        }
        FrameLayout frameLayout3 = this.f25089x0;
        frameLayout3.removeAllViews();
        miuix.appcompat.internal.app.widget.l lVar = this.f25010G0;
        if (lVar != null) {
            lVar.setVisibility(0);
            R(-1, this.f25010G0, frameLayout3);
        }
        FrameLayout frameLayout4 = this.f25091y0;
        frameLayout4.removeAllViews();
        miuix.appcompat.internal.app.widget.n nVar = this.f25012H0;
        if (nVar != null) {
            nVar.setVisibility(0);
            R(-1, this.f25012H0, frameLayout4);
        }
        if (this.f25238r == 2) {
            n(this.f25240t, false);
        }
    }

    public final boolean y() {
        return (J() || this.f25017K0 != null) && this.f25242w;
    }

    public final void z(boolean z4) {
        if (this.f25002C0 == null) {
            Context context = getContext();
            C3607a c3607a = new C3607a();
            c3607a.e = true;
            c3607a.f29949f = 0.0f;
            c3607a.f29950g = false;
            c3607a.f29951h = -1.0f;
            c3607a.f29952i = 0.0f;
            c3607a.f29953j = false;
            c3607a.f29954k = 2;
            c3607a.f29955l = new C3607a.ViewOnTouchListenerC0441a();
            c3607a.f29947a = context;
            Resources resources = context.getResources();
            Ih.a.d(context, null);
            c3607a.f29949f = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_subtitle_text_size);
            LinearLayout linearLayout = new LinearLayout(context);
            c3607a.b = linearLayout;
            linearLayout.setImportantForAccessibility(2);
            yh.c cVar = new yh.c(context, C3113a.c.collapseTitleTheme);
            c3607a.f29948c = cVar;
            cVar.setVerticalScrollBarEnabled(false);
            c3607a.f29948c.setHorizontalScrollBarEnabled(false);
            c3607a.f29948c.setFocusableInTouchMode(false);
            boolean z7 = Zh.d.d(context, C3113a.c.actionBarTitleAdaptLargeFont, true) && (Ih.k.e(context) == 2);
            c3607a.f29953j = z7;
            if (z7) {
                c3607a.f29954k = Zh.d.i(C3113a.c.collapseTitleLargeFontMaxLine, context, 2);
                c3607a.f29948c.setSingleLine(false);
                c3607a.f29948c.setMaxLines(c3607a.f29954k);
            }
            yh.d dVar = new yh.d(context, C3113a.c.collapseSubtitleTheme);
            c3607a.d = dVar;
            dVar.setVerticalScrollBarEnabled(false);
            c3607a.d.setHorizontalScrollBarEnabled(false);
            c3607a.b.setOrientation(1);
            c3607a.b.post(new ob.e(c3607a, 3));
            c3607a.f29948c.setId(C3113a.h.action_bar_title);
            c3607a.b.addView(c3607a.f29948c, new LinearLayout.LayoutParams(-2, -2));
            c3607a.d.setId(C3113a.h.action_bar_subtitle);
            c3607a.d.setVisibility(8);
            c3607a.b.addView(c3607a.d, new LinearLayout.LayoutParams(-2, -2));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c3607a.d.getLayoutParams();
            layoutParams.topMargin = resources.getDimensionPixelOffset(C3113a.f.action_bar_subtitle_top_margin);
            layoutParams.bottomMargin = resources.getDimensionPixelOffset(C3113a.f.action_bar_subtitle_bottom_margin);
            this.f25002C0 = c3607a;
            boolean z10 = c3607a.e;
            boolean z11 = this.f25062i1;
            if (z10 != z11) {
                c3607a.e = z11;
                c3607a.b.setVisibility(z11 ? 0 : 4);
            }
            this.f25002C0.getClass();
            C3607a c3607a2 = this.f25002C0;
            boolean z12 = this.f25243x;
            yh.c cVar2 = c3607a2.f29948c;
            if (cVar2 != null) {
                cVar2.setClickable(z12);
            }
            yh.d dVar2 = c3607a2.d;
            if (dVar2 != null) {
                dVar2.setClickable(z12);
            }
            this.f25002C0.c(this.f25061i0);
            C3607a c3607a3 = this.f25002C0;
            boolean z13 = this.f25243x;
            c3607a3.f29948c.setOnClickListener(this.f25013H1);
            c3607a3.f29948c.post(new B2(c3607a3, 28));
            c3607a3.f29948c.setClickable(z13);
            C3607a c3607a4 = this.f25002C0;
            boolean z14 = this.f25225e0 != null;
            yh.d dVar3 = c3607a4.d;
            if (dVar3 != null) {
                dVar3.setOnClickListener(this.I1);
                c3607a4.d.setClickable(z14);
                c3607a4.d.setOnTouchListener(c3607a4.f29955l);
            }
            this.f25002C0.b(this.f25063j0);
            FrameLayout frameLayout = this.f25089x0;
            if (!z4) {
                R(-1, this.f25002C0.b, frameLayout);
                return;
            }
            if ((this.f25059h0 & 8) != 0) {
                if (getNavigationMode() == 2 && K()) {
                    return;
                }
                if (E(frameLayout)) {
                    t();
                }
                frameLayout.removeAllViews();
                R(-1, this.f25002C0.b, frameLayout);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams == null ? generateDefaultLayoutParams() : layoutParams;
    }

    public void setHomeAsUpIndicator(int i10) {
        HomeView homeView = this.f25085v0;
        if (homeView != null) {
            homeView.b(i10);
        } else {
            this.f25082t0 = null;
            this.f25083u0 = i10;
        }
    }

    public void setLogo(int i10) {
        setLogo(this.f25072o0.getResources().getDrawable(i10));
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.ClassLoaderCreator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25097a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f25098c;
        public int d;
        public boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f25099f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f25100g;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f25097a);
            parcel.writeInt(this.b ? 1 : 0);
            parcel.writeInt(this.f25098c ? 1 : 0);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e ? 1 : 0);
            parcel.writeInt(this.f25099f);
            parcel.writeInt(this.f25100g ? 1 : 0);
        }

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f25097a = parcel.readInt();
                savedState.b = parcel.readInt() != 0;
                savedState.f25098c = parcel.readInt() != 0;
                savedState.d = parcel.readInt();
                savedState.e = parcel.readInt() != 0;
                savedState.f25099f = parcel.readInt();
                savedState.f25100g = parcel.readInt() != 0;
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new SavedState[i10];
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState(parcel, classLoader);
                savedState.f25097a = parcel.readInt();
                savedState.b = parcel.readInt() != 0;
                savedState.f25098c = parcel.readInt() != 0;
                savedState.d = parcel.readInt();
                savedState.e = parcel.readInt() != 0;
                savedState.f25099f = parcel.readInt();
                savedState.f25100g = parcel.readInt() != 0;
                return savedState;
            }
        }
    }

    public void setIcon(int i10) {
        setIcon(this.f25072o0.getResources().getDrawable(i10));
    }
}
