package com.xiaomi.onetrack;

import android.text.TextUtils;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.util.ab;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ServiceQualityEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19651a;
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f19652c;
    private String d;
    private String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f19653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f19654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f19655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f19656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f19657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Long f19658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Long f19659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Long f19660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Long f19661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Long f19662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Long f19663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Long f19664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Long f19665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f19666s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f19667t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Map<String, Object> f19668u;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19669a;
        private String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f19670c;
        private String d;
        private String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f19671f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f19672g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f19673h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ResultType f19674i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Integer f19675j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Long f19676k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Long f19677l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Long f19678m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Long f19679n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Long f19680o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Long f19681p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Long f19682q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Long f19683r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private OneTrack.NetType f19684s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private String f19685t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Map<String, Object> f19686u;

        public ServiceQualityEvent build() {
            return new ServiceQualityEvent(this);
        }

        public Builder setDnsLookupTime(Long l8) {
            this.f19676k = l8;
            return this;
        }

        public Builder setDuration(Long l8) {
            this.f19682q = l8;
            return this;
        }

        public Builder setExceptionTag(String str) {
            this.f19673h = str;
            return this;
        }

        public Builder setExtraParams(Map<String, Object> map) {
            this.f19686u = map;
            return this;
        }

        public Builder setHandshakeTime(Long l8) {
            this.f19678m = l8;
            return this;
        }

        public Builder setHost(String str) {
            this.b = str;
            return this;
        }

        public Builder setIps(String... strArr) {
            if (strArr != null) {
                this.e = TextUtils.join(ab.b, strArr);
            }
            return this;
        }

        public Builder setNetSdkVersion(String str) {
            this.f19685t = str;
            return this;
        }

        public Builder setPath(String str) {
            this.d = str;
            return this;
        }

        public Builder setPort(Integer num) {
            this.f19670c = num;
            return this;
        }

        public Builder setReceiveAllByteTime(Long l8) {
            this.f19681p = l8;
            return this;
        }

        public Builder setReceiveFirstByteTime(Long l8) {
            this.f19680o = l8;
            return this;
        }

        public Builder setRequestDataSendTime(Long l8) {
            this.f19679n = l8;
            return this;
        }

        public Builder setRequestNetType(OneTrack.NetType netType) {
            this.f19684s = netType;
            return this;
        }

        public Builder setRequestTimestamp(Long l8) {
            this.f19683r = l8;
            return this;
        }

        public Builder setResponseCode(Integer num) {
            this.f19671f = num;
            return this;
        }

        public Builder setResultType(ResultType resultType) {
            this.f19674i = resultType;
            return this;
        }

        public Builder setRetryCount(Integer num) {
            this.f19675j = num;
            return this;
        }

        public Builder setScheme(String str) {
            this.f19669a = str;
            return this;
        }

        public Builder setStatusCode(Integer num) {
            this.f19672g = num;
            return this;
        }

        public Builder setTcpConnectTime(Long l8) {
            this.f19677l = l8;
            return this;
        }
    }

    public enum ResultType {
        SUCCESS("ok"),
        FAILED("failed"),
        TIMEOUT("timeout");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19687a;

        ResultType(String str) {
            this.f19687a = str;
        }

        public String getResultType() {
            return this.f19687a;
        }
    }

    public Long getDnsLookupTime() {
        return this.f19658k;
    }

    public Long getDuration() {
        return this.f19664q;
    }

    public String getExceptionTag() {
        return this.f19655h;
    }

    public Map<String, Object> getExtraParams() {
        return this.f19668u;
    }

    public Long getHandshakeTime() {
        return this.f19660m;
    }

    public String getHost() {
        return this.b;
    }

    public String getIps() {
        return this.e;
    }

    public String getNetSdkVersion() {
        return this.f19667t;
    }

    public String getPath() {
        return this.d;
    }

    public Integer getPort() {
        return this.f19652c;
    }

    public Long getReceiveAllByteTime() {
        return this.f19663p;
    }

    public Long getReceiveFirstByteTime() {
        return this.f19662o;
    }

    public Long getRequestDataSendTime() {
        return this.f19661n;
    }

    public String getRequestNetType() {
        return this.f19666s;
    }

    public Long getRequestTimestamp() {
        return this.f19665r;
    }

    public Integer getResponseCode() {
        return this.f19653f;
    }

    public String getResultType() {
        return this.f19656i;
    }

    public Integer getRetryCount() {
        return this.f19657j;
    }

    public String getScheme() {
        return this.f19651a;
    }

    public Integer getStatusCode() {
        return this.f19654g;
    }

    public Long getTcpConnectTime() {
        return this.f19659l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ServiceQualityEvent(Builder builder) {
        this.f19651a = builder.f19669a;
        this.b = builder.b;
        this.f19652c = builder.f19670c;
        this.d = builder.d;
        this.e = builder.e;
        this.f19653f = builder.f19671f;
        this.f19654g = builder.f19672g;
        this.f19655h = builder.f19673h;
        this.f19656i = builder.f19674i != null ? builder.f19674i.getResultType() : null;
        this.f19657j = builder.f19675j;
        this.f19658k = builder.f19676k;
        this.f19659l = builder.f19677l;
        this.f19660m = builder.f19678m;
        this.f19662o = builder.f19680o;
        this.f19663p = builder.f19681p;
        this.f19665r = builder.f19683r;
        this.f19666s = builder.f19684s != null ? builder.f19684s.toString() : null;
        this.f19661n = builder.f19679n;
        this.f19664q = builder.f19682q;
        this.f19667t = builder.f19685t;
        this.f19668u = builder.f19686u;
    }
}
