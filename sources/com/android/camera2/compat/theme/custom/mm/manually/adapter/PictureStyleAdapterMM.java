package com.android.camera2.compat.theme.custom.mm.manually.adapter;

import A.C0628t2;
import A3.H2;
import M.i;
import Xb.I;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.module.LongExposureModule;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.custom.mm.beauty.BeautyProcessRing;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import g6.C2634a;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import r5.C3226a;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class PictureStyleAdapterMM extends DiverseAdapter<d> {
    protected Map<String, Pair<c, c>> mChildComponentDataPairMap;
    protected c mComponentRunningPictureStyle;
    protected int mCurrentIndex;
    protected int mCurrentMode;
    protected int mDegree;
    protected FunctionAdapter mFunctionAdapter;
    protected boolean mIsRLT;
    protected boolean mIsVertical;
    protected View.OnClickListener mOnClickListener;

    public class FunctionSideViewHolder extends DiverseAdapter<d>.DiverseViewHolder {
        RecyclerView recyclerView;
        LinearLayout rootView;

        public FunctionSideViewHolder(View view, DiverseAdapter diverseAdapter) {
            super(view, diverseAdapter);
            this.rootView = (LinearLayout) view.findViewById(R.id.side_layout);
            this.recyclerView = (RecyclerView) view.findViewById(R.id.side_function);
        }

        @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter.DiverseViewHolder
        public boolean isEnable() {
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: setDataToView(Ljava/lang/Object;I)V */
        @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter.DiverseViewHolder
        public void setDataToView(d dVar, int i10) {
            super.setDataToView(dVar, i10);
        }
    }

    public static class ItemPadding extends RecyclerView.ItemDecoration {
        public boolean mIsGallery = C3290b.N();
        public boolean mIsLaptop = C3290b.P();
        public boolean mIsVertical;
        protected int padding;

        public ItemPadding(Context context) {
            boolean zU = C3290b.U();
            this.mIsVertical = zU;
            if (zU) {
                this.padding = context.getResources().getDimensionPixelSize(R.dimen.bbv);
            } else {
                this.padding = context.getResources().getDimensionPixelSize(R.dimen.bbu) / 4;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            if (this.mIsVertical) {
                rect.set(this.padding, 0, 0, 0);
            } else {
                int i10 = this.padding;
                rect.set(i10, 0, i10, 0);
            }
        }

        public int getPadding() {
            return this.padding;
        }
    }

    public class StyleViewHolder extends DiverseAdapter<d>.DiverseViewHolder {
        public ColorImageView mBase;
        public TextView mText;

        public StyleViewHolder(View view, DiverseAdapter diverseAdapter) {
            super(view, diverseAdapter);
            this.mText = (TextView) view.findViewById(R.id.makeup_item_name);
            this.mBase = (ColorImageView) view.findViewById(R.id.makeup_item_icon);
            i.e(view);
        }

        @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter.DiverseViewHolder
        public boolean isEnable() {
            return false;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: setDataToView(Ljava/lang/Object;I)V */
        @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter.DiverseViewHolder
        public void setDataToView(d dVar, int i10) {
            int i11;
            super.setDataToView(dVar, i10);
            PictureStyleAdapterMM pictureStyleAdapterMM = PictureStyleAdapterMM.this;
            String componentValue = pictureStyleAdapterMM.mComponentRunningPictureStyle.getComponentValue(pictureStyleAdapterMM.mCurrentMode);
            d dVar2 = (d) PictureStyleAdapterMM.this.mItemList.get(i10);
            this.mText.setTextColor(PictureStyleAdapterMM.this.mContext.getColor(R.color.white_alpha_75));
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
            PictureStyleAdapterMM pictureStyleAdapterMM2 = PictureStyleAdapterMM.this;
            if (i10 == pictureStyleAdapterMM2.mSelectedItem) {
                this.mText.setTextColor(pictureStyleAdapterMM2.mContext.getColor(R.color.white));
                this.mText.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                i11 = 700;
            } else {
                this.mText.setEllipsize(TextUtils.TruncateAt.END);
                i11 = LongExposureModule.NEXT_UPDATE_DELAY;
            }
            int i12 = dVar2.f12799k;
            if (i12 != -1) {
                this.mText.setText(i12);
            } else {
                this.mText.setText("");
            }
            C2634a.i(this.mText, typefaceDefaultFromStyle, i11);
            this.mBase.setImageResource(dVar2.f12793c);
            PictureStyleAdapterMM.this.setAccessible(((DiverseAdapter.DiverseViewHolder) this).itemView, dVar2.f12799k, componentValue.equals(dVar2.f12804p));
            PictureStyleAdapterMM.this.notifyProcess(i10, ((DiverseAdapter.DiverseViewHolder) this).itemView);
        }
    }

    public PictureStyleAdapterMM(Context context, List<d> list, List<d> list2, int i10, c cVar, Map<String, Pair<c, c>> map, View.OnClickListener onClickListener) {
        super(context, list, list2);
        this.mCurrentIndex = 0;
        this.mIsRLT = I.b(context);
        this.mCurrentMode = i10;
        this.mComponentRunningPictureStyle = cVar;
        this.mChildComponentDataPairMap = map;
        this.mOnClickListener = onClickListener;
    }

    private int getProcessByIndex(int i10, int i11) {
        float f10 = i10;
        float f11 = (i11 - 1) / 2.0f;
        return (int) (((f10 - f11) / f11) * 50.0f);
    }

    private int getProcessByValue(String str, String str2) {
        return (int) ((Integer.valueOf(str).intValue() / Integer.valueOf(str2).intValue()) * 100.0f);
    }

    public void adjustLayoutParams(View view) {
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
        if (this.mIsVertical) {
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.bbn) + view.getResources().getDimensionPixelSize(R.dimen.bbo);
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = (C3226a.a(view.getContext()) - dimensionPixelSize) / 2;
        } else {
            ItemPadding itemPadding = new ItemPadding(view.getContext());
            ((ViewGroup.MarginLayoutParams) layoutParams).width = ((C3290b.l() - view.getResources().getDimensionPixelSize(R.dimen.bc9)) / 2) - (itemPadding.getPadding() * 2);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
        }
        view.setLayoutParams(layoutParams);
    }

    public Pair<c, c> findComponentDataPair(String str) {
        return this.mChildComponentDataPairMap.get(str);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItemList.size();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        if (this.mIsVertical) {
            if (i10 < 1) {
                return 2;
            }
            return i10 >= getItemCount() - 1 ? 1 : 0;
        }
        if (i10 < 1) {
            return 1;
        }
        return i10 >= getItemCount() - 1 ? 2 : 0;
    }

    public int getRotation() {
        return this.mDegree;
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
    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void initSubRecyclerView(DiverseAdapter<d>.DiverseViewHolder diverseViewHolder, int i10) {
        FunctionAdapter functionAdapter = new FunctionAdapter(this.mContext, this.mItemSide, this.mCurrentMode, this.mOnClickListener);
        this.mFunctionAdapter = functionAdapter;
        functionAdapter.setRotation(this.mDegree);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(this.mIsVertical ? 1 : 0);
        FunctionSideViewHolder functionSideViewHolder = (FunctionSideViewHolder) diverseViewHolder;
        functionSideViewHolder.rootView.setGravity(this.mIsVertical ? 48 : GravityCompat.END);
        functionSideViewHolder.rootView.setOrientation(this.mIsVertical ? 1 : 0);
        functionSideViewHolder.recyclerView.setLayoutManager(linearLayoutManager);
        int itemDecorationCount = functionSideViewHolder.recyclerView.getItemDecorationCount();
        for (int i11 = 0; i11 < itemDecorationCount; i11++) {
            functionSideViewHolder.recyclerView.removeItemDecorationAt(i11);
        }
        if (!this.mIsVertical) {
            functionSideViewHolder.recyclerView.addItemDecoration(new ItemPadding(this.mContext));
        }
        functionSideViewHolder.recyclerView.setAdapter(this.mFunctionAdapter);
        functionSideViewHolder.recyclerView.setHasFixedSize(false);
    }

    public void notifyProcess(int i10, View view) {
        String componentValue;
        d dVar = (d) this.mItemList.get(i10);
        Pair<c, c> pairFindComponentDataPair = findComponentDataPair(dVar.f12804p);
        if (pairFindComponentDataPair == null || view == null) {
            return;
        }
        BeautyProcessRing beautyProcessRing = (BeautyProcessRing) view.findViewById(R.id.makeup_process);
        String str = dVar.f12804p;
        String componentValue2 = SessionDescription.SUPPORTED_SDP_VERSION;
        if (Objects.equals(str, SessionDescription.SUPPORTED_SDP_VERSION)) {
            beautyProcessRing.setTag(Integer.valueOf(BeautyProcessRing.NONE));
            componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
        } else if (pairFindComponentDataPair.second == null) {
            beautyProcessRing.setTag(Integer.valueOf(BeautyProcessRing.NORMAL));
            componentValue2 = pairFindComponentDataPair.first.getComponentValue(160);
            componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            beautyProcessRing.setTag(Integer.valueOf(BeautyProcessRing.PAIR));
            componentValue2 = pairFindComponentDataPair.first.getComponentValue(160);
            componentValue = pairFindComponentDataPair.second.getComponentValue(160);
        }
        if (TextUtils.isEmpty(pairFindComponentDataPair.first.getRangeUpperInView())) {
            beautyProcessRing.onProcessChanged(getProcessByIndex(pairFindComponentDataPair.first.findIndexOfValue(componentValue2), pairFindComponentDataPair.first.getItems().size()));
        } else {
            beautyProcessRing.onProcessChanged(getProcessByValue(componentValue2, pairFindComponentDataPair.first.getRangeUpperInView()));
        }
        c cVar = pairFindComponentDataPair.second;
        if (cVar != null) {
            if (TextUtils.isEmpty(cVar.getRangeUpperInView())) {
                beautyProcessRing.onPairSecondProcessChanged(getProcessByIndex(pairFindComponentDataPair.second.findIndexOfValue(componentValue), pairFindComponentDataPair.second.getItems().size()));
            } else {
                beautyProcessRing.onPairSecondProcessChanged(getProcessByValue(componentValue, pairFindComponentDataPair.second.getRangeUpperInView()));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        onBindViewHolder((DiverseAdapter.DiverseViewHolder) viewHolder, i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void setAccessible(View view, int i10, boolean z4) {
        if (view == null) {
            return;
        }
        String string = view.getContext().getString(R.string.fow);
        if (i10 > 0) {
            string = view.getContext().getString(i10);
        }
        if (!z4) {
            view.setContentDescription(string);
            return;
        }
        StringBuilder sbI = H2.i(string, ", ");
        sbI.append(view.getContext().getString(R.string.eu1));
        view.setContentDescription(sbI.toString());
        if (C0628t2.f402f.d) {
            view.postDelayed(new C1.c(view, 1), 100L);
        }
    }

    public void setData(List list) {
        this.mItemList = list;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void setRotation(int i10) {
        super.setRotation(i10);
        this.mDegree = i10;
        FunctionAdapter functionAdapter = this.mFunctionAdapter;
        if (functionAdapter != null) {
            functionAdapter.setRotation(i10);
            this.mFunctionAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void setSelectedPosition(int i10) {
        this.mSelectedItem = i10;
    }

    public void setVertical(boolean z4) {
        if (z4 != this.mIsVertical) {
            this.mIsVertical = z4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void onBindViewHolder(DiverseAdapter.DiverseViewHolder diverseViewHolder, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 0) {
            diverseViewHolder.setDataToView((d) this.mItemList.get(i10), i10);
            diverseViewHolder.itemView.setOnClickListener(this.mOnClickListener);
            diverseViewHolder.itemView.setRotation(this.mDegree);
        } else if (itemViewType != 1) {
            if (itemViewType != 2) {
                return;
            }
            adjustLayoutParams(diverseViewHolder.itemView);
        } else {
            initSubRecyclerView(diverseViewHolder, i10);
            diverseViewHolder.setDataToView((d) this.mItemList.get(i10), i10);
            adjustLayoutParams(diverseViewHolder.itemView);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public DiverseAdapter<d>.DiverseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == 1 || i10 == 2) {
            return new FunctionSideViewHolder(LayoutInflater.from(this.mContext).inflate(R.layout.e7a, viewGroup, false), this);
        }
        if (i10 != 0) {
            return new StyleViewHolder(new Space(viewGroup.getContext()), this);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        return new StyleViewHolder(!this.mIsVertical ? layoutInflaterFrom.inflate(R.layout.egf, viewGroup, false) : layoutInflaterFrom.inflate(R.layout.egg, viewGroup, false), this);
    }
}
