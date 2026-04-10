package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import A.W;
import P8.k;
import P8.m;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CameraControllerInfo;", "", "version", "", "cameraExposedRoleIdList", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "getCameraExposedRoleIdList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CameraControllerInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18267a;
    public final String b;

    public CameraControllerInfo(@k(name = "version") String str, @k(name = "cameraExposedRoleIdList") String str2) {
        this.f18267a = str;
        this.b = str2;
    }

    public final CameraControllerInfo copy(@k(name = "version") String version, @k(name = "cameraExposedRoleIdList") String cameraExposedRoleIdList) {
        return new CameraControllerInfo(version, cameraExposedRoleIdList);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraControllerInfo)) {
            return false;
        }
        CameraControllerInfo cameraControllerInfo = (CameraControllerInfo) other;
        return l.a(this.f18267a, cameraControllerInfo.f18267a) && l.a(this.b, cameraControllerInfo.b);
    }

    public final int hashCode() {
        String str = this.f18267a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CameraControllerInfo(version=");
        sb2.append(this.f18267a);
        sb2.append(", cameraExposedRoleIdList=");
        return W.h(sb2, this.b, ")");
    }
}
