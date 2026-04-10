package com.xiaomi.camera.cloudfilter.entity;

import A.C0594m2;
import A.M;
import P8.k;
import P8.m;
import Xe.w;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 BE\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/DataFilter;", "Ljava/io/Serializable;", "moduleName", "", "categoryType", "", "moduleType", "frontFilterList", "", "backFilterList", "<init>", "(Ljava/lang/String;IILjava/util/List;Ljava/util/List;)V", "getModuleName", "()Ljava/lang/String;", "getCategoryType", "()I", "getModuleType", "getFrontFilterList", "()Ljava/util/List;", "getBackFilterList", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DataFilter implements Serializable {
    private static final long serialVersionUID = 1;
    private final List<Integer> backFilterList;
    private final int categoryType;
    private final List<Integer> frontFilterList;
    private final String moduleName;
    private final int moduleType;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DataFilter(@k(name = "moduleName") String moduleName, @k(name = "categoryType") int i10, @k(name = "moduleType") int i11, @k(name = "frontFilterList") List<Integer> frontFilterList, @k(name = "backFilterList") List<Integer> backFilterList) {
        l.f(moduleName, "moduleName");
        l.f(frontFilterList, "frontFilterList");
        l.f(backFilterList, "backFilterList");
        this.moduleName = moduleName;
        this.categoryType = i10;
        this.moduleType = i11;
        this.frontFilterList = frontFilterList;
        this.backFilterList = backFilterList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.xiaomi.camera.cloudfilter.entity.DataFilter */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DataFilter copy$default(DataFilter dataFilter, String str, int i10, int i11, List list, List list2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = dataFilter.moduleName;
        }
        if ((i12 & 2) != 0) {
            i10 = dataFilter.categoryType;
        }
        int i13 = i10;
        if ((i12 & 4) != 0) {
            i11 = dataFilter.moduleType;
        }
        int i14 = i11;
        if ((i12 & 8) != 0) {
            list = dataFilter.frontFilterList;
        }
        List list3 = list;
        if ((i12 & 16) != 0) {
            list2 = dataFilter.backFilterList;
        }
        return dataFilter.copy(str, i13, i14, list3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCategoryType() {
        return this.categoryType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getModuleType() {
        return this.moduleType;
    }

    public final List<Integer> component4() {
        return this.frontFilterList;
    }

    public final List<Integer> component5() {
        return this.backFilterList;
    }

    public final DataFilter copy(@k(name = "moduleName") String moduleName, @k(name = "categoryType") int categoryType, @k(name = "moduleType") int moduleType, @k(name = "frontFilterList") List<Integer> frontFilterList, @k(name = "backFilterList") List<Integer> backFilterList) {
        l.f(moduleName, "moduleName");
        l.f(frontFilterList, "frontFilterList");
        l.f(backFilterList, "backFilterList");
        return new DataFilter(moduleName, categoryType, moduleType, frontFilterList, backFilterList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataFilter)) {
            return false;
        }
        DataFilter dataFilter = (DataFilter) other;
        return l.a(this.moduleName, dataFilter.moduleName) && this.categoryType == dataFilter.categoryType && this.moduleType == dataFilter.moduleType && l.a(this.frontFilterList, dataFilter.frontFilterList) && l.a(this.backFilterList, dataFilter.backFilterList);
    }

    public final List<Integer> getBackFilterList() {
        return this.backFilterList;
    }

    public final int getCategoryType() {
        return this.categoryType;
    }

    public final List<Integer> getFrontFilterList() {
        return this.frontFilterList;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public final int getModuleType() {
        return this.moduleType;
    }

    public int hashCode() {
        return this.backFilterList.hashCode() + ((this.frontFilterList.hashCode() + C0594m2.a(this.moduleType, C0594m2.a(this.categoryType, this.moduleName.hashCode() * 31, 31), 31)) * 31);
    }

    public String toString() {
        String str = this.moduleName;
        int i10 = this.categoryType;
        int i11 = this.moduleType;
        List<Integer> list = this.frontFilterList;
        List<Integer> list2 = this.backFilterList;
        StringBuilder sbH = M.h("DataFilter(moduleName=", str, ", categoryType=", i10, ", moduleType=");
        sbH.append(i11);
        sbH.append(", frontFilterList=");
        sbH.append(list);
        sbH.append(", backFilterList=");
        sbH.append(list2);
        sbH.append(")");
        return sbH.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DataFilter(String str, int i10, int i11, List list, List list2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        int i13 = i12 & 8;
        w wVar = w.f10168a;
        this(str, i10, i11, i13 != 0 ? wVar : list, (i12 & 16) != 0 ? wVar : list2);
    }
}
