package com.android.camera.fragment.beauty;

import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import j6.C2797b;

/* JADX INFO: loaded from: classes2.dex */
public class TemplateMakeupsAdapter extends BaseImageTextAdapter<com.android.camera.data.data.w> {

    public class a extends BaseImageTextAdapter<com.android.camera.data.data.w>.BaseImageTextViewHolder {
        public a(View view) {
            super(view);
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final boolean isItemEnable() {
            return this.itemView.getTag() instanceof com.android.camera.data.data.w ? !((com.android.camera.data.data.w) this.itemView.getTag()).f12827g : super.isItemEnable();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int] */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final void setData(com.android.camera.data.data.w wVar, int i10) {
            com.android.camera.data.data.w wVar2 = wVar;
            TemplateMakeupsAdapter templateMakeupsAdapter = TemplateMakeupsAdapter.this;
            templateMakeupsAdapter.setAccessible(this.itemView, wVar2.b, i10 == templateMakeupsAdapter.mSelectedIndex);
            this.mItemImageView.setImageResource(wVar2.f12824a);
            if (C2797b.d("bo")) {
                this.mNameTextView.setCustomText(this.itemView.getResources().getString(wVar2.b));
            } else {
                this.mNameTextView.setText(this.itemView.getResources().getString(wVar2.b));
            }
            if (wVar2.f12825c.equals(SessionDescription.SUPPORTED_SDP_VERSION) || wVar2.f12825c.equals("pref_beautify_makeups_none")) {
                this.mItemImageView.setColorFilter(Y.a.c(Y.d.f10231c.a(R.color.top_config_color_mm, Y.a.f10219f.h()), true));
            } else {
                this.mItemImageView.clearColorFilter();
            }
            if (wVar2.f12827g) {
                this.mIndicator.setAlpha(0.5f);
                this.mItemImageView.setAlpha(0.5f);
                this.mNameTextView.setAlpha(0.5f);
            } else if (this.mItemImageView.getAlpha() < 1.0f) {
                this.mIndicator.setAlpha(1.0f);
                this.mItemImageView.setAlpha(1.0f);
                this.mNameTextView.setAlpha(1.0f);
            }
        }
    }

    public TemplateMakeupsAdapter() {
        throw null;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final BaseImageTextAdapter<com.android.camera.data.data.w>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new a(view);
    }
}
