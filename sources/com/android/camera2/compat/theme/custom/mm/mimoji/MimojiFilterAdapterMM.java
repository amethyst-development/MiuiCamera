package com.android.camera2.compat.theme.custom.mm.mimoji;

import Y.a;
import Y.d;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.xiaomi.mimoji.common.bean.MimojiFilterItem;
import java.util.List;
import jd.C2818c;
import r5.c;

/* JADX INFO: loaded from: classes2.dex */
public class MimojiFilterAdapterMM extends BaseImageTextAdapter<MimojiFilterItem> {
    private int mLastSelectedPosition;

    public class FilterViewViewHolder extends BaseImageTextAdapter<MimojiFilterItem>.BaseImageTextViewHolder {
        public FilterViewViewHolder(View view) {
            super(view);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: setData(Ljava/lang/Object;I)V */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public void setData(MimojiFilterItem mimojiFilterItem, int i10) {
            MimojiFilterAdapterMM.initMimojiFilterColor(mimojiFilterItem, this.itemView.getContext(), this.mItemImageView);
            int i11 = C2818c.f23072a[i10];
            c.o(this.mIndicator, mimojiFilterItem.d);
            MimojiFilterAdapterMM.this.setAccessible(this.itemView, i11, mimojiFilterItem.d);
        }
    }

    public MimojiFilterAdapterMM(Context context, List<MimojiFilterItem> list) {
        super(context, list);
        this.mLastSelectedPosition = -1;
    }

    public static void initMimojiFilterColor(MimojiFilterItem mimojiFilterItem, Context context, ImageView imageView) {
        int i10 = mimojiFilterItem.b;
        if (i10 > 0) {
            imageView.setImageResource(i10);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.clearColorFilter();
        } else {
            imageView.setImageResource(R.drawable.ic_effect_off);
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setColorFilter(a.c(d.f10231c.a(R.color.top_config_color_mm, a.f10219f.h()), true));
        }
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public int getLayoutResourceId(int i10) {
        return R.layout.ecb;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public BaseImageTextAdapter<MimojiFilterItem>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new FilterViewViewHolder(view);
    }

    public boolean setSelectState(int i10) {
        if (this.mLastSelectedPosition == i10 && isAvailablePosition(i10)) {
            return false;
        }
        int i11 = this.mLastSelectedPosition;
        if (i11 != -1) {
            ((MimojiFilterItem) this.mList.get(i11)).d = false;
            notifyItemChanged(this.mLastSelectedPosition, Boolean.FALSE);
        }
        if (isAvailablePosition(i10)) {
            ((MimojiFilterItem) this.mList.get(i10)).d = true;
            notifyItemChanged(i10, Boolean.FALSE);
            this.mLastSelectedPosition = i10;
        }
        return true;
    }
}
