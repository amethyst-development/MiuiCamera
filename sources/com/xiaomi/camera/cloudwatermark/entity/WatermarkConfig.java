package com.xiaomi.camera.cloudwatermark.entity;

import P8.k;
import P8.m;
import Xe.w;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B?\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/xiaomi/camera/cloudwatermark/entity/WatermarkConfig;", "Ljava/io/Serializable;", "groupConfig", "", "groupResUrl", "groupImgUrl", "groupTitleId", "watermarkList", "", "Lcom/xiaomi/camera/cloudwatermark/entity/WmItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getGroupConfig", "()Ljava/lang/String;", "getGroupResUrl", "getGroupImgUrl", "getGroupTitleId", "getWatermarkList", "()Ljava/util/List;", "Companion", "cloud-watermark_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WatermarkConfig implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18324a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18325c;
    public final String d;
    public final List<WmItem> e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WatermarkConfig() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public WatermarkConfig(@k(name = "groupConfig") String groupConfig, @k(name = "groupResUrl") String groupResUrl, @k(name = "groupImgUrl") String groupImgUrl, @k(name = "groupTitleId") String groupTitleId, @k(name = "watermarkList") List<WmItem> watermarkList) {
        l.f(groupConfig, "groupConfig");
        l.f(groupResUrl, "groupResUrl");
        l.f(groupImgUrl, "groupImgUrl");
        l.f(groupTitleId, "groupTitleId");
        l.f(watermarkList, "watermarkList");
        this.f18324a = groupConfig;
        this.b = groupResUrl;
        this.f18325c = groupImgUrl;
        this.d = groupTitleId;
        this.e = watermarkList;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x001c: CONSTRUCTOR 
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r7v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? ("") : (r2v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0007: ARITH (r7v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? ("") : (r3v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x000c: ARITH (r7v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? ("") : (r4v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0011: ARITH (r7v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? ("") : (r5v0 java.lang.String))
      (wrap:java.util.List:?: TERNARY null = ((wrap:int:0x0016: ARITH (r7v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x001a: SGET  A[WRAPPED] (LINE:9) Xe.w.a Xe.w) : (r6v0 java.util.List))
     A[MD:(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List<com.xiaomi.camera.cloudwatermark.entity.WmItem>):void (m)] (LINE:10) call: com.xiaomi.camera.cloudwatermark.entity.WatermarkConfig.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.List):void type: THIS */
    public /* synthetic */ WatermarkConfig(String str, String str2, String str3, String str4, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? w.f10168a : list);
    }
}
