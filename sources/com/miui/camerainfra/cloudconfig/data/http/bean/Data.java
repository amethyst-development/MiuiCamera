package com.miui.camerainfra.cloudconfig.data.http.bean;

import P8.k;
import P8.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/miui/camerainfra/cloudconfig/data/http/bean/Data;", "", "", "maxVersion", "", "Lcom/miui/camerainfra/cloudconfig/data/http/bean/Rule;", "rules", "<init>", "(JLjava/util/List;)V", "copy", "(JLjava/util/List;)Lcom/miui/camerainfra/cloudconfig/data/http/bean/Data;", "cloud-config-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Data {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18074a;
    public final List<Rule> b;

    public Data(@k(name = "maxVersion") long j10, @k(name = "rules") List<Rule> rules) {
        l.f(rules, "rules");
        this.f18074a = j10;
        this.b = rules;
    }

    public final Data copy(@k(name = "maxVersion") long maxVersion, @k(name = "rules") List<Rule> rules) {
        l.f(rules, "rules");
        return new Data(maxVersion, rules);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return this.f18074a == data.f18074a && l.a(this.b, data.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.f18074a) * 31);
    }

    public final String toString() {
        return "Data(maxVersion=" + this.f18074a + ", rules=" + this.b + ')';
    }
}
