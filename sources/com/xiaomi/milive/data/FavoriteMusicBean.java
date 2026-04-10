package com.xiaomi.milive.data;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class FavoriteMusicBean {
    private List<MusicItem> favoriteList = new ArrayList();

    public List<MusicItem> getFavoriteList() {
        return this.favoriteList;
    }

    public void setFavoriteList(List<MusicItem> list) {
        this.favoriteList = list;
    }
}
