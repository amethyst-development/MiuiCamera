package com.android.camera.features.mode.polaroid.ui;

import F1.A;
import F1.t;
import G1.n;
import M.i;
import Z.a;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.log.Log;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public class PictureFrameEditAdapter extends RecyclerView.Adapter<ViewHolder> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<n> f13201a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FragmentPolaroidFrame f13202c;

    public static class ItemPaddingDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13203a;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i10 = this.f13203a;
            if (i10 != 0) {
                rect.left = i10;
                rect.right = i10;
            }
        }
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ImageView f13204a;
        public ImageView b;
    }

    public PictureFrameEditAdapter() {
        throw null;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void e(int i10, boolean z4) {
        String str = this.f13201a.get(i10).b;
        A a10 = (A) a.d().a(A.class);
        a10.getClass();
        l.f(str, "<set-?>");
        t tVar = a10.f2547o;
        tVar.getClass();
        tVar.b = str;
        int i11 = this.b;
        this.b = i10;
        if (!z4) {
            notifyDataSetChanged();
            return;
        }
        if (i11 > -1) {
            notifyItemChanged(i11, Boolean.FALSE);
        }
        if (i10 > -1) {
            notifyItemChanged(i10, Boolean.TRUE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f13201a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        viewHolder2.f13204a.setImageResource(this.f13201a.get(i10).f2989a);
        viewHolder2.b.setVisibility(i10 == this.b ? 0 : 8);
        viewHolder2.itemView.setTag(Integer.valueOf(i10));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (this.b == iIntValue) {
            Log.d("PictureFrameEditAdapter", "disable click, same index:" + this.b, new Object[0]);
        } else {
            FragmentPolaroidFrame fragmentPolaroidFrame = this.f13202c;
            if (fragmentPolaroidFrame != null) {
                String str = FragmentPolaroidFrame.f13181h.get(iIntValue).b;
                fragmentPolaroidFrame.b.e(iIntValue, true);
                fragmentPolaroidFrame.Eg(str);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ela, viewGroup, false);
        viewInflate.setOnClickListener(this);
        i.e(viewInflate);
        ViewHolder viewHolder = new ViewHolder(viewInflate);
        viewHolder.f13204a = (ImageView) viewInflate.findViewById(R.id.frame_cover);
        viewHolder.b = (ImageView) viewInflate.findViewById(R.id.indicator_frame);
        return viewHolder;
    }
}
