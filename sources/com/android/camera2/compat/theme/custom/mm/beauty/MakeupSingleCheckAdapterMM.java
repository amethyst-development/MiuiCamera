package com.android.camera2.compat.theme.custom.mm.beauty;

import M.i;
import V3.InterfaceC1092r0;
import Xb.I;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.w;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface;
import com.android.camera2.compat.theme.custom.mm.beauty.MakeupSingleSideAdapterMM;
import f0.d0;
import java.util.List;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class MakeupSingleCheckAdapterMM extends MakeupSingleCheckAdapter {
    public static final String TAG = "MakeupSingleCheckAdapterMM";
    public static final int TYPE_FOOTER = 2;
    public static final int TYPE_HEADER = 1;
    public static final int TYPE_NORMAL = 0;
    private MakeupSingleSideAdapterMM mFunctionAdapter;
    private onFunctionClickListener mFunctionClickListener;
    private MakeupSingleSideAdapterMM.FunctionItemPadding mItemPadding;
    private List<w> mItemSide;
    private onScrollListener mScrollListener;

    public static class BeautyItemPadding extends RecyclerView.ItemDecoration {
        protected int degree;
        protected boolean mIsRTL;
        protected int marginStart;
        protected int padding;

        public BeautyItemPadding(Context context, int i10) {
            this.mIsRTL = false;
            if (context != null) {
                this.padding = context.getResources().getDimensionPixelSize(R.dimen.bbu);
                this.mIsRTL = I.b(context);
                if (MakeupSingleCheckAdapter.mIsLaptop) {
                    this.padding = context.getResources().getDimensionPixelSize(R.dimen.ddi);
                } else if (MakeupSingleCheckAdapter.mIsVertical) {
                    this.padding = (context.getResources().getDimensionPixelSize(R.dimen.cc1) - context.getResources().getDimensionPixelSize(R.dimen.bc9)) / 2;
                } else if (MakeupSingleCheckAdapter.mIsGallery) {
                    this.padding = context.getResources().getDimensionPixelSize(R.dimen.ddi);
                } else if (C3290b.Z()) {
                    this.padding = context.getResources().getDimensionPixelSize(R.dimen.bbu);
                }
            }
            this.marginStart = i10;
        }

        public void beautyItemOutRectLaptopPosition(Rect rect, int i10, int i11, boolean z4) {
            if (z4) {
                if (i10 == 0) {
                    return;
                }
                int i12 = i11 / 2;
                rect.set(i12, 0, i12, 0);
                return;
            }
            if (i10 == 0) {
                return;
            }
            int i13 = i11 / 2;
            rect.set(i13, 0, i13, 0);
        }

        public void beautyItemOutRectPosition(Rect rect, int i10, int i11, boolean z4) {
            if (z4) {
                if (MakeupSingleCheckAdapter.mIsVertical) {
                    int i12 = i10 == 0 ? 0 : i11;
                    if (i10 == 0) {
                        i11 = 0;
                    }
                    rect.set(i12, 0, i11, 0);
                    return;
                }
                if (i10 == 0) {
                    return;
                }
                int i13 = i11 / 2;
                rect.set(i13, 0, i13, 0);
                return;
            }
            if (MakeupSingleCheckAdapter.mIsGallery && C3294f.f28108n) {
                rect.set(i10 == 0 ? 0 : i11 / 2, 0, i11 / 2, 0);
                return;
            }
            if (MakeupSingleCheckAdapter.mIsVertical) {
                rect.set(i11, 0, 0, 0);
            } else {
                if (i10 == 0) {
                    return;
                }
                int i14 = i11 / 2;
                rect.set(i14, 0, i14, 0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            beautyItemOutRectPosition(rect, childAdapterPosition, this.padding, this.mIsRTL);
            if (MakeupSingleCheckAdapter.mIsLaptop) {
                beautyItemOutRectLaptopPosition(rect, childAdapterPosition, this.padding, this.mIsRTL);
            }
        }

        public void setDegree(int i10) {
            this.degree = i10;
        }
    }

    public class SingleCheckSideViewHolderMM extends MakeupSingleCheckAdapter.SingleCheckViewHolder {
        RecyclerView recyclerView;
        LinearLayout rootView;

        public SingleCheckSideViewHolderMM(View view, MakeupSingleCheckAdapter makeupSingleCheckAdapter) {
            super(view, makeupSingleCheckAdapter);
            this.recyclerView = (RecyclerView) view.findViewById(R.id.side_function);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.side_layout);
            this.rootView = linearLayout;
            linearLayout.setGravity(MakeupSingleCheckAdapter.mIsVertical ? 48 : GravityCompat.END);
            this.rootView.setOrientation(MakeupSingleCheckAdapter.mIsVertical ? 1 : 0);
            if ((I.b(view.getContext()) && C3290b.U()) || C3290b.Y()) {
                this.rootView.setPadding((view.getContext().getResources().getDimensionPixelSize(R.dimen.cc1) - view.getContext().getResources().getDimensionPixelSize(R.dimen.bc9)) / 2, 0, (view.getContext().getResources().getDimensionPixelSize(R.dimen.cc1) - view.getContext().getResources().getDimensionPixelSize(R.dimen.bc9)) / 2, 0);
            }
        }

        @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.SingleCheckViewHolder, android.view.View.OnClickListener
        public void onClick(View view) {
        }

        @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.SingleCheckViewHolder
        public void setDataToView(w wVar, int i10) {
        }

        @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.SingleCheckViewHolder
        public void updateItemView(View view, int i10) {
            if (this.recyclerView == null) {
                RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.side_function);
                this.recyclerView = recyclerView;
                if (recyclerView == null) {
                    return;
                }
            }
            int childCount = this.recyclerView.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.recyclerView.getChildAt(i11);
                MakeupSingleSideAdapterMM.SingleCheckViewHolderSide singleCheckViewHolderSide = (MakeupSingleSideAdapterMM.SingleCheckViewHolderSide) this.recyclerView.getChildViewHolder(childAt);
                singleCheckViewHolderSide.updateItemView(((MakeupSingleCheckAdapter.SingleCheckViewHolder) singleCheckViewHolderSide).itemView, this.recyclerView.getChildAdapterPosition(childAt));
            }
        }
    }

    public class SingleCheckViewHolderMM extends MakeupSingleCheckAdapter.SingleCheckViewHolder {
        public SingleCheckViewHolderMM(View view, MakeupSingleCheckAdapter makeupSingleCheckAdapter) {
            super(view, makeupSingleCheckAdapter);
        }

        @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.SingleCheckViewHolder
        public boolean isSelected(int i10) {
            return super.isSelected(i10);
        }

        @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.SingleCheckViewHolder
        public void onItemClick(View view) {
            if ((view.getTag() instanceof w ? ((w) view.getTag()).f12827g : false) || MakeupSingleCheckAdapterMM.this.mScrollListener == null) {
                return;
            }
            MakeupSingleCheckAdapterMM.this.mScrollListener.onScrollToCenter(view);
        }

        @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.SingleCheckViewHolder
        public void setDataToView(w wVar, int i10) {
            super.setDataToView(wVar, i10);
            MiThemeOperationPopUpNewStyleInterface operationPopUpNewStyle = MiThemeCompat.getImpl().getOperationPopUpNewStyle();
            MakeupSingleCheckAdapterMM makeupSingleCheckAdapterMM = MakeupSingleCheckAdapterMM.this;
            operationPopUpNewStyle.setDataView(makeupSingleCheckAdapterMM.mContext, wVar, i10, this, i10 == makeupSingleCheckAdapterMM.mSelectedItem, false);
            if (wVar.f12827g) {
                this.mBeautyProcessRing.setAlpha(0.5f);
            } else {
                this.mBeautyProcessRing.setAlpha(1.0f);
            }
            int iV = j.N() ? 0 : (int) ((h.v(wVar.f12825c, ((d0) Z.a.i().v(d0.class)).f21803h) / 100.0f) * 100.0f);
            this.mBeautyProcessRing.setItemTag(wVar.f12825c);
            this.mBeautyProcessRing.onProcessChanged(iV);
            InterfaceC1092r0.a().c7(wVar.f12825c, this.mBeautyProcessRing);
        }
    }

    public interface onFunctionClickListener {
        void onFunctionClick(AdapterView<?> adapterView, View view, int i10, long j10);
    }

    public interface onScrollListener {
        void onScrollToCenter(View view);
    }

    public MakeupSingleCheckAdapterMM(Context context, List<w> list, List<w> list2, int i10, int i11, int i12) {
        super(context, list2, i10, i11);
        if (i12 < 0) {
            return;
        }
        this.mItemSide = list.subList(0, i12);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void initSubRecyclerView(MakeupSingleCheckAdapter.SingleCheckViewHolder singleCheckViewHolder) {
        MakeupSingleSideAdapterMM makeupSingleSideAdapterMM = new MakeupSingleSideAdapterMM(this.mContext, this.mItemSide, 0, 1);
        this.mFunctionAdapter = makeupSingleSideAdapterMM;
        makeupSingleSideAdapterMM.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.android.camera2.compat.theme.custom.mm.beauty.a
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                this.f17270a.lambda$initSubRecyclerView$0(adapterView, view, i10, j10);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setReverseLayout(MakeupSingleCheckAdapter.mIsVertical);
        linearLayoutManager.setOrientation(MakeupSingleCheckAdapter.mIsVertical ? 1 : 0);
        SingleCheckSideViewHolderMM singleCheckSideViewHolderMM = (SingleCheckSideViewHolderMM) singleCheckViewHolder;
        MakeupSingleSideAdapterMM.FunctionItemPadding functionItemPadding = this.mItemPadding;
        if (functionItemPadding != null) {
            singleCheckSideViewHolderMM.recyclerView.removeItemDecoration(functionItemPadding);
        }
        singleCheckSideViewHolderMM.recyclerView.setLayoutManager(linearLayoutManager);
        Context context = this.mContext;
        MakeupSingleSideAdapterMM.FunctionItemPadding functionItemPadding2 = new MakeupSingleSideAdapterMM.FunctionItemPadding(context, context.getResources().getDimensionPixelSize(R.dimen.bxb));
        this.mItemPadding = functionItemPadding2;
        functionItemPadding2.setDegree(this.mDegree);
        singleCheckSideViewHolderMM.recyclerView.setAdapter(this.mFunctionAdapter);
        singleCheckSideViewHolderMM.recyclerView.setHasFixedSize(false);
        singleCheckSideViewHolderMM.recyclerView.addItemDecoration(this.mItemPadding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSubRecyclerView$0(AdapterView adapterView, View view, int i10, long j10) {
        this.mFunctionClickListener.onFunctionClick(adapterView, view, i10, j10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        if (i10 < 1) {
            return 1;
        }
        return i10 >= getItemCount() - 1 ? 2 : 0;
    }

    public void setFunctionClickListener(onFunctionClickListener onfunctionclicklistener) {
        this.mFunctionClickListener = onfunctionclicklistener;
    }

    @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter
    public void setRotation(int i10) {
        MakeupSingleSideAdapterMM.FunctionItemPadding functionItemPadding = this.mItemPadding;
        if (functionItemPadding != null) {
            functionItemPadding.setDegree(i10);
        }
    }

    public void setScrollListener(onScrollListener onscrolllistener) {
        this.mScrollListener = onscrolllistener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(MakeupSingleCheckAdapter.SingleCheckViewHolder singleCheckViewHolder, int i10) {
        super.onBindViewHolder(singleCheckViewHolder, i10);
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 0) {
            bindNormalView(singleCheckViewHolder, i10);
            i.m(singleCheckViewHolder.itemView);
            return;
        }
        if (itemViewType == 1) {
            initSubRecyclerView(singleCheckViewHolder);
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
            ((ViewGroup.MarginLayoutParams) layoutParams).width = (C3290b.l() - singleCheckViewHolder.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.bc8)) / 2;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            if (MakeupSingleCheckAdapter.mIsVertical) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = singleCheckViewHolder.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.cc2);
            }
            singleCheckViewHolder.itemView.setLayoutParams(layoutParams);
            return;
        }
        if (itemViewType != 2) {
            return;
        }
        RecyclerView.LayoutParams layoutParams2 = new RecyclerView.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = (C3290b.l() - singleCheckViewHolder.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.bc8)) / 2;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = 1;
        if (MakeupSingleCheckAdapter.mIsVertical) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = 1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = singleCheckViewHolder.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.cc2);
        }
        singleCheckViewHolder.itemView.setLayoutParams(layoutParams2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MakeupSingleCheckAdapter.SingleCheckViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == 1) {
            return new SingleCheckSideViewHolderMM(LayoutInflater.from(this.mContext).inflate(R.layout.e7a, viewGroup, false), this);
        }
        if (i10 != 0) {
            return new SingleCheckViewHolderMM(new Space(viewGroup.getContext()), this);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        return new SingleCheckViewHolderMM((C3290b.U() || C3290b.Y()) ? layoutInflaterFrom.inflate(R.layout.egg, viewGroup, false) : layoutInflaterFrom.inflate(R.layout.egf, viewGroup, false), this);
    }
}
