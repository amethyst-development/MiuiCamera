package miuix.appcompat.internal.app.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ViewProperty;
import oh.C3113a;
import wh.C3607a;
import wh.C3608b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends ViewGroup {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f25217V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f25218W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimConfig f25219a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f25220a0;
    public final AnimConfig b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f25221b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnimConfig f25222c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Rect f25223c0;
    public final AnimConfig d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f25224d0;
    public final AnimConfig e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public View.OnClickListener f25225e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnimConfig f25226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public miuix.appcompat.internal.view.menu.action.b f25227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.action.a f25228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActionBarContainer f25229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f25230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f25232l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f25233m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25234n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25235o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f25236p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CopyOnWriteArrayList f25237q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25238r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25239s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25240t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25241u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f25242w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f25243x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f25244y;

    public class a extends TransitionListener {
        public a() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            super.onBegin(obj);
            CopyOnWriteArrayList copyOnWriteArrayList = b.this.f25237q;
            if (copyOnWriteArrayList != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((miuix.appcompat.app.e) it.next()).getClass();
                }
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            CopyOnWriteArrayList copyOnWriteArrayList = b.this.f25237q;
            if (copyOnWriteArrayList != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((miuix.appcompat.app.e) it.next()).getClass();
                }
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            super.onUpdate(obj, collection);
            CopyOnWriteArrayList copyOnWriteArrayList = b.this.f25237q;
            if (copyOnWriteArrayList != null) {
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((miuix.appcompat.app.e) it.next()).getClass();
                }
            }
        }
    }

    /* JADX INFO: renamed from: miuix.appcompat.internal.app.widget.b$b, reason: collision with other inner class name */
    public static class C0345b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f25246a = new ArrayList();
        public boolean b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f25247c;

        /* JADX INFO: renamed from: miuix.appcompat.internal.app.widget.b$b$a */
        public class a implements View.OnAttachStateChangeListener {
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                Folme.clean(view);
            }
        }

        public final void a(float f10, int i10, AnimConfig animConfig) {
            if (this.f25247c) {
                return;
            }
            if (!this.b) {
                f10 = 0.0f;
            }
            AnimState animStateAdd = new AnimState(TypedValues.TransitionType.S_TO).add(ViewProperty.ALPHA, f10).add(ViewProperty.TRANSLATION_X, 0).add(ViewProperty.TRANSLATION_Y, i10);
            for (View view : this.f25246a) {
                if (view.isAttachedToWindow() && (view.getAlpha() != f10 || view.getTranslationX() != 0 || view.getTranslationY() != i10)) {
                    Folme.useAt(view).state().to(animStateAdd, animConfig);
                }
            }
        }

        public final void b(View view) {
            ArrayList arrayList = this.f25246a;
            if (arrayList.contains(view)) {
                return;
            }
            view.addOnAttachStateChangeListener(new a());
            arrayList.add(view);
        }

        public final void c(FrameLayout frameLayout) {
            if (frameLayout != null) {
                ArrayList arrayList = this.f25246a;
                if (arrayList.contains(frameLayout)) {
                    arrayList.remove(frameLayout);
                }
            }
        }

        public final void d() {
            for (View view : this.f25246a) {
                view.clearFocus();
                view.setEnabled(false);
                view.setVisibility(4);
            }
        }

        public final void e() {
            Iterator it = this.f25246a.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setEnabled(true);
            }
        }

        public final void f() {
            if (this.f25247c) {
                return;
            }
            Iterator it = this.f25246a.iterator();
            while (it.hasNext()) {
                Folme.useAt((View) it.next()).state().setTo(ViewProperty.ALPHA, Float.valueOf(0.0f));
            }
        }

        public final void g(float f10, int i10, boolean z4) {
            if (this.f25247c) {
                return;
            }
            AnimState animStateAdd = new AnimState(TypedValues.TransitionType.S_FROM).add(ViewProperty.ALPHA, this.b ? f10 : 0.0f).add(ViewProperty.TRANSLATION_X, 0).add(ViewProperty.TRANSLATION_Y, i10);
            for (View view : this.f25246a) {
                if (z4) {
                    view.setAlpha(f10);
                    view.setTranslationX(0);
                    view.setTranslationY(i10);
                }
                if (view.isAttachedToWindow()) {
                    Folme.useAt(view).state().setTo(animStateAdd);
                }
            }
        }

        public final void h(int i10) {
            for (View view : this.f25246a) {
                view.setVisibility(i10);
                if (i10 != 0) {
                    view.clearFocus();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static int i(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    private void setTitleMaxHeight(int i10) {
        this.f25236p = i10;
        requestLayout();
    }

    private void setTitleMinHeight(int i10) {
        this.f25235o = i10;
        requestLayout();
    }

    public int getActionBarStyle() {
        return R.attr.actionBarStyle;
    }

    public miuix.appcompat.internal.view.menu.action.b getActionMenuView() {
        return this.f25227g;
    }

    public int getAnimatedVisibility() {
        return getVisibility();
    }

    public abstract C3607a getCollapseTitle();

    public int getExpandState() {
        return this.f25240t;
    }

    public abstract C3608b getExpandTitle();

    public miuix.appcompat.internal.view.menu.action.b getMenuView() {
        return this.f25227g;
    }

    public void j(int i10, int i11) {
    }

    public final int k(View view, int i10, int i11, int i12, boolean z4) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iB = androidx.appcompat.widget.a.b(i12, measuredHeight, 2, i11);
        if (!z4) {
            iB = (this.f25235o - measuredHeight) / 2;
        }
        int i13 = iB;
        Zh.h.e(this, view, i10, i13, i10 + measuredWidth, i13 + measuredHeight);
        return measuredWidth;
    }

    public final void l(int i10, View view) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = (this.f25235o - measuredHeight) / 2;
        Zh.h.e(this, view, i10 - measuredWidth, i11, i10, i11 + measuredHeight);
    }

    public abstract void m();

    public void n(int i10, boolean z4) {
        int i11;
        if ((this.f25242w || z4) && (i11 = this.f25238r) != i10) {
            if (i10 == 2) {
                this.f25239s = this.f25240t;
            }
            this.f25238r = i10;
            if (i10 == 0) {
                this.f25240t = 0;
            } else if (i10 == 1) {
                this.f25240t = 1;
            }
            j(i11, i10);
            this.f25241u = this.f25240t;
            requestLayout();
        }
    }

    public boolean o() {
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        return aVar != null && aVar.s();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f25234n) {
            setSplitActionBar(getContext().getResources().getBoolean(C3113a.d.abc_split_action_bar_is_narrow));
        }
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar != null) {
            if (!aVar.f25374o && aVar.b != null) {
                aVar.f25371l = aVar.f();
            }
            miuix.appcompat.internal.view.menu.d dVar = aVar.f25293c;
            if (dVar != null) {
                dVar.p(true);
            }
        }
    }

    public void setActionMenuItemLimit(int i10) {
        this.f25221b0 = i10;
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar == null || (aVar instanceof miuix.appcompat.internal.view.menu.action.c)) {
            return;
        }
        aVar.q(i10);
    }

    public void setBottomMenuMode(int i10) {
        this.f25220a0 = i10;
    }

    public void setExpandState(int i10) {
        n(i10, false);
    }

    public void setExpandStateByUser(int i10) {
        if (i10 != -1) {
            this.f25244y = true;
            this.f25217V = i10;
        } else {
            this.f25244y = false;
            this.f25217V = -1;
        }
    }

    public void setPendingInset(Rect rect) {
        Rect rect2;
        if (rect == null) {
            return;
        }
        boolean z4 = this.f25227g != null && ((rect2 = this.f25223c0) == null || rect2.bottom != rect.bottom);
        if (this.f25223c0 == null) {
            this.f25223c0 = new Rect();
        }
        this.f25223c0.set(rect);
        if (z4) {
            m();
        }
    }

    public void setResizable(boolean z4) {
        this.f25242w = z4;
    }

    public void setSplitActionBar(boolean z4) {
        this.f25230j = z4;
    }

    public void setSplitView(ActionBarContainer actionBarContainer) {
        this.f25229i = actionBarContainer;
    }

    public void setSplitWhenNarrow(boolean z4) {
        this.f25234n = z4;
    }

    public void setSubTitleClickListener(View.OnClickListener onClickListener) {
        this.f25225e0 = onClickListener;
    }

    public void setTitleClickable(boolean z4) {
        this.f25243x = z4;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            super.setVisibility(i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25238r = 1;
        this.f25239s = 1;
        this.f25240t = 1;
        this.f25241u = 1;
        this.f25242w = true;
        this.f25243x = false;
        this.f25218W = 0.0f;
        this.f25220a0 = 2;
        this.f25221b0 = Integer.MIN_VALUE;
        this.f25224d0 = false;
        a aVar = new a();
        this.f25225e0 = null;
        this.f25244y = false;
        this.f25217V = -1;
        context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_title_collapse_padding_vertical);
        context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_subtitle_collapse_padding_vertical);
        this.f25219a = new AnimConfig().setEase(-2, 1.0f, 0.3f);
        this.f25222c = new AnimConfig().setEase(-2, 1.0f, 0.3f).addListeners(aVar);
        this.b = new AnimConfig().setEase(-2, 1.0f, 0.15f);
        this.d = new AnimConfig().setEase(-2, 1.0f, 0.15f).addListeners(aVar);
        this.e = new AnimConfig().setEase(-2, 1.0f, 0.6f);
        this.f25226f = new AnimConfig().setEase(-2, 1.0f, 0.6f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.ActionBar, R.attr.actionBarStyle, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(C3113a.m.ActionBar_expandState, 1);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.ActionBar_resizable, true);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.ActionBar_titleClickable, false);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f25244y) {
            int i12 = this.f25217V;
            this.f25238r = i12;
            this.f25240t = i12;
        } else if (i11 == 0) {
            this.f25238r = 0;
            this.f25240t = 0;
        } else {
            this.f25238r = 1;
            this.f25240t = 1;
        }
        this.f25242w = z4;
        this.f25243x = z7;
    }
}
