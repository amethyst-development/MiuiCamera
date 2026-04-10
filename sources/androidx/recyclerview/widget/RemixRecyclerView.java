package androidx.recyclerview.widget;

import A3.F;
import Kh.c;
import Ti.a;
import android.R;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import ji.C2821a;
import ki.b;
import ki.d;
import miuix.animation.utils.VelocityMonitor;
import miuix.view.HapticCompat;
import miuix.view.g;
import xi.C3645a;

/* JADX INFO: loaded from: classes.dex */
abstract class RemixRecyclerView extends RecyclerView {
    private static final int INVALID_POINTER = -1;
    private static final int MAX_POINTER_COUNT = 5;
    private final int mMaxFlingVelocity;
    private boolean mMouseEvent;
    private long mMouseEventTime;
    private int mScrollPointerId;
    private boolean mSpringEnabled;
    private final VelocityMonitor[] mVelocityMonitor;

    public class ViewFlinger extends RecyclerView.ViewFlinger {
        int mCurrentFlingVelocityX;
        int mCurrentFlingVelocityY;
        int mDragFlingVelocityX;
        int mDragFlingVelocityY;
        private boolean mEatRunOnAnimationRequest;
        private a mHapticFeedbackCompat;
        private boolean mHasReachEdgeBeforeFling;
        boolean mInterimTarget;
        Interpolator mInterpolator;
        private int mLastFlingX;
        private int mLastFlingY;
        d mOverScroller;
        private boolean mReSchedulePostAnimationCallback;

        public ViewFlinger() {
            super();
            Interpolator interpolator = RecyclerView.sQuinticInterpolator;
            this.mInterpolator = interpolator;
            this.mEatRunOnAnimationRequest = false;
            this.mReSchedulePostAnimationCallback = false;
            this.mCurrentFlingVelocityX = 0;
            this.mCurrentFlingVelocityY = 0;
            this.mDragFlingVelocityX = 0;
            this.mDragFlingVelocityY = 0;
            this.mInterimTarget = false;
            this.mOverScroller = new d(RemixRecyclerView.this.getContext(), interpolator);
        }

