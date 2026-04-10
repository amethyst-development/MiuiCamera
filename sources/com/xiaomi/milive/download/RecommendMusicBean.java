package com.xiaomi.milive.download;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.milive.data.MusicItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class RecommendMusicBean {

    @SerializedName("data")
    private List<MusicItem> recommendMusicList = new ArrayList();
    private String version;

    public List<MusicItem> getRecommendMusicList() {
        return this.recommendMusicList;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
