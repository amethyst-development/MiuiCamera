package com.miui.camerainfra.cloudconfig.data.http.bean;

import P8.k;
import P8.m;
import com.xiaomi.onetrack.g.a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/miui/camerainfra/cloudconfig/data/http/bean/CloudConfigBean;", "", "", a.d, "Lcom/miui/camerainfra/cloudconfig/data/http/bean/Data;", "data", "", "msg", "<init>", "(ILcom/miui/camerainfra/cloudconfig/data/http/bean/Data;Ljava/lang/String;)V", "copy", "(ILcom/miui/camerainfra/cloudconfig/data/http/bean/Data;Ljava/lang/String;)Lcom/miui/camerainfra/cloudconfig/data/http/bean/CloudConfigBean;", "cloud-config-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CloudConfigBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18067a;
    public final Data b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18068c;

    public CloudConfigBean(@k(name = a.d) int i10, @k(name = "data") Data data, @k(name = "msg") String msg) {
        l.f(msg, "msg");
        this.f18067a = i10;
        this.b = data;
        this.f18068c = msg;
    }

    public final CloudConfigBean copy(@k(name = a.d) int code, @k(name = "data") Data data, @k(name = "msg") String msg) {
        l.f(msg, "msg");
        return new CloudConfigBean(code, data, msg);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudConfigBean)) {
            return false;
        }
        CloudConfigBean cloudConfigBean = (CloudConfigBean) obj;
        return this.f18067a == cloudConfigBean.f18067a && l.a(this.b, cloudConfigBean.b) && l.a(this.f18068c, cloudConfigBean.f18068c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f18067a) * 31;
        Data data = this.b;
        return this.f18068c.hashCode() + ((iHashCode + (data == null ? 0 : data.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CloudConfigBean(code=");
        sb2.append(this.f18067a);
        sb2.append(", data=");
        sb2.append(this.b);
        sb2.append(", msg=");
        return androidx.appcompat.widget.a.h(sb2, this.f18068c, ')');
    }
}
