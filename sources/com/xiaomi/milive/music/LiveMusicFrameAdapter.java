package com.xiaomi.milive.music;

import Qc.b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class LiveMusicFrameAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentLiveMasterMusicCut.a f19242a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19243c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f19246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f19247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double[] f19249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f19250l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19251m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19252n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19253o;

    public class AudioFrameHolder extends RecyclerView.ViewHolder {
    }

    public static class EmptyHolder extends RecyclerView.ViewHolder {
    }

    public LiveMusicFrameAdapter(Context context, FragmentLiveMasterMusicCut.a aVar) {
        this.f19242a = aVar;
        this.b = context.getResources().getDimensionPixelSize(R.dimen.c2w);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.c3_);
        this.f19243c = dimensionPixelOffset;
        this.d = C3294f.f28101g - (dimensionPixelOffset * 2);
        this.e = context.getResources().getDimensionPixelOffset(R.dimen.c2x);
        this.f19244f = context.getResources().getDimensionPixelOffset(R.dimen.c39);
        this.f19245g = context.getResources().getDimensionPixelOffset(R.dimen.c38);
    }

    public final void e(long j10, long j11) {
        float f10 = (j10 * 1.0f) / j11;
        int i10 = this.d;
        this.f19250l = i10 * f10;
        float fMax = Math.max(f10, 1.0f);
        this.f19247i = fMax;
        this.f19248j = (int) (i10 * fMax);
        this.f19253o = Integer.min(((int) ((this.f19252n ? i10 : Math.min(i10, this.f19250l)) / (this.f19244f + this.f19245g))) + 1, this.f19249k.length);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void f(boolean z4) {
        this.f19252n = z4;
        if (z4) {
            float f10 = this.d + this.f19243c;
            float f11 = this.f19250l;
            int i10 = (int) (f10 / f11);
            if (f10 % f11 != 0.0f) {
                i10++;
            }
            this.f19251m = i10;
        } else {
            this.f19251m = 1;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10 != 1 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        boolean z4 = i10 != 1;
        if (z4) {
            if (z4) {
                viewHolder.itemView.getLayoutParams().width = this.f19243c;
            }
        } else {
            b bVar = this.f19246h;
            bVar.e = this.f19250l;
            bVar.f8053j = this.d;
            bVar.setLoopNum(this.f19251m);
            this.f19246h.setAudioFrameData(this.f19249k);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        int i11 = this.f19243c;
        if (i10 == 1) {
            View view = new View(viewGroup.getContext());
            view.setLayoutParams(new ViewGroup.LayoutParams(i11, -1));
            return new EmptyHolder(view);
        }
        b bVar = new b(viewGroup.getContext());
        bVar.setLayoutParams(new ViewGroup.LayoutParams(i11, -1));
        AudioFrameHolder audioFrameHolder = new AudioFrameHolder(bVar);
        this.f19246h = (b) audioFrameHolder.itemView;
        return audioFrameHolder;
    }
}
