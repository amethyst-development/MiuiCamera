package com.android.camera2.compat.theme.custom.mm.top.topbarview;

import A.C0594m2;
import A.N;
import A3.H2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {
    private static final boolean DEBUG = false;
    private static final String TAG = "DefaultItemAnimator";
    private static TimeInterpolator sDefaultInterpolator;
    private ArrayList<TopBarView.TopBarViewHolder> mPendingRemovals = new ArrayList<>();
    private ArrayList<TopBarView.TopBarViewHolder> mPendingAdditions = new ArrayList<>();
    private ArrayList<MoveInfo> mPendingMoves = new ArrayList<>();
    private ArrayList<ChangeInfo> mPendingChanges = new ArrayList<>();
    ArrayList<ArrayList<TopBarView.TopBarViewHolder>> mAdditionsList = new ArrayList<>();
    ArrayList<ArrayList<MoveInfo>> mMovesList = new ArrayList<>();
    ArrayList<ArrayList<ChangeInfo>> mChangesList = new ArrayList<>();
    ArrayList<TopBarView.TopBarViewHolder> mAddAnimations = new ArrayList<>();
    Map<TopBarView.TopBarViewHolder, MoveInfo> mMoveAnimations = new ConcurrentHashMap();
    ArrayList<TopBarView.TopBarViewHolder> mRemoveAnimations = new ArrayList<>();
    ArrayList<TopBarView.TopBarViewHolder> mChangeAnimations = new ArrayList<>();

    public static class MoveInfo {
        public int fromX;
        public int fromY;
        public TopBarView.TopBarViewHolder holder;
        public int toX;
        public int toY;

        public MoveInfo(TopBarView.TopBarViewHolder topBarViewHolder, int i10, int i11, int i12, int i13) {
            this.holder = topBarViewHolder;
            this.fromX = i10;
            this.fromY = i11;
            this.toX = i12;
            this.toY = i13;
        }
    }

    private void animateRemoveImpl(final TopBarView.TopBarViewHolder topBarViewHolder) {
        Log.d("TopBarView_removed_item", "DefaultItemAnimator:animateRemoveImpl[" + topBarViewHolder.toString() + "]", new Object[0]);
        final View view = topBarViewHolder.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mRemoveAnimations.add(topBarViewHolder);
        viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Log.d("TopBarView_removed_item", N.f(topBarViewHolder, new StringBuilder("DefaultItemAnimator:animateRemoveImpl:onAnimationEnd,")), new Object[0]);
                viewPropertyAnimatorAnimate.setListener(null);
                view.setAlpha(1.0f);
                DefaultItemAnimator.this.dispatchRemoveFinished(topBarViewHolder, "animateRemoveImpl-onAnimationEnd");
                DefaultItemAnimator.this.mRemoveAnimations.remove(topBarViewHolder);
                DefaultItemAnimator.this.dispatchFinishedWhenDone();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                DefaultItemAnimator.this.dispatchRemoveStarting(topBarViewHolder);
                Log.d("TopBarView_removed_item", N.f(topBarViewHolder, new StringBuilder("DefaultItemAnimator:animateRemoveImpl:onAnimationStart,")), new Object[0]);
            }
        }).start();
    }

    private void endChangeAnimation(List<ChangeInfo> list, TopBarView.TopBarViewHolder topBarViewHolder) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = list.get(size);
            if (endChangeAnimationIfNecessary(changeInfo, topBarViewHolder) && changeInfo.oldHolder == null && changeInfo.newHolder == null) {
                list.remove(changeInfo);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void endChangeAnimationIfNecessary(ChangeInfo changeInfo) {
        TopBarView.TopBarViewHolder topBarViewHolder = changeInfo.oldHolder;
        if (topBarViewHolder != null) {
            endChangeAnimationIfNecessary(changeInfo, topBarViewHolder);
        }
        TopBarView.TopBarViewHolder topBarViewHolder2 = changeInfo.newHolder;
        if (topBarViewHolder2 != null) {
            endChangeAnimationIfNecessary(changeInfo, topBarViewHolder2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cancelAll$0(TopBarView.TopBarViewHolder topBarViewHolder, MoveInfo moveInfo) {
        topBarViewHolder.itemView.animate().cancel();
    }

    private void resetAnimation(TopBarView.TopBarViewHolder topBarViewHolder, String str) {
        Log.d(TAG, N.f(topBarViewHolder, H2.i(str, ": resetAnimation,")), new Object[0]);
        if (sDefaultInterpolator == null) {
            sDefaultInterpolator = new ValueAnimator().getInterpolator();
        }
        topBarViewHolder.itemView.animate().setInterpolator(sDefaultInterpolator);
        endAnimation(topBarViewHolder);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.SimpleItemAnimator
    public boolean animateAdd(TopBarView.TopBarViewHolder topBarViewHolder) {
        Log.d(TAG, "animateAdd: holder=" + topBarViewHolder, new Object[0]);
        resetAnimation(topBarViewHolder, "animateAdd");
        topBarViewHolder.itemView.setAlpha(0.0f);
        this.mPendingAdditions.add(topBarViewHolder);
        return true;
    }

    public void animateAddImpl(final TopBarView.TopBarViewHolder topBarViewHolder) {
        Log.d("TopBarView_inserted_item", "DefaultItemAnimator:animateAddImpl[" + topBarViewHolder.toString() + "]", new Object[0]);
        final View view = topBarViewHolder.itemView;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mAddAnimations.add(topBarViewHolder);
        viewPropertyAnimatorAnimate.alpha(topBarViewHolder.getItemViewAlpha()).setDuration(getAddDuration()).setListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Log.d("TopBarView_inserted_item", "DefaultItemAnimator:animateAddImpl:onAnimationCancel", new Object[0]);
                view.setAlpha(topBarViewHolder.getItemViewAlpha());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Log.d("TopBarView_inserted_item", "DefaultItemAnimator:animateAddImpl:onAnimationEnd", new Object[0]);
                viewPropertyAnimatorAnimate.setListener(null);
                DefaultItemAnimator.this.dispatchAddFinished(topBarViewHolder, "animateAddImpl-onAnimationEnd");
                DefaultItemAnimator.this.mAddAnimations.remove(topBarViewHolder);
                DefaultItemAnimator.this.dispatchFinishedWhenDone();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Log.d("TopBarView_inserted_item", "DefaultItemAnimator:animateAddImpl:onAnimationStart", new Object[0]);
                DefaultItemAnimator.this.dispatchAddStarting(topBarViewHolder);
            }
        }).start();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.SimpleItemAnimator
    public boolean animateChange(TopBarView.TopBarViewHolder topBarViewHolder, TopBarView.TopBarViewHolder topBarViewHolder2, int i10, int i11, int i12, int i13) {
        for (int size = this.mChangesList.size() - 1; size >= 0; size--) {
            ArrayList<ChangeInfo> arrayList = this.mChangesList.get(size);
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                if (arrayList.get(size2).newHolder == topBarViewHolder2) {
                    Log.d(TAG, "animateChange: mChangesList NO CHANGE, oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
                    return false;
                }
            }
        }
        Iterator<TopBarView.TopBarViewHolder> it = this.mChangeAnimations.iterator();
        while (it.hasNext()) {
            if (it.next() == topBarViewHolder2) {
                Log.d(TAG, "animateChange: NO CHANGE, oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
                return false;
            }
        }
        for (int size3 = this.mAdditionsList.size() - 1; size3 >= 0; size3--) {
            if (this.mAdditionsList.get(size3).contains(topBarViewHolder2)) {
                Log.d(TAG, "animateChange: mAdditionsList NO CHANGE,oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
                return false;
            }
        }
        Iterator<TopBarView.TopBarViewHolder> it2 = this.mAddAnimations.iterator();
        while (it2.hasNext()) {
            if (it2.next() == topBarViewHolder2) {
                Log.d(TAG, "animateChange: mAddAnimations NO CHANGE, oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
                return false;
            }
        }
        for (int size4 = this.mMovesList.size() - 1; size4 >= 0; size4--) {
            ArrayList<MoveInfo> arrayList2 = this.mMovesList.get(size4);
            for (int size5 = arrayList2.size() - 1; size5 >= 0; size5--) {
                if (arrayList2.get(size5).holder == topBarViewHolder2) {
                    Log.d(TAG, "animateChange: mMovesList NO CHANGE, oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
                    return false;
                }
            }
        }
        Iterator<Map.Entry<TopBarView.TopBarViewHolder, MoveInfo>> it3 = this.mMoveAnimations.entrySet().iterator();
        while (it3.hasNext()) {
            if (it3.next().getKey() == topBarViewHolder2) {
                Log.d("TopBarView_moved_item", "animateChange: mMoveAnimations NO CHANGE, oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
                return false;
            }
        }
        Iterator<TopBarView.TopBarViewHolder> it4 = this.mRemoveAnimations.iterator();
        while (it4.hasNext()) {
            if (it4.next() == topBarViewHolder2) {
                Log.d(TAG, "animateChange: mRemoveAnimations NO CHANGE, oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
                return false;
            }
        }
        if (topBarViewHolder == topBarViewHolder2) {
            topBarViewHolder2.itemView.setAlpha(topBarViewHolder2.getItemViewAlpha());
            Log.d(TAG, "animateChange: animateMove, oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
            return animateMove(topBarViewHolder, i10, i11, i12, i13);
        }
        Log.d(TAG, "animateChange: oldHolder=" + topBarViewHolder + ",newHolder=" + topBarViewHolder2, new Object[0]);
        float translationX = topBarViewHolder.itemView.getTranslationX();
        float translationY = topBarViewHolder.itemView.getTranslationY();
        float alpha = topBarViewHolder.itemView.getAlpha();
        resetAnimation(topBarViewHolder, "old-animateChange");
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        topBarViewHolder.itemView.setTranslationX(translationX);
        topBarViewHolder.itemView.setTranslationY(translationY);
        topBarViewHolder.itemView.setAlpha(alpha);
        if (topBarViewHolder2 != null) {
            resetAnimation(topBarViewHolder2, "new-animateChange");
            topBarViewHolder2.itemView.setTranslationX(-i14);
            topBarViewHolder2.itemView.setTranslationY(-i15);
            topBarViewHolder2.itemView.setAlpha(0.0f);
        }
        this.mPendingChanges.add(new ChangeInfo(topBarViewHolder, topBarViewHolder2, i10, i11, i12, i13));
        return true;
    }

    public void animateChangeImpl(final ChangeInfo changeInfo) {
        final TopBarView.TopBarViewHolder topBarViewHolder = changeInfo.oldHolder;
        final View view = topBarViewHolder == null ? null : topBarViewHolder.itemView;
        final TopBarView.TopBarViewHolder topBarViewHolder2 = changeInfo.newHolder;
        final View view2 = topBarViewHolder2 != null ? topBarViewHolder2.itemView : null;
        if (view != null) {
            final ViewPropertyAnimator duration = view.animate().setDuration(getChangeDuration());
            this.mChangeAnimations.add(changeInfo.oldHolder);
            duration.translationX(changeInfo.toX - changeInfo.fromX);
            duration.translationY(changeInfo.toY - changeInfo.fromY);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view.setAlpha(topBarViewHolder.getItemViewAlpha());
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    DefaultItemAnimator.this.dispatchChangeFinished(changeInfo.oldHolder, true, "old-animateChangeImpl-onAnimationEnd");
                    DefaultItemAnimator.this.mChangeAnimations.remove(changeInfo.oldHolder);
                    DefaultItemAnimator.this.dispatchFinishedWhenDone();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.dispatchChangeStarting(changeInfo.oldHolder, true);
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.mChangeAnimations.add(changeInfo.newHolder);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(getChangeDuration()).alpha(changeInfo.newHolder.getItemViewAlpha()).setListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view2.setAlpha(topBarViewHolder2.getItemViewAlpha());
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    DefaultItemAnimator.this.dispatchChangeFinished(changeInfo.newHolder, false, "new-animateChangeImpl-onAnimationEnd");
                    DefaultItemAnimator.this.mChangeAnimations.remove(changeInfo.newHolder);
                    DefaultItemAnimator.this.dispatchFinishedWhenDone();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    DefaultItemAnimator.this.dispatchChangeStarting(changeInfo.newHolder, false);
                }
            }).start();
        }
        if (TopBarView.DEBUG_LOG) {
            Log.d(TAG, "animateChangeImpl: oldHolder=" + topBarViewHolder + ",,,,newHolder=" + topBarViewHolder2, new Object[0]);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.SimpleItemAnimator
    public boolean animateMove(TopBarView.TopBarViewHolder topBarViewHolder, int i10, int i11, int i12, int i13) {
        for (Map.Entry<TopBarView.TopBarViewHolder, MoveInfo> entry : this.mMoveAnimations.entrySet()) {
            TopBarView.TopBarViewHolder key = entry.getKey();
            MoveInfo value = entry.getValue();
            if (key == topBarViewHolder && value.toX == i12 && value.toY == i13) {
                Log.d("TopBarView_moved_item", "DefaultItemAnimator:animateMove MOVING=" + topBarViewHolder, new Object[0]);
                return false;
            }
        }
        Log.d("TopBarView_moved_item", N.f(topBarViewHolder, new StringBuilder("DefaultItemAnimator:animateMove mPendingMoves.add ")), new Object[0]);
        View view = topBarViewHolder.itemView;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) topBarViewHolder.itemView.getTranslationY());
        resetAnimation(topBarViewHolder, "animateMove");
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            Log.d("TopBarView_moved_item", N.f(topBarViewHolder, new StringBuilder("DefaultItemAnimator:animateMove NO MOVE=")), new Object[0]);
            dispatchMoveFinished(topBarViewHolder);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.mPendingMoves.add(new MoveInfo(topBarViewHolder, translationX, translationY, i12, i13));
        Log.d("TopBarView_moved_item", C0594m2.i(this.mPendingMoves, new StringBuilder("DefaultItemAnimator:animateMove mPendingMoves.add size=")), new Object[0]);
        return true;
    }

    public void animateMoveImpl(final TopBarView.TopBarViewHolder topBarViewHolder, int i10, int i11, int i12, int i13) {
        Log.d(TAG, N.f(topBarViewHolder, new StringBuilder("animateMoveImpl, ")), new Object[0]);
        final View view = topBarViewHolder.itemView;
        final int i14 = i12 - i10;
        final int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mMoveAnimations.put(topBarViewHolder, new MoveInfo(null, i10, i11, i12, i13));
        viewPropertyAnimatorAnimate.setDuration(getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                StringBuilder sb2 = new StringBuilder("animateMoveImpl:onAnimationCancel,deltaX=");
                sb2.append(i14);
                sb2.append(ab.b);
                Log.d(DefaultItemAnimator.TAG, N.f(topBarViewHolder, sb2), new Object[0]);
                if (i14 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i15 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Log.d(DefaultItemAnimator.TAG, N.f(topBarViewHolder, new StringBuilder("animateMoveImpl:onAnimationEnd,")), new Object[0]);
                viewPropertyAnimatorAnimate.setListener(null);
                DefaultItemAnimator.this.dispatchMoveFinished(topBarViewHolder);
                DefaultItemAnimator.this.mMoveAnimations.remove(topBarViewHolder);
                DefaultItemAnimator.this.dispatchFinishedWhenDone();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Log.d(DefaultItemAnimator.TAG, N.f(topBarViewHolder, new StringBuilder("animateMoveImpl:onAnimationStart,")), new Object[0]);
                DefaultItemAnimator.this.dispatchMoveStarting(topBarViewHolder);
            }
        }).start();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.SimpleItemAnimator
    public boolean animateRemove(TopBarView.TopBarViewHolder topBarViewHolder) {
        Log.d(TAG, "animateRemove: holder=" + topBarViewHolder, new Object[0]);
        resetAnimation(topBarViewHolder, "animateRemove");
        this.mPendingRemovals.add(topBarViewHolder);
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public boolean canReuseUpdatedViewHolder(@NonNull TopBarView.TopBarViewHolder topBarViewHolder, @NonNull List<Object> list) {
        return !list.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void cancelAll(List<TopBarView.TopBarViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    public void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0011 */
    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public void endAnimation(TopBarView.TopBarViewHolder topBarViewHolder) {
        View view = topBarViewHolder.itemView;
        view.animate().cancel();
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.mPendingMoves.get(size).holder == topBarViewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(topBarViewHolder);
                this.mPendingMoves.remove(size);
            }
        }
        endChangeAnimation(this.mPendingChanges, topBarViewHolder);
        if (this.mPendingRemovals.remove(topBarViewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(topBarViewHolder, "resetAnimation-dispatchRemoveFinished");
        }
        if (this.mPendingAdditions.remove(topBarViewHolder)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(topBarViewHolder, "resetAnimation-dispatchAddFinished");
        }
        for (int size2 = this.mChangesList.size() - 1; size2 >= 0; size2--) {
            ArrayList<ChangeInfo> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, topBarViewHolder);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<MoveInfo> arrayList2 = this.mMovesList.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).holder == topBarViewHolder) {
                    Log.d(TAG, N.f(topBarViewHolder, new StringBuilder("mMovesList,")), new Object[0]);
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(topBarViewHolder);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.mMovesList.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.mAdditionsList.size() - 1; size5 >= 0; size5--) {
            ArrayList<TopBarView.TopBarViewHolder> arrayList3 = this.mAdditionsList.get(size5);
            if (arrayList3.remove(topBarViewHolder)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(topBarViewHolder, "resetAnimation-dispatchAddFinished");
                if (arrayList3.isEmpty()) {
                    this.mAdditionsList.remove(size5);
                }
            }
        }
        this.mRemoveAnimations.remove(topBarViewHolder);
        this.mAddAnimations.remove(topBarViewHolder);
        this.mChangeAnimations.remove(topBarViewHolder);
        this.mMoveAnimations.remove(topBarViewHolder);
        dispatchFinishedWhenDone();
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:10:0x0051 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0008 */
    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public void endAnimations() {
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            MoveInfo moveInfo = this.mPendingMoves.get(size);
            View view = moveInfo.holder.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(moveInfo.holder);
            this.mPendingMoves.remove(size);
        }
        for (int size2 = this.mPendingRemovals.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(this.mPendingRemovals.get(size2), "endAnimations-dispatchRemoveFinished");
            this.mPendingRemovals.remove(size2);
        }
        int size3 = this.mPendingAdditions.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            TopBarView.TopBarViewHolder topBarViewHolder = this.mPendingAdditions.get(size3);
            topBarViewHolder.itemView.setAlpha(1.0f);
            dispatchAddFinished(topBarViewHolder, "endAnimations-dispatchAddFinished");
            this.mPendingAdditions.remove(size3);
        }
        for (int size4 = this.mPendingChanges.size() - 1; size4 >= 0; size4--) {
            endChangeAnimationIfNecessary(this.mPendingChanges.get(size4));
        }
        this.mPendingChanges.clear();
        if (isRunning()) {
            for (int size5 = this.mMovesList.size() - 1; size5 >= 0; size5--) {
                ArrayList<MoveInfo> arrayList = this.mMovesList.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    MoveInfo moveInfo2 = arrayList.get(size6);
                    View view2 = moveInfo2.holder.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(moveInfo2.holder);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.mMovesList.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.mAdditionsList.size() - 1; size7 >= 0; size7--) {
                ArrayList<TopBarView.TopBarViewHolder> arrayList2 = this.mAdditionsList.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    TopBarView.TopBarViewHolder topBarViewHolder2 = arrayList2.get(size8);
                    topBarViewHolder2.itemView.setAlpha(1.0f);
                    dispatchAddFinished(topBarViewHolder2, "endAnimations-dispatchAddFinished");
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.mAdditionsList.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.mChangesList.size() - 1; size9 >= 0; size9--) {
                ArrayList<ChangeInfo> arrayList3 = this.mChangesList.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    endChangeAnimationIfNecessary(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.mChangesList.remove(arrayList3);
                    }
                }
            }
            cancelAll(this.mRemoveAnimations);
            cancelAll(this.mMoveAnimations);
            cancelAll(this.mAddAnimations);
            cancelAll(this.mChangeAnimations);
            dispatchAnimationsFinished();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public boolean isRunning() {
        return (this.mPendingAdditions.isEmpty() && this.mPendingChanges.isEmpty() && this.mPendingMoves.isEmpty() && this.mPendingRemovals.isEmpty() && this.mMoveAnimations.isEmpty() && this.mRemoveAnimations.isEmpty() && this.mAddAnimations.isEmpty() && this.mChangeAnimations.isEmpty() && this.mMovesList.isEmpty() && this.mAdditionsList.isEmpty() && this.mChangesList.isEmpty()) ? false : true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.ItemAnimator
    public void runPendingAnimations() {
        Log.d(TAG, C0594m2.i(this.mPendingMoves, new StringBuilder("E: runPendingAnimations, mPendingMoves size=")), new Object[0]);
        boolean zIsEmpty = this.mPendingRemovals.isEmpty();
        boolean zIsEmpty2 = this.mPendingMoves.isEmpty();
        boolean zIsEmpty3 = this.mPendingChanges.isEmpty();
        boolean zIsEmpty4 = this.mPendingAdditions.isEmpty();
        StringBuilder sb2 = new StringBuilder("runPendingAnimations, removalsPending=");
        sb2.append(!zIsEmpty);
        sb2.append(",movesPending=");
        sb2.append(!zIsEmpty2);
        sb2.append(",changesPending=");
        sb2.append(!zIsEmpty3);
        sb2.append(",additionsPending=");
        sb2.append(!zIsEmpty4);
        Log.d(TAG, sb2.toString(), new Object[0]);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            Log.d(TAG, "runPendingAnimations: nothing to animate ", new Object[0]);
            return;
        }
        Iterator<TopBarView.TopBarViewHolder> it = this.mPendingRemovals.iterator();
        while (it.hasNext()) {
            animateRemoveImpl(it.next());
        }
        this.mPendingRemovals.clear();
        if (!zIsEmpty2) {
            final ArrayList<MoveInfo> arrayList = new ArrayList<>();
            arrayList.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayList);
            this.mPendingMoves.clear();
            Runnable runnable = new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator.1
                @Override // java.lang.Runnable
                public void run() {
                    for (MoveInfo moveInfo : arrayList) {
                        DefaultItemAnimator.this.animateMoveImpl(moveInfo.holder, moveInfo.fromX, moveInfo.fromY, moveInfo.toX, moveInfo.toY);
                    }
                    arrayList.clear();
                    DefaultItemAnimator.this.mMovesList.remove(arrayList);
                    Log.d(DefaultItemAnimator.TAG, "end mMovesList clear", new Object[0]);
                }
            };
            if (zIsEmpty) {
                runnable.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList.get(0).holder.itemView, runnable, getRemoveDuration());
            }
        }
        if (!zIsEmpty3) {
            final ArrayList<ChangeInfo> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayList2);
            this.mPendingChanges.clear();
            Runnable runnable2 = new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        DefaultItemAnimator.this.animateChangeImpl((ChangeInfo) it2.next());
                    }
                    arrayList2.clear();
                    DefaultItemAnimator.this.mChangesList.remove(arrayList2);
                }
            };
            if (zIsEmpty) {
                runnable2.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList2.get(0).oldHolder.itemView, runnable2, getRemoveDuration());
            }
        }
        if (!zIsEmpty4) {
            Log.d("TopBarView_inserted_item", C0594m2.i(this.mPendingAdditions, new StringBuilder("DefaultItemAnimator:additionsPending,count=")), new Object[0]);
            final ArrayList<TopBarView.TopBarViewHolder> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.mPendingAdditions);
            this.mAdditionsList.add(arrayList3);
            this.mPendingAdditions.clear();
            Runnable runnable3 = new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.DefaultItemAnimator.3
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        DefaultItemAnimator.this.animateAddImpl((TopBarView.TopBarViewHolder) it2.next());
                    }
                    arrayList3.clear();
                    DefaultItemAnimator.this.mAdditionsList.remove(arrayList3);
                }
            };
            if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
                runnable3.run();
            } else {
                ViewCompat.postOnAnimationDelayed(arrayList3.get(0).itemView, runnable3, Math.max(!zIsEmpty2 ? getMoveDuration() : 0L, zIsEmpty3 ? 0L : getChangeDuration()) + (!zIsEmpty ? getRemoveDuration() : 0L));
            }
        }
        Log.d(TAG, "E: runPendingAnimations", new Object[0]);
    }

    public static class ChangeInfo {
        public int fromX;
        public int fromY;
        public TopBarView.TopBarViewHolder newHolder;
        public TopBarView.TopBarViewHolder oldHolder;
        public int toX;
        public int toY;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private ChangeInfo(TopBarView.TopBarViewHolder topBarViewHolder, TopBarView.TopBarViewHolder topBarViewHolder2) {
            this.oldHolder = topBarViewHolder;
            this.newHolder = topBarViewHolder2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ChangeInfo{oldHolder=");
            sb2.append(this.oldHolder);
            sb2.append(", newHolder=");
            sb2.append(this.newHolder);
            sb2.append(", fromX=");
            sb2.append(this.fromX);
            sb2.append(", fromY=");
            sb2.append(this.fromY);
            sb2.append(", toX=");
            sb2.append(this.toX);
            sb2.append(", toY=");
            return N.h(sb2, this.toY, '}');
        }

        public ChangeInfo(TopBarView.TopBarViewHolder topBarViewHolder, TopBarView.TopBarViewHolder topBarViewHolder2, int i10, int i11, int i12, int i13) {
            this(topBarViewHolder, topBarViewHolder2);
            this.fromX = i10;
            this.fromY = i11;
            this.toX = i12;
            this.toY = i13;
        }
    }

    public void cancelAll(Map<TopBarView.TopBarViewHolder, MoveInfo> map) {
        map.forEach(new a());
    }

    private boolean endChangeAnimationIfNecessary(ChangeInfo changeInfo, TopBarView.TopBarViewHolder topBarViewHolder) {
        boolean z4 = false;
        if (changeInfo.newHolder == topBarViewHolder) {
            changeInfo.newHolder = null;
        } else {
            if (changeInfo.oldHolder != topBarViewHolder) {
                return false;
            }
            changeInfo.oldHolder = null;
            z4 = true;
        }
        topBarViewHolder.itemView.setAlpha(1.0f);
        topBarViewHolder.itemView.setTranslationX(0.0f);
        topBarViewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(topBarViewHolder, z4, "endChangeAnimationIfNecessary");
        return true;
    }
}
