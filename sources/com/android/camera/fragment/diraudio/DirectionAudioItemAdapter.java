package com.android.camera.fragment.diraudio;

import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.data.data.d;
import com.android.camera.data.data.v;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import j6.C2797b;

/* JADX INFO: loaded from: classes2.dex */
public class DirectionAudioItemAdapter extends BaseImageTextAdapter<d> {

    public class DirectionAudioItemHolder extends BaseImageTextAdapter<d>.BaseImageTextViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f14044a;

        public DirectionAudioItemHolder(View view) {
            super(view);
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final boolean isItemEnable() {
            return this.f14044a;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int] */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final void setData(d dVar, int i10) {
            d dVar2 = dVar;
            this.mItemImageView.setImageResource(dVar2.f12793c);
            if (C2797b.d("bo")) {
                this.mNameTextView.setCustomText(this.itemView.getResources().getString(dVar2.f12799k));
            } else {
                this.mNameTextView.setText(this.itemView.getResources().getString(dVar2.f12799k));
            }
            View view = this.itemView;
            int i11 = dVar2.f12799k;
            DirectionAudioItemAdapter directionAudioItemAdapter = DirectionAudioItemAdapter.this;
            directionAudioItemAdapter.setAccessible(view, i11, i10 == ((BaseImageTextAdapter) directionAudioItemAdapter).mSelectedIndex);
            boolean z4 = i10 == 0 || !v.A();
            this.f14044a = z4;
            this.mItemImageView.setAlpha(z4 ? 1.0f : 0.4f);
            this.mNameTextView.setAlpha(this.f14044a ? 1.0f : 0.4f);
        }
    }

    public DirectionAudioItemAdapter() {
        throw null;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final BaseImageTextAdapter<d>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new DirectionAudioItemHolder(view);
    }
}
