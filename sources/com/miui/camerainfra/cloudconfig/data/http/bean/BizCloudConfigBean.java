package com.miui.camerainfra.cloudconfig.data.http.bean;

import A3.H2;
import K2.j;
import P8.k;
import P8.m;
import Xe.w;
import androidx.appcompat.widget.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0002\u0012\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJR\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0003\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/miui/camerainfra/cloudconfig/data/http/bean/BizCloudConfigBean;", "", "", "moduleKey", "", "version", "ruleId", "itemKey", "", "Lcom/miui/camerainfra/cloudconfig/data/http/bean/Condition;", "conditionList", "content", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "copy", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/miui/camerainfra/cloudconfig/data/http/bean/BizCloudConfigBean;", "cloud-config-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class BizCloudConfigBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18062a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18063c;
    public final String d;
    public final List<Condition> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18064f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BizCloudConfigBean() {
        this(null, 0L, null, null, null, null, 63, null);
    }

    public final BizCloudConfigBean copy(@k(name = "moduleKey") String moduleKey, @k(name = "version") long version, @k(name = "ruleId") String ruleId, @k(name = "itemKey") String itemKey, @k(name = "conditionList") List<Condition> conditionList, @k(name = "content") String content) {
        l.f(moduleKey, "moduleKey");
        l.f(ruleId, "ruleId");
        l.f(itemKey, "itemKey");
        l.f(conditionList, "conditionList");
        l.f(content, "content");
        return new BizCloudConfigBean(moduleKey, version, ruleId, itemKey, conditionList, content);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BizCloudConfigBean)) {
            return false;
        }
        BizCloudConfigBean bizCloudConfigBean = (BizCloudConfigBean) obj;
        return l.a(this.f18062a, bizCloudConfigBean.f18062a) && this.b == bizCloudConfigBean.b && l.a(this.f18063c, bizCloudConfigBean.f18063c) && l.a(this.d, bizCloudConfigBean.d) && l.a(this.e, bizCloudConfigBean.e) && l.a(this.f18064f, bizCloudConfigBean.f18064f);
    }

    public final int hashCode() {
        return this.f18064f.hashCode() + ((this.e.hashCode() + H2.b(H2.b(j.d(this.f18062a.hashCode() * 31, 31, this.b), 31, this.f18063c), 31, this.d)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BizCloudConfigBean(moduleKey=");
        sb2.append(this.f18062a);
        sb2.append(", version=");
        sb2.append(this.b);
        sb2.append(", ruleId=");
        sb2.append(this.f18063c);
        sb2.append(", itemKey=");
        sb2.append(this.d);
        sb2.append(", conditionList=");
        sb2.append(this.e);
        sb2.append(", content=");
        return a.h(sb2, this.f18064f, ')');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BizCloudConfigBean(@k(name = "moduleKey") String moduleKey, @k(name = "version") long j10, @k(name = "ruleId") String ruleId, @k(name = "itemKey") String itemKey, @k(name = "conditionList") List<Condition> conditionList, @k(name = "content") String content) {
        l.f(moduleKey, "moduleKey");
        l.f(ruleId, "ruleId");
        l.f(itemKey, "itemKey");
        l.f(conditionList, "conditionList");
        l.f(content, "content");
        this.f18062a = moduleKey;
        this.b = j10;
        this.f18063c = ruleId;
        this.d = itemKey;
        this.e = conditionList;
        this.f18064f = content;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0022: CONSTRUCTOR 
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r9v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? ("") : (r2v0 java.lang.String))
      (wrap:long:?: TERNARY null = ((wrap:int:0x0007: ARITH (r9v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (0 long) : (r3v0 long))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x000d: ARITH (r9v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? ("") : (r5v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0012: ARITH (r9v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? ("") : (r6v0 java.lang.String))
      (wrap:java.util.List:?: TERNARY null = ((wrap:int:0x0017: ARITH (r9v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x001b: SGET  A[WRAPPED] (LINE:10) Xe.w.a Xe.w) : (r7v0 java.util.List))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x001d: ARITH (r9v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? ("") : (r8v0 java.lang.String))
     A[MD:(java.lang.String, long, java.lang.String, java.lang.String, java.util.List<com.miui.camerainfra.cloudconfig.data.http.bean.Condition>, java.lang.String):void (m)] (LINE:11) call: com.miui.camerainfra.cloudconfig.data.http.bean.BizCloudConfigBean.<init>(java.lang.String, long, java.lang.String, java.lang.String, java.util.List, java.lang.String):void type: THIS */
    public /* synthetic */ BizCloudConfigBean(String str, long j10, String str2, String str3, List list, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0L : j10, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? w.f10168a : list, (i10 & 32) != 0 ? "" : str4);
    }
}
