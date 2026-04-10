package com.android.camera2.compat.theme.custom.mm.top;

import A.B2;
import A.C0589l2;
import A.C0628t2;
import A.C0644w3;
import L0.C0923o;
import L0.C0927t;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.IStrikethrough;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.ExtraTopBarImageViewHolder;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.ExtraTopBarViewHolder;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.TopBarRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import r.C3203e;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseExtraTopBarAdapter extends RecyclerView.Adapter<ExtraTopBarViewHolder> {
    private static final int CHANGE_OP = 2;
    private static final int DELAY_CONFIG_ITEM_REMOVE = 700;
    private static final int INSERT_OP = 0;
    private static final int REMOVE_OP = 1;
    private static final int RESUME_INSERT_OP = 3;
    public static final int VIEW_TYPE_STRIKETHROUGH_IMAGE = 0;
    protected List<r2.g> mChangeTopItems;
    protected int mCurrentMode;
    private final View.OnClickListener mOnClickListener;
    private TopBarRecyclerView mRecyclerView;
    private List<r2.g> mSupportedTopItems;
    protected final String TAG = getTag();
    private final SparseBooleanArray mStrikethroughShowings = new SparseBooleanArray();
    private final SparseIntArray mTopItemAnimIds = new SparseIntArray();

    public class StrikethroughCallable implements IStrikethrough.IStrikethroughCallable {
        int configItem;

        public StrikethroughCallable(int i10) {
            this.configItem = i10;
        }

        @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough.IStrikethroughCallable
        public void onShowEnd() {
            String str = BaseExtraTopBarAdapter.this.TAG;
            Locale locale = Locale.ENGLISH;
            Log.d(str, A.X.g(hashCode(), this.configItem, "X: ", " ,applyRemove: ", " mIsStrikethroughShowing false"), new Object[0]);
            if (BaseExtraTopBarAdapter.this.mStrikethroughShowings.get(this.configItem, false)) {
                BaseExtraTopBarAdapter.this.mStrikethroughShowings.delete(this.configItem);
                BaseExtraTopBarAdapter baseExtraTopBarAdapter = BaseExtraTopBarAdapter.this;
                int arrayIndex = baseExtraTopBarAdapter.getArrayIndex(baseExtraTopBarAdapter.mChangeTopItems, this.configItem);
                Log.d(BaseExtraTopBarAdapter.this.TAG, C0644w3.i("index: ", arrayIndex), new Object[0]);
                BaseExtraTopBarAdapter baseExtraTopBarAdapter2 = BaseExtraTopBarAdapter.this;
                List<r2.g> list = baseExtraTopBarAdapter2.mChangeTopItems;
                if (list == null || arrayIndex == -1) {
                    Log.w(baseExtraTopBarAdapter2.TAG, "Warning: List is empty or list size is 0!", new Object[0]);
                } else {
                    list.remove(arrayIndex);
                    BaseExtraTopBarAdapter.this.notifyItemRemoved(arrayIndex);
                }
            }
        }
    }

    public BaseExtraTopBarAdapter(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    private boolean applyChange(int i10) {
        r2.g gVar = this.mChangeTopItems.get(i10);
        Log.d(this.TAG, "applyChange:" + gVar.f27820c, new Object[0]);
        notifyItemChanged(i10, -1);
        return true;
    }

    private boolean applyInsert(int i10) {
        Log.d(this.TAG, C0644w3.i("applyInsert: configItem,", i10), new Object[0]);
        updateChangeList();
        int arrayIndex = getArrayIndex(this.mChangeTopItems, i10);
        Log.d(this.TAG, C0644w3.i("applyInsert: changeIndex,", arrayIndex), new Object[0]);
        notifyItemInserted(arrayIndex);
        notifyItemChanged(arrayIndex, -1);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    private boolean applyRemove(int i10) {
        int i11;
        if (this.mRecyclerView == null) {
            return false;
        }
        r2.g gVar = this.mChangeTopItems.get(i10);
        int i12 = gVar.f27820c;
        Log.d(this.TAG, C0644w3.i("applyRemove: ", i12), new Object[0]);
        r2.h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
        boolean z4 = hVarUpdateResource.f27842m;
        View viewFindViewByConfigItem = findViewByConfigItem(i12);
        if (viewFindViewByConfigItem == 0) {
            Log.w(this.TAG, "view is null", new Object[0]);
            return false;
        }
        Resources resources = viewFindViewByConfigItem.getResources();
        if (C0628t2.f402f.d && (i11 = hVarUpdateResource.f27835f) > 0) {
            viewFindViewByConfigItem.setContentDescription(resources.getString(i11));
            viewFindViewByConfigItem.sendAccessibilityEvent(128);
        }
        IStrikethrough iStrikethrough = (IStrikethrough) viewFindViewByConfigItem;
        StrikethroughCallable strikethroughCallable = new StrikethroughCallable(i12);
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        StringBuilder sbB = C0589l2.b(strikethroughCallable.hashCode(), i12, "E: ", ", applyRemove: ", " mIsStrikethroughShowing true, index: ");
        sbB.append(i10);
        Log.d(str, sbB.toString(), new Object[0]);
        this.mStrikethroughShowings.put(i12, true);
        if (z4) {
            iStrikethrough.showStrikethrough(strikethroughCallable, gVar.e ? 700 : 0);
        } else {
            strikethroughCallable.onShowEnd();
        }
        return true;
    }

    private boolean contains(List<r2.g> list, r2.g gVar) {
        if (list == null || list.isEmpty() || gVar == null) {
            return false;
        }
        Iterator<r2.g> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().f27820c == gVar.f27820c) {
                return true;
            }
        }
        return false;
    }

    private View findViewByConfigItem(int i10) {
        TopBarRecyclerView topBarRecyclerView = this.mRecyclerView;
        if (topBarRecyclerView == null || topBarRecyclerView.getChildCount() <= 0 || this.mRecyclerView.getLayoutManager() == null) {
            return null;
        }
        for (int i11 = 0; i11 < this.mRecyclerView.getChildCount(); i11++) {
            View childAt = this.mRecyclerView.getChildAt(i11);
            r2.g gVar = (r2.g) childAt.getTag();
            if (gVar != null && gVar.f27820c == i10) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getArrayIndex(List<r2.g> list, int i10) {
        if (list != null && list.size() > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (i10 == list.get(i11).f27820c) {
                    return i11;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$setData$0(r2.g gVar) {
        g.c cVar = gVar.f27822g;
        r2.h hVarUpdateResource = cVar == null ? null : cVar.updateResource(this.mCurrentMode);
        return (hVarUpdateResource != null && hVarUpdateResource.f27839j == 0) || this.mStrikethroughShowings.get(gVar.f27820c, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$showJsonAnimation$1(int i10, z.b bVar) {
        return Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showJsonAnimation$2(StrikethroughImageView strikethroughImageView, r2.g gVar, int i10, ExtraTopBarViewHolder extraTopBarViewHolder) {
        int i11 = 0;
        if (strikethroughImageView.isAnimating()) {
            Log.w(this.TAG, "image view is animating!", new Object[0]);
            return;
        }
        r2.h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
        if (hVarUpdateResource == null) {
            return;
        }
        int iX = hVarUpdateResource.f27837h ? com.android.camera.data.data.o.x() : Y.d.f10231c.a(R.color.top_config_color_mm, true);
        int i12 = this.mTopItemAnimIds.get(i10);
        Log.i(this.TAG, C0644w3.i("set animation is ", i12), new Object[0]);
        strikethroughImageView.setAnimation(i12);
        strikethroughImageView.setProgress(0.0f);
        strikethroughImageView.setVisibility(0);
        strikethroughImageView.addAnimatorListener(new AnimatorListenerAdapter(hVarUpdateResource, i10, i12, strikethroughImageView, gVar, (f0.m0) Z.a.i().v(f0.m0.class), extraTopBarViewHolder) { // from class: com.android.camera2.compat.theme.custom.mm.top.BaseExtraTopBarAdapter.1
            r2.h newTopItemResource;
            final /* synthetic */ int val$animId;
            final /* synthetic */ int val$configItem;
            final /* synthetic */ ExtraTopBarViewHolder val$holder;
            final /* synthetic */ StrikethroughImageView val$imageView;
            final /* synthetic */ r2.g val$topConfigItem;
            final /* synthetic */ f0.m0 val$topItemAnim;
            final /* synthetic */ r2.h val$topItemResource;

            {
                this.val$topItemResource = hVarUpdateResource;
                this.val$configItem = i10;
                this.val$animId = i12;
                this.val$imageView = strikethroughImageView;
                this.val$topConfigItem = gVar;
                this.val$topItemAnim = m0Var;
                this.val$holder = extraTopBarViewHolder;
                this.newTopItemResource = hVarUpdateResource;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            @JacocoForceIgnore
            public void onAnimationCancel(Animator animator) {
                Log.d(BaseExtraTopBarAdapter.this.TAG, "onAnimationCancel", new Object[0]);
                this.val$imageView.clearAnimation();
                this.val$imageView.removeAllAnimatorListeners();
                f0.m0 m0Var = this.val$topItemAnim;
                m0Var.h(this.val$configItem, m0Var.e);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Log.d(BaseExtraTopBarAdapter.this.TAG, "onAnimationEnd configItem = " + this.val$configItem + " animId = " + this.val$animId, new Object[0]);
                this.val$imageView.clearAnimation();
                this.val$imageView.removeAllAnimatorListeners();
                r2.h hVarUpdateResource2 = this.val$topConfigItem.f27822g.updateResource(BaseExtraTopBarAdapter.this.mCurrentMode);
                this.newTopItemResource = hVarUpdateResource2;
                if (hVarUpdateResource2 != null) {
                    this.val$topItemAnim.h(this.val$configItem, hVarUpdateResource2.e);
                } else {
                    this.val$topItemAnim.h(this.val$configItem, this.val$animId);
                }
                this.val$holder.updateView(this.newTopItemResource);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Log.d(BaseExtraTopBarAdapter.this.TAG, "onAnimationStart configItem = " + this.val$configItem + " animId = " + this.val$animId, new Object[0]);
            }
        });
        ArrayList<C3203e> arrayList = new ArrayList();
        arrayList.add(new C3203e("Vector", "**"));
        arrayList.add(new C3203e("Vector 2", "**"));
        arrayList.add(new C3203e("Vector 3", "**"));
        arrayList.add(new C3203e("Vector 4", "**"));
        arrayList.add(new C3203e("Vector 5", "**"));
        arrayList.add(new C3203e("Vector 6", "**"));
        arrayList.add(new C3203e("Rectangle 2184", "**"));
        for (C3203e c3203e : arrayList) {
            PointF pointF = m.p.f23965a;
            strikethroughImageView.addValueCallback(c3203e, 1, new C1595a(iX, i11));
        }
        strikethroughImageView.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$updateChangeList$3(r2.g gVar) {
        g.c cVar = gVar.f27822g;
        r2.h hVarUpdateResource = cVar == null ? null : cVar.updateResource(this.mCurrentMode);
        return (hVarUpdateResource != null && hVarUpdateResource.f27839j == 0) || this.mStrikethroughShowings.get(gVar.f27820c, false);
    }

    private void showJsonAnimation(final ExtraTopBarViewHolder extraTopBarViewHolder, final r2.g gVar) {
        final int i10 = gVar.f27820c;
        Log.d(this.TAG, C0644w3.i("showJsonAnimation: configItem = ", i10), new Object[0]);
        final StrikethroughImageView strikethroughImageView = (StrikethroughImageView) extraTopBarViewHolder.itemView;
        strikethroughImageView.post(new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.top.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f17377a.lambda$showJsonAnimation$2(strikethroughImageView, gVar, i10, extraTopBarViewHolder);
            }
        });
    }

    private void updateChangeList() {
        List<r2.g> list = this.mSupportedTopItems;
        if (list == null) {
            return;
        }
        this.mChangeTopItems = (List) list.stream().filter(new C0927t(this, 5)).collect(Collectors.toList());
    }

    private void updateView(ExtraTopBarViewHolder extraTopBarViewHolder, r2.g gVar) {
        r2.h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
        if (!this.mRecyclerView.isShown()) {
            extraTopBarViewHolder.updateView(hVarUpdateResource);
            return;
        }
        int i10 = hVarUpdateResource.e;
        Log.d(this.TAG, C0644w3.i("updateView - anim id = ", i10), new Object[0]);
        if (i10 <= 0) {
            extraTopBarViewHolder.updateView(hVarUpdateResource);
            return;
        }
        f0.m0 m0Var = (f0.m0) Z.a.i().v(f0.m0.class);
        int i11 = gVar.f27820c;
        boolean zI = m0Var.i(i11, i10);
        Log.i(this.TAG, A.O.b("enableAnim = ", zI), new Object[0]);
        if (!zI) {
            extraTopBarViewHolder.updateView(hVarUpdateResource);
        } else {
            this.mTopItemAnimIds.put(i11, i10);
            showJsonAnimation(extraTopBarViewHolder, gVar);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean applyResumeInsert(int i10) {
        int i11;
        if (this.mRecyclerView == null) {
            return false;
        }
        r2.g gVar = this.mChangeTopItems.get(i10);
        int i12 = gVar.f27820c;
        Log.d(this.TAG, C0644w3.i("applyResumeInsert:", i12), new Object[0]);
        r2.h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
        View viewFindViewByConfigItem = findViewByConfigItem(i12);
        if (viewFindViewByConfigItem == 0) {
            return false;
        }
        Resources resources = viewFindViewByConfigItem.getResources();
        if (C0628t2.f402f.d && hVarUpdateResource != null && (i11 = hVarUpdateResource.f27835f) > 0) {
            viewFindViewByConfigItem.setContentDescription(resources.getString(i11));
            viewFindViewByConfigItem.sendAccessibilityEvent(128);
        }
        this.mStrikethroughShowings.delete(i12);
        if (viewFindViewByConfigItem instanceof IStrikethrough) {
            ((IStrikethrough) viewFindViewByConfigItem).reset();
        }
        notifyItemChanged(i10, -1);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<r2.g> list = this.mChangeTopItems;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.mChangeTopItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return 0;
    }

    public abstract String getTag();

    public boolean isStrikethroughShowing() {
        return this.mStrikethroughShowings.size() > 0;
    }

    public boolean notifyTopBarItemChanged(int i10) {
        List<r2.g> list = this.mSupportedTopItems;
        if (list == null || list.isEmpty()) {
            Log.w(this.TAG, "support config item is null or empty!", new Object[0]);
            return false;
        }
        int arrayIndex = getArrayIndex(this.mSupportedTopItems, i10);
        byte b = -1;
        if (arrayIndex == -1) {
            return false;
        }
        Log.d(this.TAG, C0644w3.i("notifyTopBarItemChanged: ", i10), new Object[0]);
        int arrayIndex2 = getArrayIndex(this.mChangeTopItems, i10);
        Log.d(this.TAG, C0644w3.i("changeIndex: ", arrayIndex2), new Object[0]);
        boolean z4 = arrayIndex2 != -1;
        r2.h hVarUpdateResource = this.mSupportedTopItems.get(arrayIndex).f27822g.updateResource(this.mCurrentMode);
        if (hVarUpdateResource == null) {
            return false;
        }
        boolean z7 = this.mStrikethroughShowings.get(i10, false);
        int i11 = hVarUpdateResource.f27839j;
        if (z4 && z7 && i11 == 0) {
            b = 3;
        } else if (z4 && i11 == 0) {
            b = 2;
        } else if (z4) {
            b = 1;
        } else if (i11 == 0) {
            b = 0;
        }
        if (b == 0) {
            return applyInsert(i10);
        }
        if (b == 1) {
            if (this.mStrikethroughShowings.get(i10, false)) {
                return false;
            }
            return applyRemove(arrayIndex2);
        }
        if (b == 2) {
            return applyChange(arrayIndex2);
        }
        if (b != 3) {
            return false;
        }
        return applyResumeInsert(arrayIndex2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        if (recyclerView instanceof TopBarRecyclerView) {
            this.mRecyclerView = (TopBarRecyclerView) recyclerView;
        }
    }

    @JacocoForceIgnore
    public void resetData() {
        List<r2.g> list = this.mSupportedTopItems;
        if (list != null) {
            list.clear();
        }
        List<r2.g> list2 = this.mChangeTopItems;
        if (list2 != null) {
            list2.clear();
        }
    }

    @SuppressLint({"notifyDataSetChanged"})
    public void setData(List<r2.g> list, boolean z4) {
        List<r2.g> list2;
        Log.d(this.TAG, "setData mode:" + this.mCurrentMode + ",resetStrikethrough: " + z4, new Object[0]);
        if (z4) {
            for (int i10 = 0; i10 < this.mStrikethroughShowings.size(); i10++) {
                int iKeyAt = this.mStrikethroughShowings.keyAt(i10);
                this.mStrikethroughShowings.delete(iKeyAt);
                KeyEvent.Callback callbackFindViewByConfigItem = findViewByConfigItem(iKeyAt);
                if (callbackFindViewByConfigItem instanceof IStrikethrough) {
                    Log.d(this.TAG, C0644w3.i("reset config item: ", iKeyAt), new Object[0]);
                    ((IStrikethrough) callbackFindViewByConfigItem).reset();
                }
            }
        }
        this.mSupportedTopItems = list;
        if (list == null || list.isEmpty()) {
            this.mChangeTopItems = null;
            notifyDataSetChanged();
            return;
        }
        List<r2.g> list3 = this.mChangeTopItems;
        if (list3 == null || list3.isEmpty()) {
            updateChangeList();
            notifyDataSetChanged();
            return;
        }
        List<r2.g> list4 = (List) this.mSupportedTopItems.stream().filter(new C0923o(this, 2)).collect(Collectors.toList());
        if (list4 == null || list4.isEmpty()) {
            this.mChangeTopItems = null;
            notifyDataSetChanged();
            return;
        }
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        ArrayList arrayList = new ArrayList();
        if (!list4.isEmpty() && (list2 = this.mChangeTopItems) != null && !list2.isEmpty()) {
            for (r2.g gVar : list4) {
                if (contains(this.mChangeTopItems, gVar)) {
                    arrayList.add(gVar);
                }
            }
        }
        List<r2.g> list5 = this.mChangeTopItems;
        if (list5 != null && !list5.isEmpty()) {
            for (int i11 = 0; i11 < this.mChangeTopItems.size(); i11++) {
                r2.g gVar2 = this.mChangeTopItems.get(i11);
                if (!contains(arrayList, gVar2)) {
                    sparseArray.put(i11, gVar2);
                }
            }
        }
        if (!list4.isEmpty()) {
            for (int i12 = 0; i12 < list4.size(); i12++) {
                r2.g gVar3 = (r2.g) list4.get(i12);
                if (!contains(arrayList, gVar3)) {
                    sparseArray2.put(i12, gVar3);
                }
            }
        }
        if (sparseArray.size() > 0) {
            for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                int iKeyAt2 = sparseArray.keyAt(i13);
                r2.g gVar4 = (r2.g) sparseArray.get(iKeyAt2);
                if (!this.mStrikethroughShowings.get(gVar4.f27820c)) {
                    this.mChangeTopItems.remove(gVar4);
                    notifyItemRemoved(iKeyAt2);
                }
            }
        }
        if (sparseArray2.size() > 0) {
            for (int i14 = 0; i14 < sparseArray2.size(); i14++) {
                int iKeyAt3 = sparseArray2.keyAt(i14);
                this.mChangeTopItems.add(iKeyAt3, (r2.g) sparseArray2.get(iKeyAt3));
                notifyItemInserted(iKeyAt3);
            }
        }
        if (list4.isEmpty()) {
            return;
        }
        for (int i15 = 0; i15 < list4.size(); i15++) {
            r2.g gVar5 = (r2.g) list4.get(i15);
            if (contains(arrayList, gVar5) && !this.mStrikethroughShowings.get(gVar5.f27820c, false)) {
                notifyItemChanged(i15, -1);
            }
        }
    }

    public void setMode(int i10) {
        this.mCurrentMode = i10;
    }

    public void updateTheme() {
        List<r2.g> list = this.mChangeTopItems;
        if (list == null) {
            return;
        }
        for (r2.g gVar : list) {
            int i10 = gVar.f27820c;
            View viewFindViewByConfigItem = findViewByConfigItem(i10);
            if (viewFindViewByConfigItem != null) {
                r2.h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
                int i11 = hVarUpdateResource.e;
                this.mTopItemAnimIds.put(i10, i11);
                Log.i(this.TAG, B2.e(i10, i11, "configItem = ", " topItemAnimId = "), new Object[0]);
                boolean zI = ((f0.m0) Z.a.i().v(f0.m0.class)).i(gVar.f27820c, i11);
                RecyclerView.ViewHolder childViewHolder = this.mRecyclerView.getChildViewHolder(viewFindViewByConfigItem);
                if (!zI && (childViewHolder instanceof ExtraTopBarViewHolder)) {
                    ((ExtraTopBarViewHolder) childViewHolder).updateView(hVarUpdateResource);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull ExtraTopBarViewHolder extraTopBarViewHolder, int i10) {
        Log.d(this.TAG, "onBindViewHolder", new Object[0]);
        List<r2.g> list = this.mChangeTopItems;
        if (list == null || list.isEmpty()) {
            Log.w(this.TAG, "support config is null!", new Object[0]);
            return;
        }
        if (i10 >= this.mChangeTopItems.size()) {
            Log.w(this.TAG, "position is larger than the supported config！", new Object[0]);
            return;
        }
        float degree = this.mRecyclerView.getDegree();
        if (extraTopBarViewHolder.itemView.getRotation() != degree) {
            extraTopBarViewHolder.itemView.setRotation(degree);
        }
        r2.g gVar = this.mChangeTopItems.get(i10);
        gVar.e = false;
        r2.h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
        if (hVarUpdateResource == null) {
            Log.w(this.TAG, "top item resource is null!", new Object[0]);
            return;
        }
        Resources resources = extraTopBarViewHolder.itemView.getResources();
        int i11 = hVarUpdateResource.f27835f;
        if (i11 > 0) {
            extraTopBarViewHolder.itemView.setContentDescription(resources.getString(i11));
        } else if (!TextUtils.isEmpty(hVarUpdateResource.f27836g)) {
            extraTopBarViewHolder.itemView.setContentDescription(hVarUpdateResource.f27836g);
        }
        updateView(extraTopBarViewHolder, gVar);
        KeyEvent.Callback callback = extraTopBarViewHolder.itemView;
        if (callback instanceof IStrikethrough) {
            ((IStrikethrough) callback).init();
        }
        if (hVarUpdateResource.f27841l) {
            extraTopBarViewHolder.itemView.setAlpha(0.4f);
            extraTopBarViewHolder.itemView.setTag(R.id.top_bar_item_tag_key, Float.valueOf(0.4f));
        } else {
            extraTopBarViewHolder.itemView.setAlpha(1.0f);
            extraTopBarViewHolder.itemView.setTag(R.id.top_bar_item_tag_key, Float.valueOf(1.0f));
        }
        if (hVarUpdateResource.f27839j != 0) {
            extraTopBarViewHolder.itemView.setTag(null);
            extraTopBarViewHolder.itemView.setOnClickListener(null);
            extraTopBarViewHolder.itemView.setEnabled(false);
        } else {
            extraTopBarViewHolder.itemView.setEnabled(true);
            extraTopBarViewHolder.itemView.setTag(gVar);
            extraTopBarViewHolder.itemView.setOnClickListener(this.mOnClickListener);
            M.i.n(extraTopBarViewHolder.itemView);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onViewRecycled(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull ExtraTopBarViewHolder extraTopBarViewHolder) {
        super.onViewRecycled(extraTopBarViewHolder);
        if (extraTopBarViewHolder instanceof ExtraTopBarImageViewHolder) {
            extraTopBarViewHolder.updateView(null);
        }
    }
}
