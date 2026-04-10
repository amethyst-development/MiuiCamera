package com.xiaomi.milive.data;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class VideoSegmentBean {
    private long maxDuration;
    private String musicName;
    private String musicPath;
    private String name;
    private int orientation = -1;
    private List<LiveVideoClip> clipList = new ArrayList();

    public List<LiveVideoClip> getClipList() {
        return this.clipList;
    }

    public long getMaxDuration() {
        return this.maxDuration;
    }

    public String getMusicName() {
        return this.musicName;
    }

    public String getMusicPath() {
        return this.musicPath;
    }

    public String getName() {
        return this.name;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public void setClipList(List<LiveVideoClip> list) {
        this.clipList = list;
    }

    public void setMaxDuration(long j10) {
        this.maxDuration = j10;
    }

    public void setMusic(String str) {
        this.musicPath = str;
    }

    public void setMusicName(String str) {
        this.musicName = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrientation(int i10) {
        this.orientation = i10;
    }
}
