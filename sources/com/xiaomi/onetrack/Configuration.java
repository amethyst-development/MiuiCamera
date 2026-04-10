package com.xiaomi.onetrack;

import android.text.TextUtils;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.onetrack.OneTrack;

/* JADX INFO: loaded from: classes6.dex */
public class Configuration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19589a;
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19590c;
    private String d;
    private String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private OneTrack.Mode f19593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f19597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f19598m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f19599n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f19600o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f19601p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f19602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OneTrack.IEventHook f19603r;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19604a;
        private String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f19605c;
        private String d;
        private String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f19606f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f19607g;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f19615o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f19617q;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private OneTrack.Mode f19608h = OneTrack.Mode.APP;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f19609i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f19610j = true;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f19611k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f19612l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f19613m = true;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f19614n = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f19616p = false;

        public Configuration build() {
            return new Configuration(this);
        }

        public Builder setAdEventAppId(String str) {
            this.f19617q = str;
            return this;
        }

        public Builder setAppId(String str) {
            this.f19604a = str;
            return this;
        }

        public Builder setAutoTrackActivityAction(boolean z4) {
            this.f19613m = z4;
            return this;
        }

        public Builder setChannel(String str) {
            this.e = str;
            return this;
        }

        public Builder setExceptionCatcherEnable(boolean z4) {
            this.f19612l = z4;
            return this;
        }

        @Deprecated
        public Builder setGAIDEnable(boolean z4) {
            this.f19609i = z4;
            return this;
        }

        public Builder setImeiEnable(boolean z4) {
            this.f19611k = z4;
            return this;
        }

        public Builder setImsiEnable(boolean z4) {
            this.f19610j = z4;
            return this;
        }

        public Builder setInstanceId(String str) {
            this.f19615o = str;
            return this;
        }

        public Builder setInternational(boolean z4) {
            this.f19606f = z4;
            return this;
        }

        public Builder setMode(OneTrack.Mode mode) {
            this.f19608h = mode;
            return this;
        }

        public Builder setOverrideMiuiRegionSetting(boolean z4) {
            this.f19614n = z4;
            return this;
        }

        public Builder setPluginId(String str) {
            this.d = str;
            return this;
        }

        public Builder setPrivateKeyId(String str) {
            this.f19605c = str;
            return this;
        }

        public Builder setProjectId(String str) {
            this.b = str;
            return this;
        }

        public Builder setRegion(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f19607g = str.toUpperCase();
            }
            return this;
        }

        public Builder setUseCustomPrivacyPolicy(boolean z4) {
            this.f19616p = z4;
            return this;
        }
    }

    private String a(String str) {
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(str) || str.length() <= 4) {
            sb2.append(str);
        } else {
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (i10 == 0 || i10 == 1 || i10 == str.length() - 2 || i10 == str.length() - 1) {
                    sb2.append(str.charAt(i10));
                } else {
                    sb2.append(CloudFilterItem.FILTER_TYPE_ALL);
                }
            }
        }
        return sb2.toString();
    }

    public String getAdEventAppId() {
        return this.f19602q;
    }

    public String getAppId() {
        return this.f19589a;
    }

    public String getChannel() {
        return this.e;
    }

    public String getInstanceId() {
        return this.f19600o;
    }

    public OneTrack.Mode getMode() {
        return this.f19593h;
    }

    public String getPluginId() {
        return this.d;
    }

    public String getPrivateKeyId() {
        return this.f19590c;
    }

    public String getProjectId() {
        return this.b;
    }

    public String getRegion() {
        return this.f19592g;
    }

    public boolean isAutoTrackActivityAction() {
        return this.f19598m;
    }

    public boolean isExceptionCatcherEnable() {
        return this.f19597l;
    }

    @Deprecated
    public boolean isGAIDEnable() {
        return this.f19594i;
    }

    public boolean isIMEIEnable() {
        return this.f19596k;
    }

    public boolean isIMSIEnable() {
        return this.f19595j;
    }

    public boolean isInternational() {
        return this.f19591f;
    }

    public boolean isOverrideMiuiRegionSetting() {
        return this.f19599n;
    }

    public boolean isUseCustomPrivacyPolicy() {
        return this.f19601p;
    }

    public String toString() {
        try {
            return "Configuration{appId='" + a(this.f19589a) + "'projectId='" + a(this.b) + "'pKeyId='" + a(this.f19590c) + "', pluginId='" + a(this.d) + "', channel='" + this.e + "', international=" + this.f19591f + ", region='" + this.f19592g + "', overrideMiuiRegionSetting=" + this.f19599n + ", mode=" + this.f19593h + ", GAIDEnable=" + this.f19594i + ", IMSIEnable=" + this.f19595j + ", IMEIEnable=" + this.f19596k + ", ExceptionCatcherEnable=" + this.f19597l + ", instanceId=" + a(this.f19600o) + '}';
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private Configuration(Builder builder) {
        this.f19593h = OneTrack.Mode.APP;
        this.f19594i = true;
        this.f19595j = true;
        this.f19596k = true;
        this.f19598m = true;
        this.f19599n = false;
        this.f19601p = false;
        this.f19589a = builder.f19604a;
        this.b = builder.b;
        this.f19590c = builder.f19605c;
        this.d = builder.d;
        this.e = builder.e;
        this.f19591f = builder.f19606f;
        this.f19592g = builder.f19607g;
        this.f19593h = builder.f19608h;
        this.f19594i = builder.f19609i;
        this.f19596k = builder.f19611k;
        this.f19595j = builder.f19610j;
        this.f19597l = builder.f19612l;
        this.f19598m = builder.f19613m;
        this.f19599n = builder.f19614n;
        this.f19600o = builder.f19615o;
        this.f19601p = builder.f19616p;
        this.f19602q = builder.f19617q;
    }
}
