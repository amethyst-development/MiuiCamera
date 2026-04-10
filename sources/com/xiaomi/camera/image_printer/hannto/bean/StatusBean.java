package com.xiaomi.camera.image_printer.hannto.bean;

import androidx.annotation.Keep;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.onetrack.api.al;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class StatusBean {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName(TtmlNode.ATTR_ID)
    private Integer f18470id;

    @SerializedName(al.f19774N)
    private Result result;

    @Keep
    public static class Result {

        @SerializedName("battery")
        private Integer battery;

        @SerializedName("category")
        private String category;

        @SerializedName(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR)
        private Integer error;

        @SerializedName("sub_category")
        private String subCategory;

        public static Result objectFromData(String str) {
            return (Result) new Gson().fromJson(str, Result.class);
        }

        public Integer getBattery() {
            return this.battery;
        }

        public String getCategory() {
            return this.category;
        }

        public Integer getError() {
            return this.error;
        }

        public String getSubCategory() {
            return this.subCategory;
        }

        public String toString() {
            return "Result{category='" + this.category + "', subCategory='" + this.subCategory + "', error=" + this.error + ", battery=" + this.battery + '}';
        }
    }

    public static StatusBean objectFromData(String str) {
        return (StatusBean) new Gson().fromJson(str, StatusBean.class);
    }

    public Integer getId() {
        return this.f18470id;
    }

    public Result getResult() {
        return this.result;
    }

    public String toString() {
        return "StatusBean{result=" + this.result + ", id=" + this.f18470id + '}';
    }
}
