package com.xiaomi.camera.image_printer.hannto.bean;

import A.W;
import androidx.annotation.Keep;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.onetrack.api.al;
import com.xiaomi.onetrack.g.a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class FileSendResultBean {

    @SerializedName(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR)
    private Error error;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName(TtmlNode.ATTR_ID)
    private Integer f18467id;

    @SerializedName(al.f19774N)
    private Result result;

    @Keep
    public static class Error {

        @SerializedName(a.d)
        private Integer code;

        @SerializedName(al.f19808o)
        private String message;

        public static Error objectFromData(String str) {
            return (Error) new Gson().fromJson(str, Error.class);
        }

        public Integer getCode() {
            return this.code;
        }

        public String getMessage() {
            return this.message;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Error{code=");
            sb2.append(this.code);
            sb2.append(", message='");
            return W.h(sb2, this.message, "'}");
        }
    }

    @Keep
    public static class Result {

        @SerializedName("job_id")
        private Integer jobId;

        public static Result objectFromData(String str) {
            return (Result) new Gson().fromJson(str, Result.class);
        }

        public Integer getJobId() {
            return this.jobId;
        }

        public String toString() {
            return "Result{jobId=" + this.jobId + '}';
        }
    }

    public static FileSendResultBean objectFromData(String str) {
        return (FileSendResultBean) new Gson().fromJson(str, FileSendResultBean.class);
    }

    public Error getError() {
        return this.error;
    }

    public Integer getId() {
        return this.f18467id;
    }

    public Result getResult() {
        return this.result;
    }

    public String toString() {
        return "FileSendResultBean{result=" + this.result + ", error=" + this.error + ", id=" + this.f18467id + '}';
    }
}
