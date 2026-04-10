package com.android.camera.litegallery;

import A.C0644w3;
import A.H1;
import A.X3;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.log.Log;
import java.util.LinkedList;
import java.util.List;
import m3.C2949a;
import m3.o;
import m3.v;
import m3.w;
import m3.x;

/* JADX INFO: loaded from: classes2.dex */
public class GalleryAdapter extends RecyclerView.Adapter {
    public static final String e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f15483a = GalleryContainerManager.d().f15487a;
    public final FragmentActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayoutManager f15484c;
    public final o d;

    static {
        String str = b.f15543a;
        e = "LGal_".concat("GalleryAdapter");
    }

    public GalleryAdapter(FragmentActivity fragmentActivity, LinearLayoutManager linearLayoutManager, o oVar) {
        this.b = fragmentActivity;
        this.f15484c = linearLayoutManager;
        this.d = oVar;
    }

    public final a e(int i10) {
        try {
            return (a) this.f15483a.get((r1.size() - 1) - i10);
        } catch (IndexOutOfBoundsException e2) {
            Log.w(e, e2);
            return null;
        }
    }

    public final void f(RecyclerView.ViewHolder viewHolder, int i10) {
        Log.d(e, C0644w3.i("invokeOnBindViewHolder position: ", i10), new Object[0]);
        RecyclerBaseItemHolder recyclerBaseItemHolder = (RecyclerBaseItemHolder) viewHolder;
        a aVarE = e(i10);
        if (aVarE == null) {
            return;
        }
        if ((aVarE.f15537a & 4) != 4) {
            float width = aVarE.f15539f.getWidth() / aVarE.f15539f.getHeight();
            View view = viewHolder.itemView;
            if (view instanceof AutoGalleryLayout) {
                AutoGalleryLayout autoGalleryLayout = (AutoGalleryLayout) view;
                boolean z4 = aVarE.b == 7;
                autoGalleryLayout.f15439a = width;
                if (z4) {
                    if (width > 1.7777778f) {
                        autoGalleryLayout.f15439a = 1.7777778f;
                    } else if (width < 0.5625f) {
                        autoGalleryLayout.f15439a = 0.5625f;
                    }
                }
            }
        }
        recyclerBaseItemHolder.c(aVarE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f15483a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        Log.d(e, C0644w3.i("getItemViewType position: ", i10), new Object[0]);
        a aVarE = e(i10);
        if (aVarE == null) {
            return 0;
        }
        if ((aVarE.f15537a & 4) == 4) {
            return 2;
        }
        return aVarE.b() ? 0 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        Log.d(e, "onBindViewHolder position: " + i10 + ", payloads: " + list + ", payloads.size(): " + list.size(), new Object[0]);
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder, i10);
        } else {
            f(viewHolder, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        FragmentActivity fragmentActivity = this.b;
        if (i10 == 2) {
            return new RecyclerFakeItemHolder(new View(fragmentActivity));
        }
        o oVar = this.d;
        if (i10 != 1) {
            if (oVar != o.f24042a) {
                return new RecyclerImage2ItemHolder(LayoutInflater.from(fragmentActivity).inflate(w.list_image2_item_normal, viewGroup, false), fragmentActivity);
            }
            View viewInflate = LayoutInflater.from(fragmentActivity).inflate(w.list_image_item_normal, viewGroup, false);
            RecyclerImageItemHolder recyclerImageItemHolder = new RecyclerImageItemHolder(viewInflate);
            recyclerImageItemHolder.b = fragmentActivity;
            recyclerImageItemHolder.f15520f = (ImageView) viewInflate.findViewById(v.imageView);
            recyclerImageItemHolder.f15521g = (ImageView) viewInflate.findViewById(v.logo);
            viewInflate.setContentDescription(recyclerImageItemHolder.b.getString(x.gallery_title));
            return recyclerImageItemHolder;
        }
        if (oVar != o.f24042a) {
            return new RecyclerVideo2ItemHolder(LayoutInflater.from(fragmentActivity).inflate(w.list_video2_item_normal, viewGroup, false), fragmentActivity);
        }
        View viewInflate2 = LayoutInflater.from(fragmentActivity).inflate(w.list_video_item_normal, viewGroup, false);
        RecyclerVideoItemHolder recyclerVideoItemHolder = new RecyclerVideoItemHolder(viewInflate2);
        recyclerVideoItemHolder.b = fragmentActivity;
        SurfaceView surfaceView = (SurfaceView) viewInflate2.findViewById(v.playerView);
        recyclerVideoItemHolder.f15532f = surfaceView;
        Button button = (Button) viewInflate2.findViewById(v.playerButton);
        ImageView imageView = (ImageView) viewInflate2.findViewById(v.cover);
        recyclerVideoItemHolder.f15533g = imageView;
        recyclerVideoItemHolder.f15534h = (ImageView) viewInflate2.findViewById(v.logo);
        button.setOnTouchListener(recyclerVideoItemHolder);
        button.setAccessibilityDelegate(RecyclerBaseItemHolder.e);
        C2949a c2949a = new C2949a();
        c2949a.f24026g = new Handler(Looper.getMainLooper());
        c2949a.f24029j = new X3(c2949a, 25);
        c2949a.f24024c = fragmentActivity;
        c2949a.d = surfaceView;
        c2949a.e = button;
        c2949a.f24025f = imageView;
        recyclerVideoItemHolder.f15535i = c2949a;
        viewInflate2.setContentDescription(recyclerVideoItemHolder.b.getString(x.gallery_title));
        return recyclerVideoItemHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        Log.d(e, "onViewRecycled holder: " + viewHolder, new Object[0]);
        ((RecyclerBaseItemHolder) viewHolder).e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        Log.d(e, C0644w3.i("onBindViewHolder position: ", i10), new Object[0]);
        f(viewHolder, i10);
        viewHolder.itemView.post(new H1(this, 20));
    }
}
