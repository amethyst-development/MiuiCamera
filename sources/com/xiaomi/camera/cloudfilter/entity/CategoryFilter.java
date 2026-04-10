package com.xiaomi.camera.cloudfilter.entity;

import A.W;
import A3.H2;
import P8.k;
import P8.m;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CategoryFilter;", "Ljava/io/Serializable;", TtmlNode.ATTR_ID, "", "name", "", "nameId", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getNameId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CategoryFilter implements Serializable {
    private static final long serialVersionUID = 1;
    private final int id;
    private final String name;
    private final String nameId;

    public CategoryFilter(@k(name = TtmlNode.ATTR_ID) int i10, @k(name = "name") String name, @k(name = "nameId") String nameId) {
        l.f(name, "name");
        l.f(nameId, "nameId");
        this.id = i10;
        this.name = name;
        this.nameId = nameId;
    }

    public static /* synthetic */ CategoryFilter copy$default(CategoryFilter categoryFilter, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = categoryFilter.id;
        }
        if ((i11 & 2) != 0) {
            str = categoryFilter.name;
        }
        if ((i11 & 4) != 0) {
            str2 = categoryFilter.nameId;
        }
        return categoryFilter.copy(i10, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    public final CategoryFilter copy(@k(name = TtmlNode.ATTR_ID) int id2, @k(name = "name") String name, @k(name = "nameId") String nameId) {
        l.f(name, "name");
        l.f(nameId, "nameId");
        return new CategoryFilter(id2, name, nameId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryFilter)) {
            return false;
        }
        CategoryFilter categoryFilter = (CategoryFilter) other;
        return this.id == categoryFilter.id && l.a(this.name, categoryFilter.name) && l.a(this.nameId, categoryFilter.nameId);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public int hashCode() {
        return this.nameId.hashCode() + H2.b(Integer.hashCode(this.id) * 31, 31, this.name);
    }

    public String toString() {
        int i10 = this.id;
        String str = this.name;
        String str2 = this.nameId;
        StringBuilder sb2 = new StringBuilder("CategoryFilter(id=");
        sb2.append(i10);
        sb2.append(", name=");
        sb2.append(str);
        sb2.append(", nameId=");
        return W.h(sb2, str2, ")");
    }
}
