package com.android.camera2.compat.theme.custom.mm.mimoji;

import Y.a;
import Y.d;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import java.util.List;
import r5.c;

/* JADX INFO: loaded from: classes2.dex */
public class MimojiBgAdapterMM extends BaseImageTextAdapter<MimojiBgItem> {
    private int mLastSelectedPosition;

    public class BgViewViewHolder extends BaseImageTextAdapter<MimojiBgItem>.BaseImageTextViewHolder {
        public BgViewViewHolder(@NonNull View view) {
            super(view);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: setData(Ljava/lang/Object;I)V */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public void setData(MimojiBgItem mimojiBgItem, int i10) {
            MimojiBgAdapterMM.this.initMimojiBgColor(mimojiBgItem, this.mItemImageView);
            c.o(this.mIndicator, mimojiBgItem.f19364c);
            MimojiBgAdapterMM.this.setAccessible(this.itemView, mimojiBgItem.b, mimojiBgItem.f19364c);
        }
    }

    public MimojiBgAdapterMM(Context context, List<MimojiBgItem> list) {
        super(context, list);
        this.mLastSelectedPosition = -1;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public int getLayoutResourceId(int i10) {
        return R.layout.ecb;
    }

    public void initMimojiBgColor(MimojiBgItem mimojiBgItem, ImageView imageView) {
        int i10 = mimojiBgItem.f19363a;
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
    public BaseImageTextAdapter<MimojiBgItem>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new BgViewViewHolder(view);
    }

    public boolean setSelectState(int i10) {
        if (this.mLastSelectedPosition == i10 && isAvailablePosition(i10)) {
            return false;
        }
        int i11 = this.mLastSelectedPosition;
        if (i11 != -1) {
            ((MimojiBgItem) this.mList.get(i11)).f19364c = false;
            notifyItemChanged(this.mLastSelectedPosition, Boolean.FALSE);
        }
        if (isAvailablePosition(i10)) {
            ((MimojiBgItem) this.mList.get(i10)).f19364c = true;
            notifyItemChanged(i10, Boolean.FALSE);
            this.mLastSelectedPosition = i10;
        }
        return true;
    }
}
