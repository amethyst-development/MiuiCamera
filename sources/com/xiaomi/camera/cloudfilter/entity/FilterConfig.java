package com.xiaomi.camera.cloudfilter.entity;

import P8.k;
import P8.m;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/FilterConfig;", "Ljava/io/Serializable;", "translation", "", "filterList", "", "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilter;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTranslation", "()Ljava/lang/String;", "getFilterList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FilterConfig implements Serializable {
    private static final long serialVersionUID = 1;
    private final List<CloudFilter> filterList;
    private final String translation;

    public FilterConfig(@k(name = "translation") String translation, @k(name = "filterList") List<CloudFilter> filterList) {
        l.f(translation, "translation");
        l.f(filterList, "filterList");
        this.translation = translation;
        this.filterList = filterList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.xiaomi.camera.cloudfilter.entity.FilterConfig */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterConfig copy$default(FilterConfig filterConfig, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = filterConfig.translation;
        }
        if ((i10 & 2) != 0) {
            list = filterConfig.filterList;
        }
        return filterConfig.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    public final List<CloudFilter> component2() {
        return this.filterList;
    }

    public final FilterConfig copy(@k(name = "translation") String translation, @k(name = "filterList") List<CloudFilter> filterList) {
        l.f(translation, "translation");
        l.f(filterList, "filterList");
        return new FilterConfig(translation, filterList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterConfig)) {
            return false;
        }
        FilterConfig filterConfig = (FilterConfig) other;
        return l.a(this.translation, filterConfig.translation) && l.a(this.filterList, filterConfig.filterList);
    }

    public final List<CloudFilter> getFilterList() {
        return this.filterList;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public int hashCode() {
        return this.filterList.hashCode() + (this.translation.hashCode() * 31);
    }

    public String toString() {
        return "FilterConfig(translation=" + this.translation + ", filterList=" + this.filterList + ")";
    }
}
