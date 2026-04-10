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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB!\u0012\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/xiaomi/camera/cloudwatermark/entity/CloudWatermarkData;", "Ljava/io/Serializable;", "groupList", "", "Lcom/xiaomi/camera/cloudwatermark/entity/WatermarkConfig;", "groupTranslate", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGroupList", "()Ljava/util/List;", "getGroupTranslate", "()Ljava/lang/String;", "Companion", "cloud-watermark_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CloudWatermarkData implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<WatermarkConfig> f18321a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudWatermarkData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CloudWatermarkData(@k(name = "groupList") List<WatermarkConfig> groupList, @k(name = "groupTranslate") String groupTranslate) {
        l.f(groupList, "groupList");
        l.f(groupTranslate, "groupTranslate");
        this.f18321a = groupList;
        this.b = groupTranslate;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000c: CONSTRUCTOR 
      (wrap:java.util.List:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x0004: SGET  A[WRAPPED] (LINE:5) Xe.w.a Xe.w) : (r1v0 java.util.List))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0006: ARITH (r3v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? ("") : (r2v0 java.lang.String))
     A[MD:(java.util.List<com.xiaomi.camera.cloudwatermark.entity.WatermarkConfig>, java.lang.String):void (m)] (LINE:7) call: com.xiaomi.camera.cloudwatermark.entity.CloudWatermarkData.<init>(java.util.List, java.lang.String):void type: THIS */
    public /* synthetic */ CloudWatermarkData(List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? w.f10168a : list, (i10 & 2) != 0 ? "" : str);
    }
}
