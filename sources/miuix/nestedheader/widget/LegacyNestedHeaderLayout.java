package miuix.nestedheader.widget;

import android.R;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RequiresApi;
import gi.C2657b;
import hi.C2723a;
import java.util.ArrayList;
import java.util.Iterator;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;

/* JADX INFO: loaded from: classes6.dex */
public class LegacyNestedHeaderLayout extends NestedScrollingLayout {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public View f25870i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public View f25871j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public View f25872k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public View f25873l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f25874m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f25875n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f25876o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f25877p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f25878q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f25879r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f25880s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f25881t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f25882u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f25883v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f25884w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public String f25885x0;

    public interface a {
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

    public static ArrayList h(View view, boolean z4) {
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

    public static void j(View view, View view2, int i10, int i11) {
        view.layout(view.getLeft(), i10, view.getRight(), Math.max(i10, view.getMeasuredHeight() + i10 + i11));
        if (view != view2) {
            int iMax = Math.max(view2.getTop(), 0);
            view2.layout(view2.getLeft(), iMax, view2.getRight(), Math.max(view2.getTop(), view2.getMeasuredHeight() + iMax + i11));
        }
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public final void c(int i10) {
        int iMax;
        int i11;
        View view = this.f25871j0;
        if (view == null || view.getVisibility() == 8) {
            iMax = i10;
            i11 = 0;
        } else {
            iMax = i10 - Math.max(0, Math.min(getScrollingTo(), i10));
            int iMax2 = Math.max(getScrollingFrom(), Math.min(getScrollingTo(), i10));
            int i12 = this.f25877p0;
            View view2 = this.f25870i0;
            if (view2 == null || view2.getVisibility() == 8) {
                i11 = this.f25877p0 + this.f25876o0 + this.f25882u0;
                iMax2 += i11;
            } else {
                i12 = this.f25881t0 + this.f25877p0;
                i11 = 0;
            }
            View view3 = this.f25873l0;
            if (view3 == null) {
                view3 = this.f25871j0;
            }
            j(this.f25871j0, view3, i12, ((iMax2 - this.f25876o0) - this.f25877p0) - this.f25882u0);
            float f10 = (iMax2 - (this.f25873l0 == null ? this.f25876o0 : this.f25880s0)) / 0.0f;
            float fMax = Math.max(0.0f, Math.min(1.0f, f10));
            if (this.f25883v0) {
                this.f25871j0.setAlpha(fMax);
            } else {
                View view4 = this.f25871j0;
                if ((view4 instanceof ViewGroup) && ((ViewGroup) view4).getChildCount() > 0) {
                    for (int i13 = 0; i13 < ((ViewGroup) this.f25871j0).getChildCount(); i13++) {
                        ((ViewGroup) this.f25871j0).getChildAt(i13).setAlpha(fMax);
                    }
                }
            }
            f(f10 - 1.0f, h(view3, C2657b.trigger_content_view == 0 || this.f25873l0 != null));
        }
        View view5 = this.f25870i0;
        if (view5 != null && view5.getVisibility() != 8) {
            int i14 = this.f25878q0 + this.f25875n0;
            View view6 = this.f25872k0;
            if (view6 == null) {
                view6 = this.f25870i0;
            }
            j(this.f25870i0, view6, i14, iMax);
            float f11 = ((iMax - (this.f25872k0 == null ? this.f25874m0 : this.f25879r0)) + 0.0f) / 0.0f;
            float fMax2 = Math.max(0.0f, Math.min(1.0f, f11 + 1.0f));
            if (this.f25884w0) {
                this.f25870i0.setAlpha(fMax2);
            } else {
                View view7 = this.f25870i0;
                if ((view7 instanceof ViewGroup) && ((ViewGroup) view7).getChildCount() > 0) {
                    for (int i15 = 0; i15 < ((ViewGroup) this.f25870i0).getChildCount(); i15++) {
                        ((ViewGroup) this.f25870i0).getChildAt(i15).setAlpha(fMax2);
                    }
                }
            }
            f(f11, h(view6, C2657b.header_content_view == 0 || this.f25872k0 != null));
            i11 = this.f25881t0;
        }
        View view8 = this.f25927g;
        view8.offsetTopAndBottom((i10 + i11) - view8.getTop());
        boolean z4 = getHeaderViewVisible() && getScrollingProgress() >= 0;
        if (!this.f25922c0 && z4) {
            this.f25919a0 = SystemClock.elapsedRealtime();
        }
        this.f25922c0 = z4;
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public final void d() {
        b();
        l(true, false, false);
    }

    public final void g(int i10) {
        String string = Long.toString(SystemClock.elapsedRealtime());
        this.f25885x0 = string;
        Folme.useValue(new Object[0]).setTo(string, Integer.valueOf(getScrollingProgress())).to(string, Integer.valueOf(i10), new AnimConfig().addListeners(new C2723a(this, string)));
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout
    public int getHeaderProgressFrom() {
        return getScrollingFrom() + this.f25929h + this.f25881t0;
    }

    public View getHeaderView() {
        return this.f25870i0;
    }

    public boolean getHeaderViewVisible() {
        View view = this.f25870i0;
        return view != null && view.getVisibility() == 0;
    }

    public View getScrollableView() {
        return this.f25927g;
    }

    public boolean getTriggerViewVisible() {
        View view = this.f25871j0;
        return view != null && view.getVisibility() == 0;
    }

    public final void k(int i10) {
        this.f25933k = i10;
        c(i10);
    }

    public final void l(boolean z4, boolean z7, boolean z10) {
        int i10;
        boolean z11;
        int i11;
        int i12;
        boolean z12;
        View view = this.f25870i0;
        if (view == null || view.getVisibility() == 8) {
            i10 = 0;
            z11 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25870i0.getLayoutParams();
            this.f25874m0 = marginLayoutParams.bottomMargin;
            this.f25875n0 = marginLayoutParams.topMargin;
            this.f25881t0 = this.f25875n0 + this.f25870i0.getMeasuredHeight() + this.f25874m0;
            View view2 = this.f25872k0;
            if (view2 != null) {
                this.f25879r0 = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).bottomMargin;
            }
            i10 = (int) (0.0f - this.f25881t0);
            z11 = true;
        }
        View view3 = this.f25871j0;
        if (view3 == null || view3.getVisibility() == 8) {
            i11 = i10;
            i12 = 0;
            z12 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f25871j0.getLayoutParams();
            this.f25876o0 = marginLayoutParams2.bottomMargin;
            this.f25877p0 = marginLayoutParams2.topMargin;
            this.f25882u0 = this.f25871j0.getMeasuredHeight();
            View view4 = this.f25873l0;
            if (view4 != null) {
                this.f25880s0 = ((ViewGroup.MarginLayoutParams) view4.getLayoutParams()).bottomMargin;
            }
            int i13 = this.f25882u0 + this.f25877p0 + this.f25876o0;
            if (z11) {
                i11 = i10;
                z12 = true;
                i12 = i13;
            } else {
                i11 = -i13;
                z12 = true;
                i12 = 0;
            }
        }
        e(i11, i12, z11, z12, z4, z7, z10);
    }

    @Override // miuix.nestedheader.widget.NestedScrollingLayout, android.view.View
    @RequiresApi(api = 21)
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f25870i0 = findViewById(0);
        View viewFindViewById = findViewById(0);
        this.f25871j0 = viewFindViewById;
        View view = this.f25870i0;
        if (view == null && viewFindViewById == null) {
            throw new IllegalArgumentException("The headerView or triggerView attribute is required and must refer to a valid child.");
        }
        if (view != null) {
            View viewFindViewById2 = view.findViewById(0);
            this.f25872k0 = viewFindViewById2;
            if (viewFindViewById2 == null) {
                this.f25872k0 = this.f25870i0.findViewById(R.id.inputArea);
            }
        }
        View view2 = this.f25871j0;
        if (view2 != null) {
            View viewFindViewById3 = view2.findViewById(0);
            this.f25873l0 = viewFindViewById3;
            if (viewFindViewById3 == null) {
                this.f25873l0 = this.f25871j0.findViewById(R.id.inputArea);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View view = this.f25870i0;
        if (view != null) {
            this.f25878q0 = view.getTop();
        }
    }

    public void setAcceptTriggerRootViewAlpha(boolean z4) {
        this.f25883v0 = z4;
    }

    public void setAutoAllClose(boolean z4) {
        if (!z4 || getScrollingProgress() <= getScrollingFrom()) {
            k(getScrollingFrom());
        } else {
            g(getScrollingFrom());
        }
    }

    public void setAutoAllOpen(boolean z4) {
        if (!z4 || getScrollingProgress() >= getScrollingTo()) {
            k(getScrollingTo());
        } else {
            g(getScrollingTo());
        }
    }

    public void setAutoAnim(boolean z4) {
    }

    public void setAutoHeaderClose(boolean z4) {
        if (!getHeaderViewVisible() || getScrollingProgress() <= getScrollingFrom()) {
            return;
        }
        if (z4) {
            g(getScrollingFrom());
        } else if (getHeaderViewVisible()) {
            k(getScrollingFrom());
        }
    }

    public void setAutoHeaderOpen(boolean z4) {
        if (!getHeaderViewVisible() || getScrollingProgress() >= 0) {
            return;
        }
        if (z4) {
            g(0);
        } else {
            k(0);
        }
    }

    public void setAutoTriggerClose(boolean z4) {
        int scrollingFrom = (getTriggerViewVisible() && getHeaderViewVisible() && getScrollingProgress() > 0) ? 0 : (!getTriggerViewVisible() || getHeaderViewVisible() || getScrollingProgress() <= getScrollingFrom()) ? -1 : getScrollingFrom();
        if (scrollingFrom != -1 && z4) {
            g(scrollingFrom);
        } else if (scrollingFrom != -1) {
            k(scrollingFrom);
        }
    }

    public void setAutoTriggerOpen(boolean z4) {
        if (!getTriggerViewVisible() || getScrollingProgress() >= getScrollingTo()) {
            return;
        }
        if (z4) {
            g(getScrollingTo());
        } else {
            k(getScrollingTo());
        }
    }

    public void setHeaderRootViewAcceptAlpha(boolean z4) {
        this.f25884w0 = z4;
    }

    public void setHeaderViewVisible(boolean z4) {
        View view = this.f25870i0;
        if (view != null) {
            view.setVisibility(z4 ? 0 : 8);
            l(false, false, z4);
        }
    }

    public void setNestedHeaderChangedListener(a aVar) {
    }

    public void setTriggerViewVisible(boolean z4) {
        View view = this.f25871j0;
        if (view != null) {
            view.setVisibility(z4 ? 0 : 8);
            l(false, z4, false);
        }
    }
}
