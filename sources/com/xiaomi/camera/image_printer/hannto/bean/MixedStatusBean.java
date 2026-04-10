package com.xiaomi.camera.image_printer.hannto.bean;

import androidx.annotation.Keep;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.onetrack.api.al;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class MixedStatusBean {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName(TtmlNode.ATTR_ID)
    private Integer f18469id;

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

        @SerializedName("job_id")
        private Integer jobId;

        @SerializedName("job_type")
        private Integer jobType;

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

        public Integer getJobId() {
            return this.jobId;
        }

        public Integer getJobType() {
            return this.jobType;
        }

        public String getSubCategory() {
            return this.subCategory;
        }

        public void setBattery(Integer num) {
            this.battery = num;
        }

        public void setCategory(String str) {
            this.category = str;
        }

        public void setError(Integer num) {
            this.error = num;
        }

        public void setJobId(Integer num) {
            this.jobId = num;
        }

        public void setJobType(Integer num) {
            this.jobType = num;
        }

        public void setSubCategory(String str) {
            this.subCategory = str;
        }

        public String toString() {
            return "Result{category='" + this.category + "', subCategory='" + this.subCategory + "', error=" + this.error + ", battery=" + this.battery + ", jobType=" + this.jobType + ", jobId=" + this.jobId + '}';
        }
    }

    public static MixedStatusBean objectFromData(String str) {
        return (MixedStatusBean) new Gson().fromJson(str, MixedStatusBean.class);
    }

    public Integer getId() {
        return this.f18469id;
    }

    public Result getResult() {
        return this.result;
    }

    public void setId(Integer num) {
        this.f18469id = num;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public String toString() {
        return "MixedStatusBean{result=" + this.result + ", id=" + this.f18469id + '}';
    }
}
