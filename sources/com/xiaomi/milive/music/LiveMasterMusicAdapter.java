package com.xiaomi.milive.music;

import A.b4;
import M.i;
import Oc.a;
import Qc.e;
import Qc.w;
import Ti.b;
import Y.d;
import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.log.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.xiaomi.milive.data.FavoriteMusicBean;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.LiveMasterMusicAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import miuix.animation.Folme;
import s0.C3290b;
import s2.j;

/* JADX INFO: loaded from: classes6.dex */
public class LiveMasterMusicAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<MusicItem> f19240a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f19241c;
    public RequestOptions d;

    public LiveMasterMusicAdapter() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f19240a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i10) {
        List<MusicItem> favoriteList;
        Uri uriWithAppendedId;
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        final MusicItem musicItem = this.f19240a.get(i10);
        final View view = commonRecyclerViewHolder.getView(R.id.music_cut);
        final View view2 = commonRecyclerViewHolder.getView(R.id.music_layout);
        final ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.music_favorite);
        ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.music_item_selected_indicator);
        TextView textView = (TextView) commonRecyclerViewHolder.getView(R.id.music_title);
        ImageView imageView3 = (ImageView) commonRecyclerViewHolder.getView(R.id.music_thumbnail);
        ImageView imageView4 = (ImageView) commonRecyclerViewHolder.getView(R.id.music_play);
        TextView textView2 = (TextView) commonRecyclerViewHolder.getView(R.id.music_duration);
        final View view3 = commonRecyclerViewHolder.getView(R.id.music_cover_layout);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        if (C3290b.U()) {
            layoutParams.rightMargin = this.b.getResources().getDimensionPixelOffset(R.dimen.c2p);
        } else {
            layoutParams.rightMargin = this.b.getResources().getDimensionPixelOffset(R.dimen.c2o);
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: Qc.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                this.f8073a.f19241c.a(i10, view2);
            }
        });
        view.setOnClickListener(new View.OnClickListener() { // from class: Qc.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                this.f8075a.f19241c.a(i10, view);
            }
        });
        view3.setOnClickListener(new View.OnClickListener() { // from class: Qc.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                this.f8077a.f19241c.a(i10, view3);
            }
        });
        if (w.f8085g == null) {
            w.b();
        }
        FavoriteMusicBean favoriteMusicBean = w.f8085g;
        if (favoriteMusicBean != null) {
            favoriteList = favoriteMusicBean.getFavoriteList();
        } else {
            FavoriteMusicBean favoriteMusicBean2 = new FavoriteMusicBean();
            w.f8085g = favoriteMusicBean2;
            favoriteList = favoriteMusicBean2.getFavoriteList();
        }
        final List<MusicItem> list = favoriteList;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: Qc.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                LiveMasterMusicAdapter liveMasterMusicAdapter = this.f8079a;
                liveMasterMusicAdapter.getClass();
                List list2 = list;
                MusicItem musicItem2 = musicItem;
                boolean zContains = list2.contains(musicItem2);
                ImageView imageView5 = imageView;
                if (zContains) {
                    list2.remove(musicItem2);
                    imageView5.setImageResource(R.drawable.ic_live_music_favorite);
                    b4.c(liveMasterMusicAdapter.b, R.string.fpt, false);
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_milive_music";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c("like_quit_music", "attr_feature_name");
                    iVar.d();
                } else {
                    list2.add(0, musicItem2);
                    imageView5.setImageResource(R.drawable.ic_live_my_favorite_music);
                }
                liveMasterMusicAdapter.f19241c.a(i10, imageView5);
            }
        });
        i.n(view2);
        imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (musicItem.getThumbnailPath() != null) {
            Glide.with(this.b).load(musicItem.getThumbnailPath()).apply((BaseRequestOptions<?>) this.d).into(imageView3);
        } else if (musicItem.getIconUrl() != null) {
            Glide.with(this.b).load(musicItem.getIconUrl()).apply((BaseRequestOptions<?>) this.d).into(imageView3);
        } else {
            long musicId = musicItem.getMusicId();
            long albumId = musicItem.getAlbumId();
            if (albumId > 0) {
                uriWithAppendedId = ContentUris.withAppendedId(w.e, albumId);
            } else if (musicId > 0) {
                uriWithAppendedId = Uri.parse("content://media/external/audio/media/" + musicId + "/albumart");
            } else {
                uriWithAppendedId = null;
            }
            Glide.with(this.b).load(uriWithAppendedId).placeholder(musicItem.getThumbnailRes()).skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.RESOURCE).into(imageView3);
        }
        String strTrim = musicItem.getName() != null ? musicItem.getName().trim() : "";
        if (strTrim.equals("") || strTrim.equals("<unknown>")) {
            strTrim = this.b.getResources().getString(R.string.fqo);
        }
        String codeName = musicItem.getCodeName();
        if (TextUtils.isEmpty(codeName)) {
            textView.setText(strTrim);
        } else {
            textView.setText(a.a(codeName));
        }
        if (j.e.contains(musicItem.getFormat())) {
            i.n(view);
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
        textView2.setText(b.e(musicItem.getDuration()));
        if (list.contains(musicItem)) {
            musicItem.setState(7);
            imageView.setImageResource(R.drawable.ic_live_my_favorite_music);
        } else {
            imageView.setImageResource(R.drawable.ic_live_music_favorite);
        }
        MusicItem musicItemA = w.a();
        boolean z4 = true;
        d.f10231c.c(imageView4, R.drawable.bg_thumbnail_background_full, R.color.fullscreen_prime, true);
        MusicItem musicItem2 = w.f8083c;
        int playState = musicItem.equals(musicItem2) ? musicItem2.getPlayState() : musicItem.equals(musicItemA) ? musicItemA.getPlayState() : musicItem.getPlayState();
        if (musicItem.equals(musicItemA) && playState == 1) {
            imageView4.setImageResource(R.drawable.ic_vector_recording_pause);
            imageView4.setContentDescription(this.b.getString(R.string.esi));
        } else {
            imageView4.setImageResource(R.drawable.ic_vector_play);
            imageView4.setContentDescription(this.b.getString(R.string.esj));
            if (playState == 1) {
                playState = 0;
            }
            musicItem.setPlayState(playState);
        }
        if (musicItem.getCurrentState() != 7 && musicItem.getCurrentState() != 5) {
            z4 = false;
        }
        imageView4.setVisibility(z4 ? 0 : 8);
        if (musicItem.equals(musicItemA) && z4) {
            imageView.setVisibility(0);
            view.setVisibility(0);
            imageView2.setVisibility(0);
        } else {
            imageView4.setImageResource(R.drawable.ic_vector_play);
            imageView4.setContentDescription(this.b.getString(R.string.esj));
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
            view.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) commonRecyclerViewHolder.getView(R.id.music_gallery_item_state);
        ProgressBar progressBar = (ProgressBar) commonRecyclerViewHolder.getView(R.id.music_gallery_item_loading);
        lottieAnimationView.cancelAnimation();
        Folme.clean(lottieAnimationView);
        int currentState = musicItem.getCurrentState();
        if (currentState == 0) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setImageResource(R.drawable.ic_vector_download);
            progressBar.setVisibility(8);
            return;
        }
        if (currentState == 2) {
            lottieAnimationView.setVisibility(8);
            progressBar.setVisibility(0);
            return;
        }
        if (currentState == 7) {
            progressBar.setVisibility(8);
            lottieAnimationView.setVisibility(8);
            return;
        }
        if (currentState == 4) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setImageResource(R.drawable.ic_vector_download);
            progressBar.setVisibility(8);
            b4.c(this.b, R.string.fqc, false);
            return;
        }
        if (currentState != 5) {
            Log.e("LiveMasterMusicAdapter", "unknown state", new Object[0]);
            return;
        }
        progressBar.setVisibility(8);
        lottieAnimationView.setVisibility(8);
        if (musicItem.isCloudItem()) {
            musicItem.setState(7);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new CommonRecyclerViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.eb7, viewGroup, false));
    }
}
