package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/PackageName;", "", "packageName", "", "exceptModeList", "", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ExceptModeList;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPackageName", "()Ljava/lang/String;", "getExceptModeList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PackageName {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18304a;
    public final List<ExceptModeList> b;

    public PackageName(@k(name = "packageName") String str, @k(name = "exceptModeList") List<ExceptModeList> list) {
        this.f18304a = str;
        this.b = list;
    }

    public final PackageName copy(@k(name = "packageName") String packageName, @k(name = "exceptModeList") List<ExceptModeList> exceptModeList) {
        return new PackageName(packageName, exceptModeList);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageName)) {
            return false;
        }
        PackageName packageName = (PackageName) other;
        return l.a(this.f18304a, packageName.f18304a) && l.a(this.b, packageName.b);
    }

    public final int hashCode() {
        String str = this.f18304a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ExceptModeList> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "PackageName(packageName=" + this.f18304a + ", exceptModeList=" + this.b + ")";
    }
}
