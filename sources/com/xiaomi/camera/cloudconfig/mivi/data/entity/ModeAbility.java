package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/ModeAbility;", "", "roleName", "", "supportFunctionList", "", "supportSizeObject", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/SupportSizeObject;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/SupportSizeObject;)V", "getRoleName", "()Ljava/lang/String;", "getSupportFunctionList", "()Ljava/util/List;", "getSupportSizeObject", "()Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/SupportSizeObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModeAbility {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18297a;
    public final List<String> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SupportSizeObject f18298c;

    public ModeAbility(@k(name = "roleName") String str, @k(name = "supportFunctionList") List<String> list, @k(name = "supportSizeObject") SupportSizeObject supportSizeObject) {
        this.f18297a = str;
        this.b = list;
        this.f18298c = supportSizeObject;
    }

    public final ModeAbility copy(@k(name = "roleName") String roleName, @k(name = "supportFunctionList") List<String> supportFunctionList, @k(name = "supportSizeObject") SupportSizeObject supportSizeObject) {
        return new ModeAbility(roleName, supportFunctionList, supportSizeObject);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModeAbility)) {
            return false;
        }
        ModeAbility modeAbility = (ModeAbility) other;
        return l.a(this.f18297a, modeAbility.f18297a) && l.a(this.b, modeAbility.b) && l.a(this.f18298c, modeAbility.f18298c);
    }

    public final int hashCode() {
        String str = this.f18297a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        SupportSizeObject supportSizeObject = this.f18298c;
        return iHashCode2 + (supportSizeObject != null ? supportSizeObject.hashCode() : 0);
    }

    public final String toString() {
        return "ModeAbility(roleName=" + this.f18297a + ", supportFunctionList=" + this.b + ", supportSizeObject=" + this.f18298c + ")";
    }
}
