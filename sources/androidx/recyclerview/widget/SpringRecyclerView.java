package androidx.recyclerview.widget;

import A3.F;
import Li.a;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EdgeEffect;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RemixRecyclerView;
import ii.C2780a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import ki.b;
import ki.d;
import miuix.spring.view.SpringHelper;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class SpringRecyclerView extends RemixRecyclerView {
    private static final Field NESTED_SCROLL_HELPER;
    private static final RecyclerView.EdgeEffectFactory NON_EFFECT_FACTORY;
    private static final String TAG = "SpringRecyclerView";
    private static final Field VIEW_FLINGER;
    private boolean mHorizontalOverScrolling;
    private boolean mInGlobalRomMode;
    private int mManagedScrollState;

    @Nullable
    private SpringFlinger mSpringFlinger;
    private SpringHelper mSpringHelper;
    private SpringNestedScrollingHelper mSpringNestedScrollingHelper;
    private List<a> mSpringStateListeners;
    private float mSpringX;
    private float mSpringY;
    private boolean mVerticalOverScrolling;

    public static class NonEdgeEffect extends EdgeEffect {
        public NonEdgeEffect(Context context) {
            super(context);
        }

        @Override // android.widget.EdgeEffect
        public boolean draw(Canvas canvas) {
            return false;
        }

        @Override // android.widget.EdgeEffect
        public void finish() {
        }

        @Override // android.widget.EdgeEffect
        @Nullable
        public BlendMode getBlendMode() {
            return null;
        }

        @Override // android.widget.EdgeEffect
        public int getColor() {
            return 0;
        }

        @Override // android.widget.EdgeEffect
        public int getMaxHeight() {
            return 0;
        }

        @Override // android.widget.EdgeEffect
        public boolean isFinished() {
            return true;
        }

        @Override // android.widget.EdgeEffect
        public void onAbsorb(int i10) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.widget.EdgeEffect
        public void onPull(float f10) {
        }

        @Override // android.widget.EdgeEffect
        public void onRelease() {
        }

        @Override // android.widget.EdgeEffect
        public void setBlendMode(@Nullable BlendMode blendMode) {
        }

        @Override // android.widget.EdgeEffect
        public void setColor(int i10) {
        }

        @Override // android.widget.EdgeEffect
        public void setSize(int i10, int i11) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // android.widget.EdgeEffect
        public void onPull(float f10, float f11) {
        }
    }

    public static class NonEdgeEffectFactory extends RecyclerView.EdgeEffectFactory {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private NonEdgeEffectFactory() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.EdgeEffectFactory
        @NonNull
        public EdgeEffect createEdgeEffect(@NonNull RecyclerView recyclerView, int i10) {
            return new NonEdgeEffect(recyclerView.getContext());
        }
    }

    public class SpringFlinger extends RemixRecyclerView.ViewFlinger {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private SpringFlinger() {
            super();
        }

        @Override // androidx.recyclerview.widget.RemixRecyclerView.ViewFlinger
        public void checkDoneScrolling() {
            super.checkDoneScrolling();
            int horizontalDistance = SpringRecyclerView.this.mSpringHelper.getHorizontalDistance();
            int verticalDistance = SpringRecyclerView.this.mSpringHelper.getVerticalDistance();
            if (horizontalDistance == 0 && verticalDistance == 0) {
                return;
            }
            springBack(horizontalDistance, verticalDistance);
        }

        @Override // androidx.recyclerview.widget.RemixRecyclerView.ViewFlinger, androidx.recyclerview.widget.RecyclerView.ViewFlinger
        public void fling(int i10, int i11) {
            int horizontalDistance = SpringRecyclerView.this.mSpringHelper.getHorizontalDistance();
            int verticalDistance = SpringRecyclerView.this.mSpringHelper.getVerticalDistance();
            if (SpringRecyclerView.this.springAvailable() && (horizontalDistance != 0 || verticalDistance != 0)) {
                overFling(i10, i11, horizontalDistance, verticalDistance);
                return;
            }
            if (SpringRecyclerView.this.getOverScrollMode() == 1) {
                SpringRecyclerView.this.mHorizontalOverScrolling = false;
                SpringRecyclerView.this.mVerticalOverScrolling = false;
            }
            super.fling(i10, i11);
        }

        public void notifyHorizontalEdgeReached(int i10) {
            SpringRecyclerView.this.mHorizontalOverScrolling = true;
            SpringRecyclerView.this.setScrollState(2);
            resetFlingPosition();
            d dVar = ((RemixRecyclerView.ViewFlinger) this).mOverScroller;
            int i11 = -i10;
            int width = SpringRecyclerView.this.getWidth();
            b bVar = dVar.b;
            if (bVar.f23401h == 0) {
                if (bVar.f23380r != null) {
                    bVar.h();
                }
                bVar.j(0, i11, i11, (int) bVar.d, width);
            }
        }

        public void notifyVerticalEdgeReached(int i10) {
            SpringRecyclerView.this.mVerticalOverScrolling = true;
            SpringRecyclerView.this.setScrollState(2);
            resetFlingPosition();
            d dVar = ((RemixRecyclerView.ViewFlinger) this).mOverScroller;
            int i11 = -i10;
            int height = SpringRecyclerView.this.getHeight();
            b bVar = dVar.f23394c;
            if (bVar.f23401h == 0) {
                if (bVar.f23380r != null) {
                    bVar.h();
                }
                bVar.j(0, i11, i11, (int) bVar.d, height);
            }
        }

        public void overFling(int i10, int i11, int i12, int i13) {
            int i14;
            int i15;
            int i16;
            int i17;
            SpringRecyclerView.this.mHorizontalOverScrolling = i12 != 0;
            SpringRecyclerView.this.mVerticalOverScrolling = i13 != 0;
            SpringRecyclerView.this.setScrollState(2);
            resetFlingPosition();
            int i18 = Integer.MAX_VALUE;
            int i19 = Integer.MIN_VALUE;
            if (Integer.signum(i10) * i12 > 0) {
                i14 = -i12;
                i15 = i14;
            } else if (i10 < 0) {
                i15 = -i12;
                i14 = Integer.MIN_VALUE;
            } else {
                i14 = -i12;
                i15 = Integer.MAX_VALUE;
            }
            if (Integer.signum(i11) * i13 > 0) {
                i17 = -i13;
                i16 = i17;
            } else {
                if (i11 < 0) {
                    i18 = -i13;
                } else {
                    i19 = -i13;
                }
                i16 = i18;
                i17 = i19;
            }
            ((RemixRecyclerView.ViewFlinger) this).mOverScroller.b(0, 0, i10, i11, i14, i15, i17, i16, SpringRecyclerView.this.getWidth(), SpringRecyclerView.this.getHeight());
            postOnAnimation();
        }

        public void springBack(int i10, int i11) {
            if (i10 != 0) {
                SpringRecyclerView.this.mHorizontalOverScrolling = true;
            }
            if (i11 != 0) {
                SpringRecyclerView.this.mVerticalOverScrolling = true;
            }
            SpringRecyclerView.this.setScrollState(2);
            resetFlingPosition();
            int i12 = -i10;
            int i13 = -i11;
            ((RemixRecyclerView.ViewFlinger) this).mOverScroller.d(0, 0, i12, i12, i13, i13);
            postOnAnimation();
        }
    }

    public class SpringNestedScrollingHelper extends NestedScrollingChildHelper {
        public SpringNestedScrollingHelper(@NonNull View view) {
            super(view);
        }

        @Override // androidx.core.view.NestedScrollingChildHelper
        public boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
            return SpringRecyclerView.this.mSpringHelper.handleNestedPreScroll(i10, i11, iArr, iArr2, i12);
        }

        @Override // androidx.core.view.NestedScrollingChildHelper
        public void dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @Nullable int[] iArr2) {
            SpringRecyclerView.this.mSpringHelper.handleNestedScroll(i10, i11, i12, i13, iArr, i14, iArr2);
        }

        public boolean super_dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
            if (SpringRecyclerView.this.mHorizontalOverScrolling || SpringRecyclerView.this.mVerticalOverScrolling) {
                return false;
            }
            if (i10 == 0 && i11 == 0) {
                return false;
            }
            return super.dispatchNestedPreScroll(i10, i11, iArr, iArr2, i12);
        }

        public void super_dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @Nullable int[] iArr2) {
            if (SpringRecyclerView.this.mHorizontalOverScrolling || SpringRecyclerView.this.mVerticalOverScrolling) {
                return;
            }
            super.dispatchNestedScroll(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    static {
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mViewFlinger");
            VIEW_FLINGER = declaredField;
            declaredField.setAccessible(true);
            try {
                Field declaredField2 = RecyclerView.class.getDeclaredField("mScrollingChildHelper");
                NESTED_SCROLL_HELPER = declaredField2;
                declaredField2.setAccessible(true);
                NON_EFFECT_FACTORY = new NonEdgeEffectFactory();
            } catch (NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SpringRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    private void replaceNestedScrollingHelper(NestedScrollingChildHelper nestedScrollingChildHelper) {
        try {
            NESTED_SCROLL_HELPER.set(this, nestedScrollingChildHelper);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private void replaceViewFlinger(RemixRecyclerView.ViewFlinger viewFlinger) {
        try {
            VIEW_FLINGER.set(this, viewFlinger);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean springAvailable() {
        return getOverScrollMode() != 2 && getSpringEnabled();
    }

    public void addSpringStateListener(a aVar) {
        this.mSpringStateListeners.add(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        int horizontalDistance = this.mSpringHelper.getHorizontalDistance();
        int verticalDistance = this.mSpringHelper.getVerticalDistance();
        if (horizontalDistance == 0 && verticalDistance == 0) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.translate(-horizontalDistance, -verticalDistance);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public int getDragFlingVelocityX() {
        SpringFlinger springFlinger = this.mSpringFlinger;
        if (springFlinger != null) {
            return springFlinger.mDragFlingVelocityX;
        }
        return 0;
    }

    public int getDragFlingVelocityY() {
        SpringFlinger springFlinger = this.mSpringFlinger;
        if (springFlinger != null) {
            return springFlinger.mDragFlingVelocityY;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RemixRecyclerView
    public /* bridge */ /* synthetic */ boolean getSpringEnabled() {
        return super.getSpringEnabled();
    }

    public float getSpringX() {
        return this.mSpringX;
    }

    public float getSpringY() {
        return this.mSpringY;
    }

    @Override // androidx.recyclerview.widget.RemixRecyclerView
    public boolean isOverScrolling() {
        return this.mHorizontalOverScrolling || this.mVerticalOverScrolling;
    }

    @Override // androidx.recyclerview.widget.RemixRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public /* bridge */ /* synthetic */ boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RemixRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i10) {
        super.onScrollStateChanged(i10);
        this.mManagedScrollState = i10;
        if (springAvailable()) {
            boolean zIsOverScrolling = isOverScrolling();
            if (i10 != 2 && zIsOverScrolling) {
                stopSpringFling();
                this.mHorizontalOverScrolling = false;
                this.mVerticalOverScrolling = false;
            }
            if (i10 == 0 && zIsOverScrolling) {
                this.mSpringHelper.resetDistance();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RemixRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void removeSpringStateListener(a aVar) {
        this.mSpringStateListeners.remove(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z4) {
        super.setNestedScrollingEnabled(z4);
        SpringNestedScrollingHelper springNestedScrollingHelper = this.mSpringNestedScrollingHelper;
        if (springNestedScrollingHelper != null) {
            springNestedScrollingHelper.setNestedScrollingEnabled(z4);
        }
    }

    @Override // androidx.recyclerview.widget.RemixRecyclerView, android.view.View
    public /* bridge */ /* synthetic */ void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollState(int i10) {
        if (this.mManagedScrollState == 1 && i10 == 0) {
            int horizontalDistance = this.mSpringHelper.getHorizontalDistance();
            int verticalDistance = this.mSpringHelper.getVerticalDistance();
            SpringFlinger springFlinger = this.mSpringFlinger;
            if (springFlinger != null && (horizontalDistance != 0 || verticalDistance != 0)) {
                springFlinger.springBack(horizontalDistance, verticalDistance);
                return;
            }
        }
        super.setScrollState(i10);
    }

    @Override // androidx.recyclerview.widget.RemixRecyclerView
    public void setSpringEnabled(boolean z4) {
        if (this.mInGlobalRomMode && z4) {
            return;
        }
        super.setSpringEnabled(z4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void stopScroll() {
        stopSpringFling();
        super.stopScroll();
    }

    public void stopSpringFling() {
        SpringFlinger springFlinger = this.mSpringFlinger;
        if (springFlinger != null) {
            springFlinger.stop();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SpringRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.recyclerViewStyle);
    }

    public SpringRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mSpringStateListeners = new ArrayList();
        this.mSpringX = 0.0f;
        this.mSpringY = 0.0f;
        this.mManagedScrollState = 0;
        this.mSpringHelper = new SpringHelper() { // from class: androidx.recyclerview.widget.SpringRecyclerView.1
            Ti.a mHapticFeedbackCompat;

            private Ti.a getHapticFeedbackCompat() {
                if (this.mHapticFeedbackCompat == null) {
                    this.mHapticFeedbackCompat = new Ti.a(SpringRecyclerView.this.getContext());
                }
                return this.mHapticFeedbackCompat;
            }

            @Override // miuix.spring.view.SpringHelper
            public boolean canScrollHorizontally() {
                RecyclerView.LayoutManager layoutManager = SpringRecyclerView.this.mLayout;
                return layoutManager != null && layoutManager.canScrollHorizontally();
            }

            @Override // miuix.spring.view.SpringHelper
            public boolean canScrollVertically() {
                RecyclerView.LayoutManager layoutManager = SpringRecyclerView.this.mLayout;
                return layoutManager != null && layoutManager.canScrollVertically();
            }

            @Override // miuix.spring.view.SpringHelper
            public boolean dispatchNestedPreScroll(int i11, int i12, @Nullable int[] iArr, @Nullable int[] iArr2, int i13) {
                if (SpringRecyclerView.this.mHorizontalOverScrolling && getHorizontalDistance() == 0) {
                    SpringRecyclerView.this.mHorizontalOverScrolling = false;
                }
                if (SpringRecyclerView.this.mVerticalOverScrolling && getVerticalDistance() == 0) {
                    SpringRecyclerView.this.mVerticalOverScrolling = false;
                }
                return SpringRecyclerView.this.mSpringNestedScrollingHelper.super_dispatchNestedPreScroll(i11, i12, iArr, iArr2, i13);
            }

            @Override // miuix.spring.view.SpringHelper
            public void dispatchNestedScroll(int i11, int i12, int i13, int i14, @Nullable int[] iArr, int i15, @Nullable int[] iArr2) {
                SpringRecyclerView.this.mSpringNestedScrollingHelper.super_dispatchNestedScroll(i11, i12, i13, i14, iArr, i15, iArr2);
                if (springAvailable() && SpringRecyclerView.this.mManagedScrollState == 2) {
                    if (!SpringRecyclerView.this.mHorizontalOverScrolling && canScrollHorizontally() && i13 != 0) {
                        SpringRecyclerView.this.mSpringFlinger.notifyHorizontalEdgeReached(i13);
                    }
                    if (SpringRecyclerView.this.mVerticalOverScrolling || !canScrollVertically() || i14 == 0) {
                        return;
                    }
                    SpringRecyclerView.this.mSpringFlinger.notifyVerticalEdgeReached(i14);
                }
            }

            @Override // miuix.spring.view.SpringHelper
            public int getHeight() {
                return SpringRecyclerView.this.getHeight();
            }

            @Override // miuix.spring.view.SpringHelper
            public int getWidth() {
                return SpringRecyclerView.this.getWidth();
            }

            @Override // Li.a
            public void onSpringDistanceChanged(float f10, float f11) {
                SpringRecyclerView.this.mSpringX = f10;
                SpringRecyclerView.this.mSpringY = f11;
                for (int i11 = 0; i11 < SpringRecyclerView.this.mSpringStateListeners.size(); i11++) {
                    ((a) SpringRecyclerView.this.mSpringStateListeners.get(0)).onSpringDistanceChanged(f10, f11);
                }
            }

            @Override // miuix.spring.view.SpringHelper
            public boolean springAvailable() {
                return SpringRecyclerView.this.springAvailable();
            }

            @Override // miuix.spring.view.SpringHelper
            @Keep
            public void vibrate() {
                if (!HapticCompat.f26590a.equals("2.0")) {
                    HapticCompat.performHapticFeedbackAsync(SpringRecyclerView.this, g.f26616q);
                    return;
                }
                if (SpringRecyclerView.this.isHapticFeedbackEnabled()) {
                    Ti.a hapticFeedbackCompat = getHapticFeedbackCompat();
                    if (hapticFeedbackCompat.f8724a == null) {
                        return;
                    }
                    if (Looper.getMainLooper() != Looper.myLooper()) {
                        hapticFeedbackCompat.a(201);
                    } else {
                        Ti.a.f8723g.execute(new F(hapticFeedbackCompat, 12));
                    }
                }
            }
        };
        this.mInGlobalRomMode = C2780a.f22798a;
        this.mSpringFlinger = new SpringFlinger();
        SpringNestedScrollingHelper springNestedScrollingHelper = new SpringNestedScrollingHelper(this);
        this.mSpringNestedScrollingHelper = springNestedScrollingHelper;
        springNestedScrollingHelper.setNestedScrollingEnabled(isNestedScrollingEnabled());
        replaceViewFlinger(this.mSpringFlinger);
        replaceNestedScrollingHelper(this.mSpringNestedScrollingHelper);
        if (this.mInGlobalRomMode) {
            setSpringEnabled(false);
        } else {
            super.setEdgeEffectFactory(NON_EFFECT_FACTORY);
        }
    }
}
