package com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget;

import Xb.I;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import cc.C1439d;
import com.android.camera.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.b.e;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import s0.C3294f;
import zd.d;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001WB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020%012\u0006\u00102\u001a\u00020\u0007J\u000e\u00103\u001a\u00020/2\u0006\u00104\u001a\u00020(J\u0006\u00105\u001a\u00020\u0007J\b\u00106\u001a\u00020/H\u0002J\u0018\u00107\u001a\u00020/2\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0007H\u0014J0\u0010:\u001a\u00020/2\u0006\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0007H\u0014J\u0010\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020BH\u0016J\u0010\u0010C\u001a\u00020\"2\u0006\u0010A\u001a\u00020BH\u0016J\u0010\u0010D\u001a\u00020/2\u0006\u0010A\u001a\u00020BH\u0002J\u0018\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u0007H\u0002J\u0018\u0010H\u001a\u00020/2\u0006\u0010I\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0007H\u0002J\u0010\u0010K\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u0007H\u0002J\u0018\u0010M\u001a\u00020/2\u0006\u0010N\u001a\u00020\u00172\u0006\u0010O\u001a\u00020\u0017H\u0002J\b\u0010P\u001a\u00020/H\u0016J\b\u0010Q\u001a\u00020/H\u0002J\u0010\u0010R\u001a\u00020/2\u0006\u0010S\u001a\u00020\u0007H\u0002J\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\u0007012\u0006\u0010U\u001a\u00020VH\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u0012\u0012\u0004\u0012\u00020%0$j\b\u0012\u0004\u0012\u00020%`&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006X"}, d2 = {"Lcom/xiaomi/mimoji/mimojifu2/faceunity/editor/widget/CustomCategoryLinearLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mSelectedTextColor", "mUnselectedTextColor", "mTextSize", "mItemPadding", "mOnLayoutCount", "mAimIndex", "mCurrentIndex", "mScroller", "Landroid/widget/Scroller;", "mScrollDuration", "mScrollMaxRange", "mScrollMinRange", "mDownX", "", "mDownY", "mEventX", "mEventY", "mVelocityTracker", "Landroid/view/VelocityTracker;", "maxFlingVelocity", "minFlingVelocity", "mTouchSlop", "mPointerId", "isMoving", "", "mMinorCategories", "Ljava/util/ArrayList;", "Lcom/xiaomi/mimoji/mimojifu2/faceunity/editor/bean/MinorCategoryBean;", "Lkotlin/collections/ArrayList;", "mCustomCategoryListener", "Lcom/xiaomi/mimoji/mimojifu2/faceunity/editor/widget/CustomCategoryLinearLayout$CustomCategoryListener;", "mIsRTL", "isNeedShake", "()Z", "setNeedShake", "(Z)V", "bindData", "", "minorCategories", "", "selectedPosition", "bindListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "getCurrentIndex", "refreshView", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", e.f19985a, "t", "r", "b", "onInterceptTouchEvent", "event", "Landroid/view/MotionEvent;", "onTouchEvent", "solvePointerUp", "moveToItemCenter", "index", "scrollDuration", "moveBy", "deltaX", "deltaY", "calculateCurrentPosition", "finalX", "completeMove", "velocityX", "velocityY", "computeScroll", "ifNeedScrollBack", "updateTextViewSelectedPosition", "position", "getMargins", al.f19795ah, "Landroid/view/View;", "CustomCategoryListener", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CustomCategoryLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19486a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19487c;
    public final int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Scroller f19490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f19491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19493k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f19494l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public VelocityTracker f19495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f19496n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f19497o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19498p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f19499q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList<d> f19500r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public FragmentFu2Edit.a f19501s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f19502t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f19503u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomCategoryLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        l.f(context, "context");
        this.b = Color.parseColor("#FFFFFF");
        this.f19487c = getResources().getDimensionPixelSize(R.dimen.bq_);
        this.d = getResources().getDimensionPixelSize(R.dimen.bqg);
        this.f19488f = -1;
        this.f19489g = -1;
        this.f19491i = 200;
        this.f19500r = new ArrayList<>();
        this.f19503u = true;
        this.f19502t = I.b(context);
        this.f19490h = new Scroller(context);
        setOrientation(0);
        this.f19496n = ViewConfiguration.get(getContext()).getScaledMaximumFlingVelocity();
        ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.f19497o = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f19486a = getResources().getColor(R.color.mimoji_edit_type_text_selected);
    }

    public static ArrayList b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        l.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(layoutParams2.getMarginStart()));
        arrayList.add(Integer.valueOf(layoutParams2.topMargin));
        arrayList.add(Integer.valueOf(layoutParams2.getMarginEnd()));
        arrayList.add(Integer.valueOf(layoutParams2.bottomMargin));
        return arrayList;
    }

    public final int a(int i10) {
        int measuredWidth = (getMeasuredWidth() / 2) + i10;
        int i11 = 0;
        if (!this.f19502t) {
            while (i11 < getChildCount()) {
                if (getChildAt(i11).getWidth() + getChildAt(i11).getLeft() >= measuredWidth) {
                    break;
                }
                i11++;
            }
        } else {
            while (i11 < getChildCount() && getChildAt(i11).getRight() - getChildAt(i11).getWidth() > measuredWidth) {
                i11++;
            }
        }
        return i11;
    }

    public final void c(int i10, int i11) throws JSONException {
        int measuredWidth;
        if (i10 < 0) {
            return;
        }
        View childAt = getChildAt(0);
        View childAt2 = getChildAt(i10);
        d(i10);
        boolean z4 = this.f19502t;
        Scroller scroller = this.f19490h;
        if (z4) {
            int right = childAt.getRight();
            l.c(scroller);
            measuredWidth = (scroller.getFinalX() + right) - childAt2.getRight();
        } else {
            int measuredWidth2 = (childAt2.getMeasuredWidth() / 2) + childAt2.getLeft();
            l.c(scroller);
            measuredWidth = measuredWidth2 - ((childAt.getMeasuredWidth() / 2) + (childAt.getLeft() + scroller.getFinalX()));
        }
        if (measuredWidth != 0) {
            l.c(scroller);
            scroller.startScroll(scroller.getFinalX(), 0, z4 ? -measuredWidth : measuredWidth, 0, i11);
            invalidate();
        } else {
            FragmentFu2Edit.a aVar = this.f19501s;
            if (aVar != null) {
                d dVar = this.f19500r.get(i10);
                l.e(dVar, "get(...)");
                aVar.a(i10, dVar);
            }
        }
    }

    @Override // android.view.View
    public final void computeScroll() throws JSONException {
        int i10;
        Scroller scroller = this.f19490h;
        l.c(scroller);
        if (scroller.computeScrollOffset()) {
            scrollTo(scroller.getCurrX(), 0);
            int iA = a(scroller.getCurrX());
            if (iA != this.f19489g) {
                if (this.f19503u) {
                    C1439d.f().a();
                }
                d(iA);
            }
            postInvalidate();
            return;
        }
        if (this.f19499q) {
            return;
        }
        int scrollX = getScrollX();
        int i11 = this.f19492j;
        int i12 = this.f19493k;
        if (scrollX > i11) {
            scroller.startScroll(scrollX, 0, i11 - scrollX, 0);
            invalidate();
            return;
        }
        if (scrollX < i12) {
            scroller.startScroll(scrollX, 0, i12 - scrollX, 0);
            invalidate();
            return;
        }
        FragmentFu2Edit.a aVar = this.f19501s;
        if (aVar == null || (i10 = this.f19489g) < 0) {
            return;
        }
        d dVar = this.f19500r.get(i10);
        l.e(dVar, "get(...)");
        aVar.a(i10, dVar);
    }

    public final void d(int i10) {
        int i11 = this.f19489g;
        if (i11 == i10) {
            return;
        }
        if (i11 >= 0) {
            View childAt = getChildAt(i11);
            TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
            if (textView != null) {
                textView.setTextColor(this.b);
            }
        }
        if (i10 >= 0) {
            View childAt2 = getChildAt(i10);
            TextView textView2 = childAt2 instanceof TextView ? (TextView) childAt2 : null;
            if (textView2 != null) {
                textView2.setTextColor(this.f19486a);
            }
        }
        this.f19489g = i10;
    }

    /* JADX INFO: renamed from: getCurrentIndex, reason: from getter */
    public final int getF19489g() {
        return this.f19489g;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        l.f(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0 && event.getEdgeFlags() != 0) {
            return false;
        }
        if (actionMasked == 0) {
            Scroller scroller = this.f19490h;
            l.c(scroller);
            boolean z4 = !scroller.isFinished();
            this.f19498p = event.getPointerId(0);
            this.f19494l = event.getX();
            event.getY();
            return z4;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = event.findPointerIndex(this.f19498p);
                float x2 = event.getX(iFindPointerIndex);
                event.getY(iFindPointerIndex);
                boolean z7 = Math.abs(this.f19494l - x2) >= ((float) this.f19497o);
                if (!z7) {
                    return z7;
                }
                this.f19494l = x2;
                return z7;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return false;
                }
                int actionIndex = event.getActionIndex();
                if (this.f19498p != event.getPointerId(actionIndex)) {
                    return false;
                }
                int i10 = actionIndex != 0 ? 0 : 1;
                this.f19498p = event.getPointerId(i10);
                this.f19494l = event.getX(i10);
                event.getY(i10);
                VelocityTracker velocityTracker = this.f19495m;
                if (velocityTracker == null) {
                    return false;
                }
                velocityTracker.clear();
                return false;
            }
        }
        VelocityTracker velocityTracker2 = this.f19495m;
        if (velocityTracker2 != null) {
            velocityTracker2.recycle();
        }
        this.f19495m = null;
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean changed, int l8, int t10, int r10, int b) throws JSONException {
        int iIntValue;
        int measuredWidth;
        if (this.e > 0 || getChildCount() == 0) {
            return;
        }
        this.e++;
        int childCount = getChildCount();
        View childAt = getChildAt(0);
        l.d(childAt, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) childAt;
        View childAt2 = getChildAt(childCount - 1);
        l.d(childAt2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) childAt2;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        l.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        boolean z4 = this.f19502t;
        if (z4) {
            layoutParams2.setMarginEnd((getWidth() - textView.getMeasuredWidth()) / 2);
        } else {
            layoutParams2.setMarginStart((getWidth() - textView.getMeasuredWidth()) / 2);
        }
        textView.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
        l.d(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        if (z4) {
            layoutParams4.setMarginStart((getWidth() - textView2.getMeasuredWidth()) / 2);
        } else {
            layoutParams4.setMarginEnd((getWidth() - textView2.getMeasuredWidth()) / 2);
        }
        textView2.setLayoutParams(layoutParams4);
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt3 = getChildAt(i10);
            if (z4) {
                if (i10 == 0) {
                    int i11 = C3294f.f28101g;
                    l.c(childAt3);
                    measuredWidth = i11 - ((Number) b(childAt3).get(2)).intValue();
                } else {
                    View childAt4 = getChildAt(i10 - 1);
                    int left = childAt4.getLeft() - ((Number) b(childAt4).get(0)).intValue();
                    l.c(childAt3);
                    measuredWidth = left - ((Number) b(childAt3).get(2)).intValue();
                }
                iIntValue = measuredWidth - childAt3.getMeasuredWidth();
            } else {
                if (i10 == 0) {
                    l.c(childAt3);
                    iIntValue = ((Number) b(childAt3).get(0)).intValue();
                } else {
                    View childAt5 = getChildAt(i10 - 1);
                    int iIntValue2 = ((Number) b(childAt5).get(2)).intValue() + childAt5.getRight();
                    l.c(childAt3);
                    iIntValue = ((Number) b(childAt3).get(0)).intValue() + iIntValue2;
                }
                measuredWidth = childAt3.getMeasuredWidth() + iIntValue;
            }
            childAt3.layout(iIntValue, (getHeight() - childAt3.getMeasuredHeight()) / 2, measuredWidth, (childAt3.getMeasuredHeight() + getHeight()) / 2);
        }
        if (z4) {
            this.f19493k = textView2.getLeft() - ((Number) b(textView2).get(0)).intValue();
        } else {
            this.f19492j = (((Number) b(textView2).get(2)).intValue() + textView2.getRight()) - getMeasuredWidth();
        }
        c(this.f19488f, 0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        measureChildren(widthMeasureSpec, heightMeasureSpec);
        int i10 = 0;
        if (getChildCount() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            int childCount = getChildCount();
            int measuredWidth = 0;
            int iMax = 0;
            while (i10 < childCount) {
                View childAt = getChildAt(i10);
                measuredWidth += childAt.getMeasuredWidth();
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                i10++;
            }
            setMeasuredDimension(measuredWidth, iMax);
            return;
        }
        if (mode == Integer.MIN_VALUE) {
            int childCount2 = getChildCount();
            int measuredWidth2 = 0;
            while (i10 < childCount2) {
                measuredWidth2 += getChildAt(i10).getMeasuredWidth();
                i10++;
            }
            setMeasuredDimension(measuredWidth2, size2);
            return;
        }
        if (mode2 != Integer.MIN_VALUE) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount3 = getChildCount();
        int iMax2 = 0;
        while (i10 < childCount3) {
            iMax2 = Math.max(iMax2, getChildAt(i10).getMeasuredHeight());
            i10++;
        }
        setMeasuredDimension(size, iMax2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        l.f(event, "event");
        int actionMasked = event.getActionMasked();
        if (this.f19495m == null) {
            this.f19495m = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f19495m;
        if (velocityTracker != null) {
            velocityTracker.addMovement(event);
        }
        Scroller scroller = this.f19490h;
        if (actionMasked == 0) {
            this.f19499q = false;
            this.f19498p = event.getPointerId(0);
            this.f19494l = event.getX();
            event.getY();
            l.c(scroller);
            if (!scroller.isFinished()) {
                scroller.abortAnimation();
            }
        } else if (actionMasked == 1) {
            this.f19499q = false;
            VelocityTracker velocityTracker2 = this.f19495m;
            if (velocityTracker2 != null) {
                velocityTracker2.computeCurrentVelocity(1000, this.f19496n);
                float xVelocity = velocityTracker2.getXVelocity(this.f19498p);
                velocityTracker2.getYVelocity(this.f19498p);
                float f10 = -xVelocity;
                int scrollX = getScrollX();
                int i10 = this.f19492j;
                int i11 = this.f19493k;
                if (scrollX >= i10) {
                    l.c(scroller);
                    scroller.startScroll(scrollX, 0, i10 - scrollX, 0);
                    invalidate();
                } else if (scrollX <= i11) {
                    l.c(scroller);
                    scroller.startScroll(scrollX, 0, i11 - scrollX, 0);
                    invalidate();
                } else {
                    l.c(scroller);
                    scroller.fling(scrollX, 0, (int) (f10 * 1.0f), 0, i11, i10, 0, 0);
                    invalidate();
                }
                velocityTracker2.recycle();
            }
            this.f19495m = null;
        } else if (actionMasked == 2) {
            this.f19499q = true;
            int iFindPointerIndex = event.findPointerIndex(this.f19498p);
            float x2 = event.getX(iFindPointerIndex);
            event.getY(iFindPointerIndex);
            int i12 = (int) (this.f19494l - x2);
            int scrollX2 = getScrollX();
            boolean z4 = this.f19502t;
            int i13 = z4 ? this.f19493k : 0;
            int i14 = z4 ? 0 : this.f19492j;
            int i15 = scrollX2 + i12;
            if (i15 <= i13) {
                scrollTo(i13, 0);
            } else if (i15 >= i14) {
                scrollTo(i14, 0);
            } else {
                scrollBy(i12, 0);
            }
            int iA = a(getScrollX());
            if (iA != this.f19489g) {
                if (this.f19503u) {
                    C1439d.f().a();
                }
                d(iA);
            }
            this.f19494l = x2;
        } else if (actionMasked == 3) {
            this.f19499q = false;
        } else if (actionMasked == 6) {
            this.f19499q = false;
            int actionIndex = event.getActionIndex();
            if (this.f19498p == event.getPointerId(actionIndex)) {
                int i16 = actionIndex == 0 ? 1 : 0;
                this.f19498p = event.getPointerId(i16);
                this.f19494l = event.getX(i16);
                event.getY(i16);
                VelocityTracker velocityTracker3 = this.f19495m;
                if (velocityTracker3 != null) {
                    velocityTracker3.clear();
                }
            }
        }
        return true;
    }

    public final void setNeedShake(boolean z4) {
        this.f19503u = z4;
    }
}
