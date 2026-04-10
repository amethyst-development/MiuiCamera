package com.xiaomi.camera.cloudfilter.entity;

import A.W;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/ModeCategory;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterItem;", "", "modeType", "", "filterList", "", "name", "", "<init>", "(ILjava/util/List;Ljava/lang/String;)V", "getModeType", "()I", "getFilterList", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModeCategory<T extends CloudFilterItem> {
    private final List<T> filterList;
    private final int modeType;
    private final String name;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends T extends com.xiaomi.camera.cloudfilter.entity.CloudFilterItem> */
    /* JADX WARN: Multi-variable type inference failed */
    public ModeCategory(int i10, List<? extends T> filterList, String name) {
        l.f(filterList, "filterList");
        l.f(name, "name");
        this.modeType = i10;
        this.filterList = filterList;
        this.name = name;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.xiaomi.camera.cloudfilter.entity.ModeCategory */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModeCategory copy$default(ModeCategory modeCategory, int i10, List list, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = modeCategory.modeType;
        }
        if ((i11 & 2) != 0) {
            list = modeCategory.filterList;
        }
        if ((i11 & 4) != 0) {
            str = modeCategory.name;
        }
        return modeCategory.copy(i10, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getModeType() {
        return this.modeType;
    }

    public final List<T> component2() {
        return this.filterList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final ModeCategory<T> copy(int modeType, List<? extends T> filterList, String name) {
        l.f(filterList, "filterList");
        l.f(name, "name");
        return new ModeCategory<>(modeType, filterList, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModeCategory)) {
            return false;
        }
        ModeCategory modeCategory = (ModeCategory) other;
        return this.modeType == modeCategory.modeType && l.a(this.filterList, modeCategory.filterList) && l.a(this.name, modeCategory.name);
    }

    public final List<T> getFilterList() {
        return this.filterList;
    }

    public final int getModeType() {
        return this.modeType;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + ((this.filterList.hashCode() + (Integer.hashCode(this.modeType) * 31)) * 31);
    }

    public String toString() {
        int i10 = this.modeType;
        List<T> list = this.filterList;
        String str = this.name;
        StringBuilder sb2 = new StringBuilder("ModeCategory(modeType=");
        sb2.append(i10);
        sb2.append(", filterList=");
        sb2.append(list);
        sb2.append(", name=");
        return W.h(sb2, str, ")");
    }
}
