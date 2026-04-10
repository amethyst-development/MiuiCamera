package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import Xe.x;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviInfo4Entity;", "", "version", "", "cameraControllerInfo", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CameraControllerInfo;", "miviPlatformInfo", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviPlatformInfo;", "miviAppWhiteList", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviAppWhiteList;", "halInfo", "", "<init>", "(Ljava/lang/String;Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CameraControllerInfo;Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviPlatformInfo;Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviAppWhiteList;Ljava/util/Map;)V", "getVersion", "()Ljava/lang/String;", "getCameraControllerInfo", "()Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CameraControllerInfo;", "getMiviPlatformInfo", "()Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviPlatformInfo;", "getMiviAppWhiteList", "()Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviAppWhiteList;", "getHalInfo", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MiviInfo4Entity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18290a;
    public final CameraControllerInfo b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MiviPlatformInfo f18291c;
    public final MiviAppWhiteList d;
    public final transient Map<String, Object> e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MiviInfo4Entity(@k(name = "version") String str, @k(name = "cameraControllerInfo") CameraControllerInfo cameraControllerInfo, @k(name = "miviPlatformInfo") MiviPlatformInfo miviPlatformInfo, @k(name = "miviAppWhiteList") MiviAppWhiteList miviAppWhiteList, Map<String, ? extends Object> halInfo) {
        l.f(halInfo, "halInfo");
        this.f18290a = str;
        this.b = cameraControllerInfo;
        this.f18291c = miviPlatformInfo;
        this.d = miviAppWhiteList;
        this.e = halInfo;
    }

    public final MiviInfo4Entity copy(@k(name = "version") String version, @k(name = "cameraControllerInfo") CameraControllerInfo cameraControllerInfo, @k(name = "miviPlatformInfo") MiviPlatformInfo miviPlatformInfo, @k(name = "miviAppWhiteList") MiviAppWhiteList miviAppWhiteList, Map<String, ? extends Object> halInfo) {
        l.f(halInfo, "halInfo");
        return new MiviInfo4Entity(version, cameraControllerInfo, miviPlatformInfo, miviAppWhiteList, halInfo);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MiviInfo4Entity)) {
            return false;
        }
        MiviInfo4Entity miviInfo4Entity = (MiviInfo4Entity) other;
        return l.a(this.f18290a, miviInfo4Entity.f18290a) && l.a(this.b, miviInfo4Entity.b) && l.a(this.f18291c, miviInfo4Entity.f18291c) && l.a(this.d, miviInfo4Entity.d) && l.a(this.e, miviInfo4Entity.e);
    }

    public final int hashCode() {
        String str = this.f18290a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CameraControllerInfo cameraControllerInfo = this.b;
        int iHashCode2 = (iHashCode + (cameraControllerInfo == null ? 0 : cameraControllerInfo.hashCode())) * 31;
        MiviPlatformInfo miviPlatformInfo = this.f18291c;
        int iHashCode3 = (iHashCode2 + (miviPlatformInfo == null ? 0 : miviPlatformInfo.hashCode())) * 31;
        MiviAppWhiteList miviAppWhiteList = this.d;
        return this.e.hashCode() + ((iHashCode3 + (miviAppWhiteList != null ? miviAppWhiteList.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "MiviInfo4Entity(version=" + this.f18290a + ", cameraControllerInfo=" + this.b + ", miviPlatformInfo=" + this.f18291c + ", miviAppWhiteList=" + this.d + ", halInfo=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000c: CONSTRUCTOR 
      (r7v0 java.lang.String)
      (r8v0 com.xiaomi.camera.cloudconfig.mivi.data.entity.CameraControllerInfo)
      (r9v0 com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviPlatformInfo)
      (r10v0 com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviAppWhiteList)
      (wrap:java.util.Map:?: TERNARY null = ((wrap:int:0x0000: ARITH (r12v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.Map:0x0004: SGET  A[WRAPPED] (LINE:7) Xe.x.a Xe.x) : (r11v0 java.util.Map))
     A[MD:(java.lang.String, com.xiaomi.camera.cloudconfig.mivi.data.entity.CameraControllerInfo, com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviPlatformInfo, com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviAppWhiteList, java.util.Map<java.lang.String, ? extends java.lang.Object>):void (m)] (LINE:8) call: com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviInfo4Entity.<init>(java.lang.String, com.xiaomi.camera.cloudconfig.mivi.data.entity.CameraControllerInfo, com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviPlatformInfo, com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviAppWhiteList, java.util.Map):void type: THIS */
    public /* synthetic */ MiviInfo4Entity(String str, CameraControllerInfo cameraControllerInfo, MiviPlatformInfo miviPlatformInfo, MiviAppWhiteList miviAppWhiteList, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, cameraControllerInfo, miviPlatformInfo, miviAppWhiteList, (i10 & 16) != 0 ? x.f10169a : map);
    }
}
