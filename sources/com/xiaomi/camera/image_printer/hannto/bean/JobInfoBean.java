package com.xiaomi.camera.image_printer.hannto.bean;

import androidx.annotation.Keep;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.onetrack.api.al;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class JobInfoBean {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName(TtmlNode.ATTR_ID)
    private Integer f18468id;

    @SerializedName(al.f19774N)
    private List<Result> result;

    @Keep
    public static class Result {

        @SerializedName("job_id")
        private Integer jobId;

        @SerializedName("job_state")
        private String jobState;

        @SerializedName("print_time")
        private Integer printTime;

        @SerializedName("prt_copies")
        private Integer prtCopies;

        @SerializedName("transfer_time")
        private Integer transferTime;

        public static Result objectFromData(String str) {
            return (Result) new Gson().fromJson(str, Result.class);
        }

        public Integer getJobId() {
            return this.jobId;
        }

        public String getJobState() {
            return this.jobState;
        }

        public Integer getPrintTime() {
            return this.printTime;
        }

        public Integer getPrtCopies() {
            return this.prtCopies;
        }

        public Integer getTransferTime() {
            return this.transferTime;
        }

        public void setJobId(Integer num) {
            this.jobId = num;
        }

        public void setJobState(String str) {
            this.jobState = str;
        }

        public void setPrintTime(Integer num) {
            this.printTime = num;
        }

        public void setPrtCopies(Integer num) {
            this.prtCopies = num;
        }

        public void setTransferTime(Integer num) {
            this.transferTime = num;
        }

        public String toString() {
            return "Result{jobId=" + this.jobId + ", jobState='" + this.jobState + "', prtCopies=" + this.prtCopies + ", transferTime=" + this.transferTime + ", printTime=" + this.printTime + '}';
        }
    }

    public static JobInfoBean objectFromData(String str) {
        return (JobInfoBean) new Gson().fromJson(str, JobInfoBean.class);
    }

    public Integer getId() {
        return this.f18468id;
    }

    public List<Result> getResult() {
        return this.result;
    }

    public void setId(Integer num) {
        this.f18468id = num;
    }

    public void setResult(List<Result> list) {
        this.result = list;
    }

    public String toString() {
        return "JobInfoBean{result=" + this.result + ", id=" + this.f18468id + '}';
    }
}
