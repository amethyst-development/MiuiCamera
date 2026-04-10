package miuix.core.widget;

import A.C0542c0;
import Kh.c;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import java.util.ArrayList;
import ki.C2852a;
import ki.d;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes6.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView, Kh.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final a f25631d0 = new a();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int[] f25632e0 = {R.attr.fillViewport};

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final NestedScrollingChildHelper f25633V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f25634W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25635a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f25636a0;
    public long b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f25637b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f25638c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Ti.a f25639c0;
    public final d d;
    public EdgeEffect e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EdgeEffect f25640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f25644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f25646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f25647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25648n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f25649o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f25650p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f25651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25652r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f25653s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f25654t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25655u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25656w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SavedState f25657x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final NestedScrollingParentHelper f25658y;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25659a;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f25659a = parcel.readInt();
                return savedState;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return C0542c0.k(sb2, "}", this.f25659a);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f25659a);
        }
    }

    public static class a extends AccessibilityDelegateCompat {
        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AccessibilityRecordCompat.setMaxScrollX(accessibilityEvent, nestedScrollView.getScrollX());
            AccessibilityRecordCompat.setMaxScrollY(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityNodeInfoCompat.setClassName(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            accessibilityNodeInfoCompat.setScrollable(true);
            if (nestedScrollView.getScrollY() > 0) {
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            if (i10 != 4096) {
                if (i10 == 8192 || i10 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.n(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                    return true;
                }
                if (i10 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.n(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
            return true;
        }
    }

    public interface b {
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f25638c = new Rect();
        this.f25642h = true;
        this.f25643i = false;
        this.f25644j = null;
        this.f25645k = false;
        this.f25648n = true;
        this.f25652r = -1;
        this.f25653s = new int[2];
        this.f25654t = new int[2];
        this.f25637b0 = true;
        this.d = new d(getContext(), null);
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f25649o = viewConfiguration.getScaledTouchSlop();
        this.f25650p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f25651q = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f25632e0, 0, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f25658y = new NestedScrollingParentHelper(this);
        this.f25633V = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.setAccessibilityDelegate(this, f25631d0);
    }

    public static boolean g(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && g((View) parent, nestedScrollView);
    }

    private Ti.a getHapticFeedbackCompat() {
        if (this.f25639c0 == null) {
            this.f25639c0 = new Ti.a(getContext());
        }
        return this.f25639c0;
    }

    private float getVerticalScrollFactorCompat() {
        if (this.f25634W == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f25634W = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f25634W;
    }

    public final boolean a(int i10) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !h(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            c(maxScrollAmount);
        } else {
            Rect rect = this.f25638c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            c(b(rect));
            viewFindNextFocus.requestFocus(i10);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || h(viewFindFocus, 0, getHeight())) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public final int b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i11, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        }
        if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    public final void c(int i10) {
        if (i10 != 0) {
            if (this.f25648n) {
                n(0, i10, false);
            } else {
                scrollBy(0, i10);
            }
        }
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.d.c()) {
            return;
        }
        this.d.a();
        int i10 = (int) this.d.f23394c.b;
        int i11 = i10 - this.f25656w;
        this.f25656w = i10;
        int[] iArr = this.f25654t;
        iArr[1] = 0;
        ViewParent parent = getParent();
        View viewFindViewById = getRootView().findViewById(R.id.content);
        while (true) {
            if (parent != null) {
                if (!(parent instanceof c)) {
                    if ((parent instanceof ViewGroup) && parent == viewFindViewById) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                } else {
                    d dVar = this.d;
                    ((c) parent).i((float) dVar.b.d, (float) dVar.f23394c.d);
                    break;
                }
            } else {
                break;
            }
        }
        dispatchNestedPreScroll(0, i11, this.f25654t, null, 1);
        int i12 = i11 - iArr[1];
        int scrollRange = getScrollRange();
        if (i12 != 0) {
            int scrollY = getScrollY();
            k(0, i12, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i13 = i12 - scrollY2;
            iArr[1] = 0;
            dispatchNestedScroll(0, scrollY2, 0, i13, this.f25653s, 1, iArr);
            i12 = i13 - iArr[1];
        }
        if (i12 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                d();
                if (i12 < 0) {
                    if (this.e.isFinished()) {
                        EdgeEffect edgeEffect = this.e;
                        d dVar2 = this.d;
                        edgeEffect.onAbsorb((int) Math.hypot(dVar2.b.d, dVar2.f23394c.d));
                    }
                } else if (this.f25640f.isFinished()) {
                    EdgeEffect edgeEffect2 = this.f25640f;
                    d dVar3 = this.d;
                    edgeEffect2.onAbsorb((int) Math.hypot(dVar3.b.d, dVar3.f23394c.d));
                }
            }
            d dVar4 = this.d;
            dVar4.b.f();
            dVar4.f23394c.f();
            stopNestedScroll(1);
        }
        if (!this.d.c()) {
            C2852a.a(this);
            return;
        }
        stopNestedScroll(1);
        if (this.f25636a0 || !this.f25637b0) {
            return;
        }
        if (HapticCompat.f26590a.equals("2.0")) {
            getHapticFeedbackCompat().a(201);
        } else {
            HapticCompat.performHapticFeedback(this, g.f26616q);
        }
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public final void d() {
        if (getOverScrollMode() == 2) {
            this.e = null;
            this.f25640f = null;
        } else if (this.e == null) {
            Context context = getContext();
            this.e = new EdgeEffect(context);
            this.f25640f = new EdgeEffect(context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zA;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        Rect rect = this.f25638c;
        rect.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        zA = !keyEvent.isAltPressed() ? a(33) : f(33);
                    } else if (keyCode != 20) {
                        if (keyCode == 62) {
                            int i10 = keyEvent.isShiftPressed() ? 33 : 130;
                            boolean z4 = i10 == 130;
                            int height = getHeight();
                            if (z4) {
                                rect.top = getScrollY() + height;
                                int childCount = getChildCount();
                                if (childCount > 0) {
                                    View childAt2 = getChildAt(childCount - 1);
                                    int paddingBottom = getPaddingBottom() + childAt2.getBottom() + ((FrameLayout.LayoutParams) childAt2.getLayoutParams()).bottomMargin;
                                    if (rect.top + height > paddingBottom) {
                                        rect.top = paddingBottom - height;
                                    }
                                }
                            } else {
                                int scrollY = getScrollY() - height;
                                rect.top = scrollY;
                                if (scrollY < 0) {
                                    rect.top = 0;
                                }
                            }
                            int i11 = rect.top;
                            int i12 = height + i11;
                            rect.bottom = i12;
                            l(i10, i11, i12);
                        }
                        zA = false;
                    } else {
                        zA = !keyEvent.isAltPressed() ? a(130) : f(130);
                    }
                } else {
                    zA = false;
                }
            } else if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    zA = true;
                }
            }
        }
        return zA;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedFling(float f10, float f11, boolean z4) {
        return this.f25633V.dispatchNestedFling(f10, f11, z4);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f25633V.dispatchNestedPreFling(f10, f11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f25633V.dispatchNestedPreScroll(i10, i11, iArr, iArr2, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @NonNull int[] iArr2) {
        this.f25633V.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        if (this.e != null) {
            int scrollY = getScrollY();
            int paddingLeft2 = 0;
            if (!this.e.isFinished()) {
                int iSave = canvas.save();
                int width = getWidth();
                int height = getHeight();
                int iMin = Math.min(0, scrollY);
                if (getClipToPadding()) {
                    width -= getPaddingRight() + getPaddingLeft();
                    paddingLeft = getPaddingLeft();
                } else {
                    paddingLeft = 0;
                }
                if (getClipToPadding()) {
                    height -= getPaddingBottom() + getPaddingTop();
                    iMin += getPaddingTop();
                }
                canvas.translate(paddingLeft, iMin);
                this.e.setSize(width, height);
                if (this.e.draw(canvas)) {
                    C2852a.a(this);
                }
                canvas.restoreToCount(iSave);
            }
            if (this.f25640f.isFinished()) {
                return;
            }
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int iMax = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                paddingLeft2 = getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                iMax -= getPaddingBottom();
            }
            canvas.translate(paddingLeft2 - width2, iMax);
            canvas.rotate(180.0f, width2, 0.0f);
            this.f25640f.setSize(width2, height2);
            if (this.f25640f.draw(canvas)) {
                C2852a.a(this);
            }
            canvas.restoreToCount(iSave2);
        }
    }

    public final void e(int i10) {
        if (getChildCount() > 0) {
            this.f25636a0 = !canScrollVertically(i10 > 0 ? 1 : -1);
            this.d.b(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            startNestedScroll(2, 1);
            this.f25656w = getScrollY();
            C2852a.a(this);
        }
    }

    public final boolean f(int i10) {
        int childCount;
        boolean z4 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f25638c;
        rect.top = 0;
        rect.bottom = height;
        if (z4 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return l(i10, rect.top, rect.bottom);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f25658y.getNestedScrollAxes();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public final boolean h(View view, int i10, int i11) {
        Rect rect = this.f25638c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i10 >= getScrollY() && rect.top - i10 <= getScrollY() + i11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean hasNestedScrollingParent() {
        return this.f25633V.hasNestedScrollingParent(0);
    }

    public final void i(int i10, int i11, @Nullable int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f25633V.dispatchNestedScroll(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return this.f25633V.isNestedScrollingEnabled();
    }

    public final void j(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f25652r) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f25641g = (int) motionEvent.getY(i10);
            this.f25652r = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f25646l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean k(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z4) {
        int i18;
        int i19;
        boolean z7;
        boolean z10;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i20 = i13 + i11;
        if (i12 <= 0 && i12 >= 0) {
            i18 = i12;
            i19 = i15;
            z7 = false;
        } else {
            i19 = i15;
            z7 = true;
            i18 = 0;
        }
        if (i20 > i19) {
            i20 = i19;
            z10 = true;
        } else if (i20 < 0) {
            z10 = true;
            i20 = 0;
        } else {
            z10 = false;
        }
        if (z10 && !this.f25633V.hasNestedScrollingParent(1)) {
            this.d.d(i18, i20, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i18, i20);
        return z7 || z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(int i10, int i11, int i12) {
        boolean z4;
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z7 = i10 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z10 = false;
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = focusables.get(i14);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i11 < bottom && top < i12) {
                boolean z11 = i11 < top && bottom < i12;
                if (view == null) {
                    view = view2;
                    z10 = z11;
                } else {
                    boolean z12 = (z7 && top < view.getTop()) || (!z7 && bottom > view.getBottom());
                    if (z10) {
                        if (z11 && z12) {
                            view = view2;
                        }
                    } else if (z11) {
                        view = view2;
                        z10 = true;
                    } else if (z12) {
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i11 < scrollY || i12 > i13) {
            c(z7 ? i11 - scrollY : i12 - i13);
            z4 = true;
        } else {
            z4 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i10);
        }
        return z4;
    }

    @Override // Kh.a
    public final void m(Rect rect) {
        setClipToPadding(false);
        setPadding(getPaddingLeft(), Math.max(rect.top, this.f25635a), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void n(int i10, int i11, boolean z4) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY;
            d dVar = this.d;
            int scrollX = getScrollX();
            dVar.f23393a = 0;
            ki.b bVar = dVar.b;
            bVar.f23400g = false;
            double d = scrollX;
            bVar.f23397a = d;
            bVar.b = d;
            bVar.f23398c = d;
            bVar.e = Ui.a.a();
            bVar.f23399f = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
            ki.b bVar2 = dVar.f23394c;
            bVar2.f23400g = false;
            double d10 = scrollY;
            bVar2.f23397a = d10;
            bVar2.b = d10;
            bVar2.f23398c = scrollY + iMax;
            bVar2.e = Ui.a.a();
            bVar2.f23399f = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
            if (z4) {
                startNestedScroll(2, 1);
            } else {
                stopNestedScroll(1);
            }
            this.f25656w = getScrollY();
            C2852a.a(this);
        } else {
            if (!this.d.c()) {
                d dVar2 = this.d;
                dVar2.b.f();
                dVar2.f23394c.f();
                stopNestedScroll(1);
            }
            scrollBy(i10, i11);
        }
        this.b = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25643i = false;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f25635a = getPaddingTop();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.f25645k) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i10 = scrollY - verticalScrollFactorCompat;
                if (i10 < 0) {
                    scrollRange = 0;
                } else if (i10 <= scrollRange) {
                    scrollRange = i10;
                }
                if (scrollRange != scrollY) {
                    super.scrollTo(getScrollX(), scrollRange);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.f25645k) {
            return true;
        }
        int i10 = action & 255;
        if (i10 == 0) {
            int y10 = (int) motionEvent.getY();
            int x2 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y10 < childAt.getTop() - scrollY || y10 >= childAt.getBottom() - scrollY || x2 < childAt.getLeft() || x2 >= childAt.getRight()) {
                    this.f25645k = false;
                    VelocityTracker velocityTracker = this.f25646l;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f25646l = null;
                    }
                } else {
                    this.f25641g = y10;
                    this.f25652r = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f25646l;
                    if (velocityTracker2 == null) {
                        this.f25646l = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f25646l.addMovement(motionEvent);
                    this.d.a();
                    this.f25645k = !this.d.c();
                    startNestedScroll(2, 0);
                }
            }
        } else if (i10 == 1) {
            this.f25645k = false;
            this.f25652r = -1;
            VelocityTracker velocityTracker3 = this.f25646l;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f25646l = null;
            }
            if (this.d.d(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                C2852a.a(this);
            }
            stopNestedScroll(0);
        } else if (i10 == 2) {
            int i11 = this.f25652r;
            if (i11 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i11);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                } else {
                    int y11 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y11 - this.f25641g) > this.f25649o && (2 & getNestedScrollAxes()) == 0) {
                        this.f25645k = true;
                        this.f25641g = y11;
                        if (this.f25646l == null) {
                            this.f25646l = VelocityTracker.obtain();
                        }
                        this.f25646l.addMovement(motionEvent);
                        this.f25655u = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i10 != 3) {
            if (i10 == 6) {
                j(motionEvent);
            }
        }
        return this.f25645k;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int measuredHeight;
        super.onLayout(z4, i10, i11, i12, i13);
        int i14 = 0;
        this.f25642h = false;
        View view = this.f25644j;
        if (view != null && g(view, this)) {
            View view2 = this.f25644j;
            Rect rect = this.f25638c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        this.f25644j = null;
        if (!this.f25643i) {
            if (this.f25657x != null) {
                scrollTo(getScrollX(), this.f25657x.f25659a);
                this.f25657x = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i14 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i14 != scrollY) {
                scrollTo(getScrollX(), i14);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f25643i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f25647m && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z4) {
        if (z4) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        e((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return this.f25633V.dispatchNestedPreFling(f10, f11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        dispatchNestedPreScroll(i10, i11, iArr, null, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        i(i13, i14, iArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f25658y.onNestedScrollAccepted(view, view2, i10, i11);
        startNestedScroll(2, i11);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i10, int i11, boolean z4, boolean z7) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i10) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i10);
        if (viewFindNextFocus != null && h(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i10, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f25657x = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f25659a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !g(viewFindFocus, this) || !h(viewFindFocus, 0, i13)) {
            return;
        }
        Rect rect = this.f25638c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        c(b(rect));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(@NonNull View view, int i10) {
        this.f25658y.onStopNestedScroll(view, i10);
        stopNestedScroll(i10);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f25646l == null) {
            this.f25646l = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f25655u = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f25655u);
        if (actionMasked != 0) {
            NestedScrollingChildHelper nestedScrollingChildHelper = this.f25633V;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f25646l;
                velocityTracker.computeCurrentVelocity(1000, this.f25651q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f25652r);
                if (Math.abs(yVelocity) >= this.f25650p) {
                    int i10 = -yVelocity;
                    float f10 = i10;
                    if (!nestedScrollingChildHelper.dispatchNestedPreFling(0.0f, f10)) {
                        dispatchNestedFling(0.0f, f10, true);
                        e(i10);
                    }
                } else if (this.d.d(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    C2852a.a(this);
                }
                this.f25652r = -1;
                this.f25645k = false;
                VelocityTracker velocityTracker2 = this.f25646l;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f25646l = null;
                }
                stopNestedScroll(0);
                EdgeEffect edgeEffect = this.e;
                if (edgeEffect != null) {
                    edgeEffect.onRelease();
                    this.f25640f.onRelease();
                }
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f25652r);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f25652r + " in onTouchEvent");
                } else {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int i11 = this.f25641g - y10;
                    if (!this.f25645k && Math.abs(i11) > this.f25649o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f25645k = true;
                        i11 = i11 > 0 ? i11 - this.f25649o : i11 + this.f25649o;
                    }
                    if (this.f25645k) {
                        boolean zDispatchNestedPreScroll = nestedScrollingChildHelper.dispatchNestedPreScroll(0, i11, this.f25654t, this.f25653s, 0);
                        int[] iArr = this.f25654t;
                        int[] iArr2 = this.f25653s;
                        if (zDispatchNestedPreScroll) {
                            i11 -= iArr[1];
                            this.f25655u += iArr2[1];
                        }
                        int i12 = i11;
                        this.f25641g = y10 - iArr2[1];
                        int scrollY = getScrollY();
                        int scrollRange = getScrollRange();
                        int overScrollMode = getOverScrollMode();
                        boolean z4 = overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0);
                        if (k(0, i12, 0, getScrollY(), 0, scrollRange, 0, 0, true) && !nestedScrollingChildHelper.hasNestedScrollingParent(0)) {
                            this.f25646l.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        iArr[1] = 0;
                        dispatchNestedScroll(0, scrollY2, 0, i12 - scrollY2, this.f25653s, 0, iArr);
                        int i13 = this.f25641g;
                        int i14 = iArr2[1];
                        this.f25641g = i13 - i14;
                        this.f25655u += i14;
                        if (z4) {
                            int i15 = i12 - iArr[1];
                            d();
                            int i16 = scrollY + i15;
                            if (i16 < 0) {
                                EdgeEffectCompat.onPull(this.e, i15 / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!this.f25640f.isFinished()) {
                                    this.f25640f.onRelease();
                                }
                            } else if (i16 > scrollRange) {
                                EdgeEffectCompat.onPull(this.f25640f, i15 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                if (!this.e.isFinished()) {
                                    this.e.onRelease();
                                }
                            }
                            EdgeEffect edgeEffect2 = this.e;
                            if (edgeEffect2 != null && (!edgeEffect2.isFinished() || !this.f25640f.isFinished())) {
                                C2852a.a(this);
                            }
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f25645k && getChildCount() > 0 && this.d.d(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    C2852a.a(this);
                }
                this.f25652r = -1;
                this.f25645k = false;
                VelocityTracker velocityTracker3 = this.f25646l;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f25646l = null;
                }
                stopNestedScroll(0);
                EdgeEffect edgeEffect3 = this.e;
                if (edgeEffect3 != null) {
                    edgeEffect3.onRelease();
                    this.f25640f.onRelease();
                }
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f25641g = (int) motionEvent.getY(actionIndex);
                this.f25652r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                j(motionEvent);
                this.f25641g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f25652r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            boolean zC = this.d.c();
            this.f25645k = !zC;
            if (!zC && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.d.c()) {
                d dVar = this.d;
                dVar.b.f();
                dVar.f23394c.f();
                stopNestedScroll(1);
            }
            this.f25641g = (int) motionEvent.getY();
            this.f25652r = motionEvent.getPointerId(0);
            startNestedScroll(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f25646l;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f25642h) {
            this.f25644j = view2;
        } else {
            Rect rect = this.f25638c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iB = b(rect);
        boolean z7 = iB != 0;
        if (z7) {
            if (z4) {
                scrollBy(0, iB);
            } else {
                n(0, iB, false);
            }
        }
        return z7;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        VelocityTracker velocityTracker;
        if (z4 && (velocityTracker = this.f25646l) != null) {
            velocityTracker.recycle();
            this.f25646l = null;
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f25642h = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i10 < 0) {
                i10 = 0;
            } else if (width + i10 > width2) {
                i10 = width2 - width;
            }
            if (height >= height2 || i11 < 0) {
                i11 = 0;
            } else if (height + i11 > height2) {
                i11 = height2 - height;
            }
            if (i10 == getScrollX() && i11 == getScrollY()) {
                return;
            }
            super.scrollTo(i10, i11);
        }
    }

    public void setFillViewport(boolean z4) {
        if (z4 != this.f25647m) {
            this.f25647m = z4;
            requestLayout();
        }
    }

    public void setMiuixHapticFeedbackEnabled(boolean z4) {
        this.f25637b0 = z4;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z4) {
        this.f25633V.setNestedScrollingEnabled(z4);
    }

    public void setOnScrollChangeListener(@Nullable b bVar) {
    }

    public void setSmoothScrollingEnabled(boolean z4) {
        this.f25648n = z4;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean startNestedScroll(int i10) {
        return this.f25633V.startNestedScroll(i10, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i10) {
        this.f25633V.stopNestedScroll(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return this.f25633V.dispatchNestedPreScroll(i10, i11, iArr, iArr2, i12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return this.f25633V.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i10) {
        return this.f25633V.hasNestedScrollingParent(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        dispatchNestedPreScroll(i10, i11, iArr, null, i12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        i(i13, i14, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i10, int i11) {
        return this.f25633V.startNestedScroll(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        stopNestedScroll(0);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f25633V.dispatchNestedScroll(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13) {
        i(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(@NonNull View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            super.addView(view, i10);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
