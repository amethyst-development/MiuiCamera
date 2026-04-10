package com.android.camera2.compat.theme.custom.mm.manually.adapter;

import M.i;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.custom.mm.beauty.BeautyProcessRing;
import com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import g6.C2634a;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FunctionAdapter extends DiverseAdapter<d> {
    protected int mCurrentMode;
    private int mDegree;
    protected View.OnClickListener mOnClickListener;

    public class FunctionViewHolder extends DiverseAdapter<d>.DiverseViewHolder {
        public ColorImageView mBase;
        public TextView mText;

        public FunctionViewHolder(View view, DiverseAdapter diverseAdapter) {
            super(view, diverseAdapter);
            TextView textView = (TextView) view.findViewById(R.id.makeup_item_name);
            this.mText = textView;
            C2634a.g(textView);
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
            super.setDataToView(dVar, i10);
            String str = dVar.f12804p;
            int i11 = dVar.f12799k;
            if (i11 != -1) {
                this.mText.setText(i11);
            } else {
                this.mText.setText("");
            }
            this.mBase.setImageResource(dVar.f12793c);
            FunctionAdapter.this.setAccessible(((DiverseAdapter.DiverseViewHolder) this).itemView, dVar.f12799k, str.equals(dVar.f12804p));
            BeautyProcessRing beautyProcessRing = (BeautyProcessRing) ((DiverseAdapter.DiverseViewHolder) this).itemView.findViewById(R.id.makeup_process);
            beautyProcessRing.onProcessChanged((int) ((Integer.valueOf(str).intValue() / 100.0f) * 100.0f));
            if (dVar.f12804p == SessionDescription.SUPPORTED_SDP_VERSION) {
                beautyProcessRing.setTag(Integer.valueOf(BeautyProcessRing.NONE));
            } else {
                beautyProcessRing.setTag(Integer.valueOf(BeautyProcessRing.NORMAL));
            }
        }
    }

    public FunctionAdapter(Context context, List<d> list, int i10, View.OnClickListener onClickListener) {
        super(context, list);
        this.mCurrentMode = i10;
        this.mOnClickListener = onClickListener;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<E> list = this.mItemList;
        if (list == 0) {
            return 0;
        }
        return list.size();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void initSubRecyclerView(DiverseAdapter<d>.DiverseViewHolder diverseViewHolder, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        ((DiverseAdapter.DiverseViewHolder) viewHolder).setDataToView((d) this.mItemList.get(i10), i10);
        viewHolder.itemView.setRotation(this.mDegree);
        viewHolder.itemView.setOnClickListener(this.mOnClickListener);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter
    public void setRotation(int i10) {
        super.setRotation(i10);
        this.mDegree = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.adapter.DiverseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public DiverseAdapter<d>.DiverseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        return new FunctionViewHolder(!C3290b.U() ? layoutInflaterFrom.inflate(R.layout.egf, viewGroup, false) : layoutInflaterFrom.inflate(R.layout.egg, viewGroup, false), this);
    }
}
