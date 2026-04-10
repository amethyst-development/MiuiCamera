package com.xiaomi.camera.cloudfilter.entity;

import P8.k;
import P8.m;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B5\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterData;", "Ljava/io/Serializable;", "categoryConfig", "Lcom/xiaomi/camera/cloudfilter/entity/CategoryConfig;", "filterConfig", "Lcom/xiaomi/camera/cloudfilter/entity/FilterConfig;", "moduleConfig", "Lcom/xiaomi/camera/cloudfilter/entity/ModuleConfig;", "data", "", "Lcom/xiaomi/camera/cloudfilter/entity/DataFilter;", "<init>", "(Lcom/xiaomi/camera/cloudfilter/entity/CategoryConfig;Lcom/xiaomi/camera/cloudfilter/entity/FilterConfig;Lcom/xiaomi/camera/cloudfilter/entity/ModuleConfig;Ljava/util/List;)V", "getCategoryConfig", "()Lcom/xiaomi/camera/cloudfilter/entity/CategoryConfig;", "getFilterConfig", "()Lcom/xiaomi/camera/cloudfilter/entity/FilterConfig;", "getModuleConfig", "()Lcom/xiaomi/camera/cloudfilter/entity/ModuleConfig;", "getData", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CloudFilterData implements Serializable {
    private static final long serialVersionUID = 1;
    private final CategoryConfig categoryConfig;
    private final List<DataFilter> data;
    private final FilterConfig filterConfig;
    private final ModuleConfig moduleConfig;

    public CloudFilterData(@k(name = "categoryConfig") CategoryConfig categoryConfig, @k(name = "filterConfig") FilterConfig filterConfig, @k(name = "moduleConfig") ModuleConfig moduleConfig, @k(name = "data") List<DataFilter> data) {
        l.f(categoryConfig, "categoryConfig");
        l.f(filterConfig, "filterConfig");
        l.f(moduleConfig, "moduleConfig");
        l.f(data, "data");
        this.categoryConfig = categoryConfig;
        this.filterConfig = filterConfig;
        this.moduleConfig = moduleConfig;
        this.data = data;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.xiaomi.camera.cloudfilter.entity.CloudFilterData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CloudFilterData copy$default(CloudFilterData cloudFilterData, CategoryConfig categoryConfig, FilterConfig filterConfig, ModuleConfig moduleConfig, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            categoryConfig = cloudFilterData.categoryConfig;
        }
        if ((i10 & 2) != 0) {
            filterConfig = cloudFilterData.filterConfig;
        }
        if ((i10 & 4) != 0) {
            moduleConfig = cloudFilterData.moduleConfig;
        }
        if ((i10 & 8) != 0) {
            list = cloudFilterData.data;
        }
        return cloudFilterData.copy(categoryConfig, filterConfig, moduleConfig, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CategoryConfig getCategoryConfig() {
        return this.categoryConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ModuleConfig getModuleConfig() {
        return this.moduleConfig;
    }

    public final List<DataFilter> component4() {
        return this.data;
    }

    public final CloudFilterData copy(@k(name = "categoryConfig") CategoryConfig categoryConfig, @k(name = "filterConfig") FilterConfig filterConfig, @k(name = "moduleConfig") ModuleConfig moduleConfig, @k(name = "data") List<DataFilter> data) {
        l.f(categoryConfig, "categoryConfig");
        l.f(filterConfig, "filterConfig");
        l.f(moduleConfig, "moduleConfig");
        l.f(data, "data");
        return new CloudFilterData(categoryConfig, filterConfig, moduleConfig, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudFilterData)) {
            return false;
        }
        CloudFilterData cloudFilterData = (CloudFilterData) other;
        return l.a(this.categoryConfig, cloudFilterData.categoryConfig) && l.a(this.filterConfig, cloudFilterData.filterConfig) && l.a(this.moduleConfig, cloudFilterData.moduleConfig) && l.a(this.data, cloudFilterData.data);
    }

    public final CategoryConfig getCategoryConfig() {
        return this.categoryConfig;
    }

    public final List<DataFilter> getData() {
        return this.data;
    }

    public final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }

    public final ModuleConfig getModuleConfig() {
        return this.moduleConfig;
    }

    public int hashCode() {
        return this.data.hashCode() + ((this.moduleConfig.hashCode() + ((this.filterConfig.hashCode() + (this.categoryConfig.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "CloudFilterData(categoryConfig=" + this.categoryConfig + ", filterConfig=" + this.filterConfig + ", moduleConfig=" + this.moduleConfig + ", data=" + this.data + ")";
    }
}
