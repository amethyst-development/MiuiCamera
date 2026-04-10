package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0001\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ExtensionModeList;", "", "mode", "", "", "modeAbility", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ModeAbility;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getMode", "()Ljava/util/List;", "getModeAbility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExtensionModeList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f18284a;
    public final List<ModeAbility> b;

    public ExtensionModeList(@k(name = "mode") List<String> list, @k(name = "modeAbility") List<ModeAbility> list2) {
        this.f18284a = list;
        this.b = list2;
    }

    public final ExtensionModeList copy(@k(name = "mode") List<String> mode, @k(name = "modeAbility") List<ModeAbility> modeAbility) {
        return new ExtensionModeList(mode, modeAbility);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionModeList)) {
            return false;
        }
        ExtensionModeList extensionModeList = (ExtensionModeList) other;
        return l.a(this.f18284a, extensionModeList.f18284a) && l.a(this.b, extensionModeList.b);
    }

    public final int hashCode() {
        List<String> list = this.f18284a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ModeAbility> list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "ExtensionModeList(mode=" + this.f18284a + ", modeAbility=" + this.b + ")";
    }
}
