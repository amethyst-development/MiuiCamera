package com.android.camera.fragment.music;

import Hd.c;
import M.i;
import Y.d;
import android.content.ContentUris;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.a;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import java.util.List;
import miuix.animation.Folme;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import s2.f;
import s2.g;
import s2.j;

/* JADX INFO: loaded from: classes2.dex */
public class MusicAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View.OnClickListener f14498a;
    public List<f> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f14499c;
    public Drawable[] d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f14500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RequestOptions f14501g;

    public MusicAdapter() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        Uri uriWithAppendedId;
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        f fVar = this.b.get(i10);
        View view = commonRecyclerViewHolder.itemView;
        Folme.useAt(view).touch().setScale(1.0f, ITouchStyle.TouchType.DOWN).handleTouchOf(view, new AnimConfig[0]);
        commonRecyclerViewHolder.itemView.setOnClickListener(this.f14498a);
        commonRecyclerViewHolder.itemView.setTag(fVar);
        float f10 = this.f14499c.getResources().getConfiguration().fontScale;
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.music_author);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine();
        String str = fVar.f28130a;
        String strTrim = str != null ? str.trim() : "";
        if (strTrim.equals("") || strTrim.equals("<unknown>")) {
            strTrim = this.f14499c.getResources().getString(R.string.fpr);
        }
        textView.setText(strTrim);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.music_title);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine();
        String str2 = fVar.b;
        String strTrim2 = str2 != null ? str2.trim() : "";
        if (strTrim2.equals("") || strTrim2.equals("<unknown>")) {
            strTrim2 = this.f14499c.getResources().getString(R.string.fqo);
        }
        textView2.setText(strTrim2);
        ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.music_thumbnail);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (fVar.f28134h != null) {
            Glide.with(this.f14499c).load(fVar.f28134h).apply((BaseRequestOptions<?>) this.f14501g).into(imageView);
        } else {
            long j10 = fVar.f28131c;
            long j11 = fVar.d;
            if (j11 > 0) {
                uriWithAppendedId = ContentUris.withAppendedId(j.f28145c, j11);
            } else {
                String[] strArr = j.f28144a;
                if (j10 > 0) {
                    uriWithAppendedId = Uri.parse("content://media/external/audio/media/" + j10 + "/albumart");
                } else {
                    uriWithAppendedId = null;
                }
            }
            Drawable drawable = this.d[(int) (Math.random() * 3.0d)];
            Glide.with(this.f14499c).load(uriWithAppendedId).apply((BaseRequestOptions<?>) this.f14501g.fallback(drawable).error(drawable)).into(imageView);
        }
        View view2 = commonRecyclerViewHolder.getView(R.id.music_cut);
        if (((int) fVar.e) / 1000 <= ((int) this.e) / 1000 || !j.e.contains(fVar.f28135i)) {
            view2.setVisibility(4);
        } else {
            i.n(view2);
            view2.setVisibility(0);
            view2.setOnClickListener(this.f14498a);
            view2.setTag(fVar);
        }
        ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.music_play);
        d.f10231c.c(imageView2, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, true);
        i.m(imageView2);
        imageView2.setTag(fVar);
        ProgressBar progressBar = (ProgressBar) commonRecyclerViewHolder.getView(R.id.music_loading);
        progressBar.setTag(fVar);
        imageView2.setOnClickListener(new g(this, imageView2, commonRecyclerViewHolder, progressBar));
        if (fVar.f28137k) {
            imageView2.setVisibility(4);
            progressBar.setVisibility(0);
        } else {
            imageView2.setVisibility(0);
            progressBar.setVisibility(4);
        }
        if (fVar.f28136j) {
            imageView2.setImageResource(R.drawable.ic_vector_recording_pause);
            imageView2.setContentDescription(this.f14499c.getString(R.string.esi));
        } else {
            imageView2.setImageResource(R.drawable.ic_vector_play);
            imageView2.setContentDescription(this.f14499c.getString(R.string.esj));
        }
        TextView textView3 = (TextView) commonRecyclerViewHolder.getView(R.id.music_duration);
        String strTrim3 = fVar.f28132f.trim();
        if (strTrim3.split(":").length < 2) {
            strTrim3 = "00 : ".concat(strTrim3);
        }
        textView3.setText(strTrim3);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        if (f10 > 1.25f) {
            layoutParams.topMargin = 0;
        } else {
            layoutParams.topMargin = this.f14499c.getResources().getDimensionPixelOffset(R.dimen.d24);
        }
        textView.setLayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(a.d(viewGroup, R.layout.eck, viewGroup, false));
    }
}
