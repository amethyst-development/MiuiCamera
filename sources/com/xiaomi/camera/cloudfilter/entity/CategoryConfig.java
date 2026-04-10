package com.xiaomi.camera.cloudfilter.entity;

import P8.k;
import P8.m;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CategoryConfig;", "Ljava/io/Serializable;", "translation", "", "categoryList", "", "Lcom/xiaomi/camera/cloudfilter/entity/CategoryFilter;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTranslation", "()Ljava/lang/String;", "getCategoryList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CategoryConfig implements Serializable {
    private static final long serialVersionUID = 1;
    private final List<CategoryFilter> categoryList;
    private final String translation;

    public CategoryConfig(@k(name = "translation") String translation, @k(name = "categoryList") List<CategoryFilter> categoryList) {
        l.f(translation, "translation");
        l.f(categoryList, "categoryList");
        this.translation = translation;
        this.categoryList = categoryList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.xiaomi.camera.cloudfilter.entity.CategoryConfig */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategoryConfig copy$default(CategoryConfig categoryConfig, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = categoryConfig.translation;
        }
        if ((i10 & 2) != 0) {
            list = categoryConfig.categoryList;
        }
        return categoryConfig.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    public final List<CategoryFilter> component2() {
        return this.categoryList;
    }

    public final CategoryConfig copy(@k(name = "translation") String translation, @k(name = "categoryList") List<CategoryFilter> categoryList) {
        l.f(translation, "translation");
        l.f(categoryList, "categoryList");
        return new CategoryConfig(translation, categoryList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryConfig)) {
            return false;
        }
        CategoryConfig categoryConfig = (CategoryConfig) other;
        return l.a(this.translation, categoryConfig.translation) && l.a(this.categoryList, categoryConfig.categoryList);
    }

    public final List<CategoryFilter> getCategoryList() {
        return this.categoryList;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public int hashCode() {
        return this.categoryList.hashCode() + (this.translation.hashCode() * 31);
    }

    public String toString() {
        return "CategoryConfig(translation=" + this.translation + ", categoryList=" + this.categoryList + ")";
    }
}