        private int computeScrollDuration(int i10, int i11, int i12, int i13) {
            int iRound;
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z4 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i13 * i13) + (i12 * i12));
            int iSqrt2 = (int) Math.sqrt((i11 * i11) + (i10 * i10));
            RemixRecyclerView remixRecyclerView = RemixRecyclerView.this;
            int width = z4 ? remixRecyclerView.getWidth() : remixRecyclerView.getHeight();
            int i14 = width / 2;
            float f10 = width;
            float f11 = i14;
            float fDistanceInfluenceForSnapDuration = (distanceInfluenceForSnapDuration(Math.min(1.0f, (iSqrt2 * 1.0f) / f10)) * f11) + f11;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z4) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f10) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        private float distanceInfluenceForSnapDuration(float f10) {
            return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
        }

        private a getHapticFeedbackCompat() {
            if (this.mHapticFeedbackCompat == null) {
                this.mHapticFeedbackCompat = new a(RemixRecyclerView.this.getContext());
            }
            return this.mHapticFeedbackCompat;
        }

        private void internalPostOnAnimation() {
            RemixRecyclerView.this.removeCallbacks(this);
            RemixRecyclerView remixRecyclerView = RemixRecyclerView.this;
            C2821a.a().b().e();
            remixRecyclerView.postOnAnimation(this);
        }

        public void checkDoneScrolling() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v25 */
        /* JADX WARN: Type inference failed for: r1v26 */
        @Override // androidx.recyclerview.widget.RecyclerView.ViewFlinger
        public void fling(int i10, int i11) {
            RemixRecyclerView.this.setScrollState(2);
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            Interpolator interpolator = this.mInterpolator;
            Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
            if (interpolator != interpolator2) {
                this.mInterpolator = interpolator2;
                this.mOverScroller = new d(RemixRecyclerView.this.getContext(), interpolator2);
            }
            int i12 = i10 != 0 ? -((int) RemixRecyclerView.this.getVelocityFromMonitor(0)) : i10;
            int i13 = i11 != 0 ? -((int) RemixRecyclerView.this.getVelocityFromMonitor(1)) : i11;
            if (i12 == 0) {
                i12 = i10;
            }
            if (i13 == 0) {
                i13 = i11;
            }
            int iMax = Math.max(-RemixRecyclerView.this.mMaxFlingVelocity, Math.min(i12, RemixRecyclerView.this.mMaxFlingVelocity));
            int iMax2 = Math.max(-RemixRecyclerView.this.mMaxFlingVelocity, Math.min(i13, RemixRecyclerView.this.mMaxFlingVelocity));
            boolean zCanScrollHorizontally = RemixRecyclerView.this.mLayout.canScrollHorizontally();
            ?? r12 = zCanScrollHorizontally;
            if (RemixRecyclerView.this.mLayout.canScrollVertically()) {
                r12 = (zCanScrollHorizontally ? 1 : 0) | 2;
            }
            if (r12 == 2) {
                this.mHasReachEdgeBeforeFling = !RemixRecyclerView.this.canScrollVertically(iMax2 > 0 ? 1 : -1);
            } else if (r12 == 1) {
                this.mHasReachEdgeBeforeFling = !RemixRecyclerView.this.canScrollHorizontally(iMax > 0 ? 1 : -1);
            }
            this.mOverScroller.b(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            postOnAnimation();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ViewFlinger
        public void postOnAnimation() {
            if (this.mEatRunOnAnimationRequest) {
                this.mReSchedulePostAnimationCallback = true;
            } else {
                internalPostOnAnimation();
            }
        }

        public void resetFlingPosition() {
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            d dVar = this.mOverScroller;
            b bVar = dVar.b;
            double d = 0;
            bVar.f23397a = d;
            bVar.f23398c = d;
            bVar.b = d;
            b bVar2 = dVar.f23394c;
            bVar2.f23397a = d;
            bVar2.f23398c = d;
            bVar2.b = d;
        }

        /* JADX WARN: Removed duplicated region for block: B:118:0x0216  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0244  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x024f  */
        @Override // androidx.recyclerview.widget.RecyclerView.ViewFlinger, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int i10;
            int i11;
            boolean z4;
            boolean zCanScrollHorizontally;
            RemixRecyclerView remixRecyclerView = RemixRecyclerView.this;
            if (remixRecyclerView.mLayout == null) {
                stop();
                return;
            }
            this.mReSchedulePostAnimationCallback = false;
            this.mEatRunOnAnimationRequest = true;
            remixRecyclerView.consumePendingUpdateOperations();
            d dVar = this.mOverScroller;
            if (dVar.a()) {
                b bVar = dVar.b;
                int i12 = (int) bVar.b;
                b bVar2 = dVar.f23394c;
                int i13 = (int) bVar2.b;
                if (this.mOverScroller.f23393a == 1) {
                    this.mCurrentFlingVelocityX = (int) bVar.d;
                    this.mCurrentFlingVelocityY = (int) bVar2.d;
                }
                if (!RemixRecyclerView.this.isOverScrolling()) {
                    this.mDragFlingVelocityX = (int) bVar.d;
                    this.mDragFlingVelocityY = (int) bVar2.d;
                }
                int i14 = i12 - this.mLastFlingX;
                int i15 = i13 - this.mLastFlingY;
                this.mLastFlingX = i12;
                this.mLastFlingY = i13;
                RemixRecyclerView remixRecyclerView2 = RemixRecyclerView.this;
                int[] iArr = remixRecyclerView2.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                if (this.mOverScroller.f23393a == 1) {
                    ViewParent parent = remixRecyclerView2.getParent();
                    View viewFindViewById = RemixRecyclerView.this.getRootView().findViewById(R.id.content);
                    while (true) {
                        if (parent != null) {
                            if (!(parent instanceof c)) {
                                if ((parent instanceof ViewGroup) && parent == viewFindViewById) {
                                    break;
                                } else {
                                    parent = parent.getParent();
                                }
                            } else {
                                d dVar2 = this.mOverScroller;
                                ((c) parent).i((float) dVar2.b.d, (float) dVar2.f23394c.d);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                RemixRecyclerView remixRecyclerView3 = RemixRecyclerView.this;
                if (remixRecyclerView3.dispatchNestedPreScroll(i14, i15, remixRecyclerView3.mReusableIntPair, null, 1)) {
                    int[] iArr2 = RemixRecyclerView.this.mReusableIntPair;
                    i14 -= iArr2[0];
                    i15 -= iArr2[1];
                }
                if (RemixRecyclerView.this.getOverScrollMode() != 2) {
                    RemixRecyclerView.this.considerReleasingGlowsOnScroll(i14, i15);
                }
                RemixRecyclerView remixRecyclerView4 = RemixRecyclerView.this;
                if (remixRecyclerView4.mAdapter != null) {
                    int[] iArr3 = remixRecyclerView4.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    remixRecyclerView4.scrollStep(i14, i15, iArr3);
                    RemixRecyclerView remixRecyclerView5 = RemixRecyclerView.this;
                    int[] iArr4 = remixRecyclerView5.mReusableIntPair;
                    i11 = iArr4[0];
                    i10 = iArr4[1];
                    i14 -= i11;
                    i15 -= i10;
                    RecyclerView.SmoothScroller smoothScroller = remixRecyclerView5.mLayout.mSmoothScroller;
                    if (smoothScroller != null && !smoothScroller.isPendingInitialRun() && smoothScroller.isRunning()) {
                        int itemCount = RemixRecyclerView.this.mState.getItemCount();
                        if (itemCount == 0) {
                            smoothScroller.stop();
                        } else if (smoothScroller.getTargetPosition() >= itemCount) {
                            smoothScroller.setTargetPosition(itemCount - 1);
                            smoothScroller.onAnimation(i11, i10);
                        } else {
                            smoothScroller.onAnimation(i11, i10);
                        }
                    }
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                if (!RemixRecyclerView.this.mItemDecorations.isEmpty()) {
                    RemixRecyclerView.this.invalidate();
                }
                RemixRecyclerView remixRecyclerView6 = RemixRecyclerView.this;
                int[] iArr5 = remixRecyclerView6.mReusableIntPair;
                iArr5[0] = 0;
                iArr5[1] = 0;
                remixRecyclerView6.dispatchNestedScroll(i11, i10, i14, i15, null, 1, iArr5);
                RemixRecyclerView remixRecyclerView7 = RemixRecyclerView.this;
                int[] iArr6 = remixRecyclerView7.mReusableIntPair;
                int i16 = i14 - iArr6[0];
                int i17 = i15 - iArr6[1];
                if (i11 != 0 || i10 != 0) {
                    remixRecyclerView7.dispatchOnScrolled(i11, i10);
                }
                if (!RemixRecyclerView.this.awakenScrollBars()) {
                    RemixRecyclerView.this.invalidate();
                }
                boolean z7 = dVar.c() || (((((int) bVar.b) == ((int) bVar.f23398c)) || i16 != 0) && ((((int) bVar2.b) == ((int) bVar2.f23398c)) || i17 != 0));
                RecyclerView.SmoothScroller smoothScroller2 = RemixRecyclerView.this.mLayout.mSmoothScroller;
                if ((smoothScroller2 == null || !smoothScroller2.isPendingInitialRun()) && z7) {
                    if (RemixRecyclerView.this.getOverScrollMode() != 2) {
                        int iHypot = (int) Math.hypot(bVar.d, bVar2.d);
                        int i18 = i16 < 0 ? -iHypot : i16 > 0 ? iHypot : 0;
                        if (i17 < 0) {
                            iHypot = -iHypot;
                        } else if (i17 <= 0) {
                            iHypot = 0;
                        }
                        RemixRecyclerView.this.absorbGlows(i18, iHypot);
                    }
                    if (RemixRecyclerView.this.mLayout.canScrollVertically()) {
                        b bVar3 = this.mOverScroller.f23394c;
                        zCanScrollHorizontally = RemixRecyclerView.this.canScrollVertically(((int) bVar3.f23398c) > ((int) bVar3.f23397a) ? 1 : -1);
                    } else if (RemixRecyclerView.this.mLayout.canScrollHorizontally()) {
                        b bVar4 = this.mOverScroller.b;
                        zCanScrollHorizontally = RemixRecyclerView.this.canScrollHorizontally(((int) bVar4.f23398c) > ((int) bVar4.f23397a) ? 1 : -1);
                    } else {
                        z4 = false;
                        if (!RemixRecyclerView.this.mSpringEnabled && this.mOverScroller.f23393a == 1 && !this.mHasReachEdgeBeforeFling && z4) {
                            if (HapticCompat.f26590a.equals("2.0")) {
                                HapticCompat.performHapticFeedbackAsync(RemixRecyclerView.this, g.f26616q);
                            } else if (RemixRecyclerView.this.isHapticFeedbackEnabled()) {
                                a hapticFeedbackCompat = getHapticFeedbackCompat();
                                if (hapticFeedbackCompat.f8724a != null) {
                                    if (Looper.getMainLooper() == Looper.myLooper()) {
                                        a.f8723g.execute(new F(hapticFeedbackCompat, 12));
                                    } else {
                                        hapticFeedbackCompat.a(201);
                                    }
                                }
                            }
                        }
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                            RemixRecyclerView.this.mPrefetchRegistry.clearPrefetchPositions();
                        }
                        checkDoneScrolling();
                    }
                    z4 = !zCanScrollHorizontally;
                    if (!RemixRecyclerView.this.mSpringEnabled) {
                        if (HapticCompat.f26590a.equals("2.0")) {
                        }
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    }
                    checkDoneScrolling();
                } else {
                    postOnAnimation();
                    RemixRecyclerView remixRecyclerView8 = RemixRecyclerView.this;
                    GapWorker gapWorker = remixRecyclerView8.mGapWorker;
                    if (gapWorker != null) {
                        gapWorker.postFromTraversal(remixRecyclerView8, i11, i10);
                    }
                }
            }
            RecyclerView.SmoothScroller smoothScroller3 = RemixRecyclerView.this.mLayout.mSmoothScroller;
            if (smoothScroller3 != null && smoothScroller3.isPendingInitialRun()) {
                smoothScroller3.onAnimation(0, 0);
            }
            this.mEatRunOnAnimationRequest = false;
            if (this.mReSchedulePostAnimationCallback) {
                internalPostOnAnimation();
                return;
            }
            RemixRecyclerView.this.setScrollState(0);
            RemixRecyclerView.this.stopNestedScroll(1);
            this.mCurrentFlingVelocityY = 0;
            this.mCurrentFlingVelocityX = 0;
            this.mDragFlingVelocityY = 0;
            this.mDragFlingVelocityX = 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
        @Override // androidx.recyclerview.widget.RecyclerView.ViewFlinger
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void smoothScrollBy(int i10, int i11, int i12, @Nullable Interpolator interpolator) {
            boolean z4;
            if (RemixRecyclerView.this.isOverScrolling()) {
                return;
            }
            if (i12 == Integer.MIN_VALUE) {
                computeScrollDuration(i10, i11, 0, 0);
            }
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.mOverScroller.f23393a == 2 && !this.mInterimTarget) {
                this.mCurrentFlingVelocityY = (int) r8.f23394c.d;
                this.mCurrentFlingVelocityX = (int) r8.b.d;
            }
            RemixRecyclerView remixRecyclerView = RemixRecyclerView.this;
            RecyclerView.SmoothScroller smoothScroller = remixRecyclerView.mLayout.mSmoothScroller;
            if (smoothScroller instanceof LinearSmoothScroller) {
                LinearSmoothScroller linearSmoothScroller = (LinearSmoothScroller) smoothScroller;
                z4 = ((float) linearSmoothScroller.mInterimTargetDx) * 1.2f == ((float) i10) && ((float) linearSmoothScroller.mInterimTargetDy) * 1.2f == ((float) i11);
            }
            this.mInterimTarget = z4;
            if (this.mInterpolator != interpolator) {
                this.mInterpolator = interpolator;
                this.mOverScroller = new d(remixRecyclerView.getContext(), interpolator);
            }
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            RemixRecyclerView.this.setScrollState(2);
            d dVar = this.mOverScroller;
            int i13 = this.mCurrentFlingVelocityX;
            int i14 = this.mCurrentFlingVelocityY;
            dVar.f23393a = 2;
            float f10 = 0;
            dVar.b.b(f10, i10, i13);
            dVar.f23394c.b(f10, i11, i14);
            postOnAnimation();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ViewFlinger
        public void stop() {
            RemixRecyclerView.this.removeCallbacks(this);
            d dVar = this.mOverScroller;
            dVar.b.f();
            dVar.f23394c.f();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RemixRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    private void checkVelocityMonitor(int i10) {
        VelocityMonitor[] velocityMonitorArr = this.mVelocityMonitor;
        if (velocityMonitorArr[i10] == null) {
            velocityMonitorArr[i10] = new VelocityMonitor();
        }
    }

    private void resetVelocity(MotionEvent motionEvent, int i10) {
        int pointerId = motionEvent.getPointerId(i10) % 5;
        checkVelocityMonitor(pointerId);
        this.mVelocityMonitor[pointerId].clear();
    }

    private void trackVelocity(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            this.mScrollPointerId = motionEvent.getPointerId(0);
            resetVelocity(motionEvent, actionIndex);
            updateVelocity(motionEvent, actionIndex);
        } else if (actionMasked == 2) {
            for (int i10 = 0; i10 < motionEvent.getPointerCount(); i10++) {
                updateVelocity(motionEvent, i10);
            }
        } else {
            if (actionMasked != 5) {
                return;
            }
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            resetVelocity(motionEvent, actionIndex);
            updateVelocity(motionEvent, actionIndex);
        }
    }

    private void updateVelocity(MotionEvent motionEvent, int i10) {
        int pointerId = motionEvent.getPointerId(i10) % 5;
        checkVelocityMonitor(pointerId);
        this.mVelocityMonitor[pointerId].update(motionEvent.getRawX(i10), motionEvent.getRawY(i10));
    }

    public boolean getSpringEnabled() {
        boolean z4 = System.currentTimeMillis() - this.mMouseEventTime > 10;
        if (this.mSpringEnabled) {
            return !this.mMouseEvent || z4;
        }
        return false;
    }

    public float getVelocityFromMonitor(int i10) {
        int i11 = this.mScrollPointerId;
        if (i11 == -1) {
            return 0.0f;
        }
        int i12 = i11 % 5;
        checkVelocityMonitor(i12);
        return this.mVelocityMonitor[i12].getVelocity(i10);
    }

    public boolean isOverScrolling() {
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean zIsFromSource = MotionEventCompat.isFromSource(motionEvent, 8194);
        this.mMouseEvent = zIsFromSource;
        if (zIsFromSource) {
            this.mMouseEventTime = System.currentTimeMillis();
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        trackVelocity(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zIsFromSource = MotionEventCompat.isFromSource(motionEvent, 8194);
        this.mMouseEvent = zIsFromSource;
        if (zIsFromSource) {
            this.mMouseEventTime = System.currentTimeMillis();
        }
        trackVelocity(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        if (i10 == 2) {
            this.mSpringEnabled = false;
        }
    }

    public void setSpringEnabled(boolean z4) {
        this.mSpringEnabled = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RemixRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3645a.recyclerViewStyle);
    }

    public RemixRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mVelocityMonitor = new VelocityMonitor[5];
        this.mScrollPointerId = -1;
        this.mSpringEnabled = true;
        this.mMouseEvent = false;
        this.mMouseEventTime = 0L;
        this.mMaxFlingVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
