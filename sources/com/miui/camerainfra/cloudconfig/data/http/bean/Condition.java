package com.miui.camerainfra.cloudconfig.data.http.bean;

import A3.H2;
import P8.k;
import P8.m;
import androidx.appcompat.widget.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/miui/camerainfra/cloudconfig/data/http/bean/Condition;", "", "", "ckey", "cvalue", "operate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/miui/camerainfra/cloudconfig/data/http/bean/Condition;", "cloud-config-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Condition {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18071a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18072c;

    public Condition(@k(name = "ckey") String ckey, @k(name = "cvalue") String cvalue, @k(name = "operate") String operate) {
        l.f(ckey, "ckey");
        l.f(cvalue, "cvalue");
        l.f(operate, "operate");
        this.f18071a = ckey;
        this.b = cvalue;
        this.f18072c = operate;
    }

    public final Condition copy(@k(name = "ckey") String ckey, @k(name = "cvalue") String cvalue, @k(name = "operate") String operate) {
        l.f(ckey, "ckey");
        l.f(cvalue, "cvalue");
        l.f(operate, "operate");
        return new Condition(ckey, cvalue, operate);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Condition)) {
            return false;
        }
        Condition condition = (Condition) obj;
        return l.a(this.f18071a, condition.f18071a) && l.a(this.b, condition.b) && l.a(this.f18072c, condition.f18072c);
    }

    public final int hashCode() {
        return this.f18072c.hashCode() + H2.b(this.f18071a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Condition(ckey=");
        sb2.append(this.f18071a);
        sb2.append(", cvalue=");
        sb2.append(this.b);
        sb2.append(", operate=");
        return a.h(sb2, this.f18072c, ')');
    }
}
