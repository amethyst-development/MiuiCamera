package com.xiaomi.milive.data;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class EffectBean {
    private int dvSize;

    @SerializedName("data")
    private List<EffectItem> effectItems = new ArrayList();
    private int fashionSize;
    private int kaleidoscopeSize;
    private String version;

    public int getDvSize() {
        return this.dvSize;
    }

    public List<EffectItem> getEffectItems() {
        return this.effectItems;
    }

    public int getFashionSize() {
        return this.fashionSize;
    }

    public int getKaleidoscopeSize() {
        return this.kaleidoscopeSize;
    }

    public String getVersion() {
        return this.version;
    }

    public void setDvSize(int i10) {
        this.dvSize = i10;
    }

    public void setEffectItems(List<EffectItem> list) {
        this.effectItems = list;
    }

    public void setFashionSize(int i10) {
        this.fashionSize = i10;
    }

    public void setKaleidoscopeSize(int i10) {
        this.kaleidoscopeSize = i10;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
