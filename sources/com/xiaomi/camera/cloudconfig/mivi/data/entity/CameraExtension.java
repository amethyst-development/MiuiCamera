package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CameraExtension;", "", "version", "", "platformInfo", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/PlatformInfo;", "<init>", "(Ljava/lang/String;Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/PlatformInfo;)V", "getVersion", "()Ljava/lang/String;", "getPlatformInfo", "()Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/PlatformInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CameraExtension {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18269a;
    public final PlatformInfo b;

    public CameraExtension(@k(name = "version") String str, @k(name = "platformInfo") PlatformInfo platformInfo) {
        this.f18269a = str;
        this.b = platformInfo;
    }

    public final CameraExtension copy(@k(name = "version") String version, @k(name = "platformInfo") PlatformInfo platformInfo) {
        return new CameraExtension(version, platformInfo);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraExtension)) {
            return false;
        }
        CameraExtension cameraExtension = (CameraExtension) other;
        return l.a(this.f18269a, cameraExtension.f18269a) && l.a(this.b, cameraExtension.b);
    }

    public final int hashCode() {
        String str = this.f18269a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PlatformInfo platformInfo = this.b;
        return iHashCode + (platformInfo != null ? platformInfo.hashCode() : 0);
    }

    public final String toString() {
        return "CameraExtension(version=" + this.f18269a + ", platformInfo=" + this.b + ")";
    }
}
