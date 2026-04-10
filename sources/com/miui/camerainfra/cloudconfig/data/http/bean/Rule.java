package com.miui.camerainfra.cloudconfig.data.http.bean;

import A3.H2;
import P8.k;
import P8.m;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJD\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/miui/camerainfra/cloudconfig/data/http/bean/Rule;", "", "", "content", "moduleKey", "ruleId", "status", "", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/miui/camerainfra/cloudconfig/data/http/bean/Rule;", "cloud-config-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Rule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18077a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18078c;
    public final String d;
    public final long e;

    public Rule(@k(name = "content") String str, @k(name = "moduleKey") String moduleKey, @k(name = "ruleId") String ruleId, @k(name = "status") String status, @k(name = "version") long j10) {
        l.f(moduleKey, "moduleKey");
        l.f(ruleId, "ruleId");
        l.f(status, "status");
        this.f18077a = str;
        this.b = moduleKey;
        this.f18078c = ruleId;
        this.d = status;
        this.e = j10;
    }

    public final Rule copy(@k(name = "content") String content, @k(name = "moduleKey") String moduleKey, @k(name = "ruleId") String ruleId, @k(name = "status") String status, @k(name = "version") long version) {
        l.f(moduleKey, "moduleKey");
        l.f(ruleId, "ruleId");
        l.f(status, "status");
        return new Rule(content, moduleKey, ruleId, status, version);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rule)) {
            return false;
        }
        Rule rule = (Rule) obj;
        return l.a(this.f18077a, rule.f18077a) && l.a(this.b, rule.b) && l.a(this.f18078c, rule.f18078c) && l.a(this.d, rule.d) && this.e == rule.e;
    }

    public final int hashCode() {
        String str = this.f18077a;
        return Long.hashCode(this.e) + H2.b(H2.b(H2.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f18078c), 31, this.d);
    }

    public final String toString() {
        return "Rule(content=" + this.f18077a + ", moduleKey=" + this.b + ", ruleId=" + this.f18078c + ", status=" + this.d + ", version=" + this.e + ')';
    }
}
