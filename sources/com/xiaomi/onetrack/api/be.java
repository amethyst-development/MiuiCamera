package com.xiaomi.onetrack.api;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19886a = "name";
    public static final String b = "gender";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f19887c = "birthday";
    public static final String d = "phone";
    public static final String e = "job";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f19888f = "hobby";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19889g = "region";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f19890h = "province";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f19891i = "city";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f19892j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f19893k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f19894l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f19895m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f19896n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f19897o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f19898p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f19899q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f19900r;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19901a;
        private String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f19902c;
        private String d;
        private String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f19903f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f19904g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f19905h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f19906i;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a a(String str) {
            this.f19901a = str;
            return this;
        }

        public a b(String str) {
            this.b = str;
            return this;
        }

        public a c(String str) {
            this.f19902c = str;
            return this;
        }

        public a d(String str) {
            this.d = str;
            return this;
        }

        public a e(String str) {
            this.e = str;
            return this;
        }

        public a f(String str) {
            this.f19903f = str;
            return this;
        }

        public a g(String str) {
            this.f19904g = str;
            return this;
        }

        public a h(String str) {
            this.f19905h = str;
            return this;
        }

        public a i(String str) {
            this.f19906i = str;
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public be a() {
            be beVar = new be();
            beVar.f19897o = this.f19903f;
            beVar.f19896n = this.e;
            beVar.f19900r = this.f19906i;
            beVar.f19895m = this.d;
            beVar.f19899q = this.f19905h;
            beVar.f19894l = this.f19902c;
            beVar.f19892j = this.f19901a;
            beVar.f19898p = this.f19904g;
            beVar.f19893k = this.b;
            return beVar;
        }
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f19892j);
            jSONObject.put(b, this.f19893k);
            jSONObject.put(f19887c, this.f19894l);
            jSONObject.put(d, this.f19895m);
            jSONObject.put(e, this.f19896n);
            jSONObject.put(f19888f, this.f19897o);
            jSONObject.put("region", this.f19898p);
            jSONObject.put(f19890h, this.f19899q);
            jSONObject.put(f19891i, this.f19900r);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return j().toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private be() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String a() {
        return this.f19892j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String b() {
        return this.f19893k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String c() {
        return this.f19894l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String d() {
        return this.f19895m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String e() {
        return this.f19896n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String f() {
        return this.f19897o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String g() {
        return this.f19898p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String h() {
        return this.f19899q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String i() {
        return this.f19900r;
    }
}
