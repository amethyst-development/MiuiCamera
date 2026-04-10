package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import L0.C0922n;
import L0.C0927t;
import M.i;
import V3.i1;
import Y.d;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.C1595a;
import com.android.camera2.compat.theme.custom.mm.top.P0;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import com.xiaomi.onetrack.util.ab;
import f0.m0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;
import m.p;
import r.C3203e;
import r2.g;
import r2.h;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarAdapter extends TopBarView.Adapter<TopBarViewHolder> {
    private static final float VIEW_DISABLE_STATE_ALPHA = 0.4f;
    private static final float VIEW_ENABLE_STATE_ALPHA = 1.0f;
    public static final int VIEW_TYPE_IMAGE_VIEW = 4;
    public static final int VIEW_TYPE_LIVE_VIDEO_QUALITY_IMAGE = 7;
    public static final int VIEW_TYPE_SPLIT_LINE = 8;
    public static final int VIEW_TYPE_STRIKETHROUGH_IMAGE = 0;
    public static final int VIEW_TYPE_STRIKETHROUGH_TEXT = 3;
    public static final int VIEW_TYPE_TEXT_VIEW = 5;
    public static final int VIEW_TYPE_TIMER_BURST = 2;
    public static final int VIEW_TYPE_VIDEO_QUALITY_IMAGE = 6;
    public static final int VIEW_TYPE_VIDEO_QUALITY_TEXT = 1;
    protected List<g> mActiveTopItems;
    protected int mCurrentMode;
    private final View.OnClickListener mOnClickListener;
    private final View.OnLongClickListener mOnLongClickListener;
    protected List<g> mSupportTopItems;
    private TopBarView mTopBarView;
    protected final String TAG = getTag();
    private final SparseIntArray mTopItemAnimIds = new SparseIntArray();
    private final SparseBooleanArray mTopItemAnimatings = new SparseBooleanArray();
    private List<Integer> mTempDisableItems = new ArrayList();

    public TopBarAdapter(View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        this.mOnClickListener = onClickListener;
        this.mOnLongClickListener = onLongClickListener;
    }

    private boolean applyChange(int i10) {
        g gVar = this.mActiveTopItems.get(i10);
        Log.d(this.TAG, "applyChange:" + gVar.f27820c, new Object[0]);
        notifyItemChangedWithPayload(i10);
        return true;
    }

    private boolean applyInsert(int i10) {
        Log.d(this.TAG, C0644w3.i("applyInsert: configItem,", i10), new Object[0]);
        updateActiveTopItems();
        int arrayIndex = getArrayIndex(this.mActiveTopItems, i10);
        if (arrayIndex == -1) {
            return false;
        }
        Log.d(this.TAG, C0644w3.i("applyInsert: activeIndex,", arrayIndex), new Object[0]);
        notifyItemInserted(arrayIndex);
        notifyItemChangedWithPayload(arrayIndex);
        return true;
    }

    private boolean applyRemove(int i10) {
        if (i10 == -1) {
            return false;
        }
        this.mActiveTopItems.remove(i10);
        notifyItemRemoved(i10);
        return true;
    }

    private boolean contains(List<g> list, g gVar) {
        if (list == null || list.isEmpty() || gVar == null) {
            return false;
        }
        Iterator<g> it = list.iterator();
        while (it.hasNext()) {
            if (gVar.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    private View findViewByConfigItem(int i10) {
        TopBarView topBarView = this.mTopBarView;
        if (topBarView == null || topBarView.getChildCount() <= 0) {
            return null;
        }
        for (int i11 = 0; i11 < this.mTopBarView.getChildCount(); i11++) {
            View childAt = this.mTopBarView.getChildAt(i11);
            g gVar = (g) childAt.getTag();
            if (gVar != null && gVar.f27820c == i10) {
                return childAt;
            }
        }
        return null;
    }

    private int getArrayIndex(List<g> list, int i10) {
        if (list != null && list.size() > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (i10 == list.get(i11).f27820c) {
                    return i11;
                }
            }
        }
        return -1;
    }

    private int getRandomColor() {
        int iNextInt = new Random().nextInt(6);
        if (iNextInt == 0) {
            return -16711681;
        }
        if (iNextInt == 1) {
            return -16776961;
        }
        if (iNextInt == 2) {
            return -16711936;
        }
        if (iNextInt == 3) {
            return -3355444;
        }
        if (iNextInt != 4) {
            return iNextInt != 5 ? InputDeviceCompat.SOURCE_ANY : SupportMenu.CATEGORY_MASK;
        }
        return -12303292;
    }

    @Nullable
    private boolean isConfigItemInvisible(g gVar) {
        return (gVar == null || this.mTempDisableItems == null || this.mActiveTopItems.isEmpty() || !this.mTempDisableItems.contains(Integer.valueOf(gVar.f27820c))) ? false : true;
    }

    private static <T> boolean isListEmpty(List<T> list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$setData$0(g gVar) {
        h hVarUpdateResource;
        g.c cVar = gVar.f27822g;
        return (cVar == null || (hVarUpdateResource = cVar.updateResource(this.mCurrentMode)) == null || hVarUpdateResource.f27839j != 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setData$1(g gVar, m0 m0Var) {
        int i10 = gVar.f27820c;
        if (m0Var.f21902a.get(i10) != 0) {
            m0Var.h(i10, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showJsonAnimation$4(final StrikethroughImageView strikethroughImageView, final g gVar, int i10, int i11) {
        if (strikethroughImageView.isAnimating()) {
            strikethroughImageView.cancelAnimation();
        }
        h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
        if (hVarUpdateResource == null) {
            return;
        }
        final int i12 = this.mTopItemAnimIds.get(i10);
        Log.i(this.TAG, C0644w3.i("set animation is ", i12), new Object[0]);
        strikethroughImageView.setAnimation(i12);
        strikethroughImageView.setProgress(0.0f);
        strikethroughImageView.setVisibility(i11);
        strikethroughImageView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            @JacocoForceIgnore
            public void onAnimationCancel(Animator animator) {
                Log.d(TopBarAdapter.this.TAG, "onAnimationCancel configItem=" + gVar, new Object[0]);
                strikethroughImageView.clearAnimation();
                strikethroughImageView.removeAllAnimatorListeners();
                TopBarAdapter.this.mTopItemAnimatings.delete(gVar.f27820c);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Log.d(TopBarAdapter.this.TAG, "onAnimationEnd configItem=" + gVar + " animId = " + i12, new Object[0]);
                strikethroughImageView.clearAnimation();
                strikethroughImageView.removeAllAnimatorListeners();
                TopBarAdapter.this.mTopItemAnimatings.delete(gVar.f27820c);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                TopBarAdapter.this.mTopItemAnimatings.put(gVar.f27820c, true);
                Log.d(TopBarAdapter.this.TAG, "onAnimationStart configItem=" + gVar + " animId = " + i12, new Object[0]);
            }
        });
        updateThemeColor(hVarUpdateResource, strikethroughImageView);
        strikethroughImageView.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$updateActiveTopItems$2(g gVar) {
        g.c cVar = gVar.f27822g;
        h hVarUpdateResource = cVar == null ? null : cVar.updateResource(this.mCurrentMode);
        return hVarUpdateResource != null && hVarUpdateResource.f27839j == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$updateThemeColor$5(int i10, z.b bVar) {
        return Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ColorFilter lambda$updateThemeColor$6(z.b bVar) {
        return Y.a.e(Y.a.f10219f.f(R.color.white), !r1.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Boolean lambda$updateView$3(g gVar, int i10, m0 m0Var) {
        int i11 = gVar.f27820c;
        boolean z4 = false;
        if (!m0Var.f21903c) {
            int iG = m0Var.g(i11);
            String str = m0Var.TAG;
            StringBuilder sbB = C0589l2.b(i11, iG, "isCurrentAnimIdSame = ", " lastAnimId = ", " newAnimId = ");
            sbB.append(i10);
            Log.d(str, sbB.toString(), new Object[0]);
            if (iG != -1 && iG == i10) {
                z4 = true;
            }
        }
        return Boolean.valueOf(z4);
    }

    private void showJsonAnimation(TopBarViewHolder topBarViewHolder, final g gVar, final int i10) {
        final int i11 = gVar.f27820c;
        Log.d(this.TAG, "showJsonAnimation: holder = " + topBarViewHolder, new Object[0]);
        final StrikethroughImageView strikethroughImageView = (StrikethroughImageView) topBarViewHolder.itemView;
        strikethroughImageView.post(new Runnable() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f17457a.lambda$showJsonAnimation$4(strikethroughImageView, gVar, i11, i10);
            }
        });
    }

    private void showJsonLastFrame(TopBarViewHolder topBarViewHolder, g gVar, int i10) {
        Log.d(this.TAG, "showJsonLastFrame: " + topBarViewHolder, new Object[0]);
        StrikethroughImageView strikethroughImageView = (StrikethroughImageView) topBarViewHolder.itemView;
        strikethroughImageView.setAnimation(this.mTopItemAnimIds.get(gVar.f27820c));
        strikethroughImageView.setProgress(1.0f);
        strikethroughImageView.setVisibility(i10);
        g.c cVar = gVar.f27822g;
        if (cVar != null) {
            updateThemeColor(cVar.updateResource(this.mCurrentMode), strikethroughImageView);
        }
    }

    private void updateActiveTopItems() {
        List<g> list = this.mSupportTopItems;
        if (list == null) {
            return;
        }
        this.mActiveTopItems = (List) list.stream().filter(new C0922n(this, 2)).collect(Collectors.toList());
    }

    private void updateThemeColor(h hVar, StrikethroughImageView strikethroughImageView) {
        int i10 = 1;
        if (hVar == null) {
            return;
        }
        int iX = hVar.f27837h ? o.x() : d.f10231c.a(R.color.top_config_color_mm, true);
        ArrayList<C3203e> arrayList = new ArrayList();
        arrayList.add(new C3203e("fill1", "**"));
        arrayList.add(new C3203e("fill2", "**"));
        arrayList.add(new C3203e("fill3", "**"));
        arrayList.add(new C3203e("fill4", "**"));
        arrayList.add(new C3203e("fill5", "**"));
        for (C3203e c3203e : arrayList) {
            PointF pointF = p.f23965a;
            strikethroughImageView.addValueCallback(c3203e, 1, new C1595a(iX, i10));
        }
        strikethroughImageView.addValueCallback(new C3203e("**"), p.f23986y, new B2(10));
    }

    private void updateView(TopBarViewHolder topBarViewHolder, final g gVar) {
        Log.d(this.TAG, "updateView=" + topBarViewHolder, new Object[0]);
        h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
        if (hVarUpdateResource == null) {
            return;
        }
        m0 m0Var = (m0) Z.a.i().v(m0.class);
        final int i10 = hVarUpdateResource.e;
        if (i10 <= 0) {
            topBarViewHolder.updateView(hVarUpdateResource);
            return;
        }
        int i11 = isConfigItemInvisible(gVar) ? 4 : 0;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.T0();
        if (((Boolean) Z.a.i().t(m0.class).map(new Function() { // from class: com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return TopBarAdapter.lambda$updateView$3(gVar, i10, (m0) obj);
            }
        }).orElse(Boolean.FALSE)).booleanValue()) {
            Log.i(this.TAG, "anim id same,not be updated,holder=" + topBarViewHolder, new Object[0]);
            g.c cVar = gVar.f27822g;
            if (cVar != null) {
                updateThemeColor(cVar.updateResource(this.mCurrentMode), (StrikethroughImageView) topBarViewHolder.itemView);
                return;
            }
            return;
        }
        SparseIntArray sparseIntArray = this.mTopItemAnimIds;
        int i12 = gVar.f27820c;
        sparseIntArray.put(i12, i10);
        if (!this.mTopBarView.isShown()) {
            m0Var.i(i12, i10);
            showJsonLastFrame(topBarViewHolder, gVar, i11);
            return;
        }
        boolean zI = m0Var.i(i12, i10);
        Log.i(this.TAG, "enableAnim = " + zI + ab.b + gVar, new Object[0]);
        if (zI) {
            showJsonAnimation(topBarViewHolder, gVar, i11);
        } else {
            showJsonLastFrame(topBarViewHolder, gVar, i11);
        }
    }

    public void disableItem(Integer num) {
        List<Integer> list = this.mTempDisableItems;
        if (list == null || list.contains(num)) {
            return;
        }
        this.mTempDisableItems.add(num);
    }

    public void enableItem(Integer num) {
        List<Integer> list = this.mTempDisableItems;
        if (list == null || list.size() == 0) {
            return;
        }
        this.mTempDisableItems.remove(num);
    }

    public List<Integer> getDisableItems() {
        return this.mTempDisableItems;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.Adapter
    public int getItemCount() {
        List<g> list = this.mActiveTopItems;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.mActiveTopItems.size();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.Adapter
    public float getItemViewAlpha(int i10) {
        List<g> list = this.mActiveTopItems;
        if (list == null || list.size() <= 0) {
            return super.getItemViewType(i10);
        }
        h hVarUpdateResource = this.mActiveTopItems.get(i10).f27822g.updateResource(this.mCurrentMode);
        if (hVarUpdateResource == null || !hVarUpdateResource.f27841l) {
            return 1.0f;
        }
        return VIEW_DISABLE_STATE_ALPHA;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.Adapter
    public int getItemViewGravity(int i10) {
        List<g> list = this.mActiveTopItems;
        return (list == null || list.size() <= 0) ? super.getItemViewType(i10) : this.mActiveTopItems.get(i10).f27819a;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.Adapter
    public int getItemViewType(int i10) {
        int i11;
        List<g> list = this.mActiveTopItems;
        if (list == null || list.size() <= 0) {
            Log.d(this.TAG, "getItemViewType=0, default", new Object[0]);
            return super.getItemViewType(i10);
        }
        g gVar = this.mActiveTopItems.get(i10);
        int i12 = gVar.f27820c;
        if (i12 != 170) {
            i11 = 6;
            if (i12 == 187) {
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.Q3()) {
                    i11 = 7;
                }
            } else if (i12 == 208 || i12 == 213) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.T0();
            } else {
                i11 = i12 != 221 ? i12 != 268 ? 0 : 8 : 3;
            }
        } else {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.T0();
            i11 = 2;
        }
        Log.d(this.TAG, "getItemViewType=" + i11 + ab.b + gVar, new Object[0]);
        return i11;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.Adapter
    public int getItemViewVisibility(int i10) {
        List<g> list = this.mActiveTopItems;
        if (list == null || list.size() <= 0) {
            return super.getItemViewVisibility(i10);
        }
        List<Integer> list2 = this.mTempDisableItems;
        if (list2 == null || list2.size() <= 0) {
            return super.getItemViewVisibility(i10);
        }
        if (isConfigItemInvisible(this.mActiveTopItems.get(i10))) {
            return 4;
        }
        return super.getItemViewVisibility(i10);
    }

    public String getTag() {
        return "TopBarAdapter";
    }

    public boolean isTopItemAnimating() {
        return this.mTopItemAnimatings.size() > 0;
    }

    public void notifyItemChangedWithPayload(int i10) {
        notifyItemChanged(i10, -1);
    }

    public boolean notifyTopBarItemChanged(int i10) {
        if (isListEmpty(this.mSupportTopItems)) {
            Log.w(this.TAG, "support config item is null or empty!", new Object[0]);
            return false;
        }
        int arrayIndex = getArrayIndex(this.mSupportTopItems, i10);
        if (arrayIndex == -1) {
            return false;
        }
        Log.d(this.TAG, C0644w3.i("notifyTopBarItemChanged: ", i10), new Object[0]);
        int arrayIndex2 = getArrayIndex(this.mActiveTopItems, i10);
        boolean z4 = arrayIndex2 != -1;
        h hVarUpdateResource = this.mSupportTopItems.get(arrayIndex).f27822g.updateResource(this.mCurrentMode);
        if (hVarUpdateResource == null) {
            return false;
        }
        int i11 = hVarUpdateResource.f27839j;
        if (z4) {
            return i11 == 0 ? applyChange(arrayIndex2) : applyRemove(arrayIndex2);
        }
        if (i11 == 0) {
            return applyInsert(i10);
        }
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.Adapter
    public void onAttachedToTopBarView(@NonNull TopBarView topBarView) {
        super.onAttachedToTopBarView(topBarView);
        if (topBarView != null) {
            this.mTopBarView = topBarView;
        }
    }

    @JacocoForceIgnore
    public void resetData() {
        List<g> list = this.mActiveTopItems;
        if (list != null) {
            list.clear();
        }
    }

    public void setData(List<g> list, boolean z4) {
        Log.d(this.TAG, "setData: mode:" + this.mCurrentMode + ",resetStrikethrough: " + z4, new Object[0]);
        this.mSupportTopItems = list;
        List<g> list2 = !isListEmpty(list) ? (List) list.stream().filter(new C0927t(this, 6)).collect(Collectors.toList()) : null;
        if (isListEmpty(list2) || isListEmpty(this.mActiveTopItems)) {
            Z.a.i().t(m0.class).ifPresent(new i1(25));
            this.mActiveTopItems = list2;
            notifyDataSetChanged();
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!isListEmpty(list2) && !isListEmpty(this.mActiveTopItems)) {
            for (g gVar : list2) {
                if (contains(this.mActiveTopItems, gVar)) {
                    arrayList.add(gVar);
                }
            }
        }
        Log.d(this.TAG, "setData: sameItems=" + Arrays.toString(arrayList.toArray()), new Object[0]);
        SparseArray sparseArray = new SparseArray();
        if (!isListEmpty(this.mActiveTopItems)) {
            for (int i10 = 0; i10 < this.mActiveTopItems.size(); i10++) {
                g gVar2 = this.mActiveTopItems.get(i10);
                if (!contains(arrayList, gVar2)) {
                    sparseArray.put(i10, gVar2);
                }
            }
        }
        Log.d(this.TAG, "setData: removedItems=" + sparseArray, new Object[0]);
        SparseArray sparseArray2 = new SparseArray();
        if (!isListEmpty(list2)) {
            for (int i11 = 0; i11 < list2.size(); i11++) {
                g gVar3 = list2.get(i11);
                if (!contains(arrayList, gVar3)) {
                    sparseArray2.put(i11, gVar3);
                }
            }
        }
        Log.d(this.TAG, "setData: insertedItems=" + sparseArray2, new Object[0]);
        if (sparseArray.size() > 0) {
            for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                int iKeyAt = sparseArray.keyAt(i12);
                g gVar4 = (g) sparseArray.get(iKeyAt);
                int i13 = 0;
                while (true) {
                    if (i13 >= this.mActiveTopItems.size()) {
                        break;
                    }
                    if (this.mActiveTopItems.get(i13).equals(gVar4)) {
                        iKeyAt = i13;
                        break;
                    }
                    i13++;
                }
                Z.a.i().t(m0.class).ifPresent(new P0(gVar4, 4));
                this.mActiveTopItems.remove(gVar4);
                notifyItemRemoved(iKeyAt);
            }
        }
        if (!isListEmpty(this.mActiveTopItems)) {
            for (int i14 = 0; i14 < this.mActiveTopItems.size(); i14++) {
                g gVar5 = this.mActiveTopItems.get(i14);
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        g gVar6 = (g) it.next();
                        if (gVar6.equals(gVar5)) {
                            this.mActiveTopItems.set(i14, gVar6);
                            notifyItemChangedWithPayload(i14);
                            break;
                        }
                    }
                }
            }
        }
        if (sparseArray2.size() > 0) {
            for (int i15 = 0; i15 < sparseArray2.size(); i15++) {
                int iKeyAt2 = sparseArray2.keyAt(i15);
                this.mActiveTopItems.add(iKeyAt2, (g) sparseArray2.get(iKeyAt2));
                notifyItemInserted(iKeyAt2);
            }
        }
        Log.d(this.TAG, "setData: <after>mSupportedTopItems=" + Arrays.toString(this.mActiveTopItems.toArray()), new Object[0]);
    }

    public void setMode(int i10) {
        this.mCurrentMode = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Lcom/android/camera2/compat/theme/custom/mm/top/topbarview/TopBarView$TopBarViewHolder;I)V */
    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.Adapter
    public void onBindViewHolder(@NonNull TopBarViewHolder topBarViewHolder, int i10) {
        Log.d(this.TAG, "onBindViewHolder=" + topBarViewHolder, new Object[0]);
        List<g> list = this.mActiveTopItems;
        if (list == null || list.isEmpty()) {
            Log.w(this.TAG, "support config is null!", new Object[0]);
            return;
        }
        if (i10 >= this.mActiveTopItems.size()) {
            Log.w(this.TAG, "position is larger than the supported config！", new Object[0]);
            return;
        }
        float degree = this.mTopBarView.getDegree();
        if (topBarViewHolder.itemView.getRotation() != degree) {
            topBarViewHolder.itemView.setRotation(degree);
        }
        g gVar = this.mActiveTopItems.get(i10);
        Log.d(this.TAG, "onBindViewHolder: topConfigItem=" + gVar, new Object[0]);
        h hVarUpdateResource = gVar.f27822g.updateResource(this.mCurrentMode);
        Log.d(this.TAG, "onBindViewHolder: topItemResource=" + hVarUpdateResource, new Object[0]);
        if (hVarUpdateResource == null) {
            Log.w(this.TAG, "top item resource is null!", new Object[0]);
            return;
        }
        Resources resources = topBarViewHolder.itemView.getResources();
        int i11 = hVarUpdateResource.f27835f;
        if (i11 > 0) {
            topBarViewHolder.itemView.setContentDescription(resources.getString(i11));
        } else if (!TextUtils.isEmpty(hVarUpdateResource.f27836g)) {
            topBarViewHolder.itemView.setContentDescription(hVarUpdateResource.f27836g);
        }
        topBarViewHolder.text = (String) topBarViewHolder.itemView.getContentDescription();
        topBarViewHolder.configItem = gVar.f27820c;
        updateView(topBarViewHolder, gVar);
        if (hVarUpdateResource.f27839j != 0) {
            topBarViewHolder.itemView.setTag(null);
            topBarViewHolder.itemView.setOnClickListener(null);
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.T0();
            topBarViewHolder.itemView.setEnabled(false);
            return;
        }
        topBarViewHolder.itemView.setEnabled(true);
        topBarViewHolder.itemView.setTag(gVar);
        topBarViewHolder.itemView.setOnClickListener(this.mOnClickListener);
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.T0();
        i.j(0.8f, topBarViewHolder.itemView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Lcom/android/camera2/compat/theme/custom/mm/top/topbarview/TopBarView$TopBarViewHolder; */
    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.Adapter
    @NonNull
    public TopBarViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        Log.d(this.TAG, C0644w3.i("onCreateViewHolder: viewType=", i10), new Object[0]);
        return TopBarViewHolder.createViewHolder(viewGroup, i10);
    }
}
