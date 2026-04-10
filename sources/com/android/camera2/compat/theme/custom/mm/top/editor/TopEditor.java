package com.android.camera2.compat.theme.custom.mm.top.editor;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.O;
import A.W;
import A.b4;
import K4.f;
import K4.g;
import K4.h;
import K4.i;
import K4.k;
import K4.n;
import K4.o;
import K4.p;
import K4.r;
import We.s;
import Xe.m;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 :2\u00020\u0001:\u0002:;B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ0\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0014J&\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'H\u0002J&\u0010(\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\u0006\u0010)\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'H\u0002J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020\u001aH\u0002J\b\u0010.\u001a\u00020\u0010H\u0002J\u001e\u0010/\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'H\u0002J\u001e\u00100\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'H\u0002J\u001e\u00101\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'H\u0002J\u001e\u00102\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'H\u0002J\u0016\u00103\u001a\u00020\u001a2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001005H\u0002J\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001005J\u0014\u00107\u001a\u00020\u001a2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u000e\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u0014R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditor;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "easeStyleShort", "Lmiuix/animation/utils/EaseManager$EaseStyle;", "kotlin.jvm.PlatformType", "easeStyleMedium", "itemList", "", "Lcom/android/camera/data/data/ComponentDataItem;", "topEditorAdapter", "Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditorAdapter;", "blankViewContainer", "Landroid/view/ViewGroup;", "itemTouchHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "blankViewIds", "", "onLayout", "", "changed", "", com.xiaomi.onetrack.b.e.f19985a, "t", "r", "b", "animAlpha", al.f19795ah, "Landroid/view/View;", "targetAlpha", "", "onComplete", "Lkotlin/Function0;", "animScale", "targetScale", "createBlankView", "viewHolder", "Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditorViewHolder;", "createBlankViews", "createPlaceholderItem", "hideFill", "showFill", "hideStroke", "showStroke", "initData", "data", "", "getData", "setData", "setBlankViewContainer", TtmlNode.RUBY_CONTAINER, "Companion", "TopEditorItemTouchHelperCallback", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TopEditor extends RecyclerView {
    public static final String TAG = "TopEditor";
    private ViewGroup blankViewContainer;
    private final int[] blankViewIds;
    private final EaseManager.EaseStyle easeStyleMedium;
    private final EaseManager.EaseStyle easeStyleShort;
    private List<com.android.camera.data.data.d> itemList;
    private ItemTouchHelper itemTouchHelper;
    private TopEditorAdapter topEditorAdapter;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\u0018\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u000bH\u0016J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\tH\u0016J\u001a\u0010!\u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\tH\u0016J\b\u0010#\u001a\u00020$H\u0002J\u0018\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002J\u0018\u0010(\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002J\u0018\u0010)\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002J\u0018\u0010*\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditor$TopEditorItemTouchHelperCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "<init>", "(Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditor;)V", "currentDraggingHolder", "Lcom/android/camera2/compat/theme/custom/mm/top/editor/TopEditorViewHolder;", "currentScaleRatio", "", "startPos", "", "chooseDropTarget", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "selected", "dropTargets", "", "curX", "curY", "getAnimationDuration", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "animationType", "animateDx", "animateDy", "getBoundingBoxMargin", "getMovementFlags", "viewHolder", "onMove", "", TypedValues.AttributesType.S_TARGET, "onSwiped", "", "direction", "onSelectedChanged", "actionState", "createBlankItem", "Lcom/android/camera/data/data/ComponentDataItem;", "onMoveBarToMenu", "srcPos", "dstPos", "onMoveInBar", "onMoveInMenu", "onMoveMenuToBar", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TopEditorItemTouchHelperCallback extends ItemTouchHelper.Callback {
        private TopEditorViewHolder currentDraggingHolder;
        private float currentScaleRatio = 1.0f;
        private int startPos;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public TopEditorItemTouchHelperCallback() {
        }

        private final com.android.camera.data.data.d createBlankItem() {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = "216";
            return dVar;
        }

        private final boolean onMoveBarToMenu(int srcPos, int dstPos) {
            Log.d(TopEditor.TAG, B2.e(srcPos, dstPos, "onMoveBarToMenu: srcPos = ", " dstPos = "), new Object[0]);
            if (TopEditor.this.isComputingLayout()) {
                return false;
            }
            String str = ((com.android.camera.data.data.d) TopEditor.this.itemList.get(srcPos)).f12804p;
            if (!TopEditorHelperKt.supportedMove(str != null ? Integer.parseInt(str) : 176)) {
                String string = TopEditor.this.getResources().getString(R.string.gst);
                l.e(string, "getString(...)");
                b4.e(TopEditor.this.getContext(), string, false);
                return false;
            }
            TopEditorAdapter topEditorAdapter = TopEditor.this.topEditorAdapter;
            if (topEditorAdapter == null) {
                return true;
            }
            TopEditor topEditor = TopEditor.this;
            topEditor.itemList.add(dstPos + 1, topEditor.itemList.get(srcPos));
            topEditor.itemList.set(srcPos, createBlankItem());
            topEditorAdapter.updateData(topEditor.itemList);
            topEditorAdapter.notifyItemMoved(srcPos, dstPos);
            topEditorAdapter.notifyItemInserted(srcPos);
            Log.d(TopEditor.TAG, O.c(new StringBuilder("onMoveBarToMenu srcPos = "), srcPos, dstPos, " dstPos = "), new Object[0]);
            return true;
        }

        private final boolean onMoveInBar(int srcPos, int dstPos) {
            Log.d(TopEditor.TAG, B2.e(srcPos, dstPos, "onMoveInBar: srcPos = ", " dstPos = "), new Object[0]);
            if (TopEditor.this.isComputingLayout()) {
                return false;
            }
            TopEditorHelperKt.swapSrcBetweenDst(TopEditor.this.itemList, srcPos, dstPos);
            TopEditorAdapter topEditorAdapter = TopEditor.this.topEditorAdapter;
            if (topEditorAdapter == null) {
                return true;
            }
            topEditorAdapter.updateData(TopEditor.this.itemList);
            topEditorAdapter.notifyItemMoved(srcPos, dstPos);
            return true;
        }

        private final boolean onMoveInMenu(int srcPos, int dstPos) {
            Log.d(TopEditor.TAG, B2.e(srcPos, dstPos, "onMoveInMenu srcPos = ", " dstPos = "), new Object[0]);
            if (TopEditor.this.isComputingLayout()) {
                return false;
            }
            TopEditorHelperKt.swapSrcBetweenDst(TopEditor.this.itemList, srcPos, dstPos);
            TopEditorAdapter topEditorAdapter = TopEditor.this.topEditorAdapter;
            if (topEditorAdapter == null) {
                return true;
            }
            topEditorAdapter.updateData(TopEditor.this.itemList);
            topEditorAdapter.notifyItemMoved(srcPos, dstPos);
            return true;
        }

        private final boolean onMoveMenuToBar(int srcPos, int dstPos) {
            Object tag;
            View view;
            Log.d(TopEditor.TAG, B2.e(srcPos, dstPos, "onMoveMenuToBar srcPos = ", " dstPos = "), new Object[0]);
            if (TopEditor.this.isComputingLayout()) {
                return false;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = TopEditor.this.findViewHolderForAdapterPosition(srcPos);
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = TopEditor.this.findViewHolderForAdapterPosition(dstPos);
            if (viewHolderFindViewHolderForAdapterPosition2 == null || (view = viewHolderFindViewHolderForAdapterPosition2.itemView) == null || (tag = view.getTag()) == null) {
                tag = "";
            }
            TopEditorAdapter topEditorAdapter = TopEditor.this.topEditorAdapter;
            if (topEditorAdapter != null) {
                TopEditor topEditor = TopEditor.this;
                if (viewHolderFindViewHolderForAdapterPosition instanceof TopEditorViewHolder) {
                    topEditorAdapter.setItemViewSize((TopEditorViewHolder) viewHolderFindViewHolderForAdapterPosition, true);
                }
                if (viewHolderFindViewHolderForAdapterPosition2 instanceof TopEditorViewHolder) {
                    topEditorAdapter.setItemViewSize((TopEditorViewHolder) viewHolderFindViewHolderForAdapterPosition2, false);
                }
                if (TopEditorHelperKt.isBlank(tag)) {
                    topEditor.itemList.set(dstPos, topEditor.itemList.get(srcPos));
                    topEditor.itemList.remove(srcPos);
                    topEditorAdapter.notifyItemMoved(srcPos, dstPos);
                    topEditorAdapter.notifyItemRemoved(dstPos + 1);
                } else {
                    Collections.swap(topEditor.itemList, srcPos, dstPos);
                    topEditorAdapter.updateData(topEditor.itemList);
                    topEditorAdapter.notifyItemMoved(srcPos, dstPos);
                    topEditorAdapter.notifyItemMoved(dstPos + 1, srcPos);
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final s onSelectedChanged$lambda$13$lambda$12$lambda$11$lambda$10(TopEditorItemTouchHelperCallback topEditorItemTouchHelperCallback) {
            TopEditorViewHolder topEditorViewHolder = topEditorItemTouchHelperCallback.currentDraggingHolder;
            if (topEditorViewHolder != null) {
                l.c(topEditorViewHolder);
                TopEditorHelperKt.updateItemBackground(topEditorViewHolder.getIcon(), false);
            }
            return s.f9920a;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder selected, List<RecyclerView.ViewHolder> dropTargets, int curX, int curY) {
            int i10;
            int i11;
            int[] iArr;
            int i12;
            int i13;
            int i14;
            boolean z4;
            int i15;
            int i16;
            int i17;
            int i18;
            List<RecyclerView.ViewHolder> dropTargets2 = dropTargets;
            l.f(selected, "selected");
            l.f(dropTargets2, "dropTargets");
            if (!(selected instanceof TopEditorViewHolder)) {
                return null;
            }
            TopEditorViewHolder topEditorViewHolder = (TopEditorViewHolder) selected;
            int bindingAdapterPosition = topEditorViewHolder.getBindingAdapterPosition();
            List<RecyclerView.ViewHolder> list = dropTargets2;
            ArrayList arrayList = new ArrayList(m.y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getBindingAdapterPosition()));
            }
            Log.d(TopEditor.TAG, "selectedPos = " + bindingAdapterPosition + " dropTargetsPos = " + arrayList, new Object[0]);
            int[] iArr2 = new int[2];
            topEditorViewHolder.getIcon().getLocationOnScreen(iArr2);
            int measuredWidth = topEditorViewHolder.getIcon().getMeasuredWidth() + curX;
            int measuredHeight = topEditorViewHolder.getIcon().getMeasuredHeight() + curY;
            int left = selected.itemView.getLeft();
            int top = selected.itemView.getTop();
            int measuredWidth2 = topEditorViewHolder.getIcon().getMeasuredWidth() + left;
            int i19 = curX - left;
            int i20 = curY - top;
            int measuredHeight2 = topEditorViewHolder.getIcon().getMeasuredHeight() + top;
            Log.d(TopEditor.TAG, O.c(C0589l2.b(left, top, "selectedLeft = ", " selectedTop = ", " dx = "), i19, i20, " dy = "), new Object[0]);
            int size = dropTargets.size();
            int i21 = -1;
            int i22 = 0;
            RecyclerView.ViewHolder viewHolder = null;
            while (i22 < size) {
                RecyclerView.ViewHolder viewHolder2 = dropTargets2.get(i22);
                int i23 = size;
                int bindingAdapterPosition2 = viewHolder2.getBindingAdapterPosition();
                int i24 = i22;
                if (!(viewHolder2 instanceof TopEditorViewHolder) || bindingAdapterPosition == bindingAdapterPosition2 || TopEditorHelperKt.isPlaceHolder(bindingAdapterPosition2)) {
                    i10 = top;
                    i11 = bindingAdapterPosition;
                    iArr = iArr2;
                    i12 = measuredWidth;
                    i13 = measuredWidth2;
                    i14 = measuredHeight2;
                } else {
                    TopEditorViewHolder topEditorViewHolder2 = (TopEditorViewHolder) viewHolder2;
                    topEditorViewHolder2.getIcon().getLocationOnScreen(iArr2);
                    i11 = bindingAdapterPosition;
                    int i25 = iArr2[0];
                    int i26 = top;
                    int i27 = iArr2[1];
                    int measuredWidth3 = topEditorViewHolder2.getIcon().getMeasuredWidth() + i25;
                    int measuredHeight3 = topEditorViewHolder2.getIcon().getMeasuredHeight() + i27;
                    boolean z7 = (i25 <= curX && curX <= measuredWidth3) || (i25 <= measuredWidth && measuredWidth <= measuredWidth3);
                    if ((i27 > curY || curY > measuredHeight3) && (i27 > measuredHeight || measuredHeight > measuredHeight3)) {
                        iArr = iArr2;
                        z4 = false;
                    } else {
                        iArr = iArr2;
                        z4 = true;
                    }
                    if (i19 <= 0 || !z4 || (i18 = i25 - measuredWidth) >= 0 || measuredWidth3 <= measuredWidth2) {
                        i12 = measuredWidth;
                        i13 = measuredWidth2;
                    } else {
                        i12 = measuredWidth;
                        int iAbs = Math.abs(i18);
                        if (iAbs > i21) {
                            i21 = iAbs;
                            viewHolder = viewHolder2;
                        }
                        i13 = measuredWidth2;
                        Log.d(TopEditor.TAG, B2.e(bindingAdapterPosition2, i21, "move right targetPos = ", " winnerScore = "), new Object[0]);
                        i21 = i21;
                    }
                    if (i19 < 0 && z4 && (i17 = measuredWidth3 - curX) > 0 && i25 < left) {
                        int iAbs2 = Math.abs(i17);
                        if (iAbs2 > i21) {
                            i21 = iAbs2;
                            viewHolder = viewHolder2;
                        }
                        Log.d(TopEditor.TAG, B2.e(bindingAdapterPosition2, i21, "move left targetPos = ", " winnerScore = "), new Object[0]);
                    }
                    if (i20 <= 0 || !z7 || (i16 = i27 - measuredHeight) >= 0) {
                        i14 = measuredHeight2;
                    } else {
                        i14 = measuredHeight2;
                        if (measuredHeight3 > i14) {
                            int iAbs3 = Math.abs(i16);
                            if (iAbs3 > i21) {
                                i21 = iAbs3;
                                viewHolder = viewHolder2;
                            }
                            Log.d(TopEditor.TAG, B2.e(bindingAdapterPosition2, i21, "move bottom targetPos = ", " winnerScore = "), new Object[0]);
                        }
                    }
                    if (i20 >= 0 || !z7 || (i15 = measuredHeight3 - curY) <= 0) {
                        i10 = i26;
                    } else {
                        i10 = i26;
                        if (i27 < i10) {
                            int iAbs4 = Math.abs(i15);
                            if (iAbs4 > i21) {
                                i21 = iAbs4;
                                viewHolder = viewHolder2;
                            }
                            Log.d(TopEditor.TAG, B2.e(bindingAdapterPosition2, i21, "move top targetPos = ", " winnerScore = "), new Object[0]);
                        }
                    }
                }
                i22 = i24 + 1;
                top = i10;
                measuredHeight2 = i14;
                size = i23;
                bindingAdapterPosition = i11;
                iArr2 = iArr;
                measuredWidth = i12;
                measuredWidth2 = i13;
                dropTargets2 = dropTargets;
            }
            Log.d(TopEditor.TAG, W.e("winner = ", viewHolder != null ? Integer.valueOf(viewHolder.getBindingAdapterPosition()) : null), new Object[0]);
            return viewHolder;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public long getAnimationDuration(RecyclerView recyclerView, int animationType, float animateDx, float animateDy) {
            l.f(recyclerView, "recyclerView");
            return super.getAnimationDuration(recyclerView, animationType, animateDx, animateDy);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getBoundingBoxMargin() {
            return TopEditor.this.getResources().getDimensionPixelSize(R.dimen.do0);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            l.f(recyclerView, "recyclerView");
            l.f(viewHolder, "viewHolder");
            if (!TopEditorHelperKt.isPlaceHolder(viewHolder.getBindingAdapterPosition())) {
                Object tag = viewHolder.itemView.getTag();
                l.e(tag, "getTag(...)");
                if (!TopEditorHelperKt.isBlank(tag)) {
                    return ItemTouchHelper.Callback.makeMovementFlags(51, 0);
                }
            }
            return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
            l.f(recyclerView, "recyclerView");
            l.f(viewHolder, "viewHolder");
            l.f(target, "target");
            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
            int bindingAdapterPosition2 = target.getBindingAdapterPosition();
            Log.d(TopEditor.TAG, B2.e(bindingAdapterPosition, bindingAdapterPosition2, "onMove srcPos = ", " dstPos = "), new Object[0]);
            if (TopEditorHelperKt.isPlaceHolder(bindingAdapterPosition2)) {
                return false;
            }
            if (TopEditorHelperKt.isPosInBar(bindingAdapterPosition) && TopEditorHelperKt.isPosInBar(bindingAdapterPosition2)) {
                return onMoveInBar(bindingAdapterPosition, bindingAdapterPosition2);
            }
            if (TopEditorHelperKt.isPosInMenu(bindingAdapterPosition) && TopEditorHelperKt.isPosInMenu(bindingAdapterPosition2)) {
                return onMoveInMenu(bindingAdapterPosition, bindingAdapterPosition2);
            }
            if (TopEditorHelperKt.isPosInBar(bindingAdapterPosition)) {
                return onMoveBarToMenu(bindingAdapterPosition, bindingAdapterPosition2);
            }
            if (TopEditorHelperKt.isPosInBar(bindingAdapterPosition2)) {
                return onMoveMenuToBar(bindingAdapterPosition, bindingAdapterPosition2);
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int actionState) {
            ViewGroup viewGroup;
            FrameLayout frameLayout;
            FrameLayout frameLayout2;
            super.onSelectedChanged(viewHolder, actionState);
            Log.d(TopEditor.TAG, "actionState = " + actionState + " viewHolder = " + viewHolder, new Object[0]);
            if (actionState == 0) {
                this.currentScaleRatio = 1.0f;
                TopEditorViewHolder topEditorViewHolder = this.currentDraggingHolder;
                if (topEditorViewHolder != null) {
                    TopEditor topEditor = TopEditor.this;
                    int bindingAdapterPosition = topEditorViewHolder.getBindingAdapterPosition();
                    TopEditorAdapter topEditorAdapter = topEditor.topEditorAdapter;
                    if (topEditorAdapter != null) {
                        topEditorAdapter.notifyItemChanged(bindingAdapterPosition);
                    }
                    View itemView = topEditorViewHolder.itemView;
                    l.e(itemView, "itemView");
                    topEditor.animScale(itemView, this.currentScaleRatio, new h(5));
                    if (TopEditorHelperKt.isPosInBar(bindingAdapterPosition) && (viewGroup = topEditor.blankViewContainer) != null && (frameLayout = (FrameLayout) viewGroup.findViewById(topEditor.blankViewIds[bindingAdapterPosition])) != null) {
                        topEditor.hideStroke(frameLayout, new i(4));
                        topEditor.showFill(frameLayout, new r(this, 2));
                    }
                    Log.d(TopEditor.TAG, C0644w3.i("end selected pos = ", bindingAdapterPosition), new Object[0]);
                    return;
                }
                return;
            }
            if (actionState == 2 && viewHolder != null) {
                TopEditor topEditor2 = TopEditor.this;
                int bindingAdapterPosition2 = viewHolder.getBindingAdapterPosition();
                this.startPos = bindingAdapterPosition2;
                if (TopEditorHelperKt.isPosInBar(bindingAdapterPosition2)) {
                    this.currentScaleRatio = 1.1666666f;
                    ViewGroup viewGroup2 = topEditor2.blankViewContainer;
                    if (viewGroup2 != null && (frameLayout2 = (FrameLayout) viewGroup2.findViewById(topEditor2.blankViewIds[bindingAdapterPosition2])) != null) {
                        topEditor2.showStroke(frameLayout2, new D9.b(7));
                        topEditor2.hideFill(frameLayout2, new f(5));
                        Log.d(TopEditor.TAG, "selected bar pos = " + bindingAdapterPosition2, new Object[0]);
                    }
                }
                if (TopEditorHelperKt.isPosInMenu(bindingAdapterPosition2)) {
                    this.currentScaleRatio = 1.1428572f;
                }
                if (viewHolder instanceof TopEditorViewHolder) {
                    TopEditorViewHolder topEditorViewHolder2 = (TopEditorViewHolder) viewHolder;
                    this.currentDraggingHolder = topEditorViewHolder2;
                    TopEditorHelperKt.updateItemBackground(topEditorViewHolder2.getIcon(), true);
                }
                View itemView2 = viewHolder.itemView;
                l.e(itemView2, "itemView");
                topEditor2.animScale(itemView2, this.currentScaleRatio, new g(4));
                Log.d(TopEditor.TAG, "start selected pos = " + bindingAdapterPosition2, new Object[0]);
            }
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
            l.f(viewHolder, "viewHolder");
        }
    }

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/android/camera2/compat/theme/custom/mm/top/editor/TopEditor$initData$2", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "onItemRangeChanged", "", "positionStart", "", "itemCount", "onItemRangeInserted", "onItemRangeMoved", "fromPosition", "toPosition", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass2 extends RecyclerView.AdapterDataObserver {
        public AnonymousClass2() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            super.onItemRangeChanged(positionStart, itemCount);
            LogC.v(TopEditor.TAG, B2.e(positionStart, itemCount, "Changed: positionStart = ", ", itemCount = "), new Object[0]);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            super.onItemRangeInserted(positionStart, itemCount);
            LogC.v(TopEditor.TAG, B2.e(positionStart, itemCount, "Inserted: positionStart = ", ", itemCount = "), new Object[0]);
            ViewGroup viewGroup = TopEditor.this.blankViewContainer;
            if (viewGroup != null) {
                TopEditor topEditor = TopEditor.this;
                if (TopEditorHelperKt.isPosInBar(positionStart)) {
                    FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(topEditor.blankViewIds[positionStart]);
                    String str = ((com.android.camera.data.data.d) topEditor.itemList.get(positionStart)).f12804p;
                    l.c(str);
                    if (TopEditorHelperKt.isBlank(str)) {
                        l.c(frameLayout);
                        topEditor.showStroke(frameLayout, new Ed.a(8));
                        topEditor.hideFill(frameLayout, new Cd.d(10));
                    } else {
                        l.c(frameLayout);
                        topEditor.hideStroke(frameLayout, new H9.a(6));
                        topEditor.showFill(frameLayout, new B9.a(8));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            super.onItemRangeMoved(fromPosition, toPosition, itemCount);
            StringBuilder sbB = C0589l2.b(fromPosition, toPosition, "Moved: from = ", ", to = ", ", itemCount = ");
            sbB.append(itemCount);
            Log.d(TopEditor.TAG, sbB.toString(), new Object[0]);
            ViewGroup viewGroup = TopEditor.this.blankViewContainer;
            if (viewGroup != null) {
                TopEditor topEditor = TopEditor.this;
                if (TopEditorHelperKt.isPosInBar(fromPosition)) {
                    FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(topEditor.blankViewIds[fromPosition]);
                    String str = ((com.android.camera.data.data.d) topEditor.itemList.get(fromPosition)).f12804p;
                    l.c(str);
                    if (TopEditorHelperKt.isBlank(str)) {
                        l.c(frameLayout);
                        topEditor.showStroke(frameLayout, new k(4));
                        topEditor.hideFill(frameLayout, new K4.l(4));
                    } else {
                        l.c(frameLayout);
                        topEditor.hideStroke(frameLayout, new K4.m(4));
                        topEditor.showFill(frameLayout, new n(7));
                    }
                }
                if (TopEditorHelperKt.isPosInBar(toPosition)) {
                    FrameLayout frameLayout2 = (FrameLayout) viewGroup.findViewById(topEditor.blankViewIds[toPosition]);
                    l.c(frameLayout2);
                    topEditor.showFill(frameLayout2, new o(7));
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopEditor(Context context) {
        this(context, null, 0, 6, null);
        l.f(context, "context");
    }

    private final void animAlpha(View view, float f10, final InterfaceC2906a<s> interfaceC2906a) {
        AnimConfig animConfig = new AnimConfig();
        animConfig.setEase(this.easeStyleShort).addListeners(new TransitionListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.animAlpha.1
            @Override // miuix.animation.listener.TransitionListener
            public void onComplete(Object toTag) {
                super.onComplete(toTag);
                interfaceC2906a.invoke();
            }
        });
        Folme.useAt(view).state().to(ViewProperty.ALPHA, Float.valueOf(f10), animConfig);
        LogC.v(TAG, "animAlpha: targetAlpha = " + f10, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animScale(View view, float f10, final InterfaceC2906a<s> interfaceC2906a) {
        AnimConfig animConfig = new AnimConfig();
        animConfig.setEase(this.easeStyleMedium).addListeners(new TransitionListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.animScale.1
            @Override // miuix.animation.listener.TransitionListener
            public void onComplete(Object toTag) {
                super.onComplete(toTag);
                interfaceC2906a.invoke();
            }
        });
        Folme.useAt(view).state().to(ViewProperty.SCALE_X, Float.valueOf(f10), ViewProperty.SCALE_Y, Float.valueOf(f10), animConfig);
        LogC.v(TAG, "animScale: targetScale = " + f10, new Object[0]);
    }

    private final View createBlankView(TopEditorViewHolder viewHolder) {
        if (this.blankViewContainer == null) {
            throw new IllegalArgumentException("blankViewContainer is null");
        }
        LottieAnimationView icon = viewHolder.getIcon();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.efu, this.blankViewContainer, false);
        icon.getLocationOnScreen(new int[2]);
        float measuredWidth = (icon.getMeasuredWidth() / 2.0f) + r1[0];
        float measuredHeight = (icon.getMeasuredHeight() / 2.0f) + r1[1];
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dnv);
        float f10 = dimensionPixelSize / 2.0f;
        viewInflate.setX(measuredWidth - f10);
        viewInflate.setY(measuredHeight - f10);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        return viewInflate;
    }

    private final void createBlankViews() {
        ViewGroup viewGroup = this.blankViewContainer;
        if (viewGroup != null) {
            for (int i10 = 0; i10 < 6; i10++) {
                if (this.blankViewIds[i10] == 0) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i10);
                    if (viewHolderFindViewHolderForAdapterPosition instanceof TopEditorViewHolder) {
                        TopEditorViewHolder topEditorViewHolder = (TopEditorViewHolder) viewHolderFindViewHolderForAdapterPosition;
                        Object tag = topEditorViewHolder.itemView.getTag();
                        View viewCreateBlankView = createBlankView(topEditorViewHolder);
                        l.c(tag);
                        Log.d(TAG, "tag = " + tag + " isBlank = " + TopEditorHelperKt.isBlank(tag), new Object[0]);
                        int iGenerateViewId = View.generateViewId();
                        viewCreateBlankView.setId(iGenerateViewId);
                        this.blankViewIds[i10] = iGenerateViewId;
                        viewGroup.addView(viewCreateBlankView);
                        if (TopEditorHelperKt.isBlank(tag)) {
                            showStroke(viewCreateBlankView, new p(4));
                        } else {
                            showFill(viewCreateBlankView, new J9.g(6));
                        }
                    }
                }
            }
        }
    }

    private final com.android.camera.data.data.d createPlaceholderItem() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "176";
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideFill(View view, InterfaceC2906a<s> interfaceC2906a) {
        ImageView imageView = (ImageView) view.findViewById(R.id.top_editor_bar_blank_fill);
        if (imageView != null) {
            animAlpha(imageView, 0.0f, interfaceC2906a);
        }
        LogC.v(TAG, "hideFill", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideStroke(View view, InterfaceC2906a<s> interfaceC2906a) {
        ImageView imageView = (ImageView) view.findViewById(R.id.top_editor_bar_blank_stroke);
        if (imageView != null) {
            animAlpha(imageView, 0.0f, interfaceC2906a);
        }
        LogC.v(TAG, "hideStroke", new Object[0]);
    }

    private final void initData(List<? extends com.android.camera.data.data.d> data) {
        setOverScrollMode(2);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 30);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                if (TopEditorHelperKt.isPlaceHolder(position)) {
                    return 30;
                }
                return position < 6 ? 5 : 6;
            }
        });
        setLayoutManager(gridLayoutManager);
        TopEditorAdapter topEditorAdapter = new TopEditorAdapter(data);
        this.topEditorAdapter = topEditorAdapter;
        topEditorAdapter.registerAdapterDataObserver(new AnonymousClass2());
        setAdapter(this.topEditorAdapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new TopEditorItemTouchHelperCallback());
        this.itemTouchHelper = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFill(View view, InterfaceC2906a<s> interfaceC2906a) {
        ImageView imageView = (ImageView) view.findViewById(R.id.top_editor_bar_blank_fill);
        imageView.setVisibility(0);
        animAlpha(imageView, 1.0f, interfaceC2906a);
        LogC.v(TAG, "showFill", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStroke(View view, InterfaceC2906a<s> interfaceC2906a) {
        ImageView imageView = (ImageView) view.findViewById(R.id.top_editor_bar_blank_stroke);
        if (imageView != null) {
            imageView.setVisibility(0);
            animAlpha(imageView, 1.0f, interfaceC2906a);
            LogC.v(TAG, "showStroke", new Object[0]);
        }
    }

    public final List<com.android.camera.data.data.d> getData() {
        return this.itemList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l8, int t10, int r10, int b) {
        super.onLayout(changed, l8, t10, r10, b);
        createBlankViews();
    }

    public final void setBlankViewContainer(ViewGroup container) {
        l.f(container, "container");
        this.blankViewContainer = container;
        Log.d(TAG, "setBlankViewContainer", new Object[0]);
    }

    public final void setData(List<com.android.camera.data.data.d> data) {
        l.f(data, "data");
        Log.d(TAG, "setData: data = " + data, new Object[0]);
        if (data.size() >= 6) {
            data.add(6, createPlaceholderItem());
        }
        this.itemList = data;
        if (this.topEditorAdapter == null) {
            initData(data);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopEditor(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        l.f(context, "context");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000a: CONSTRUCTOR 
      (r1v0 android.content.Context)
      (wrap:android.util.AttributeSet:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null android.util.AttributeSet) : (r2v0 android.util.AttributeSet))
      (wrap:int:?: TERNARY null = ((wrap:int:0x0005: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r3v0 int))
     A[MD:(android.content.Context, android.util.AttributeSet, int):void (m)] (LINE:3) call: com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.<init>(android.content.Context, android.util.AttributeSet, int):void type: THIS */
    public /* synthetic */ TopEditor(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopEditor(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        l.f(context, "context");
        this.easeStyleShort = FolmeEase.bezier(100L, 0.33f, 1.0f, 0.68f, 1.0f);
        this.easeStyleMedium = FolmeEase.bezier(200L, 0.33f, 1.0f, 0.68f, 1.0f);
        this.itemList = new ArrayList();
        this.blankViewIds = new int[6];
    }
}
