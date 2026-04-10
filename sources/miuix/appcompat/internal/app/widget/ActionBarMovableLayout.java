package miuix.appcompat.internal.app.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import ki.C2852a;
import miuix.appcompat.app.ActionBar;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class ActionBarMovableLayout extends ActionBarOverlayLayout {

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public View f24906Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public final ki.d f24907R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f24908S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public boolean f24909T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public float f24910U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public float f24911V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f24912W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final int f24913X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final int f24914Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public final int f24915Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f24916a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f24917b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public int f24918c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f24919d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int f24920e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f24921f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f24922g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f24923h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public VelocityTracker f24924i1;

    public ActionBarMovableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24916a1 = -1;
        this.f24918c1 = -1;
        this.f24920e1 = 8;
        this.f24922g1 = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.ActionBarMovableLayout, C3113a.c.actionBarMovableLayoutStyle, 0);
        this.f24917b1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.ActionBarMovableLayout_overScrollRange, 0);
        this.f24916a1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.ActionBarMovableLayout_scrollRange, -1);
        this.f24918c1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.ActionBarMovableLayout_scrollStart, -1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f24913X0 = viewConfiguration.getScaledTouchSlop();
        this.f24907R0 = new ki.d(context, null);
        this.f24914Y0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f24915Z0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setOverScrollMode(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void computeScroll() {
        ki.d dVar = this.f24907R0;
        if (!dVar.a()) {
            if (this.f24923h1) {
                s();
                this.f24923h1 = false;
                return;
            }
            return;
        }
        int i10 = this.f24912W0;
        int i11 = (int) dVar.f23394c.b;
        if (i10 != i11) {
            overScrollBy(0, i11 - i10, 0, this.f24912W0, 0, getScrollRange(), 0, getOverScrollDistance(), true);
        }
        C2852a.a(this);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        return getScrollRange();
    }

    public int getOverScrollDistance() {
        return this.f24917b1;
    }

    public int getScrollRange() {
        return this.f24916a1;
    }

    public int getScrollStart() {
        return this.f24919d1;
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        if (view != this.f24946c) {
            super.measureChildWithMargins(view, i10, i11, i12, i13);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f24943a.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, ((((this.f24943a.getMeasuredHeight() + ((getPaddingBottom() + getPaddingTop()) + marginLayoutParams.bottomMargin)) + marginLayoutParams2.topMargin) - getScrollRange()) - getOverScrollDistance()) - this.f24919d1, marginLayoutParams.height));
    }

    public final void o(float f10) {
        float height = (((-this.f24917b1) + f10) - this.f24916a1) - this.f24919d1;
        View tabContainer = this.b.getTabContainer();
        this.f24906Q0 = tabContainer;
        if (tabContainer != null && tabContainer.getVisibility() == 0) {
            height -= this.f24906Q0.getHeight();
        }
        this.f24946c.setTranslationY(height);
        View tabContainer2 = this.b.getTabContainer();
        this.f24906Q0 = tabContainer2;
        if (tabContainer2 != null) {
            tabContainer2.setTranslationY(height);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View contentMask = getContentMask();
        if (contentMask != null && contentMask.getVisibility() == 0) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 2 && this.f24909T0) {
            return true;
        }
        int i10 = action & 255;
        if (i10 == 0) {
            this.f24910U0 = motionEvent.getY();
            this.f24911V0 = motionEvent.getX();
            this.f24908S0 = motionEvent.getPointerId(0);
            VelocityTracker velocityTracker = this.f24924i1;
            if (velocityTracker == null) {
                this.f24924i1 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.f24924i1.addMovement(motionEvent);
            ki.d dVar = this.f24907R0;
            ki.b bVar = dVar.b;
            dVar.f23394c.f23400g = true;
            bVar.f23400g = true;
        } else if (i10 == 1) {
            this.f24909T0 = false;
            this.f24908S0 = -1;
            VelocityTracker velocityTracker2 = this.f24924i1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f24924i1 = null;
            }
        } else if (i10 != 2) {
            if (i10 != 3) {
                if (i10 == 6) {
                    q(motionEvent);
                }
            }
        } else if (r(motionEvent)) {
            this.f24909T0 = true;
            if (this.f24924i1 == null) {
                this.f24924i1 = VelocityTracker.obtain();
            }
            this.f24924i1.addMovement(motionEvent);
        }
        return this.f24909T0;
    }

    @Override // miuix.appcompat.internal.app.widget.ActionBarOverlayLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        boolean z7;
        int visibility;
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.f24921f1) {
            View tabContainer = this.b.getTabContainer();
            this.f24906Q0 = tabContainer;
            if (tabContainer == null || (visibility = tabContainer.getVisibility()) == this.f24920e1) {
                z7 = false;
            } else {
                this.f24920e1 = visibility;
                z7 = true;
            }
        } else {
            z7 = true;
        }
        if (!this.f24921f1) {
            if (this.f24918c1 < 0) {
                this.f24918c1 = this.f24916a1;
            }
            this.f24912W0 = this.f24918c1;
            this.f24921f1 = true;
        }
        if (z7) {
            o(this.f24912W0);
        }
    }

    @Override // android.view.View
    public final void onOverScrolled(int i10, int i11, boolean z4, boolean z7) {
        o(i11);
        this.f24912W0 = i11;
        if (i11 == 0 && z7) {
            VelocityTracker velocityTracker = this.f24924i1;
            velocityTracker.computeCurrentVelocity(1000, this.f24915Z0);
            Math.abs((int) velocityTracker.getYVelocity(this.f24908S0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
    @Override // miuix.appcompat.internal.app.widget.ActionBarOverlayLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f24924i1 == null) {
            this.f24924i1 = VelocityTracker.obtain();
        }
        this.f24924i1.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f24910U0 = motionEvent.getY();
            this.f24908S0 = motionEvent.getPointerId(0);
        } else if (action == 1) {
            if (this.f24909T0) {
                this.f24909T0 = false;
                this.f24908S0 = -1;
                VelocityTracker velocityTracker = this.f24924i1;
                velocityTracker.computeCurrentVelocity(1000, this.f24915Z0);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f24908S0);
                if (Math.abs(yVelocity) > this.f24914Y0) {
                    int overScrollDistance = getOverScrollDistance();
                    this.f24907R0.b(0, this.f24912W0, 0, yVelocity, 0, 0, 0, getScrollRange(), 0, overScrollDistance);
                    this.f24923h1 = true;
                    postInvalidate();
                } else {
                    if (this.f24907R0.d(0, this.f24912W0, 0, 0, 0, getScrollRange())) {
                        invalidate();
                    } else {
                        s();
                    }
                }
            }
        } else if (action != 2) {
            if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.f24910U0 = (int) motionEvent.getY(actionIndex);
                    this.f24908S0 = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    q(motionEvent);
                    this.f24910U0 = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f24908S0));
                }
            }
        } else if (this.f24909T0) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f24908S0);
            if (iFindPointerIndex == -1) {
                return false;
            }
            float y10 = motionEvent.getY(iFindPointerIndex);
            boolean zOverScrollBy = overScrollBy(0, (int) (y10 - this.f24910U0), 0, this.f24912W0, 0, getScrollRange(), 0, getOverScrollDistance(), true);
            this.f24910U0 = y10;
            if (zOverScrollBy) {
                if (this.f24912W0 == 0) {
                    this.f24909T0 = false;
                    this.f24908S0 = -1;
                    motionEvent.setAction(0);
                    dispatchTouchEvent(motionEvent);
                }
                this.f24924i1.clear();
            }
        } else if (r(motionEvent)) {
            this.f24909T0 = true;
            if (this.f24924i1 == null) {
                this.f24924i1 = VelocityTracker.obtain();
            }
            this.f24924i1.addMovement(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z4) {
        int overScrollMode = getOverScrollMode();
        boolean z7 = true;
        int i18 = i13 + i11;
        if (!(overScrollMode == 0 || (overScrollMode == 1 && (getScrollRange() > 0)))) {
            i17 = 0;
        }
        int i19 = i17 + i15;
        if (i18 > i19) {
            i18 = i19;
        } else if (i18 < 0) {
            i18 = 0;
        } else {
            z7 = false;
        }
        onOverScrolled(0, i18, false, z7);
        return z7;
    }

    public final boolean p(int i10, View view, int i11) {
        if (view == null) {
            return false;
        }
        int y10 = (int) view.getY();
        int x2 = (int) view.getX();
        int y11 = (int) (view.getY() + view.getHeight());
        int x6 = (int) (view.getX() + view.getWidth());
        if (view == this.f24906Q0) {
            int top = this.b.getTop();
            y10 += top;
            y11 += top;
        }
        return i11 >= y10 && i11 < y11 && i10 >= x2 && i10 < x6;
    }

    public final void q(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.f24908S0) {
            int i10 = action == 0 ? 1 : 0;
            this.f24910U0 = (int) motionEvent.getY(i10);
            this.f24908S0 = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f24924i1;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean r(MotionEvent motionEvent) {
        int i10 = this.f24908S0;
        boolean z4 = false;
        if (i10 == -1) {
            return false;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex == -1) {
            Log.w("ActionBarMovableLayout", "invalid pointer index");
            return false;
        }
        float x2 = motionEvent.getX(iFindPointerIndex);
        float y10 = motionEvent.getY(iFindPointerIndex);
        int i11 = (int) (y10 - this.f24910U0);
        int iAbs = Math.abs(i11);
        int iAbs2 = (int) Math.abs(x2 - this.f24911V0);
        int i12 = (int) x2;
        int i13 = (int) y10;
        boolean zP = p(i12, this.f24946c, i13);
        boolean zP2 = p(i12, this.f24906Q0, i13);
        if ((zP || zP2) && iAbs > this.f24913X0 && iAbs > iAbs2) {
            if (this.f24912W0 == 0) {
                if (i11 >= 0) {
                }
            } else if (i11 > 0) {
                getOverScrollDistance();
            }
            z4 = true;
        }
        if (z4) {
            this.f24910U0 = y10;
            this.f24911V0 = x2;
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        return z4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
    }

    public final void s() {
        if (this.f24922g1) {
            int scrollRange = getScrollRange();
            int i10 = this.f24912W0;
            int i11 = i10 > scrollRange / 2 ? scrollRange - i10 : -i10;
            ki.d dVar = this.f24907R0;
            dVar.f23393a = 0;
            ki.b bVar = dVar.b;
            bVar.f23400g = false;
            double d = 0;
            bVar.f23397a = d;
            bVar.b = d;
            bVar.f23398c = d;
            bVar.e = Ui.a.a();
            bVar.f23399f = 800;
            ki.b bVar2 = dVar.f23394c;
            bVar2.f23400g = false;
            double d10 = i10;
            bVar2.f23397a = d10;
            bVar2.b = d10;
            bVar2.f23398c = i10 + i11;
            bVar2.e = Ui.a.a();
            bVar2.f23399f = 800;
            C2852a.a(this);
        }
    }

    public void setInitialMotionY(int i10) {
        this.f24918c1 = i10;
    }

    public void setMotionY(int i10) {
        this.f24912W0 = i10;
        o(i10);
    }

    public void setOnScrollListener(ActionBar.b bVar) {
    }

    public void setOverScrollDistance(int i10) {
        this.f24917b1 = i10;
    }

    public void setScrollRange(int i10) {
        this.f24916a1 = i10;
    }

    public void setScrollStart(int i10) {
        this.f24919d1 = i10;
    }

    public void setSpringBackEnabled(boolean z4) {
        this.f24922g1 = z4;
    }
}
