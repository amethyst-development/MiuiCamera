package miuix.appcompat.internal.app.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import miuix.animation.Folme;
import miuix.animation.IHoverStyle;
import miuix.animation.base.AnimConfig;
import miuix.appcompat.app.ActionBar;
import oh.C3113a;
import yh.C3726a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemClickListener, ActionBar.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutInflater f25117a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25118c;
    public int d;
    public a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f25119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25122i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bitmap f25123j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f25124k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f25125l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25126m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f25127n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25128o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f25129p;

    public static class TabView extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ActionBar.Tab f25130a;
        public p b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f25131c;
        public View d;
        public ImageView e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ScrollingTabContainerView f25132f;

        public TabView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Folme.useAt(this).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(this, new AnimConfig[0]);
            ViewCompat.setAccessibilityDelegate(this, new o(this));
        }

        public final void a() {
            Drawable drawableG;
            int intrinsicHeight;
            int lineHeight;
            ActionBar.Tab tab = this.f25130a;
            View customView = tab.getCustomView();
            if (customView != null) {
                this.d = this.f25132f.l(this, customView, this.b, this.f25131c);
            } else {
                View view = this.d;
                if (view != null) {
                    removeView(view);
                    this.d = null;
                }
                Context context = getContext();
                Drawable icon = tab.getIcon();
                CharSequence text = tab.getText();
                if (icon != null) {
                    if (this.f25131c == null) {
                        ImageView imageView = new ImageView(context);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 16;
                        imageView.setLayoutParams(layoutParams);
                        addView(imageView, 0);
                        this.f25131c = imageView;
                    }
                    this.f25131c.setImageDrawable(icon);
                    this.f25131c.setVisibility(0);
                } else {
                    ImageView imageView2 = this.f25131c;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                        this.f25131c.setImageDrawable(null);
                    }
                }
                if (text != null) {
                    if (this.b == null) {
                        p pVar = new p(context, null, this.f25132f.getDefaultTabTextStyle());
                        pVar.a();
                        pVar.setEllipsize(TextUtils.TruncateAt.END);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams2.gravity = 16;
                        pVar.setLayoutParams(layoutParams2);
                        addView(pVar);
                        this.b = pVar;
                    }
                    this.b.setText(text);
                    this.b.setVisibility(0);
                    if (this.e == null && (drawableG = Zh.d.g(context, C3113a.c.actionBarTabBadgeIcon)) != null) {
                        ImageView imageView3 = new ImageView(context);
                        imageView3.setImageDrawable(drawableG);
                        imageView3.setVisibility(8);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams3.gravity = 48;
                        Drawable background = getBackground();
                        if (background != null && (intrinsicHeight = background.getIntrinsicHeight()) > (lineHeight = this.b.getLineHeight())) {
                            layoutParams3.topMargin = (intrinsicHeight - lineHeight) / 2;
                        }
                        imageView3.setLayoutParams(layoutParams3);
                        addView(imageView3);
                        this.e = imageView3;
                    }
                } else {
                    p pVar2 = this.b;
                    if (pVar2 != null) {
                        pVar2.setVisibility(8);
                        this.b.setText((CharSequence) null);
                    }
                }
                ImageView imageView4 = this.f25131c;
                if (imageView4 != null) {
                    imageView4.setContentDescription(tab.getContentDescription());
                }
            }
            this.f25132f.m(this.b);
        }

        public ActionBar.Tab getTab() {
            return this.f25130a;
        }

        public TextView getTextView() {
            return this.b;
        }

        @Override // android.view.View
        public final void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
            if (this.b != null) {
                ScrollingTabContainerView scrollingTabContainerView = this.f25132f;
                this.b.setTextAppearance(Zh.d.c(scrollingTabContainerView.getContext(), scrollingTabContainerView.getDefaultTabTextStyle()));
            }
            ImageView imageView = this.f25131c;
            if (imageView != null) {
                imageView.setImageDrawable(this.f25130a.getIcon());
            }
        }
    }

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<ScrollingTabContainerView> f25133a;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            WeakReference<ScrollingTabContainerView> weakReference = this.f25133a;
            ScrollingTabContainerView scrollingTabContainerView = weakReference != null ? weakReference.get() : null;
            if (scrollingTabContainerView == null) {
                return;
            }
            ((TabView) view).getTab().select();
            LinearLayout linearLayout = scrollingTabContainerView.f25119f;
            int childCount = linearLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = linearLayout.getChildAt(i10);
                childAt.setSelected(childAt == view);
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<ScrollingTabContainerView> f25134a;
        public int b;

        @Override // java.lang.Runnable
        public final void run() {
            View childAt;
            WeakReference<ScrollingTabContainerView> weakReference = this.f25134a;
            ScrollingTabContainerView scrollingTabContainerView = weakReference != null ? weakReference.get() : null;
            if (scrollingTabContainerView == null || (childAt = scrollingTabContainerView.f25119f.getChildAt(this.b)) == null) {
                return;
            }
            scrollingTabContainerView.smoothScrollTo(childAt.getLeft() - ((scrollingTabContainerView.getWidth() - childAt.getWidth()) / 2), 0);
            scrollingTabContainerView.b = null;
        }
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f25125l = paint;
        this.f25126m = -1;
        this.f25128o = false;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f25117a = layoutInflaterFrom;
        C3726a c3726aA = C3726a.a(context);
        Bitmap bitmapCreateBitmap = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C3113a.m.ActionBar, R.attr.actionBarStyle, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionBar_tabIndicator);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.ActionBar_translucentTabIndicator, true);
        if (drawable != null) {
            bitmapCreateBitmap = z4 ? Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ALPHA_8) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            drawable.draw(canvas);
        }
        this.f25123j = bitmapCreateBitmap;
        typedArrayObtainStyledAttributes.recycle();
        if (z4) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        setHorizontalScrollBarEnabled(false);
        this.d = c3726aA.f30515a.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_stacked_tab_max_width);
        LinearLayout linearLayout = (LinearLayout) layoutInflaterFrom.inflate(getTabBarLayoutRes(), (ViewGroup) this, false);
        this.f25119f = linearLayout;
        addView(linearLayout, new FrameLayout.LayoutParams(-2, -2));
        this.f25129p = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    public final TabView b(ActionBar.Tab tab) {
        int tabViewLayoutRes = getTabViewLayoutRes();
        LinearLayout linearLayout = this.f25119f;
        TabView tabView = (TabView) this.f25117a.inflate(tabViewLayoutRes, (ViewGroup) linearLayout, false);
        tabView.f25132f = this;
        tabView.f25130a = tab;
        tabView.a();
        tabView.setFocusable(true);
        if (this.e == null) {
            a aVar = new a();
            aVar.f25133a = new WeakReference<>(this);
            this.e = aVar;
        }
        tabView.setOnClickListener(this.e);
        if (linearLayout.getChildCount() != 0) {
            ((LinearLayout.LayoutParams) tabView.getLayoutParams()).setMarginStart(getTabViewMarginHorizontal());
        }
        return tabView;
    }

    public final void c(ActionBar.Tab tab, boolean z4) {
        TabView tabViewB = b(tab);
        LinearLayout linearLayout = this.f25119f;
        linearLayout.addView(tabViewB);
        if (z4) {
            tabViewB.setSelected(true);
            this.f25126m = linearLayout.getChildCount() - 1;
        }
        if (this.f25120g) {
            requestLayout();
        }
    }

    public final void d(int i10) {
        ((TabView) this.f25119f.getChildAt(i10)).a();
        if (this.f25120g) {
            requestLayout();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Bitmap bitmap = this.f25123j;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.f25124k, getHeight() - bitmap.getHeight(), this.f25125l);
        }
    }

    public final void e(ActionBar.Tab tab, int i10, boolean z4) {
        TabView tabViewB = b(tab);
        LinearLayout linearLayout = this.f25119f;
        linearLayout.addView(tabViewB, i10);
        if (z4) {
            tabViewB.setSelected(true);
            this.f25126m = linearLayout.getChildCount() - 1;
        }
        if (this.f25120g) {
            requestLayout();
        }
    }

    public final void g(int i10) {
        Runnable runnable = this.b;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        b bVar = new b();
        bVar.f25134a = new WeakReference<>(this);
        bVar.b = i10;
        this.b = bVar;
        post(bVar);
    }

    public abstract int getDefaultTabTextStyle();

    public abstract int getTabBarLayoutRes();

    public abstract int getTabContainerHeight();

    public float getTabIndicatorPosition() {
        return this.f25124k;
    }

    public abstract int getTabViewLayoutRes();

    public abstract int getTabViewMarginHorizontal();

    public final void i(float f10, int i10) {
        float width;
        if (this.f25123j != null) {
            LinearLayout linearLayout = this.f25119f;
            View childAt = linearLayout.getChildAt(i10);
            if (linearLayout.getChildAt(i10 + 1) == null) {
                width = childAt.getWidth();
            } else {
                width = (r5.getWidth() + childAt.getWidth()) / 2.0f;
            }
            this.f25124k = (width * f10) + ((childAt.getWidth() - r0.getWidth()) / 2) + childAt.getLeft();
            invalidate();
        }
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
        i(f10, i10);
    }

    public final void k(int i10, boolean z4) {
        this.f25122i = i10;
        LinearLayout linearLayout = this.f25119f;
        int childCount = linearLayout.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = linearLayout.getChildAt(i11);
            boolean z7 = i11 == i10;
            childAt.setSelected(z7);
            if (z7) {
                if (z4) {
                    g(i10);
                } else {
                    View childAt2 = this.f25119f.getChildAt(i10);
                    scrollTo(childAt2.getLeft() - ((getWidth() - childAt2.getWidth()) / 2), 0);
                }
            }
            i11++;
        }
    }

    public View l(ViewGroup viewGroup, View view, TextView textView, ImageView imageView) {
        return null;
    }

    public void m(p pVar) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.b;
        if (bVar != null) {
            post(bVar);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        C3726a c3726aA = C3726a.a(getContext());
        setContentHeight(getTabContainerHeight());
        this.d = c3726aA.f30515a.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.b;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.f25127n = motionEvent.getX();
            this.f25128o = false;
        } else if (motionEvent.getActionMasked() == 2) {
            this.f25128o = Math.abs(motionEvent.getX() - this.f25127n) > ((float) this.f25129p);
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            this.f25128o = false;
        }
        if (!this.f25128o) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(0);
        super.onInterceptTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((TabView) view).getTab().select();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.f25119f.getChildAt(this.f25122i) != null) {
            setTabIndicatorPosition(this.f25122i);
            View childAt = this.f25119f.getChildAt(this.f25122i);
            scrollTo(childAt.getLeft() - ((getWidth() - childAt.getWidth()) / 2), 0);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z4 = mode == 1073741824;
        setFillViewport(z4);
        int childCount = this.f25119f.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f25118c = -1;
        } else {
            if (childCount > 2) {
                this.f25118c = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f25118c = (int) (View.MeasureSpec.getSize(i10) * 0.6f);
            }
            this.f25118c = Math.min(this.f25118c, this.d);
        }
        int i12 = this.f25121h;
        if (i12 != -2) {
            i11 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, i11);
        int measuredWidth2 = getMeasuredWidth();
        if (!z4 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f25122i);
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageSelected(int i10) {
        LinearLayout linearLayout = this.f25119f;
        TabView tabView = (TabView) linearLayout.getChildAt(i10);
        if (tabView != null) {
            tabView.sendAccessibilityEvent(4);
        }
        setTabIndicatorPosition(i10);
        int i11 = this.f25126m;
        if (i11 != -1) {
            boolean z4 = true;
            if (Math.abs(i11 - i10) == 1) {
                TabView tabView2 = (TabView) linearLayout.getChildAt(this.f25126m);
                p pVar = tabView2 != null ? (p) tabView2.getTextView() : null;
                p pVar2 = tabView != null ? (p) tabView.getTextView() : null;
                if (pVar != null && pVar2 != null) {
                    if (getLayoutDirection() == 1) {
                        z4 = false;
                        pVar.b(z4);
                        pVar2.b(z4);
                    } else {
                        z4 = false;
                        pVar.b(z4);
                        pVar2.b(z4);
                    }
                }
            }
        }
        this.f25126m = i10;
    }

    public void setAllowCollapse(boolean z4) {
        this.f25120g = z4;
    }

    public void setContentHeight(int i10) {
        if (this.f25121h != i10) {
            this.f25121h = i10;
            requestLayout();
        }
    }

    public void setEmbeded(boolean z4) {
        setHorizontalFadingEdgeEnabled(true);
    }

    public void setTabIndicatorPosition(int i10) {
        i(0.0f, i10);
    }

    public void setTabSelected(int i10) {
        k(i10, true);
    }
}
