package com.android.camera.fragment.clone;

import A.C0628t2;
import W1.b;
import W1.l;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import v5.InterfaceC3486b;

/* JADX INFO: loaded from: classes2.dex */
public class VideoRecyclerViewAdapter extends RecyclerView.Adapter<VideoViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<W1.b> f13916a;
    public final FragmentActivity b;

    public VideoRecyclerViewAdapter(InterfaceC3486b interfaceC3486b, FragmentActivity fragmentActivity, List list) {
        this.b = fragmentActivity;
        this.f13916a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f13916a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) viewHolder;
        W1.b bVar = this.f13916a.get(i10);
        bVar.b(i10, videoViewHolder);
        videoViewHolder.itemView.setContentDescription(bVar.a());
        if (C0628t2.f402f.d) {
            videoViewHolder.itemView.setOnClickListener(new l(0));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        List<W1.b> list = this.f13916a;
        W1.b bVar = list.get(i10);
        View viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.e9t, viewGroup, false);
        int i11 = this.b.getResources().getDisplayMetrics().widthPixels;
        boolean z4 = list.size() == 1;
        bVar.getClass();
        VideoViewHolderMM videoViewHolderMM = new VideoViewHolderMM(viewD);
        if (z4) {
            View view = videoViewHolderMM.f13923j;
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
            View view2 = videoViewHolderMM.f13924k;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            if (C3294f.f28108n) {
                marginLayoutParams.width = -1;
                marginLayoutParams.rightMargin = C3290b.E();
                layoutParams.rightToRight = 0;
            } else {
                marginLayoutParams.height = -1;
                marginLayoutParams.bottomMargin = C3290b.E();
                layoutParams.bottomToBottom = 0;
            }
            view2.setLayoutParams(marginLayoutParams);
            view.setLayoutParams(layoutParams);
        }
        viewD.setTag(videoViewHolderMM);
        VideoPlayerView videoPlayerView = videoViewHolderMM.f13917a.get();
        WeakReference weakReference = new WeakReference(videoViewHolderMM);
        if (videoPlayerView != null) {
            b.a aVar = new b.a(weakReference);
            synchronized (videoPlayerView.f17202u) {
                videoPlayerView.f17202u.add(aVar);
            }
        }
        return (VideoViewHolder) viewD.getTag();
    }
}
