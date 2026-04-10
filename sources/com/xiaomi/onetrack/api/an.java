package com.xiaomi.onetrack.api;

import A.S;
import A.W;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19822a = "H5DataModel";
    private String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19823c;
    private String d;
    private String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19825g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static String f19826a = "event";
        public static String b = "session_id";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static String f19827c = "instance_id";
        public static String d = "platform";
        public static String e = "e_ts";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static String f19828f = "tz";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static String f19829g = "sdk_ver";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static String f19830h = "app_id";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static String f19831i = "channel";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static String f19832j = "uid";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static String f19833k = "uid_type";
    }

    public an(JSONObject jSONObject) {
        this.b = a(jSONObject, a.f19826a);
        try {
            this.f19823c = Long.parseLong(a(jSONObject, a.e));
        } catch (Exception e) {
            S.m(e, new StringBuilder("e_ts parse error: "), f19822a);
        }
        this.d = a(jSONObject, a.f19830h);
        this.e = a(jSONObject, a.f19831i);
        this.f19824f = a(jSONObject, a.f19832j);
        this.f19825g = a(jSONObject, a.f19833k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String a(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        return objOpt == null ? "" : String.valueOf(objOpt);
    }

    public long b() {
        return this.f19823c;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.f19824f;
    }

    public String f() {
        return this.f19825g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("H5DataModel{eventName='");
        sb2.append(this.b);
        sb2.append("', e_ts=");
        sb2.append(this.f19823c);
        sb2.append(", appId='");
        sb2.append(this.d);
        sb2.append("', channel='");
        sb2.append(this.e);
        sb2.append("', uid='");
        sb2.append(this.f19824f);
        sb2.append("', uidType='");
        return W.h(sb2, this.f19825g, "'}");
    }

    public String a() {
        return this.b;
    }
}
