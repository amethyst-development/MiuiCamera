package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ExceptModeAbility;", "", "roleName", "", "functionList", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getRoleName", "()Ljava/lang/String;", "getFunctionList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExceptModeAbility {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18278a;
    public final List<String> b;

    public ExceptModeAbility(@k(name = "roleName") String str, @k(name = "functionList") List<String> list) {
        this.f18278a = str;
        this.b = list;
    }

    public final ExceptModeAbility copy(@k(name = "roleName") String roleName, @k(name = "functionList") List<String> functionList) {
        return new ExceptModeAbility(roleName, functionList);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExceptModeAbility)) {
            return false;
        }
        ExceptModeAbility exceptModeAbility = (ExceptModeAbility) other;
        return l.a(this.f18278a, exceptModeAbility.f18278a) && l.a(this.b, exceptModeAbility.b);
    }

    public final int hashCode() {
        String str = this.f18278a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ExceptModeAbility(roleName=" + this.f18278a + ", functionList=" + this.b + ")";
    }
}
