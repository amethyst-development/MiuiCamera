package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0001\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/MiviAppWhiteList;", "", "packageNames", "", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/PackageName;", "version", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getPackageNames", "()Ljava/util/List;", "getVersion", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MiviAppWhiteList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<PackageName> f18287a;
    public final String b;

    public MiviAppWhiteList(@k(name = "packageNames") List<PackageName> list, @k(name = "version") String str) {
        this.f18287a = list;
        this.b = str;
    }

    public final MiviAppWhiteList copy(@k(name = "packageNames") List<PackageName> packageNames, @k(name = "version") String version) {
        return new MiviAppWhiteList(packageNames, version);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MiviAppWhiteList)) {
            return false;
        }
        MiviAppWhiteList miviAppWhiteList = (MiviAppWhiteList) other;
        return l.a(this.f18287a, miviAppWhiteList.f18287a) && l.a(this.b, miviAppWhiteList.b);
    }

    public final int hashCode() {
        List<PackageName> list = this.f18287a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "MiviAppWhiteList(packageNames=" + this.f18287a + ", version=" + this.b + ")";
    }
}
