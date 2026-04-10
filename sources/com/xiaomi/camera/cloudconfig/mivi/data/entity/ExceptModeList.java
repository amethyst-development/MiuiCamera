package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ExceptModeList;", "", "mode", "", "modeAbility", "", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ExceptModeAbility;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getMode", "()Ljava/lang/String;", "getModeAbility", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExceptModeList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18281a;
    public final List<ExceptModeAbility> b;

    public ExceptModeList(@k(name = "mode") String str, @k(name = "modeAbility") List<ExceptModeAbility> list) {
        this.f18281a = str;
        this.b = list;
    }

    public final ExceptModeList copy(@k(name = "mode") String mode, @k(name = "modeAbility") List<ExceptModeAbility> modeAbility) {
        return new ExceptModeList(mode, modeAbility);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExceptModeList)) {
            return false;
        }
        ExceptModeList exceptModeList = (ExceptModeList) other;
        return l.a(this.f18281a, exceptModeList.f18281a) && l.a(this.b, exceptModeList.b);
    }

    public final int hashCode() {
        String str = this.f18281a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ExceptModeAbility> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ExceptModeList(mode=" + this.f18281a + ", modeAbility=" + this.b + ")";
    }
}
