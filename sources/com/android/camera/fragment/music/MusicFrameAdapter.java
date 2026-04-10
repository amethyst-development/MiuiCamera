package com.android.camera.fragment.music;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import s2.C3302a;

/* JADX INFO: loaded from: classes2.dex */
public class MusicFrameAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f14502a;
    public C3302a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14503c;
    public int d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14508j;

    public class AudioFrameHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f14509a;
    }

    public class EmptyHolder extends RecyclerView.ViewHolder {
    }

    public static class a extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14510a;
        public Drawable b;

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            Drawable drawable = this.b;
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }

        @Override // android.view.View
        public final void onMeasure(int i10, int i11) {
            setMeasuredDimension(this.f14510a, View.getDefaultSize(getSuggestedMinimumHeight(), i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d + 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return (i10 == 0 || i10 == this.d + 1) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                viewHolder.itemView.getLayoutParams().width = this.f14505g;
                return;
            }
            return;
        }
        AudioFrameHolder audioFrameHolder = (AudioFrameHolder) viewHolder;
        int i11 = this.d;
        audioFrameHolder.f14509a.f14510a = i10 == i11 ? this.f14506h : this.f14503c;
        if (this.e > 1.0f || i10 != i11) {
            return;
        }
        int dimensionPixelSize = this.f14506h - (this.f14502a.getResources().getDimensionPixelSize(R.dimen.d29) * 2);
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = 0;
        }
        audioFrameHolder.f14509a.f14510a = dimensionPixelSize;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 1) {
            View view = new View(viewGroup.getContext());
            view.setLayoutParams(new ViewGroup.LayoutParams(this.f14505g, -1));
            return new EmptyHolder(view);
        }
        AudioFrameHolder audioFrameHolder = new AudioFrameHolder(new a(viewGroup.getContext()));
        a aVar = (a) audioFrameHolder.itemView;
        audioFrameHolder.f14509a = aVar;
        Drawable drawable = viewGroup.getContext().getResources().getDrawable(R.drawable.live_music_frame);
        aVar.b = drawable;
        drawable.setBounds(0, 0, aVar.getResources().getDimensionPixelSize(R.dimen.d27), aVar.b.getIntrinsicHeight());
        return audioFrameHolder;
    }
}
