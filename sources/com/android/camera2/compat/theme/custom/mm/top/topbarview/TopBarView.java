package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import A.C0644w3;
import A.E3;
import A.N;
import A.O;
import A.Q;
import A.RunnableC0621s0;
import A3.H2;
import Wb.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Observable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import b0.Z0;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.AdapterHelper;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.ViewInfoStore;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarView extends ViewGroup {
    public static final boolean DEBUG_LOG = f.c("topbar_log_debug", false);
    public static final int INVALID_TYPE = -1;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    public static final String TAG = "TopBarView";
    protected static final String TAG_CHANGED_ITEM = "TopBarView_changed_item";
    protected static final String TAG_INSERTED_ITEM = "TopBarView_inserted_item";
    protected static final String TAG_MOVED_ITEM = "TopBarView_moved_item";
    protected static final String TAG_REMOVED_ITEM = "TopBarView_removed_item";
    private Adapter mAdapter;
    private AdapterHelper mAdapterHelper;
    boolean mDataSetHasChangedAfterLayout;
    private int mDegree;
    private final float mEndLayoutItemMarginEnd;
    private final float mEndLayoutItemMarginStart;
    boolean mFirstLayoutComplete;
    final List<View> mHiddenViews;
    boolean mIsAttached;
    private ItemAnimator mItemAnimator;
    private ItemAnimator.ItemAnimatorListener mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    boolean mItemsChanged;
    private TopBarLayoutManager mLayout;
    private final TopBarViewDataObserver mObserver;
    boolean mPostedAnimatorRunner;
    final Recycler mRecycler;
    private final float mStartLayoutItemMarginEnd;
    private final float mStartLayoutItemMarginStart;
    private final State mState;
    private final ViewInfoStore.ProcessCallback mViewInfoProcessCallback;
    private final ViewInfoStore mViewInfoStore;

    public static class AdapterDataObservable extends Observable<AdapterDataObserver> {
        public boolean hasObservers() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void notifyChanged() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void notifyItemRangeChanged(int i10, int i11) {
            notifyItemRangeChanged(i10, i11, null);
        }

        public void notifyItemRangeInserted(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i10, i11);
            }
        }

        public void notifyItemRangeRemoved(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i10, i11);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public void notifyItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i10, i11, obj);
            }
        }
    }

    public static abstract class AdapterDataObserver {
        public void onChanged() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void onItemRangeChanged(int i10, int i11) {
        }

        public void onItemRangeInserted(int i10, int i11) {
        }

        public void onItemRangeMoved(int i10, int i11, int i12) {
        }

        public void onItemRangeRemoved(int i10, int i11) {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            onItemRangeChanged(i10, i11);
        }
    }

    public static abstract class ItemAnimator {
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_CHANGED = 2;
        public static final int FLAG_INVALIDATED = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_REMOVED = 8;
        private ItemAnimatorListener mListener = null;
        private ArrayList<ItemAnimatorFinishedListener> mFinishedListeners = new ArrayList<>();
        private long mAddDuration = 120;
        private long mRemoveDuration = 120;
        private long mMoveDuration = 250;
        private long mChangeDuration = 250;

        @Retention(RetentionPolicy.SOURCE)
        public @interface AdapterChanges {
        }

        public interface ItemAnimatorFinishedListener {
            void onAnimationsFinished();
        }

        public interface ItemAnimatorListener {
            void onAnimationFinished(@NonNull TopBarViewHolder topBarViewHolder, boolean z4, String str);
        }

        public static class ItemHolderInfo {
            public int bottom;
            public int changeFlags;
            public int left;
            public int right;
            public int top;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @NonNull
            public ItemHolderInfo setFrom(@NonNull TopBarViewHolder topBarViewHolder) {
                return setFrom(topBarViewHolder, 0);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @NonNull
            public ItemHolderInfo setFrom(@NonNull TopBarViewHolder topBarViewHolder, int i10) {
                View view = topBarViewHolder.itemView;
                this.left = view.getLeft();
                this.top = view.getTop();
                this.right = view.getRight();
                this.bottom = view.getBottom();
                return this;
            }
        }

        public abstract boolean animateAppearance(@NonNull TopBarViewHolder topBarViewHolder, @Nullable ItemHolderInfo itemHolderInfo, @NonNull ItemHolderInfo itemHolderInfo2);

        public abstract boolean animateChange(@NonNull TopBarViewHolder topBarViewHolder, @NonNull TopBarViewHolder topBarViewHolder2, @NonNull ItemHolderInfo itemHolderInfo, @NonNull ItemHolderInfo itemHolderInfo2);

        public abstract boolean animateDisappearance(@NonNull TopBarViewHolder topBarViewHolder, @NonNull ItemHolderInfo itemHolderInfo, @Nullable ItemHolderInfo itemHolderInfo2);

        public abstract boolean animatePersistence(@NonNull TopBarViewHolder topBarViewHolder, @NonNull ItemHolderInfo itemHolderInfo, @NonNull ItemHolderInfo itemHolderInfo2);

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean canReuseUpdatedViewHolder(@NonNull TopBarViewHolder topBarViewHolder) {
            return true;
        }

        public final void dispatchAnimationFinished(@NonNull TopBarViewHolder topBarViewHolder, boolean z4, String str) {
            onAnimationFinished(topBarViewHolder);
            ItemAnimatorListener itemAnimatorListener = this.mListener;
            if (itemAnimatorListener != null) {
                itemAnimatorListener.onAnimationFinished(topBarViewHolder, z4, str);
            }
        }

        public final void dispatchAnimationStarted(@NonNull TopBarViewHolder topBarViewHolder) {
            onAnimationStarted(topBarViewHolder);
        }

        public final void dispatchAnimationsFinished() {
            int size = this.mFinishedListeners.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.mFinishedListeners.get(i10).onAnimationsFinished();
            }
            this.mFinishedListeners.clear();
        }

        public abstract void endAnimation(@NonNull TopBarViewHolder topBarViewHolder);

        public abstract void endAnimations();

        public long getAddDuration() {
            return this.mAddDuration;
        }

        public long getChangeDuration() {
            return this.mChangeDuration;
        }

        public long getMoveDuration() {
            return this.mMoveDuration;
        }

        public long getRemoveDuration() {
            return this.mRemoveDuration;
        }

        public abstract boolean isRunning();

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean isRunning(@Nullable ItemAnimatorFinishedListener itemAnimatorFinishedListener) {
            boolean zIsRunning = isRunning();
            if (itemAnimatorFinishedListener != null) {
                if (zIsRunning) {
                    this.mFinishedListeners.add(itemAnimatorFinishedListener);
                } else {
                    itemAnimatorFinishedListener.onAnimationsFinished();
                }
            }
            return zIsRunning;
        }

        @NonNull
        public ItemHolderInfo obtainHolderInfo() {
            return new ItemHolderInfo();
        }

        public void onAnimationFinished(@NonNull TopBarViewHolder topBarViewHolder) {
        }

        public void onAnimationStarted(@NonNull TopBarViewHolder topBarViewHolder) {
        }

        @NonNull
        public ItemHolderInfo recordPostLayoutInformation(@NonNull TopBarViewHolder topBarViewHolder) {
            return obtainHolderInfo().setFrom(topBarViewHolder);
        }

        @NonNull
        public ItemHolderInfo recordPreLayoutInformation(@NonNull TopBarViewHolder topBarViewHolder) {
            return obtainHolderInfo().setFrom(topBarViewHolder);
        }

        public abstract void runPendingAnimations();

        public void setAddDuration(long j10) {
            this.mAddDuration = j10;
        }

        public void setChangeDuration(long j10) {
            this.mChangeDuration = j10;
        }

        public void setListener(ItemAnimatorListener itemAnimatorListener) {
            this.mListener = itemAnimatorListener;
        }

        public void setMoveDuration(long j10) {
            this.mMoveDuration = j10;
        }

        public void setRemoveDuration(long j10) {
            this.mRemoveDuration = j10;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public boolean canReuseUpdatedViewHolder(@NonNull TopBarViewHolder topBarViewHolder, @NonNull List<Object> list) {
            return canReuseUpdatedViewHolder(topBarViewHolder);
        }
    }

    public class ItemAnimatorRestoreListener implements ItemAnimator.ItemAnimatorListener {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView) A[MD:(com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView):void (m)] (LINE:1) call: com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimatorRestoreListener.<init>(com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ ItemAnimatorRestoreListener(TopBarView topBarView, int i10) {
            this();
        }

        @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator.ItemAnimatorListener
        public void onAnimationFinished(TopBarViewHolder topBarViewHolder, boolean z4, String str) {
            if (!z4) {
                Log.d(TopBarView.TAG, N.f(topBarViewHolder, H2.i(str, ",onAnimationFinished: ")), new Object[0]);
                return;
            }
            Log.d(TopBarView.TAG, N.f(topBarViewHolder, H2.i(str, ",onAnimationFinished: isRemoved: ")), new Object[0]);
            TopBarView.this.mHiddenViews.remove(topBarViewHolder.itemView);
            TopBarView.this.removeAnimatingView(topBarViewHolder.itemView);
            TopBarView.this.mViewInfoStore.removeViewHolder(topBarViewHolder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private ItemAnimatorRestoreListener() {
        }
    }

    public final class Recycler {
        final ArrayList<TopBarViewHolder> mAttachedScrap = new ArrayList<>();

        public Recycler() {
        }

        private boolean tryBindViewHolderByDeadline(@NonNull TopBarViewHolder topBarViewHolder, int i10) {
            topBarViewHolder.mBindingAdapter = null;
            topBarViewHolder.mOwnerTopBarView = TopBarView.this;
            topBarViewHolder.mPosition = i10;
            topBarViewHolder.setFlags(1, 519);
            TopBarView.this.mAdapter.bindViewHolder(topBarViewHolder, i10);
            return true;
        }

        public void clear() {
            this.mAttachedScrap.clear();
        }

        public TopBarViewHolder getScrapOrHiddenOrCachedHolderForPosition(int i10) {
            int size = this.mAttachedScrap.size();
            for (int i11 = 0; i11 < size; i11++) {
                TopBarViewHolder topBarViewHolder = this.mAttachedScrap.get(i11);
                if (TopBarView.DEBUG_LOG) {
                    Log.d(TopBarView.TAG, N.f(topBarViewHolder, new StringBuilder("getScrapOrHiddenOrCachedHolderForPosition: AttachedScrap holder:")), new Object[0]);
                }
                if (topBarViewHolder.getLayoutPosition() == i10 && !topBarViewHolder.isInvalid() && (TopBarView.this.mState.mInPreLayout || !topBarViewHolder.isRemoved())) {
                    topBarViewHolder.addFlags(32);
                    return topBarViewHolder;
                }
            }
            return null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @NonNull
        public TopBarViewHolder getViewForPosition(int i10) {
            return getViewForPosition(i10, false);
        }

        public void scrapView(TopBarViewHolder topBarViewHolder) {
            if (topBarViewHolder.isUpdated() && !TopBarView.this.canReuseUpdatedViewHolder(topBarViewHolder)) {
                TopBarView.this.removeDetachedView(topBarViewHolder.itemView, false);
            } else {
                topBarViewHolder.setScrapContainer(this, false);
                this.mAttachedScrap.add(topBarViewHolder);
            }
        }

        @Nullable
        public TopBarViewHolder tryGetViewHolderForPositionByDeadline(int i10) {
            LayoutParams layoutParams;
            TopBarViewHolder scrapOrHiddenOrCachedHolderForPosition = getScrapOrHiddenOrCachedHolderForPosition(i10);
            if (scrapOrHiddenOrCachedHolderForPosition == null) {
                scrapOrHiddenOrCachedHolderForPosition = TopBarView.this.mAdapter.createViewHolder(TopBarView.this, TopBarView.this.mAdapter.getItemViewType(i10));
                if (TopBarView.DEBUG_LOG) {
                    Log.d(TopBarView.TAG, N.f(scrapOrHiddenOrCachedHolderForPosition, new StringBuilder("tryGetViewHolderForPositionByDeadline: createViewHolder: ")), new Object[0]);
                }
            } else if (TopBarView.DEBUG_LOG) {
                Log.d(TopBarView.TAG, N.f(scrapOrHiddenOrCachedHolderForPosition, new StringBuilder("tryGetViewHolderForPositionByDeadline: getScrap: ")), new Object[0]);
            }
            scrapOrHiddenOrCachedHolderForPosition.setGravity(TopBarView.this.mAdapter.getItemViewGravity(i10));
            scrapOrHiddenOrCachedHolderForPosition.setItemViewAlpha(TopBarView.this.mAdapter.getItemViewAlpha(i10));
            scrapOrHiddenOrCachedHolderForPosition.setItemViewVisibility(TopBarView.this.mAdapter.getItemViewVisibility(i10));
            if (!scrapOrHiddenOrCachedHolderForPosition.isBound() || scrapOrHiddenOrCachedHolderForPosition.needsUpdate() || scrapOrHiddenOrCachedHolderForPosition.isInvalid()) {
                tryBindViewHolderByDeadline(scrapOrHiddenOrCachedHolderForPosition, i10);
            }
            ViewGroup.LayoutParams layoutParams2 = scrapOrHiddenOrCachedHolderForPosition.itemView.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams = (LayoutParams) TopBarView.this.generateDefaultLayoutParams();
                scrapOrHiddenOrCachedHolderForPosition.itemView.setLayoutParams(layoutParams);
            } else if (TopBarView.this.checkLayoutParams(layoutParams2)) {
                layoutParams = (LayoutParams) layoutParams2;
            } else {
                layoutParams = (LayoutParams) TopBarView.this.generateLayoutParams(layoutParams2);
                scrapOrHiddenOrCachedHolderForPosition.itemView.setLayoutParams(layoutParams);
            }
            if (TopBarView.DEBUG_LOG) {
                Log.d(TopBarView.TAG, "tryGetViewHolderForPositionByDeadline width:" + scrapOrHiddenOrCachedHolderForPosition.itemView.getWidth() + ",height:" + scrapOrHiddenOrCachedHolderForPosition.itemView.getHeight(), new Object[0]);
            }
            layoutParams.mViewHolder = scrapOrHiddenOrCachedHolderForPosition;
            return scrapOrHiddenOrCachedHolderForPosition;
        }

        public void unscrapView(TopBarViewHolder topBarViewHolder) {
            this.mAttachedScrap.remove(topBarViewHolder);
            topBarViewHolder.mScrapContainer = null;
            topBarViewHolder.mInChangeScrap = false;
            topBarViewHolder.clearReturnedFromScrapFlag();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public TopBarViewHolder getViewForPosition(int i10, boolean z4) {
            return tryGetViewHolderForPositionByDeadline(i10);
        }
    }

    public static class State {
        static final int STEP_ANIMATIONS = 4;
        static final int STEP_LAYOUT = 2;
        static final int STEP_START = 1;
        int mLayoutStep = 1;
        int mPreviousLayoutItemCount = 0;
        int mItemCount = 0;
        boolean mInPreLayout = false;
        boolean mRunSimpleAnimations = false;
        boolean mRunPredictiveAnimations = false;

        @Retention(RetentionPolicy.SOURCE)
        public @interface LayoutState {
        }

        public int getItemCount() {
            return this.mInPreLayout ? this.mPreviousLayoutItemCount : this.mItemCount;
        }

        public boolean isPreLayout() {
            return this.mInPreLayout;
        }

        public void setInPreLayout(boolean z4) {
            Log.d(TopBarView.TAG, O.b("setInPreLayout=", z4), new Object[0]);
            this.mInPreLayout = z4;
        }
    }

    public static abstract class TopBarLayoutManager {
        protected int mHeight;
        protected int mHeightMode;
        protected final LayoutChunkResult mLayoutChunkResult = new LayoutChunkResult();
        protected LayoutState mLayoutState;
        private boolean mReverseLayout;
        private int mSpecHeight;
        private int mSpecWidth;
        protected TopBarView mTopBarView;
        protected int mWidth;
        protected int mWidthMode;

        public static class LayoutChunkResult {
            public int mConsumed;
            public boolean mFinished;
            public int mItemSpaceSize;

            public void resetInternal() {
                this.mConsumed = 0;
                this.mFinished = false;
                this.mItemSpaceSize = 0;
            }
        }

        public static class LayoutState {
            static final int LAYOUT_END = 1;
            static final int LAYOUT_START = -1;
            static final String TAG = "TopBarView";
            int mCurrentPosition;
            int mOffset;
            int mLayoutDirection = 1;
            boolean mIsPreLayout = false;

            public boolean hasMore(State state) {
                int i10 = this.mCurrentPosition;
                return i10 >= 0 && i10 < state.getItemCount();
            }

            public TopBarViewHolder next(Recycler recycler) {
                boolean z4 = TopBarView.DEBUG_LOG;
                if (z4) {
                    Log.d("TopBarView", "layoutChunk get next view, mCurrentPosition:" + this.mCurrentPosition, new Object[0]);
                }
                TopBarViewHolder viewForPosition = recycler.getViewForPosition(this.mCurrentPosition);
                this.mCurrentPosition++;
                if (z4) {
                    Log.d("TopBarView", "layoutChunk get next view: " + viewForPosition, new Object[0]);
                }
                return viewForPosition;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public TopBarLayoutManager() {
        }

        private void scrapOrRecycleView(Recycler recycler, int i10, View view) {
            TopBarViewHolder childViewHolderInt = TopBarView.getChildViewHolderInt(view);
            if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved()) {
                this.mTopBarView.removeViewAt(i10);
                if (TopBarView.DEBUG_LOG) {
                    Log.d(TopBarView.TAG, "scrapOrRecycleView:removeViewAt" + view, new Object[0]);
                    return;
                }
                return;
            }
            childViewHolderInt.addFlags(256);
            this.mTopBarView.detachViewFromParent(i10);
            recycler.scrapView(childViewHolderInt);
            if (TopBarView.DEBUG_LOG) {
                Log.d(TopBarView.TAG, "scrapOrRecycleView:scrapView" + view, new Object[0]);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void addView(View view) {
            addView(view, -1);
        }

        public LayoutState createLayoutState() {
            return new LayoutState();
        }

        public void detachAndScrapAttachedViews(@NonNull Recycler recycler) {
            int childCount = this.mTopBarView.getChildCount();
            Log.d(TopBarView.TAG, C0644w3.i("detachAndScrapAttachedViews childCount:", childCount), new Object[0]);
            for (int i10 = childCount - 1; i10 >= 0; i10--) {
                View childAt = this.mTopBarView.getChildAt(i10);
                if (TopBarView.DEBUG_LOG) {
                    Log.d(TopBarView.TAG, "detachAndScrapAttachedViews: views= " + childAt, new Object[0]);
                }
                scrapOrRecycleView(recycler, i10, childAt);
            }
        }

        public void ensureLayoutState() {
            if (this.mLayoutState == null) {
                this.mLayoutState = createLayoutState();
            }
        }

        public abstract void fillViews(Recycler recycler, State state);

        public LayoutParams generateDefaultLayoutParams() {
            return new LayoutParams(-2, -2);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        @Px
        public int getHeight() {
            return this.mHeight;
        }

        public int getMeasurementHeightMargins(View view) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }

        public int getMeasurementWithMargins(View view) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (TopBarView.DEBUG_LOG) {
                Log.d(TopBarView.TAG, "getDecoratedMeasurement: getMeasuredWidth=" + view.getMeasuredWidth() + ",params.leftMargin=" + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ",params.rightMargin=" + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, new Object[0]);
            }
            return view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Px
        public int getPaddingBottom() {
            TopBarView topBarView = this.mTopBarView;
            if (topBarView != null) {
                return topBarView.getPaddingBottom();
            }
            return 0;
        }

        @Px
        public int getPaddingLeft() {
            TopBarView topBarView = this.mTopBarView;
            if (topBarView != null) {
                return topBarView.getPaddingLeft();
            }
            return 0;
        }

        @Px
        public int getPaddingRight() {
            TopBarView topBarView = this.mTopBarView;
            if (topBarView != null) {
                return topBarView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingTop() {
            TopBarView topBarView = this.mTopBarView;
            if (topBarView != null) {
                return topBarView.getPaddingTop();
            }
            return 0;
        }

        public boolean getReverseLayout() {
            return this.mReverseLayout;
        }

        public int getSpecHeight() {
            return this.mSpecHeight;
        }

        public int getSpecWidth() {
            return this.mSpecWidth;
        }

        public View getTopBarView() {
            return this.mTopBarView;
        }

        @Px
        public int getWidth() {
            return this.mWidth;
        }

        public boolean isLayoutRTL() {
            return ViewCompat.getLayoutDirection(this.mTopBarView) == 1;
        }

        public void layoutWithMargins(@NonNull View view, int i10, int i11, int i12, int i13) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (TopBarView.DEBUG_LOG) {
                Log.d(TopBarView.TAG, "TopBarView::layoutWithMargins: ,leftMargin=" + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ",topMargin=" + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ",lp.rightMargin=" + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ",lp.bottomMargin=" + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + ",view=" + view, new Object[0]);
            }
            view.layout(i10 + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i11 + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, i12 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i13 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        public void measureChildWithMargins(@NonNull View view) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (TopBarView.DEBUG_LOG) {
                Log.d(TopBarView.TAG, "measureChildWithMargins: getPaddingLeft=" + getPaddingLeft() + ",getPaddingRight=" + getPaddingRight() + ",leftMargin=" + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ",rightMargin=" + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ",width=" + ((ViewGroup.MarginLayoutParams) layoutParams).width + ",view=" + view, new Object[0]);
            }
            view.measure(ViewGroup.getChildMeasureSpec(getSpecWidth(), view.getPaddingRight() + view.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(getSpecHeight(), view.getPaddingBottom() + view.getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
        }

        public void onLayoutChildren(Recycler recycler, State state) {
            ensureLayoutState();
            detachAndScrapAttachedViews(recycler);
            fillViews(recycler, state);
        }

        public void resetLayoutState() {
            if (isLayoutRTL()) {
                if (getReverseLayout()) {
                    this.mLayoutState.mOffset = getPaddingLeft() + ((int) this.mTopBarView.getStartLayoutItemMarginStart());
                    this.mLayoutState.mLayoutDirection = 1;
                    return;
                } else {
                    this.mLayoutState.mOffset = (getWidth() - getPaddingRight()) - ((int) this.mTopBarView.getEndLayoutItemMarginStart());
                    this.mLayoutState.mLayoutDirection = -1;
                    return;
                }
            }
            if (getReverseLayout()) {
                this.mLayoutState.mOffset = (getWidth() - getPaddingRight()) - ((int) this.mTopBarView.getEndLayoutItemMarginStart());
                this.mLayoutState.mLayoutDirection = -1;
            } else {
                this.mLayoutState.mOffset = getPaddingLeft() + ((int) this.mTopBarView.getStartLayoutItemMarginStart());
                this.mLayoutState.mLayoutDirection = 1;
            }
        }

        public void setMeasureSpecs(int i10, int i11) {
            this.mSpecWidth = i10;
            this.mSpecHeight = i11;
            this.mWidth = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.mWidthMode = mode;
            if (mode == 0) {
                this.mWidth = 0;
            }
            this.mHeight = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.mHeightMode = mode2;
            if (mode2 == 0) {
                this.mHeight = 0;
            }
        }

        public void setReverseLayout(boolean z4) {
            Log.d(TopBarView.TAG, O.b("setReverseLayout=", z4), new Object[0]);
            this.mReverseLayout = z4;
        }

        public void setTopBarView(TopBarView topBarView) {
            if (topBarView == null) {
                this.mTopBarView = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mTopBarView = topBarView;
                this.mWidth = topBarView.getWidth();
                this.mHeight = topBarView.getHeight();
            }
            this.mWidthMode = 1073741824;
            this.mHeightMode = 1073741824;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public void addView(View view, int i10) {
            TopBarViewHolder childViewHolderInt = TopBarView.getChildViewHolderInt(view);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (!childViewHolderInt.wasReturnedFromScrap()) {
                if (TopBarView.DEBUG_LOG) {
                    Log.d(TopBarView.TAG, "TopBarView:addView", new Object[0]);
                }
                this.mTopBarView.addView(view, i10);
                layoutParams.mInsetsDirty = true;
                return;
            }
            if (TopBarView.DEBUG_LOG) {
                Log.d(TopBarView.TAG, "TopBarView:addView: attachViewToParent", new Object[0]);
            }
            this.mTopBarView.getRecycler().unscrapView(childViewHolderInt);
            childViewHolderInt.clearTmpDetachFlag();
            this.mTopBarView.attachViewToParent(view, i10, view.getLayoutParams());
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        public TopBarLayoutManager(boolean z4) {
            this.mReverseLayout = z4;
        }
    }

    public class TopBarViewDataObserver extends AdapterDataObserver {
        public TopBarViewDataObserver() {
        }

        @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.AdapterDataObserver
        public void onChanged() {
            TopBarView.this.processDataSetCompletelyChanged(true);
            if (TopBarView.this.mAdapterHelper.hasPendingUpdates()) {
                return;
            }
            TopBarView.this.requestLayout();
        }

        @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.AdapterDataObserver
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            Log.d(TopBarView.TAG_CHANGED_ITEM, "TopBarViewDataObserver:onItemRangeChanged", new Object[0]);
            if (TopBarView.this.mAdapterHelper.onItemRangeChanged(i10, i11, obj)) {
                triggerUpdateProcessor("onItemRangeChanged");
            }
        }

        @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.AdapterDataObserver
        public void onItemRangeInserted(int i10, int i11) {
            Log.d(TopBarView.TAG, "TopBarView_inserted_item::TopBarViewDataObserver::onItemRangeInserted", new Object[0]);
            if (TopBarView.this.mAdapterHelper.onItemRangeInserted(i10, i11)) {
                triggerUpdateProcessor("onItemRangeInserted");
            }
        }

        @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.AdapterDataObserver
        public void onItemRangeMoved(int i10, int i11, int i12) {
            Log.d(TopBarView.TAG_MOVED_ITEM, "TopBarViewDataObserver:onItemRangeMoved", new Object[0]);
            if (TopBarView.this.mAdapterHelper.onItemRangeMoved(i10, i11, i12)) {
                triggerUpdateProcessor("onItemRangeMoved");
            }
        }

        @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.AdapterDataObserver
        public void onItemRangeRemoved(int i10, int i11) {
            Log.d(TopBarView.TAG_REMOVED_ITEM, "TopBarViewDataObserver:onItemRangeRemoved", new Object[0]);
            if (TopBarView.this.mAdapterHelper.onItemRangeRemoved(i10, i11)) {
                triggerUpdateProcessor("onItemRangeRemoved");
            }
        }

        public void triggerUpdateProcessor(String str) {
            Log.d(TopBarView.TAG, Q.e("triggerUpdateProcessor::requestLayout<", str, ">"), new Object[0]);
            TopBarView topBarView = TopBarView.this;
            if (!topBarView.mFirstLayoutComplete || topBarView.isLayoutRequested()) {
                return;
            }
            TopBarView.this.requestLayout();
        }
    }

    public static class TopBarViewHolder {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public int configItem;

        @NonNull
        public final View itemView;
        public int itemViewVisibility;
        Adapter<? extends TopBarViewHolder> mBindingAdapter;
        int mFlags;
        TopBarView mOwnerTopBarView;
        public String text;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        int mGravity = GravityCompat.START;
        float mItemViewAlpha = 1.0f;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        Recycler mScrapContainer = null;
        boolean mInChangeScrap = false;

        @VisibleForTesting
        int mPendingAccessibilityState = -1;

        public TopBarViewHolder(@NonNull View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        public void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        public void addFlags(int i10) {
            this.mFlags = i10 | this.mFlags;
        }

        public void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        public void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        public void clearRemovedFlag() {
            this.mFlags &= -9;
        }

        public void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        public void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        public void clearUpdatedFlag() {
            this.mFlags &= -3;
        }

        public void flagRemovedAndOffsetPosition(int i10, int i11, boolean z4) {
            addFlags(8);
            offsetPosition(i11, z4);
            this.mPosition = i10;
        }

        public int getConfigItem() {
            return this.configItem;
        }

        public int getGravity() {
            return this.mGravity;
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public float getItemViewAlpha() {
            return this.mItemViewAlpha;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public int getItemViewVisibility() {
            return this.itemViewVisibility;
        }

        public final int getLayoutPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        @Deprecated
        public final int getPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        public List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        public boolean hasAnyOfTheFlags(int i10) {
            return (this.mFlags & i10) != 0;
        }

        public boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        public boolean isScrap() {
            return this.mScrapContainer != null;
        }

        public boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        public boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        public boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        public void offsetPosition(int i10, boolean z4) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z4) {
                this.mPreLayoutPosition += i10;
            }
            this.mPosition += i10;
            if (this.itemView.getLayoutParams() != null) {
                ((LayoutParams) this.itemView.getLayoutParams()).mInsetsDirty = true;
            }
        }

        public void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            clearPayload();
            this.mPendingAccessibilityState = -1;
        }

        public void setFlags(int i10, int i11) {
            this.mFlags = (i10 & i11) | (this.mFlags & (~i11));
        }

        public void setGravity(int i10) {
            this.mGravity = i10;
        }

        public void setItemViewAlpha(float f10) {
            this.mItemViewAlpha = f10;
        }

        public void setItemViewVisibility(int i10) {
            this.itemViewVisibility = i10;
        }

        public void setScrapContainer(Recycler recycler, boolean z4) {
            this.mScrapContainer = recycler;
            this.mInChangeScrap = z4;
        }

        public boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("TopBarViewHolder{" + Integer.toHexString(hashCode()) + ", configItem=" + Z0.a(this.configItem) + ", position=" + this.mPosition + ", id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            StringBuilder sb3 = new StringBuilder(" itemView=");
            sb3.append(this.itemView);
            sb2.append(sb3.toString());
            if (isScrap()) {
                sb2.append(" scrap ");
                sb2.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            sb2.append(" Flags=" + this.mFlags);
            if (isInvalid()) {
                sb2.append(" invalid");
            }
            if (!isBound()) {
                sb2.append(" unbound");
            }
            if (needsUpdate()) {
                sb2.append(" update");
            }
            if (isRemoved()) {
                sb2.append(" removed");
            }
            if (shouldIgnore()) {
                sb2.append(" ignored");
            }
            if (isTmpDetached()) {
                sb2.append(" tmpDetached");
            }
            if (isAdapterPositionUnknown()) {
                sb2.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append(" gravity=" + this.mGravity);
            sb2.append(" text=" + this.text);
            sb2.append("}");
            return sb2.toString();
        }

        public boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TopBarView(@NonNull Context context) {
        this(context, null);
    }

    private void addAnimatingView(TopBarViewHolder topBarViewHolder) {
        Log.d(TAG, "animateDisappearance: addAnimatingView", new Object[0]);
        View view = topBarViewHolder.itemView;
        boolean z4 = view.getParent() == this;
        if (topBarViewHolder.isTmpDetached()) {
            Log.d(TAG, "animateDisappearance: addAnimatingView -> attachViewToParent", new Object[0]);
            topBarViewHolder.clearTmpDetachFlag();
            this.mHiddenViews.add(view);
            attachViewToParent(view, -1, view.getLayoutParams());
            return;
        }
        if (z4) {
            return;
        }
        Log.d(TAG, "animateDisappearance: addAnimatingView -> addView", new Object[0]);
        addView(view);
    }

    private void animateChange(@NonNull TopBarViewHolder topBarViewHolder, @NonNull TopBarViewHolder topBarViewHolder2, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        if (topBarViewHolder != topBarViewHolder2) {
            this.mRecycler.unscrapView(topBarViewHolder);
            addAnimatingView(topBarViewHolder);
        }
        if (this.mItemAnimator.animateChange(topBarViewHolder, topBarViewHolder2, itemHolderInfo, itemHolderInfo2)) {
            postAnimationRunner();
        }
    }

    private void dispatchLayoutStep1() {
        this.mViewInfoStore.clear();
        processAdapterUpdatesAndSetAnimationFlags();
        this.mItemsChanged = false;
        State state = this.mState;
        state.setInPreLayout(state.mRunPredictiveAnimations);
        this.mState.mItemCount = this.mAdapter.getItemCount();
        Log.d(TAG, "dispatchLayoutStep1: mLayoutStep=" + this.mState.mLayoutStep + ",getItemCount=" + this.mState.mItemCount, new Object[0]);
        if (this.mState.mRunSimpleAnimations) {
            int childCount = getChildCount() - this.mHiddenViews.size();
            Log.d(TAG, C0644w3.i("dispatchLayoutStep1: ChildCount=", childCount), new Object[0]);
            for (int i10 = 0; i10 < childCount; i10++) {
                TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i10));
                if (DEBUG_LOG) {
                    Log.d(TAG, "dispatchLayoutStep1: viewHolder=" + childViewHolderInt, new Object[0]);
                }
                if (!childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                    this.mViewInfoStore.addToPreLayout(childViewHolderInt, this.mItemAnimator.recordPreLayoutInformation(childViewHolderInt));
                    if (childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.isInvalid()) {
                        childViewHolderInt.text = "[old-old]" + childViewHolderInt.text;
                        this.mViewInfoStore.addToOldChangeHolders((long) childViewHolderInt.mPosition, childViewHolderInt);
                    }
                }
            }
        }
        clearOldPositions();
        this.mState.mLayoutStep = 2;
    }

    private void dispatchLayoutStep2() {
        this.mState.mItemCount = this.mAdapter.getItemCount();
        boolean z4 = false;
        Log.d(TAG, "dispatchLayoutStep2: mLayoutStep=" + this.mState.mLayoutStep, new Object[0]);
        this.mState.setInPreLayout(false);
        this.mLayout.onLayoutChildren(this.mRecycler, this.mState);
        State state = this.mState;
        if (state.mRunSimpleAnimations && this.mItemAnimator != null) {
            z4 = true;
        }
        state.mRunSimpleAnimations = z4;
        state.mLayoutStep = 4;
    }

    private void dispatchLayoutStep3() {
        Log.d(TAG, "dispatchLayoutStep3: mLayoutStep=" + this.mState.mLayoutStep, new Object[0]);
        State state = this.mState;
        state.mLayoutStep = 1;
        if (state.mRunSimpleAnimations) {
            int childCount = getChildCount();
            Log.d(TAG, C0644w3.i("dispatchLayoutStep3: ChildCount=", childCount), new Object[0]);
            for (int i10 = childCount - 1; i10 >= 0; i10--) {
                TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i10));
                if (DEBUG_LOG) {
                    Log.d(TAG, "dispatchLayoutStep3: view=" + childViewHolderInt.itemView, new Object[0]);
                }
                if (!childViewHolderInt.shouldIgnore()) {
                    this.mViewInfoStore.addToPostLayout(childViewHolderInt, this.mItemAnimator.recordPostLayoutInformation(childViewHolderInt));
                    TopBarViewHolder fromOldChangeHolders = this.mViewInfoStore.getFromOldChangeHolders(childViewHolderInt.mPosition);
                    if (fromOldChangeHolders != null && !fromOldChangeHolders.shouldIgnore()) {
                        animateChange(fromOldChangeHolders, childViewHolderInt, this.mViewInfoStore.popFromPreLayout(fromOldChangeHolders), this.mViewInfoStore.popFromPostLayout(childViewHolderInt));
                    }
                }
            }
            this.mViewInfoStore.process(this.mViewInfoProcessCallback);
        } else {
            int childCount2 = getChildCount();
            Log.d(TAG, C0644w3.i("dispatchLayoutStep3: Not Animations, ChildCount=", childCount2), new Object[0]);
            for (int i11 = childCount2 - 1; i11 >= 0; i11--) {
                View childAt = getChildAt(i11);
                TopBarViewHolder childViewHolderInt2 = getChildViewHolderInt(childAt);
                if (DEBUG_LOG) {
                    Log.d(TAG, "dispatchLayoutStep3: Not Animations, view=" + childViewHolderInt2.itemView, new Object[0]);
                }
                if (!childViewHolderInt2.shouldIgnore()) {
                    childAt.setAlpha(childViewHolderInt2.getItemViewAlpha());
                }
            }
        }
        Recycler recycler = this.mRecycler;
        if (recycler != null) {
            recycler.clear();
        }
        this.mDataSetHasChangedAfterLayout = false;
        this.mViewInfoStore.clear();
        State state2 = this.mState;
        state2.mPreviousLayoutItemCount = state2.mItemCount;
    }

    public static TopBarViewHolder getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).mViewHolder;
    }

    private void hideViewInternal(View view) {
        this.mHiddenViews.add(view);
    }

    private void initAdapterManager() {
        this.mAdapterHelper = new AdapterHelper(new AdapterHelper.Callback() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.2
            public void dispatchUpdate(AdapterHelper.UpdateOp updateOp) {
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.AdapterHelper.Callback
            public void markViewHoldersUpdated(int i10, int i11, Object obj) {
                Log.d(TopBarView.TAG_CHANGED_ITEM, "AdapterHelper:postponeAndUpdateViewHolders:markViewHoldersUpdated", new Object[0]);
                TopBarView.this.viewRangeUpdate(i10, i11, obj);
                TopBarView.this.mItemsChanged = true;
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.AdapterHelper.Callback
            public void offsetPositionsForAdd(int i10, int i11) {
                Log.d(TopBarView.TAG, "TopBarView_inserted_item::AdapterHelper:postponeAndUpdateViewHolders:offsetPositionsForAdd", new Object[0]);
                TopBarView.this.offsetPositionRecordsForInsert(i10, i11);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.AdapterHelper.Callback
            public void offsetPositionsForMove(int i10, int i11) {
                Log.d(TopBarView.TAG_MOVED_ITEM, "AdapterHelper:postponeAndUpdateViewHolders:offsetPositionsForMove", new Object[0]);
                TopBarView.this.offsetPositionRecordsForMove(i10, i11);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.AdapterHelper.Callback
            public void offsetPositionsForRemovingLaidOutOrNewView(int i10, int i11) {
                Log.d(TopBarView.TAG_REMOVED_ITEM, "AdapterHelper:postponeAndUpdateViewHolders:offsetPositionsForRemovingLaidOutOrNewView", new Object[0]);
                TopBarView.this.offsetPositionRecordsForRemove(i10, i11, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        Log.d(TAG, "TopBarView:ItemAnimatorRunner", new Object[0]);
        ItemAnimator itemAnimator = this.mItemAnimator;
        if (itemAnimator != null) {
            itemAnimator.runPendingAnimations();
        }
        this.mPostedAnimatorRunner = false;
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z4 = false;
        Log.d(TAG, "dispatchLayoutStep1::processAdapterUpdatesAndSetAnimationFlags", new Object[0]);
        this.mAdapterHelper.preProcess();
        State state = this.mState;
        if (this.mFirstLayoutComplete && this.mItemAnimator != null && !this.mDataSetHasChangedAfterLayout) {
            z4 = true;
        }
        state.mRunSimpleAnimations = z4;
        state.mRunPredictiveAnimations = z4;
    }

    private boolean unhideViewInternal(View view) {
        return this.mHiddenViews.remove(view);
    }

    public void animateDisappearance(@NonNull TopBarViewHolder topBarViewHolder, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        Log.d(TAG_REMOVED_ITEM, "TopBarView:ProcessCallback:animateDisappearance", new Object[0]);
        this.mRecycler.unscrapView(topBarViewHolder);
        addAnimatingView(topBarViewHolder);
        if (this.mItemAnimator.animateDisappearance(topBarViewHolder, itemHolderInfo, itemHolderInfo2)) {
            postAnimationRunner();
        }
    }

    public boolean canReuseUpdatedViewHolder(TopBarViewHolder topBarViewHolder) {
        ItemAnimator itemAnimator = this.mItemAnimator;
        return itemAnimator == null || itemAnimator.canReuseUpdatedViewHolder(topBarViewHolder, topBarViewHolder.getUnmodifiedPayloads());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void clearOldPositions() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i10));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
    }

    public void dispatchLayout() {
        if (this.mAdapter == null) {
            Log.w(TAG, "No adapter attached; skipping layout", new Object[0]);
            return;
        }
        if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout", new Object[0]);
            return;
        }
        Log.d(TAG, "E: dispatchLayoutStep: mLayoutStep=" + this.mState.mLayoutStep, new Object[0]);
        if (this.mState.mLayoutStep == 1) {
            dispatchLayoutStep1();
            dispatchLayoutStep2();
            dispatchLayoutStep3();
        }
        Log.d(TAG, "X: dispatchLayoutStep: mLayoutStep=" + this.mState.mLayoutStep, new Object[0]);
    }

    @Nullable
    public TopBarViewHolder findViewHolderForAdapterPosition(int i10) {
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i11));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionFor(childViewHolderInt) == i10) {
                return childViewHolderInt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        TopBarLayoutManager topBarLayoutManager = this.mLayout;
        if (topBarLayoutManager != null) {
            return topBarLayoutManager.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("TopBarView has no LayoutManager");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return this.mLayout.generateLayoutParams(getContext(), attributeSet);
    }

    public int getAdapterPositionFor(TopBarViewHolder topBarViewHolder) {
        if (topBarViewHolder.hasAnyOfTheFlags(524) || !topBarViewHolder.isBound()) {
            return -1;
        }
        return topBarViewHolder.mPosition;
    }

    public TopBarViewHolder getChildViewHolder(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public int getDegree() {
        return this.mDegree;
    }

    public float getEndLayoutItemMarginEnd() {
        return this.mEndLayoutItemMarginEnd;
    }

    public float getEndLayoutItemMarginStart() {
        return this.mEndLayoutItemMarginStart;
    }

    public Recycler getRecycler() {
        return this.mRecycler;
    }

    public float getStartLayoutItemMarginEnd() {
        return this.mStartLayoutItemMarginEnd;
    }

    public float getStartLayoutItemMarginStart() {
        return this.mStartLayoutItemMarginStart;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public void markKnownViewsInvalid() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i10));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
    }

    public void offsetPositionRecordsForInsert(int i10, int i11) {
        int childCount = getChildCount();
        Log.d(TAG, C0644w3.i("TopBarView_inserted_item::TopBarView::offsetPositionRecordsForInsert: childCount=", childCount), new Object[0]);
        for (int i12 = 0; i12 < childCount; i12++) {
            TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i12));
            if (childViewHolderInt != null && childViewHolderInt.mPosition >= i10) {
                childViewHolderInt.offsetPosition(i11, false);
            }
            if (DEBUG_LOG) {
                Log.d(TAG, N.f(childViewHolderInt, new StringBuilder("TopBarView_inserted_item::TopBarView::offsetPositionRecordsForInsert: holder=")), new Object[0]);
            }
        }
    }

    public void offsetPositionRecordsForMove(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int childCount = getChildCount();
        if (i10 < i11) {
            i12 = -1;
            i14 = i10;
            i13 = i11;
        } else {
            i12 = 1;
            i13 = i10;
            i14 = i11;
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i16));
            if (childViewHolderInt != null && (i15 = childViewHolderInt.mPosition) >= i14 && i15 <= i13) {
                if (i15 == i10) {
                    childViewHolderInt.offsetPosition(i11 - i10, false);
                } else {
                    childViewHolderInt.offsetPosition(i12, false);
                }
            }
        }
    }

    public void offsetPositionRecordsForRemove(int i10, int i11, boolean z4) {
        int i12 = i10 + i11;
        int childCount = getChildCount();
        Log.d(TAG_REMOVED_ITEM, C0644w3.i("TopBarView:offsetPositionRecordsForRemove,childCount:", childCount), new Object[0]);
        for (int i13 = 0; i13 < childCount; i13++) {
            TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i13));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i14 = childViewHolderInt.mPosition;
                if (i14 >= i12) {
                    childViewHolderInt.offsetPosition(-i11, z4);
                } else if (i14 >= i10) {
                    childViewHolderInt.flagRemovedAndOffsetPosition(i10 - 1, -i11, z4);
                }
            }
            if (DEBUG_LOG) {
                Log.d(TAG_REMOVED_ITEM, N.f(childViewHolderInt, new StringBuilder("offsetPositionRecordsForRemove: ")), new Object[0]);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z4 = false;
        this.mPostedAnimatorRunner = false;
        this.mIsAttached = true;
        if (this.mFirstLayoutComplete && !isLayoutRequested()) {
            z4 = true;
        }
        this.mFirstLayoutComplete = z4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsAttached = false;
        removeCallbacks(this.mItemAnimatorRunner);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        dispatchLayout();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        TopBarLayoutManager topBarLayoutManager = this.mLayout;
        if (topBarLayoutManager != null) {
            topBarLayoutManager.setMeasureSpecs(i10, i11);
        }
    }

    public void postAnimationRunner() {
        Log.d(TAG, "postAnimationRunner: mPostedAnimatorRunner=" + this.mPostedAnimatorRunner + ",mIsAttached=" + this.mIsAttached, new Object[0]);
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        ViewCompat.postOnAnimation(this, this.mItemAnimatorRunner);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z4) {
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void removeAnimatingView(View view) {
        view.clearAnimation();
        removeView(view);
        this.mRecycler.unscrapView(getChildViewHolderInt(view));
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z4) {
        TopBarViewHolder childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null && childViewHolderInt.isTmpDetached()) {
            childViewHolderInt.clearTmpDetachFlag();
        }
        view.clearAnimation();
        super.removeDetachedView(view, z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public void setAdapter(@Nullable Adapter adapter) {
        Adapter adapter2 = this.mAdapter;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromTopBarView(this);
        }
        this.mAdapterHelper.reset();
        this.mAdapter = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.mObserver);
            adapter.onAttachedToTopBarView(this);
        }
        if (isInLayout()) {
            return;
        }
        requestLayout();
    }

    public void setDegree(int i10) {
        this.mDegree = i10;
    }

    public void setItemAnimator(@Nullable ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.mItemAnimator;
        if (itemAnimator2 != null) {
            itemAnimator2.endAnimations();
            this.mItemAnimator.setListener(null);
        }
        this.mItemAnimator = itemAnimator;
        if (itemAnimator != null) {
            itemAnimator.setListener(this.mItemAnimatorListener);
        }
    }

    public void setLayoutManager(@Nullable TopBarLayoutManager topBarLayoutManager) {
        Log.d(TAG, "setLayoutManager requestLayout", new Object[0]);
        TopBarLayoutManager topBarLayoutManager2 = this.mLayout;
        if (topBarLayoutManager == topBarLayoutManager2) {
            return;
        }
        if (topBarLayoutManager2 != null) {
            ItemAnimator itemAnimator = this.mItemAnimator;
            if (itemAnimator != null) {
                itemAnimator.endAnimations();
            }
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).clearAnimation();
                removeViewAt(childCount);
            }
            this.mRecycler.clear();
            this.mLayout.setTopBarView(this);
            this.mLayout = null;
        } else {
            this.mRecycler.clear();
        }
        removeAllViews();
        this.mLayout = topBarLayoutManager;
        if (topBarLayoutManager != null) {
            topBarLayoutManager.setTopBarView(this);
        }
        if (isInLayout()) {
            return;
        }
        requestLayout();
    }

    public void viewRangeUpdate(int i10, int i11, Object obj) {
        int i12;
        int childCount = getChildCount();
        int i13 = i11 + i10;
        Log.d(TAG_CHANGED_ITEM, C0644w3.i("TopBarView:viewRangeUpdate,childCount:", childCount), new Object[0]);
        for (int i14 = 0; i14 < childCount; i14++) {
            TopBarViewHolder childViewHolderInt = getChildViewHolderInt(getChildAt(i14));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i12 = childViewHolderInt.mPosition) >= i10 && i12 < i13) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                if (DEBUG_LOG) {
                    Log.d(TAG_CHANGED_ITEM, N.f(childViewHolderInt, new StringBuilder("TopBarView:viewRangeUpdate,")), new Object[0]);
                }
            }
        }
    }

    public static abstract class Adapter<VH extends TopBarViewHolder> {
        private final AdapterDataObservable mObservable = new AdapterDataObservable();

        public final void bindViewHolder(@NonNull VH vh2, int i10) {
            onBindViewHolder(vh2, i10);
        }

        @NonNull
        public final VH createViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            VH vh2 = (VH) onCreateViewHolder(viewGroup, i10);
            if (vh2.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            vh2.mItemViewType = i10;
            return vh2;
        }

        public abstract int getItemCount();

        public float getItemViewAlpha(int i10) {
            return 1.0f;
        }

        public int getItemViewGravity(int i10) {
            return GravityCompat.START;
        }

        public int getItemViewType(int i10) {
            return 0;
        }

        public int getItemViewVisibility(int i10) {
            return -1;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.notifyChanged();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final void notifyItemChanged(int i10) {
            Log.d(TopBarView.TAG_CHANGED_ITEM, "Adapter notifyItemChanged", new Object[0]);
            this.mObservable.notifyItemRangeChanged(i10, 1);
        }

        public final void notifyItemInserted(int i10) {
            Log.d(TopBarView.TAG_INSERTED_ITEM, "Adapter notifyItemInserted", new Object[0]);
            this.mObservable.notifyItemRangeInserted(i10, 1);
        }

        public final void notifyItemRemoved(int i10) {
            Log.d(TopBarView.TAG_REMOVED_ITEM, "Adapter notifyItemRemoved", new Object[0]);
            this.mObservable.notifyItemRangeRemoved(i10, 1);
        }

        public void onAttachedToTopBarView(@NonNull TopBarView topBarView) {
        }

        public abstract void onBindViewHolder(@NonNull VH vh2, int i10);

        @NonNull
        public abstract VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10);

        public void onDetachedFromTopBarView(@NonNull TopBarView topBarView) {
        }

        public void registerAdapterDataObserver(@NonNull AdapterDataObserver adapterDataObserver) {
            this.mObservable.registerObserver(adapterDataObserver);
        }

        public void unregisterAdapterDataObserver(@NonNull AdapterDataObserver adapterDataObserver) {
            this.mObservable.unregisterObserver(adapterDataObserver);
        }

        public final void notifyItemChanged(int i10, @Nullable Object obj) {
            Log.d(TopBarView.TAG_CHANGED_ITEM, "Adapter notifyItemChanged", new Object[0]);
            this.mObservable.notifyItemRangeChanged(i10, 1, obj);
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        boolean mInsetsDirty;
        TopBarViewHolder mViewHolder;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mInsetsDirty = true;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.mInsetsDirty = true;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mInsetsDirty = true;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mInsetsDirty = true;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.mInsetsDirty = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TopBarView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mViewInfoStore = new ViewInfoStore();
        this.mState = new State();
        this.mItemAnimator = new DefaultItemAnimator();
        this.mRecycler = new Recycler();
        this.mItemsChanged = false;
        this.mPostedAnimatorRunner = false;
        this.mDataSetHasChangedAfterLayout = false;
        this.mObserver = new TopBarViewDataObserver();
        this.mItemAnimatorListener = new ItemAnimatorRestoreListener(this, 0);
        this.mHiddenViews = new ArrayList();
        this.mItemAnimatorRunner = new RunnableC0621s0(this, 22);
        this.mViewInfoProcessCallback = new ViewInfoStore.ProcessCallback() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.1
            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.ViewInfoStore.ProcessCallback
            public void processAppeared(TopBarViewHolder topBarViewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo, ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                Log.d(TopBarView.TAG, "TopBarView_inserted_item::TopBarView:ProcessCallback:animateAppearance", new Object[0]);
                if (TopBarView.this.mItemAnimator.animateAppearance(topBarViewHolder, itemHolderInfo, itemHolderInfo2)) {
                    TopBarView.this.postAnimationRunner();
                }
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.ViewInfoStore.ProcessCallback
            public void processDisappeared(TopBarViewHolder topBarViewHolder, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                TopBarView.this.animateDisappearance(topBarViewHolder, itemHolderInfo, itemHolderInfo2);
            }

            @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.ViewInfoStore.ProcessCallback
            public void processPersistent(TopBarViewHolder topBarViewHolder, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                Log.d(TopBarView.TAG_MOVED_ITEM, "TopBarView:ProcessCallback:processPersistent", new Object[0]);
                if (TopBarView.this.mItemAnimator.animatePersistence(topBarViewHolder, itemHolderInfo, itemHolderInfo2)) {
                    TopBarView.this.postAnimationRunner();
                }
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.TopBarView);
        this.mStartLayoutItemMarginStart = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        this.mStartLayoutItemMarginEnd = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.mEndLayoutItemMarginStart = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.mEndLayoutItemMarginEnd = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        ItemAnimator itemAnimator = this.mItemAnimator;
        if (itemAnimator != null) {
            itemAnimator.setListener(this.mItemAnimatorListener);
        }
        initAdapterManager();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        TopBarLayoutManager topBarLayoutManager = this.mLayout;
        if (topBarLayoutManager != null) {
            return topBarLayoutManager.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("TopBarView has no LayoutManager");
    }
}
