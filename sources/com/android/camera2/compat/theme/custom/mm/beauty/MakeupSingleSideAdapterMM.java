package com.android.camera2.compat.theme.custom.mm.beauty;

import M.i;
import V3.InterfaceC1092r0;
import Xb.I;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.j;
import com.android.camera.data.data.w;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera2.compat.theme.MiThemeCompat;
import java.util.List;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class MakeupSingleSideAdapterMM extends MakeupSingleCheckAdapter {
    public static final int AI_BEAUTY_POS = 1;
    public static final int NONE_BEAUTY_POS = 0;
    public static final String TAG = "MakeupSingleSideAdapterMM";
    private List<w> mItems;

    public static class FunctionItemPadding extends RecyclerView.ItemDecoration {
        protected int degree;
        protected boolean mIsRTL;
        protected int marginStart;
        protected int padding;

        public FunctionItemPadding(Context context, int i10) {
            this.mIsRTL = false;
            if (context != null) {
                this.padding = context.getResources().getDimensionPixelSize(R.dimen.bbu);
                if (MakeupSingleCheckAdapter.mIsVertical) {
                    this.padding = 0;
                    i10 = 0;
                }
                if (MakeupSingleCheckAdapter.mIsLaptop) {
                    this.padding = context.getResources().getDimensionPixelSize(R.dimen.ddi);
                }
                if (MakeupSingleCheckAdapter.mIsGallery) {
                    this.padding = context.getResources().getDimensionPixelSize(R.dimen.ddi);
                }
                this.mIsRTL = I.b(context);
            }
            this.marginStart = i10;
        }

        public void functionItemOutRectLaptopPosition(Rect rect, int i10, int i11, int i12, boolean z4) {
            if (z4) {
                int i13 = i11 / 2;
                rect.set(i13, 0, i13, 0);
            } else {
                if (i10 != 0) {
                    i12 = i11 / 2;
                }
                rect.set(i12, 0, i11 / 2, 0);
            }
        }

        public void functionItemOutRectPosition(Rect rect, int i10, int i11, int i12, boolean z4) {
            if (!z4) {
                if (MakeupSingleCheckAdapter.mIsGallery && C3294f.f28108n) {
                    rect.set(i10 == 0 ? 0 : i11 / 2, 0, i11 / 2, 0);
                    return;
                } else {
                    int i13 = i11 / 2;
                    rect.set(i13, 0, i13, 0);
                    return;
                }
            }
            if (!MakeupSingleCheckAdapter.mIsGallery || !C3294f.f28108n) {
                int i14 = i11 / 2;
                if (i10 != 0) {
                    i11 = i14;
                }
                rect.set(i14, 0, i11, 0);
                return;
            }
            int i15 = i10 == 1 ? 0 : i11 / 2;
            int i16 = i11 / 2;
            if (i10 == 0) {
                i16 += i12;
            }
            rect.set(i15, 0, i16, 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            functionItemOutRectPosition(rect, childAdapterPosition, this.padding, this.marginStart, this.mIsRTL);
            if (MakeupSingleCheckAdapter.mIsLaptop) {
                functionItemOutRectLaptopPosition(rect, childAdapterPosition, this.padding, this.marginStart, this.mIsRTL);
            }
        }

        public int getPadding() {
            return this.padding;
        }

        public void setDegree(int i10) {
            this.degree = i10;
        }
    }

    public class SingleCheckViewHolderSide extends MakeupSingleCheckAdapter.SingleCheckViewHolder {
        public SingleCheckViewHolderSide(View view, MakeupSingleCheckAdapter makeupSingleCheckAdapter) {
            super(view, makeupSingleCheckAdapter);
        }

        @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.SingleCheckViewHolder
        public boolean isSelected(int i10) {
            if (i10 == 0 && j.N()) {
                return true;
            }
            return i10 == 1 && j.A();
        }

        @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter.SingleCheckViewHolder
        public void setDataToView(w wVar, int i10) {
            super.setDataToView(wVar, i10);
            MiThemeCompat.getImpl().getOperationPopUpNewStyle().setDataView(MakeupSingleSideAdapterMM.this.mContext, wVar, i10, this, ("NONE".equals(wVar.f12825c) && j.N()) || ("AI_BEAUTY".equals(wVar.f12825c) && j.A()), true);
            InterfaceC1092r0.a().c7(wVar.f12825c, this.mBeautyProcessRing);
        }
    }

    public MakeupSingleSideAdapterMM(Context context, List<w> list, int i10, int i11) {
        super(context, list, i10, i11);
        this.mItems = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // com.android.camera.fragment.beauty.MakeupSingleCheckAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(MakeupSingleCheckAdapter.SingleCheckViewHolder singleCheckViewHolder, int i10) {
        super.onBindViewHolder(singleCheckViewHolder, i10);
        bindNormalView(singleCheckViewHolder, i10);
        if (TextUtils.equals(this.mItems.get(i10).f12826f, "pref_beautify_empty")) {
            return;
        }
        i.m(singleCheckViewHolder.itemView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public MakeupSingleCheckAdapter.SingleCheckViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        return new SingleCheckViewHolderSide((C3290b.U() || C3290b.Y()) ? layoutInflaterFrom.inflate(R.layout.egg, viewGroup, false) : layoutInflaterFrom.inflate(R.layout.egf, viewGroup, false), this);
    }
}
