package com.xiaomi.camera.cloudfilter.entity;

import A.C0542c0;
import A3.H2;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B!\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\u000e\u0010\u0019\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J2\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/FilterData;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterItem;", "", "data", "progress", "", "downloadState", "", "<init>", "(Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterItem;Ljava/lang/String;I)V", "getData", "()Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterItem;", "Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterItem;", "getProgress", "()Ljava/lang/String;", "setProgress", "(Ljava/lang/String;)V", "getDownloadState", "()I", "setDownloadState", "(I)V", "equals", "", "other", "component1", "component2", "component3", "copy", "(Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterItem;Ljava/lang/String;I)Lcom/xiaomi/camera/cloudfilter/entity/FilterData;", "hashCode", "toString", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FilterData<T extends CloudFilterItem> {
    private final T data;
    private int downloadState;
    private String progress;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FilterData(T data, String progress, int i10) {
        l.f(data, "data");
        l.f(progress, "progress");
        this.data = data;
        this.progress = progress;
        this.downloadState = i10;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.xiaomi.camera.cloudfilter.entity.FilterData */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilterData copy$default(FilterData filterData, CloudFilterItem cloudFilterItem, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cloudFilterItem = filterData.data;
        }
        if ((i11 & 2) != 0) {
            str = filterData.progress;
        }
        if ((i11 & 4) != 0) {
            i10 = filterData.downloadState;
        }
        return filterData.copy(cloudFilterItem, str, i10);
    }

    public final T component1() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDownloadState() {
        return this.downloadState;
    }

    public final FilterData<T> copy(T data, String progress, int downloadState) {
        l.f(data, "data");
        l.f(progress, "progress");
        return new FilterData<>(data, progress, downloadState);
    }

    public boolean equals(Object other) {
        if (equals(other)) {
            return true;
        }
        if (!(other instanceof FilterData)) {
            return false;
        }
        FilterData filterData = (FilterData) other;
        return l.a(this.data, filterData.data) && l.a(this.progress, filterData.progress) && this.downloadState == filterData.downloadState;
    }

    public final T getData() {
        return this.data;
    }

    public final int getDownloadState() {
        return this.downloadState;
    }

    public final String getProgress() {
        return this.progress;
    }

    public int hashCode() {
        return Integer.hashCode(this.downloadState) + H2.b(this.data.hashCode() * 31, 31, this.progress);
    }

    public final void setDownloadState(int i10) {
        this.downloadState = i10;
    }

    public final void setProgress(String str) {
        l.f(str, "<set-?>");
        this.progress = str;
    }

    public String toString() {
        T t10 = this.data;
        String str = this.progress;
        int i10 = this.downloadState;
        StringBuilder sb2 = new StringBuilder("FilterData(data=");
        sb2.append(t10);
        sb2.append(", progress=");
        sb2.append(str);
        sb2.append(", downloadState=");
        return C0542c0.k(sb2, ")", i10);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0008: CONSTRUCTOR 
      (r1v0 com.xiaomi.camera.cloudfilter.entity.CloudFilterItem)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:java.lang.String:0x0004: INVOKE (r1v0 com.xiaomi.camera.cloudfilter.entity.CloudFilterItem) VIRTUAL call: com.xiaomi.camera.cloudfilter.entity.CloudFilterItem.getInitValue():java.lang.String A[MD:():java.lang.String (m), WRAPPED] (LINE:5)) : (r2v0 java.lang.String))
      (r3v0 int)
     A[MD:(T extends com.xiaomi.camera.cloudfilter.entity.CloudFilterItem, java.lang.String, int):void (m)] (LINE:6) call: com.xiaomi.camera.cloudfilter.entity.FilterData.<init>(com.xiaomi.camera.cloudfilter.entity.CloudFilterItem, java.lang.String, int):void type: THIS */
    public /* synthetic */ FilterData(CloudFilterItem cloudFilterItem, String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudFilterItem, (i11 & 2) != 0 ? cloudFilterItem.getInitValue() : str, i10);
    }
}
