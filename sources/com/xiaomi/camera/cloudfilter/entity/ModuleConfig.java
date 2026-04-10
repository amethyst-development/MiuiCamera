package com.xiaomi.camera.cloudfilter.entity;

import P8.k;
import P8.m;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/ModuleConfig;", "Ljava/io/Serializable;", "moduleList", "", "Lcom/xiaomi/camera/cloudfilter/entity/ModuleFilter;", "<init>", "(Ljava/util/List;)V", "getModuleList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModuleConfig implements Serializable {
    private static final long serialVersionUID = 1;
    private final List<ModuleFilter> moduleList;

    public ModuleConfig(@k(name = "moduleList") List<ModuleFilter> moduleList) {
        l.f(moduleList, "moduleList");
        this.moduleList = moduleList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.xiaomi.camera.cloudfilter.entity.ModuleConfig */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModuleConfig copy$default(ModuleConfig moduleConfig, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = moduleConfig.moduleList;
        }
        return moduleConfig.copy(list);
    }

    public final List<ModuleFilter> component1() {
        return this.moduleList;
    }

    public final ModuleConfig copy(@k(name = "moduleList") List<ModuleFilter> moduleList) {
        l.f(moduleList, "moduleList");
        return new ModuleConfig(moduleList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ModuleConfig) && l.a(this.moduleList, ((ModuleConfig) other).moduleList);
    }

    public final List<ModuleFilter> getModuleList() {
        return this.moduleList;
    }

    public int hashCode() {
        return this.moduleList.hashCode();
    }

    public String toString() {
        return "ModuleConfig(moduleList=" + this.moduleList + ")";
    }
}
