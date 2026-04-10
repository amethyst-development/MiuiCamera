package miuix.nestedheader.widget;

import Ih.f;
import Ih.g;
import Ih.k;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.view.ScrollingView;
import gi.C2656a;
import gi.C2657b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.view.i;

/* JADX INFO: loaded from: classes6.dex */
public class NestedHeaderLayout extends NestedScrollingLayout implements miuix.view.b {

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final /* synthetic */ int f25886I0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f25887A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public int f25888B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f25889C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f25890D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f25891E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public boolean f25892F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f25893G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public String f25894H0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    @Nullable
    public i f25895i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    @Nullable
    public g f25896j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f25897k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ColorDrawable f25898l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View f25899m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    @Nullable
    public View f25900n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    @Nullable
    public View f25901o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    public View f25902p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public View f25903q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public View f25904r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f25905s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f25906t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f25907u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f25908v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f25909w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f25910x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f25911y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f25912z0;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = (i13 - i11) - (i17 - i15);
            if (i18 != 0) {
                NestedHeaderLayout nestedHeaderLayout = NestedHeaderLayout.this;
                if (nestedHeaderLayout.e) {
                    int i19 = NestedHeaderLayout.f25886I0;
                    nestedHeaderLayout.o(true, false, false, false);
                    int iMin = Math.min(nestedHeaderLayout.getScrollingProgress() + i18, -nestedHeaderLayout.f25911y0);
                    nestedHeaderLayout.f25933k = iMin;
                    nestedHeaderLayout.c(iMin);
                }
            }
        }
    }

    public class b implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f25914a;

        public b() {
            Context context = NestedHeaderLayout.this.getContext();
            int i10 = C2656a.miuix_default_color_on_surface_light;
            int i11 = k.f3826a;
            this.f25914a = k.l(ContextCompat.getColor(context, i10));
        }

        @Override // miuix.view.i.a
        public final boolean a() {
            int i10 = NestedHeaderLayout.f25886I0;
            NestedHeaderLayout nestedHeaderLayout = NestedHeaderLayout.this;
            nestedHeaderLayout.getClass();
            return !this.f25914a && Zh.d.d(nestedHeaderLayout.getContext(), R.attr.isLightTheme, true);
        }

        @Override // miuix.view.i.a
        @Nullable
        public final f.b b(boolean z4) {
            f fVarB;
            g gVar = NestedHeaderLayout.this.f25896j0;
            if (gVar == null || (fVarB = gVar.b(z4)) == null) {
                return null;
            }
            return fVarB.f3797c;
        }

        @Override // miuix.view.i.a
        public final void d(boolean z4) {
            if (z4) {
                NestedHeaderLayout.this.f25898l0 = new ColorDrawable(0);
            }
        }

        @Override // miuix.view.i.a
        public final void e(boolean z4) {
            NestedHeaderLayout nestedHeaderLayout = NestedHeaderLayout.this;
            if (z4) {
                nestedHeaderLayout.getClass();
                throw null;
            }
            nestedHeaderLayout.getClass();
            throw null;
        }

        @Override // miuix.view.i.a
        @Nullable
        public final Drawable getBackground() {
            int i10 = NestedHeaderLayout.f25886I0;
            NestedHeaderLayout.this.getClass();
            return null;
        }

        @Override // miuix.view.i.a
        public final int getBackgroundColor() {
            Integer numB;
            if (!this.f25914a || (numB = Zh.d.b(NestedHeaderLayout.this.getContext(), Pi.a.colorSurface)) == null) {
                return 0;
            }
            return numB.intValue();
        }
    }

    public class c extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f25915a;

        public c(String str) {
            this.f25915a = str;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            String str = this.f25915a;
            UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, str);
            if (updateInfoFindByName != null) {
                NestedHeaderLayout nestedHeaderLayout = NestedHeaderLayout.this;
                if (!nestedHeaderLayout.f25894H0.equals(str) || nestedHeaderLayout.getAcceptedNestedFlingInConsumedProgress()) {
                    return;
                }
                nestedHeaderLayout.l(updateInfoFindByName.getIntValue());
            }
        }
    }

    public interface d {
    }

    public static void f(float f10, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, f10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(fMax);
        }
    }

    public static ArrayList j(View view, boolean z4) {
        if (view == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!z4) {
            arrayList.add(view);
            return arrayList;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                arrayList.add(viewGroup.getChildAt(i10));
            }
        } else {
            arrayList.add(view);
        }
        return arrayList;
    }

    public static void k(View view, View view2, int i10, int i11) {
        view.layout(view.getLeft(), i10, view.getRight(), Math.max(i10, view.getMeasuredHeight() + i10 + i11));
        if (view != view2) {
            int iMax = Math.max(view2.getTop(), 0);
            view2.layout(view2.getLeft(), iMax, view2.getRight(), Math.max(view2.getTop(), view2.getMeasuredHeight() + iMax + i11));
        }
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout, Kh.b
    public final void a(int i10, int i11) {
        this.f25941s = i10;
        this.f25942t = i11;
        if (!this.e) {
            n(getScrollingProgress(), this.f25887A0);
            return;
        }
        int iMin = Math.min(i10, 0);
        this.f25933k = iMin;
        c(iMin);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0216  */
    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i10) {
        int measuredHeight;
        int iMax;
        int i11;
        int iMax2;
        int iMax3;
        int i12;
        int paddingTop = !getClipToPadding() ? getPaddingTop() : 0;
        int i13 = this.f25937o ? this.f25940r : 0;
        View view = this.f25900n0;
        boolean z4 = (view == null || view.getVisibility() == 8) ? false : true;
        View view2 = this.f25901o0;
        boolean z7 = (view2 == null || view2.getVisibility() == 8) ? false : true;
        View view3 = this.f25902p0;
        boolean z10 = (view3 == null || view3.getVisibility() == 8) ? false : true;
        int i14 = paddingTop + this.f25929h;
        int i15 = z4 ? this.f25912z0 + this.f25906t0 + this.f25905s0 : 0;
        if (z7) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25901o0.getLayoutParams();
            measuredHeight = this.f25901o0.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (z10) {
            int i16 = this.f25908v0 + this.f25907u0 + this.f25888B0;
            iMax = i10 - Math.max(0, Math.min(getScrollingTo(), i10));
            int iMax4 = Math.max(getScrollingFrom(), Math.min(getScrollingTo(), i10));
            int i17 = i14 + i13 + i15 + this.f25908v0;
            View view4 = this.f25904r0;
            if (view4 == null) {
                view4 = this.f25902p0;
            }
            k(this.f25902p0, view4, i17, iMax4 - i16);
            float f10 = (iMax4 - (this.f25904r0 == null ? this.f25907u0 : this.f25910x0)) / 0.0f;
            float fMax = Math.max(0.0f, Math.min(1.0f, f10));
            if (this.f25890D0) {
                this.f25902p0.setAlpha(fMax);
            } else {
                View view5 = this.f25902p0;
                if ((view5 instanceof ViewGroup) && ((ViewGroup) view5).getChildCount() > 0) {
                    for (int i18 = 0; i18 < ((ViewGroup) this.f25902p0).getChildCount(); i18++) {
                        ((ViewGroup) this.f25902p0).getChildAt(i18).setAlpha(fMax);
                    }
                }
            }
            f(f10 - 1.0f, j(view4, C2657b.trigger_content_view == 0 || this.f25904r0 != null));
        } else {
            iMax = i10;
        }
        if (z4) {
            i11 = i14 + i15;
            View view6 = this.f25903q0;
            if (view6 == null) {
                view6 = this.f25900n0;
            }
            boolean z11 = true;
            if (getScrollType() == 1) {
                int i19 = -this.f25900n0.getTop();
                int iMax5 = Math.max(-i15, iMax + i14 + i13);
                this.f25900n0.offsetTopAndBottom(i19 + iMax5);
                int iMax6 = (this.f25906t0 + this.f25912z0) - Math.max(0, this.f25929h - iMax5);
                Rect clipBounds = this.f25900n0.getClipBounds();
                if (clipBounds == null) {
                    clipBounds = new Rect();
                }
                clipBounds.set(0, this.f25912z0 - iMax6, this.f25900n0.getMeasuredWidth(), this.f25912z0);
                this.f25900n0.setClipBounds(clipBounds);
                this.f25887A0 = iMax6 + this.f25906t0 + this.f25905s0;
            } else {
                k(this.f25900n0, view6, i14 + i13 + this.f25906t0, iMax);
                float f11 = ((iMax - (this.f25903q0 == null ? this.f25905s0 : this.f25909w0)) + 0.0f) / 0.0f;
                float fMax2 = Math.max(0.0f, Math.min(1.0f, f11 + 1.0f));
                if (this.f25891E0) {
                    this.f25900n0.setAlpha(fMax2);
                } else {
                    View view7 = this.f25900n0;
                    if ((view7 instanceof ViewGroup) && ((ViewGroup) view7).getChildCount() > 0) {
                        for (int i20 = 0; i20 < ((ViewGroup) this.f25900n0).getChildCount(); i20++) {
                            ((ViewGroup) this.f25900n0).getChildAt(i20).setAlpha(fMax2);
                        }
                    }
                }
                if (C2657b.header_content_view != 0 && this.f25903q0 == null) {
                    z11 = false;
                }
                f(f11, j(view6, z11));
                this.f25887A0 = this.f25900n0.getHeight() + this.f25906t0 + this.f25905s0;
            }
        } else {
            i11 = i14;
        }
        int i21 = i15 + i14 + i13;
        if (z7) {
            i11 += measuredHeight;
            int i22 = -this.f25901o0.getTop();
            iMax2 = Math.max(i14, i10 + i21);
            this.f25901o0.offsetTopAndBottom(i22 + iMax2);
        } else {
            iMax2 = Math.max(i14, i10 + i21);
        }
        if (!z7) {
            iMax3 = measuredHeight;
        } else if (this.f25901o0.getVisibility() == 4) {
            iMax3 = 0;
        } else if (this.e && (i12 = this.f25941s) < 0) {
            iMax3 = Math.max(0, measuredHeight + i12);
        }
        int i23 = iMax2 + iMax3;
        int iMax7 = i10 + i11;
        if (!this.f25921c) {
            iMax7 = this.e ? Math.max(iMax7, i23) : Math.min(iMax7, i23);
        }
        this.f25927g.offsetTopAndBottom((-this.f25927g.getTop()) + iMax7);
        boolean zH = h();
        if (!this.f25922c0 && zH) {
            this.f25919a0 = SystemClock.elapsedRealtime();
        }
        this.f25922c0 = zH;
        throw null;
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public final void d() {
        b();
        o(true, false, false, false);
    }

    public final void g(int i10) {
        String string = Long.toString(SystemClock.elapsedRealtime());
        this.f25894H0 = string;
        Folme.useValue(new Object[0]).setTo(string, Integer.valueOf(getScrollingProgress())).to(string, Integer.valueOf(i10), new AnimConfig().setEase(-2, 1.0f, 0.35f).addListeners(new c(string)));
    }

    @Nullable
    public /* bridge */ /* synthetic */ f getCurrentMaterial() {
        return null;
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public int getHeaderCloseProgress() {
        return this.f25921c ? getScrollingFrom() + this.f25929h + this.f25889C0 : getScrollingFrom();
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public int getHeaderProgressFrom() {
        return this.f25921c ? getScrollingFrom() + this.f25929h + this.f25911y0 : getScrollingFrom();
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public int getHeaderProgressTo() {
        int scrollingFrom;
        int i10;
        if (this.f25921c) {
            scrollingFrom = getScrollingFrom() + this.f25929h + this.f25911y0;
            i10 = this.f25889C0;
        } else {
            scrollingFrom = getScrollingFrom();
            i10 = this.f25911y0;
        }
        return scrollingFrom + i10;
    }

    public View getHeaderView() {
        return this.f25900n0;
    }

    public boolean getHeaderViewVisible() {
        View view = this.f25900n0;
        return view != null && view.getVisibility() == 0;
    }

    @Nullable
    public g getMaterial() {
        return this.f25896j0;
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout, Kh.b
    public int getNestedScrollableValue() {
        return -(this.f25889C0 + this.f25911y0);
    }

    public View getScrollableView() {
        return this.f25927g;
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public int getScrollableViewMaxHeightWithoutOverlay() {
        View view;
        int measuredHeight = getMeasuredHeight();
        if (this.e && (view = this.f25901o0) != null && view.getVisibility() != 0) {
            int i10 = measuredHeight - this.f25929h;
            return i10 <= 0 ? measuredHeight : i10;
        }
        View view2 = this.f25901o0;
        if (view2 != null && view2.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25901o0.getLayoutParams();
            this.f25889C0 = this.f25901o0.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        int iMax = (measuredHeight - this.f25929h) - Math.max(0, this.f25889C0);
        return iMax <= 0 ? measuredHeight : iMax;
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public int getStickyScrollToOnNested() {
        int scrollingFrom;
        int i10;
        View view;
        if (this.e && (view = this.f25901o0) != null && view.getVisibility() == 4) {
            scrollingFrom = getScrollingFrom();
            i10 = this.f25929h;
        } else {
            scrollingFrom = getScrollingFrom() + this.f25929h;
            i10 = this.f25889C0;
        }
        return scrollingFrom + i10;
    }

    public View getStickyView() {
        return this.f25901o0;
    }

    public boolean getStickyViewVisible() {
        View view = this.f25901o0;
        return view != null && view.getVisibility() == 0;
    }

    public boolean getTriggerViewVisible() {
        View view = this.f25902p0;
        return view != null && view.getVisibility() == 0;
    }

    public final boolean h() {
        return getHeaderViewVisible() && getScrollingProgress() >= getHeaderProgressTo();
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
        i iVar = this.f25895i0;
        if (iVar != null) {
            iVar.i(z4);
        }
    }

    public final void l(int i10) {
        this.f25933k = i10;
        c(i10);
    }

    public final void n(int i10, int i11) {
        int i12 = this.f25911y0;
        if (!this.e) {
            i11 = i12;
        } else if (this.f25941s > this.f25893G0 || (i10 = i10 - getStickyScrollToOnNested()) > 0) {
            i10 = 0;
        }
        if (this.f25921c) {
            if (getTop() <= 0 && i10 < (-i11) && !this.f25892F0) {
                this.f25892F0 = true;
                throw null;
            }
            if ((getTop() <= 0 && i10 < (-i11)) || !this.f25892F0) {
                throw null;
            }
            this.f25892F0 = false;
            throw null;
        }
        if (getTop() <= 0 && i10 < (-i11) && !this.f25892F0) {
            this.f25892F0 = true;
            throw null;
        }
        if ((getTop() > 0 || i10 >= (-i11)) && this.f25892F0) {
            this.f25892F0 = false;
            throw null;
        }
        Rect clipBounds = this.f25927g.getClipBounds();
        if (clipBounds == null) {
            clipBounds = new Rect();
        }
        clipBounds.set(0, 0, this.f25927g.getWidth(), this.f25927g.getHeight());
        this.f25927g.setClipBounds(clipBounds);
    }

    public final void o(boolean z4, boolean z7, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        int i10 = 0;
        int i11 = this.f25921c ? -(this.f25929h + (getClipToPadding() ? 0 : getPaddingTop())) : 0;
        this.f25911y0 = 0;
        View view = this.f25900n0;
        boolean z14 = true;
        if (view == null || view.getVisibility() == 8) {
            z12 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25900n0.getLayoutParams();
            this.f25905s0 = marginLayoutParams.bottomMargin;
            this.f25906t0 = marginLayoutParams.topMargin;
            int measuredHeight = this.f25900n0.getMeasuredHeight();
            this.f25912z0 = measuredHeight;
            this.f25911y0 = measuredHeight + this.f25906t0 + this.f25905s0;
            View view2 = this.f25903q0;
            if (view2 != null) {
                this.f25909w0 = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).bottomMargin;
            }
            i11 += (int) ((-this.f25911y0) + 0.0f);
            z12 = true;
        }
        this.f25889C0 = 0;
        View view3 = this.f25901o0;
        if (view3 == null || view3.getVisibility() == 8) {
            z13 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f25901o0.getLayoutParams();
            int measuredHeight2 = this.f25901o0.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            this.f25889C0 = measuredHeight2;
            if (this.f25921c) {
                i11 += -measuredHeight2;
            }
            z13 = true;
        }
        View view4 = this.f25902p0;
        if (view4 == null || view4.getVisibility() == 8) {
            z14 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f25902p0.getLayoutParams();
            this.f25907u0 = marginLayoutParams3.bottomMargin;
            this.f25908v0 = marginLayoutParams3.topMargin;
            this.f25888B0 = this.f25902p0.getMeasuredHeight();
            View view5 = this.f25904r0;
            if (view5 != null) {
                this.f25910x0 = ((ViewGroup.MarginLayoutParams) view5.getLayoutParams()).bottomMargin;
            }
            i10 = this.f25888B0 + this.f25908v0 + this.f25907u0;
        }
        if (this.e) {
            i10 = -this.f25911y0;
            if (z13 && this.f25901o0.getVisibility() == 4) {
                i10 -= this.f25889C0;
            }
        }
        e(i11, i10, z12, z14, z4, z7, z11);
    }

    @Override // android.view.View
    public final void offsetTopAndBottom(int i10) {
        super.offsetTopAndBottom(i10);
        n(getScrollingProgress(), this.f25887A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25899m0 = getRootView();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i iVar = this.f25895i0;
        if (iVar != null) {
            iVar.c();
            if (this.f25897k0 || this.f25921c || this.d != null) {
                return;
            }
            this.f25921c = true;
        }
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout, android.view.View
    @RequiresApi(api = 21)
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f25900n0 = findViewById(0);
        this.f25901o0 = findViewById(0);
        this.f25902p0 = findViewById(0);
        View view = this.f25901o0;
        if (view != null) {
            view.addOnLayoutChangeListener(new a());
        }
        View view2 = this.f25900n0;
        if (view2 == null && this.f25902p0 == null && this.f25901o0 == null) {
            throw new IllegalArgumentException("The headerView or triggerView or stickyView attribute is required and must refer to a valid child.");
        }
        if (view2 != null) {
            View viewFindViewById = view2.findViewById(0);
            this.f25903q0 = viewFindViewById;
            if (viewFindViewById == null) {
                this.f25903q0 = this.f25900n0.findViewById(R.id.inputArea);
            }
        }
        View view3 = this.f25902p0;
        if (view3 != null) {
            View viewFindViewById2 = view3.findViewById(0);
            this.f25904r0 = viewFindViewById2;
            if (viewFindViewById2 == null) {
                this.f25904r0 = this.f25902p0.findViewById(R.id.inputArea);
            }
        }
        this.f25921c = true;
        if (Ih.d.f3794a.booleanValue()) {
            this.f25896j0 = g.a(Ec.a.j() > 2 ? Si.b.f8487a : Si.a.f8486a);
            this.f25895i0 = new i(getContext(), null, false, true, new b());
            boolean z4 = Lh.a.k() || Lh.a.i() || Lh.a.l();
            this.f25897k0 = z4;
            if (z4) {
                this.f25921c = false;
            } else {
                setSupportBlur(true);
                setEnableBlur(true);
            }
        } else {
            this.f25895i0 = null;
            this.f25921c = false;
        }
        Boolean bool = this.d;
        if (bool != null) {
            this.f25921c = bool.booleanValue();
        }
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        View childAt;
        super.onMeasure(i10, i11);
        View view = this.f25900n0;
        if (!(((view instanceof ViewGroup) && (view instanceof ScrollingView)) || (view instanceof ScrollView)) || (childAt = ((ViewGroup) view).getChildAt(0)) == null || childAt.getMeasuredHeight() <= this.f25900n0.getMeasuredHeight()) {
            return;
        }
        this.f25900n0.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), 0));
    }

    public void setAcceptTriggerRootViewAlpha(boolean z4) {
        this.f25890D0 = z4;
    }

    public void setAdsorptionToNoOverlay(boolean z4) {
    }

    public void setAutoAllClose(boolean z4) {
        if (this.f25926f0) {
            startNestedScroll(2, 1);
            dispatchNestedPreScroll(0, this.f25942t, new int[2], new int[2], 1);
            stopNestedScroll(1);
        }
        if (getScrollingProgress() > getHeaderCloseProgress()) {
            if (z4) {
                g(getHeaderCloseProgress());
            } else {
                l(getHeaderCloseProgress());
            }
        }
    }

    public void setAutoAllOpen(boolean z4) {
        if (this.f25926f0) {
            startNestedScroll(2, 1);
            dispatchNestedScroll(0, 0, 0, -this.f25942t, this.b, 1);
            stopNestedScroll(1);
        }
        if (getScrollingProgress() < getScrollingTo()) {
            if (z4) {
                g(getScrollingTo());
            } else {
                l(getScrollingTo());
            }
        }
    }

    public void setAutoAnim(boolean z4) {
    }

    public void setAutoHeaderClose(boolean z4) {
        if (this.f25926f0) {
            startNestedScroll(2, 1);
            dispatchNestedPreScroll(0, this.f25942t, new int[2], new int[2], 1);
            stopNestedScroll(1);
        }
        if (!getHeaderViewVisible() || getScrollingProgress() <= getScrollingFrom()) {
            return;
        }
        if (z4) {
            g(getHeaderCloseProgress());
        } else if (getHeaderViewVisible()) {
            l(getHeaderCloseProgress());
        }
    }

    public void setAutoHeaderOpen(boolean z4) {
        if (this.f25926f0) {
            startNestedScroll(2, 1);
            dispatchNestedScroll(0, 0, 0, -this.f25942t, this.b, 1);
            stopNestedScroll(1);
        }
        if (!getHeaderViewVisible() || getScrollingProgress() >= 0) {
            return;
        }
        if (z4) {
            g(getHeaderProgressTo());
        } else {
            l(getHeaderProgressTo());
        }
    }

    public void setAutoTriggerClose(boolean z4) {
        int scrollingFrom = (getTriggerViewVisible() && getHeaderViewVisible() && getScrollingProgress() > 0) ? 0 : (!getTriggerViewVisible() || getHeaderViewVisible() || getScrollingProgress() <= getScrollingFrom()) ? -1 : getScrollingFrom();
        if (scrollingFrom != -1 && z4) {
            g(scrollingFrom);
        } else if (scrollingFrom != -1) {
            l(scrollingFrom);
        }
    }

    public void setAutoTriggerOpen(boolean z4) {
        if (this.f25926f0 && !h()) {
            startNestedScroll(2, 1);
            dispatchNestedScroll(0, 0, 0, -this.f25942t, this.b, 1);
            stopNestedScroll(1);
        }
        if (!getTriggerViewVisible() || getScrollingProgress() >= getScrollingTo()) {
            return;
        }
        if (z4) {
            g(getScrollingTo());
        } else {
            l(getScrollingTo());
        }
    }

    public void setEnableBlur(boolean z4) {
        i iVar = this.f25895i0;
        if (iVar != null) {
            iVar.e(z4);
        }
    }

    public void setHeaderAutoCloseEnable(boolean z4) {
    }

    public void setHeaderRootViewAcceptAlpha(boolean z4) {
        this.f25891E0 = z4;
    }

    public void setHeaderViewVisible(boolean z4) {
        View view = this.f25900n0;
        if (view != null) {
            view.setVisibility(z4 ? 0 : 8);
            o(false, false, false, z4);
        }
    }

    public void setInSearchMode(boolean z4) {
        this.e = z4;
        if (z4) {
            this.f25893G0 = getNestedScrollableValue();
        } else {
            this.f25893G0 = 0;
        }
        o(false, false, false, false);
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable f fVar) {
    }

    public void setNestedHeaderChangedListener(d dVar) {
    }

    public void setOverlayMode(boolean z4) {
        this.d = Boolean.valueOf(z4);
        this.f25921c = z4;
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public void setSelfScrollFirst(boolean z4) {
        boolean z7 = this.f25926f0;
        if (z7 != z4 && z7 && !h()) {
            startNestedScroll(2, 1);
            dispatchNestedScroll(0, 0, 0, -this.f25942t, this.b, 1);
            stopNestedScroll(1);
            l(0);
        }
        super.setSelfScrollFirst(z4);
    }

    public void setStickyViewVisible(boolean z4) {
        View view = this.f25901o0;
        if (view != null) {
            view.setVisibility(z4 ? 0 : 8);
            o(false, false, z4, false);
        }
    }

    public void setSupportBlur(boolean z4) {
        i iVar = this.f25895i0;
        if (iVar != null) {
            iVar.d = z4;
        }
    }

    public void setTriggerViewVisible(boolean z4) {
        View view = this.f25902p0;
        if (view != null) {
            view.setVisibility(z4 ? 0 : 8);
            o(false, z4, false, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setMaterial(@Nullable g gVar) {
        boolean z4 = this.f25896j0 == null && gVar != null;
        if (gVar == null) {
            this.f25896j0 = null;
            i(false);
            return;
        }
        this.f25896j0 = gVar;
        i iVar = this.f25895i0;
        if (iVar != null) {
            if (!(iVar != null ? iVar.f26629g : false) && z4) {
                i(true);
            }
            this.f25895i0.c();
        }
    }
}
