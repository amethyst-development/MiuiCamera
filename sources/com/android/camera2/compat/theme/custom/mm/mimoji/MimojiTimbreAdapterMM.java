package com.android.camera2.compat.theme.custom.mm.mimoji;

import Y.a;
import Y.d;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.xiaomi.mimoji.common.bean.MimojiTimbreItem;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MimojiTimbreAdapterMM extends BaseImageTextAdapter<MimojiTimbreItem> {
    private int mLastSelectedPosition;

    public class TimbreViewViewHolder extends BaseImageTextAdapter<MimojiTimbreItem>.BaseImageTextViewHolder {
        private ProgressBar mProgressTimbreView;

        public TimbreViewViewHolder(@NonNull View view) {
            super(view);
            this.mProgressTimbreView = (ProgressBar) view.findViewById(R.id.mimoji_timbre_progress);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: setData(Ljava/lang/Object;I)V */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public void setData(MimojiTimbreItem mimojiTimbreItem, int i10) {
            MimojiTimbreAdapterMM.this.initMimojiTimbreColor(mimojiTimbreItem, this.mItemImageView);
            ProgressBar progressBar = this.mProgressTimbreView;
            boolean z4 = mimojiTimbreItem.d;
            progressBar.setVisibility(8);
            MimojiTimbreAdapterMM.this.setAccessible(this.itemView, mimojiTimbreItem.f19369c, mimojiTimbreItem.d);
        }
    }

    public MimojiTimbreAdapterMM(Context context, List<MimojiTimbreItem> list, int i10) {
        super(context, list, i10);
        this.mLastSelectedPosition = -1;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public int getLayoutResourceId(int i10) {
        return R.layout.ecd;
    }

    public void hideProgress() {
        int i10 = this.mLastSelectedPosition;
        if (i10 >= 0) {
            ((MimojiTimbreItem) this.mList.get(i10)).getClass();
        }
    }

    public void initMimojiTimbreColor(MimojiTimbreItem mimojiTimbreItem, ImageView imageView) {
        int i10 = mimojiTimbreItem.b;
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
    public BaseImageTextAdapter<MimojiTimbreItem>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new TimbreViewViewHolder(view);
    }

    public boolean setSelectState(int i10) {
        if (this.mLastSelectedPosition == i10 && isAvailablePosition(i10)) {
            return false;
        }
        int i11 = this.mLastSelectedPosition;
        if (i11 != -1) {
            ((MimojiTimbreItem) this.mList.get(i11)).d = false;
            notifyItemChanged(this.mLastSelectedPosition, Boolean.FALSE);
        }
        if (isAvailablePosition(i10)) {
            ((MimojiTimbreItem) this.mList.get(i10)).d = true;
            notifyItemChanged(i10, Boolean.FALSE);
            this.mLastSelectedPosition = i10;
        }
        return true;
    }
}
