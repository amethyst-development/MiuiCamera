package com.android.camera2.compat.theme.custom.cv.cvlens;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import b0.C1296f;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.d;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import j6.C2797b;

/* JADX INFO: loaded from: classes2.dex */
public class CvLensAdapter extends BaseImageTextAdapter<d> {
    private static final int ITEM_TYPE_NONE = 1;
    private static final int ITEM_TYPE_NOT_EMPTY = 2;
    private boolean isClickEnable;

    public class CvLensHolder extends BaseImageTextAdapter<d>.BaseImageTextViewHolder {
        public CvLensHolder(View view) {
            super(view);
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public boolean isItemEnable() {
            return CvLensAdapter.this.isClickEnable;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: setData(Ljava/lang/Object;I)V */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public void setData(d dVar, int i10) {
            CvLensAdapter cvLensAdapter = CvLensAdapter.this;
            cvLensAdapter.setAccessible(this.itemView, dVar.f12799k, i10 == ((BaseImageTextAdapter) cvLensAdapter).mSelectedIndex);
            this.mItemImageView.setImageResource(dVar.f12793c);
            this.mItemImageView.setVisibility(0);
            if (dVar.f12799k == -1) {
                this.mNameTextView.setText("");
            } else if (C2797b.d("bo")) {
                this.mNameTextView.setCustomText(this.itemView.getResources().getString(dVar.f12799k));
            } else {
                this.mNameTextView.setText(this.itemView.getResources().getString(dVar.f12799k));
            }
        }
    }

    public static class CvLensItemPadding extends BaseImageTextAdapter.ImageTextItemPadding {
        @JacocoForceIgnore
        public CvLensItemPadding(Context context) {
            super(context);
            this.paddingStart = context.getResources().getDimensionPixelSize(R.dimen.dd8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CvLensAdapter(Context context, c cVar) {
        super(context, cVar.getItems());
        this.isClickEnable = true;
    }

    public BaseImageTextAdapter.ImageTextItemPadding getItemPadding(Context context) {
        return new CvLensItemPadding(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i10) {
        return ((d) this.mList.get(i10)).f12804p.equals("1000") ? 1 : 2;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public int getLayoutResourceId(int i10) {
        return i10 == 1 ? R.layout.egh : R.layout.e_s;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public BaseImageTextAdapter<d>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new CvLensHolder(view);
    }

    public void setClickEnable(boolean z4) {
        this.isClickEnable = z4;
    }

    public CvLensAdapter(Context context, C1296f c1296f, int i10) {
        super(context, c1296f.getItems(), c1296f.h(i10));
        this.isClickEnable = true;
    }
}
