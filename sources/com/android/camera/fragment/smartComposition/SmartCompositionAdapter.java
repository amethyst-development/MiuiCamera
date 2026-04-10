package com.android.camera.fragment.smartComposition;

import A.P;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.bumptech.glide.Glide;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SmartCompositionAdapter extends BaseImageTextAdapter<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f14614a;

    public class a extends BaseImageTextAdapter<d>.BaseImageTextViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f14615a;

        public a(View view) {
            super(view);
            this.f14615a = (ImageView) view.findViewById(R.id.ic_image_view);
        }

        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder, android.view.View.OnClickListener
        public final void onClick(View view) {
            super.onClick(view);
            if (view.getTag() == null || !(view.getTag() instanceof d)) {
                return;
            }
            d dVar = (d) view.getTag();
            SmartCompositionAdapter.this.setAccessible(this.itemView, dVar.f12810v, true);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int] */
        @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.BaseImageTextViewHolder
        public final void setData(d dVar, int i10) {
            d dVar2 = dVar;
            View view = this.itemView;
            String str = dVar2.f12810v;
            SmartCompositionAdapter smartCompositionAdapter = SmartCompositionAdapter.this;
            smartCompositionAdapter.setAccessible(view, str, i10 == ((BaseImageTextAdapter) smartCompositionAdapter).mSelectedIndex);
            ImageView imageView = this.f14615a;
            imageView.setImageResource(0);
            imageView.setVisibility(8);
            if ("off".equals(dVar2.f12804p)) {
                this.mItemImageView.setImageResource(R.drawable.ic_effect_off);
                return;
            }
            if (!"ai".equals(dVar2.f12804p)) {
                Glide.with(((BaseImageTextAdapter) smartCompositionAdapter).mContext).load(SmartCompositionAdapter.f14614a + dVar2.f12812x).dontAnimate().into(this.mItemImageView);
                return;
            }
            imageView.setImageResource(dVar2.f12793c);
            imageView.setVisibility(0);
            Glide.with(((BaseImageTextAdapter) smartCompositionAdapter).mContext).load(SmartCompositionAdapter.f14614a + dVar2.f12812x).dontAnimate().into(this.mItemImageView);
        }
    }

    static {
        StringBuilder sb2 = new StringBuilder("file://");
        String str = File.separator;
        f14614a = P.f(sb2, str, "android_asset", str);
    }

    public SmartCompositionAdapter() {
        throw null;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<T> list = this.mList;
        if (list == 0) {
            return 0;
        }
        return list.size();
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final int getLayoutResourceId(int i10) {
        return R.layout.emd;
    }

    public final void l() {
        Glide.get(this.mContext).clearMemory();
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter
    public final BaseImageTextAdapter<d>.BaseImageTextViewHolder onCreateBaseRecyclerViewHolder(@NonNull View view, int i10) {
        return new a(view);
    }
}
