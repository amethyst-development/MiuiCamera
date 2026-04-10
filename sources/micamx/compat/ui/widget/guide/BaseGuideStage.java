package micamx.compat.ui.widget.guide;

import We.s;
import Xg.d;
import Yg.a;
import ah.AbstractC1202a;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.b.e;
import kotlin.Metadata;
import lf.l;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\n\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001}J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00108\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u0004\u0018\u00010\u00038\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0007R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00103\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u000e\"\u0004\b1\u00102R\"\u00107\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u0010\u000e\"\u0004\b6\u00102R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010C\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010/\u001a\u0004\bA\u0010\u000e\"\u0004\bB\u00102R\"\u0010G\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010/\u001a\u0004\bE\u0010\u000e\"\u0004\bF\u00102R\"\u0010K\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010/\u001a\u0004\bI\u0010\u000e\"\u0004\bJ\u00102R$\u0010S\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR0\u0010d\u001a\u0010\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\u0005\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010l\u001a\u00020e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010n\u001a\u0002088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010:\u001a\u0004\bn\u0010<\"\u0004\bo\u0010>R\"\u0010s\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010/\u001a\u0004\bq\u0010\u000e\"\u0004\br\u00102R*\u0010|\u001a\u00020t2\u0006\u0010u\u001a\u00020t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{¨\u0006~"}, d2 = {"Lmicamx/compat/ui/widget/guide/BaseGuideStage;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lah/a;", "indicatorView", "LWe/s;", "setIndicator", "(Lah/a;)V", "Lmicamx/compat/ui/widget/guide/GuidePageAdapter;", "adapter", "setAdapter", "(Lmicamx/compat/ui/widget/guide/GuidePageAdapter;)V", "", "getItemCount", "()I", "getRealItemCount", "Landroidx/viewpager2/widget/ViewPager2;", "a", "Landroidx/viewpager2/widget/ViewPager2;", "getViewPager2", "()Landroidx/viewpager2/widget/ViewPager2;", "setViewPager2", "(Landroidx/viewpager2/widget/ViewPager2;)V", "viewPager2", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "getExitButton", "()Landroid/widget/ImageView;", "setExitButton", "(Landroid/widget/ImageView;)V", "exitButton", "c", "Lah/a;", "getPageIndicator", "()Lah/a;", "setPageIndicator", "pageIndicator", "", "d", "J", "getLoopIntervalTime", "()J", "setLoopIntervalTime", "(J)V", "loopIntervalTime", "e", "I", "getIndicatorMarginTop", "setIndicatorMarginTop", "(I)V", "indicatorMarginTop", "f", "getIndicatorMarginBottom", "setIndicatorMarginBottom", "indicatorMarginBottom", "", "g", "Z", "getShowExitButton", "()Z", "setShowExitButton", "(Z)V", "showExitButton", "h", "getExitButtonWidth", "setExitButtonWidth", "exitButtonWidth", "i", "getExitButtonHeight", "setExitButtonHeight", "exitButtonHeight", "j", "getIndicatorHeight", "setIndicatorHeight", "indicatorHeight", "Landroid/graphics/drawable/Drawable;", "k", "Landroid/graphics/drawable/Drawable;", "getExitDrawable", "()Landroid/graphics/drawable/Drawable;", "setExitDrawable", "(Landroid/graphics/drawable/Drawable;)V", "exitDrawable", "LYg/a;", e.f19985a, "LYg/a;", "getImageViewAttributes", "()LYg/a;", "setImageViewAttributes", "(LYg/a;)V", "imageViewAttributes", "Lkotlin/Function1;", "Landroid/view/View;", "m", "Llf/l;", "getExitClickListener", "()Llf/l;", "setExitClickListener", "(Llf/l;)V", "exitClickListener", "", "n", "F", "getCornerRadius", "()F", "setCornerRadius", "(F)V", "cornerRadius", "o", "isLoopScroll", "setLoopScroll", TtmlNode.TAG_P, "getDrawableRepeatCount", "setDrawableRepeatCount", "drawableRepeatCount", "", "value", "q", "Ljava/lang/String;", "getExitContentDirection", "()Ljava/lang/String;", "setExitContentDirection", "(Ljava/lang/String;)V", "exitContentDirection", "GuideOnPageChangeCallback", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseGuideStage extends ConstraintLayout {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f24211r = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public ViewPager2 viewPager2;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ImageView exitButton;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public AbstractC1202a pageIndicator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long loopIntervalTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int indicatorMarginTop;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int indicatorMarginBottom;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean showExitButton;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int exitButtonWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int exitButtonHeight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public int indicatorHeight;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public Drawable exitDrawable;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public a imageViewAttributes;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public l<? super View, s> exitClickListener;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    public float cornerRadius;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public boolean isLoopScroll;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public int drawableRepeatCount;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public String exitContentDirection;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lmicamx/compat/ui/widget/guide/BaseGuideStage$GuideOnPageChangeCallback;", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class GuideOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        @SuppressLint({"SwitchIntDef"})
        public final void onPageScrollStateChanged(int i10) {
            super.onPageScrollStateChanged(i10);
            if (i10 == 1) {
                throw null;
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageSelected(int i10) {
            int i11 = BaseGuideStage.f24211r;
            throw null;
        }
    }

    /* JADX INFO: renamed from: micamx.compat.ui.widget.guide.BaseGuideStage$setAdapter$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"micamx/compat/ui/widget/guide/BaseGuideStage$setAdapter$3", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass3 extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            int i10 = BaseGuideStage.f24211r;
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            int i12 = BaseGuideStage.f24211r;
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            int i12 = BaseGuideStage.f24211r;
            throw null;
        }
    }

    private final int getItemCount() {
        RecyclerView.Adapter adapter = getViewPager2().getAdapter();
        GuidePageAdapter guidePageAdapter = adapter instanceof GuidePageAdapter ? (GuidePageAdapter) adapter : null;
        if (guidePageAdapter == null) {
            return 0;
        }
        guidePageAdapter.getItemCount();
        return Integer.MAX_VALUE;
    }

    private final int getRealItemCount() {
        RecyclerView.Adapter adapter = getViewPager2().getAdapter();
        if ((adapter instanceof GuidePageAdapter ? (GuidePageAdapter) adapter : null) == null) {
            return 0;
        }
        throw null;
    }

    public abstract void b();

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final int getDrawableRepeatCount() {
        return this.drawableRepeatCount;
    }

    public final ImageView getExitButton() {
        return this.exitButton;
    }

    public final int getExitButtonHeight() {
        return this.exitButtonHeight;
    }

    public final int getExitButtonWidth() {
        return this.exitButtonWidth;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: lf.l<? super android.view.View, We.s>, lf.l<android.view.View, We.s> */
    public final l<View, s> getExitClickListener() {
        return this.exitClickListener;
    }

    public final String getExitContentDirection() {
        return this.exitContentDirection;
    }

    public final Drawable getExitDrawable() {
        return this.exitDrawable;
    }

    public final a getImageViewAttributes() {
        return this.imageViewAttributes;
    }

    public final int getIndicatorHeight() {
        return this.indicatorHeight;
    }

    public final int getIndicatorMarginBottom() {
        return this.indicatorMarginBottom;
    }

    public final int getIndicatorMarginTop() {
        return this.indicatorMarginTop;
    }

    public final long getLoopIntervalTime() {
        return this.loopIntervalTime;
    }

    public final AbstractC1202a getPageIndicator() {
        return this.pageIndicator;
    }

    public final boolean getShowExitButton() {
        return this.showExitButton;
    }

    public final ViewPager2 getViewPager2() {
        ViewPager2 viewPager2 = this.viewPager2;
        if (viewPager2 != null) {
            return viewPager2;
        }
        kotlin.jvm.internal.l.n("viewPager2");
        throw null;
    }

    public void setAdapter(GuidePageAdapter adapter) {
        kotlin.jvm.internal.l.f(adapter, "adapter");
        adapter.f24210a = this.isLoopScroll;
        getViewPager2().setAdapter(adapter);
        if (this.isLoopScroll) {
            getItemCount();
        }
        getViewPager2();
        throw null;
    }

    public final void setCornerRadius(float f10) {
        this.cornerRadius = f10;
    }

    public final void setDrawableRepeatCount(int i10) {
        this.drawableRepeatCount = i10;
    }

    public final void setExitButton(ImageView imageView) {
        this.exitButton = imageView;
    }

    public final void setExitButtonHeight(int i10) {
        this.exitButtonHeight = i10;
    }

    public final void setExitButtonWidth(int i10) {
        this.exitButtonWidth = i10;
    }

    public final void setExitClickListener(l<? super View, s> lVar) {
        this.exitClickListener = lVar;
    }

    public final void setExitContentDirection(String value) {
        kotlin.jvm.internal.l.f(value, "value");
        this.exitContentDirection = value;
        ImageView imageView = this.exitButton;
        if (imageView == null) {
            return;
        }
        imageView.setContentDescription(value);
    }

    public final void setExitDrawable(Drawable drawable) {
        this.exitDrawable = drawable;
    }

    public final void setImageViewAttributes(a aVar) {
        kotlin.jvm.internal.l.f(aVar, "<set-?>");
        this.imageViewAttributes = aVar;
    }

    public void setIndicator(AbstractC1202a indicatorView) {
        kotlin.jvm.internal.l.f(indicatorView, "indicatorView");
        AbstractC1202a abstractC1202a = this.pageIndicator;
        if (abstractC1202a != null) {
            removeView(abstractC1202a);
        }
        indicatorView.setId(d.guide_indicator);
        indicatorView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, this.indicatorHeight));
        indicatorView.setCount(getRealItemCount());
        this.pageIndicator = indicatorView;
        addView(indicatorView);
        b();
    }

    public final void setIndicatorHeight(int i10) {
        this.indicatorHeight = i10;
    }

    public final void setIndicatorMarginBottom(int i10) {
        this.indicatorMarginBottom = i10;
    }

    public final void setIndicatorMarginTop(int i10) {
        this.indicatorMarginTop = i10;
    }

    public final void setLoopIntervalTime(long j10) {
        this.loopIntervalTime = j10;
    }

    public final void setLoopScroll(boolean z4) {
        this.isLoopScroll = z4;
    }

    public final void setPageIndicator(AbstractC1202a abstractC1202a) {
        this.pageIndicator = abstractC1202a;
    }

    public final void setShowExitButton(boolean z4) {
        this.showExitButton = z4;
    }

    public final void setViewPager2(ViewPager2 viewPager2) {
        kotlin.jvm.internal.l.f(viewPager2, "<set-?>");
        this.viewPager2 = viewPager2;
    }
}
