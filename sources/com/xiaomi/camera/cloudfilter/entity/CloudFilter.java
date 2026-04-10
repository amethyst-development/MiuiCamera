package com.xiaomi.camera.cloudfilter.entity;

import A.X;
import A3.H2;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0001<B\u009f\u0001\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005\u0012\b\b\u0003\u0010\t\u001a\u00020\u0005\u0012\b\b\u0003\u0010\n\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0003\u0010\f\u001a\u00020\u0005\u0012\b\b\u0003\u0010\r\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u0005\u0012\u000e\b\u0003\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011\u0012\u000e\b\u0003\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011HÆ\u0003J¡\u0001\u00105\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u00052\b\b\u0003\u0010\u000b\u001a\u00020\u00052\b\b\u0003\u0010\f\u001a\u00020\u00052\b\b\u0003\u0010\r\u001a\u00020\u00052\b\b\u0003\u0010\u000e\u001a\u00020\u00052\b\b\u0003\u0010\u000f\u001a\u00020\u00052\u000e\b\u0003\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u000e\b\u0003\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\u0003HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%¨\u0006="}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CloudFilter;", "Ljava/io/Serializable;", "filterId", "", "imgUrl", "", "newImgUrl", "initValue", "renderType", "extra", "resUrl", "name", "nameId", "isLeicaFilter", "filterType", "filterTypeIconUrl", "supportDeviceList", "", "unSupportDeviceList", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getFilterId", "()I", "setFilterId", "(I)V", "getImgUrl", "()Ljava/lang/String;", "getNewImgUrl", "getInitValue", "getRenderType", "getExtra", "getResUrl", "getName", "getNameId", "getFilterType", "getFilterTypeIconUrl", "getSupportDeviceList", "()Ljava/util/List;", "getUnSupportDeviceList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CloudFilter implements Serializable {
    private static final long serialVersionUID = 1;
    private final String extra;
    private int filterId;
    private final String filterType;
    private final String filterTypeIconUrl;
    private final String imgUrl;
    private final String initValue;
    private final String isLeicaFilter;
    private final String name;
    private final String nameId;
    private final String newImgUrl;
    private final String renderType;
    private final String resUrl;
    private final List<String> supportDeviceList;
    private final List<String> unSupportDeviceList;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CloudFilter() {
        this(0, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFilterId() {
        return this.filterId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIsLeicaFilter() {
        return this.isLeicaFilter;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFilterType() {
        return this.filterType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFilterTypeIconUrl() {
        return this.filterTypeIconUrl;
    }

    public final List<String> component13() {
        return this.supportDeviceList;
    }

    public final List<String> component14() {
        return this.unSupportDeviceList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNewImgUrl() {
        return this.newImgUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInitValue() {
        return this.initValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRenderType() {
        return this.renderType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResUrl() {
        return this.resUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    public final CloudFilter copy(@k(name = "filterId") int filterId, @k(name = "imgUrl") String imgUrl, @k(name = "newImgUrl") String newImgUrl, @k(name = "initValue") String initValue, @k(name = "renderType") String renderType, @k(name = "extra") String extra, @k(name = "resUrl") String resUrl, @k(name = "name") String name, @k(name = "nameId") String nameId, @k(name = "isLeicaFilter") String isLeicaFilter, @k(name = "filterType") String filterType, @k(name = "filterTypeIconUrl") String filterTypeIconUrl, @k(name = "supportDeviceList") List<String> supportDeviceList, @k(name = "unSupportDeviceList") List<String> unSupportDeviceList) {
        l.f(imgUrl, "imgUrl");
        l.f(newImgUrl, "newImgUrl");
        l.f(initValue, "initValue");
        l.f(renderType, "renderType");
        l.f(extra, "extra");
        l.f(resUrl, "resUrl");
        l.f(name, "name");
        l.f(nameId, "nameId");
        l.f(isLeicaFilter, "isLeicaFilter");
        l.f(filterType, "filterType");
        l.f(filterTypeIconUrl, "filterTypeIconUrl");
        l.f(supportDeviceList, "supportDeviceList");
        l.f(unSupportDeviceList, "unSupportDeviceList");
        return new CloudFilter(filterId, imgUrl, newImgUrl, initValue, renderType, extra, resUrl, name, nameId, isLeicaFilter, filterType, filterTypeIconUrl, supportDeviceList, unSupportDeviceList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudFilter)) {
            return false;
        }
        CloudFilter cloudFilter = (CloudFilter) other;
        return this.filterId == cloudFilter.filterId && l.a(this.imgUrl, cloudFilter.imgUrl) && l.a(this.newImgUrl, cloudFilter.newImgUrl) && l.a(this.initValue, cloudFilter.initValue) && l.a(this.renderType, cloudFilter.renderType) && l.a(this.extra, cloudFilter.extra) && l.a(this.resUrl, cloudFilter.resUrl) && l.a(this.name, cloudFilter.name) && l.a(this.nameId, cloudFilter.nameId) && l.a(this.isLeicaFilter, cloudFilter.isLeicaFilter) && l.a(this.filterType, cloudFilter.filterType) && l.a(this.filterTypeIconUrl, cloudFilter.filterTypeIconUrl) && l.a(this.supportDeviceList, cloudFilter.supportDeviceList) && l.a(this.unSupportDeviceList, cloudFilter.unSupportDeviceList);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getFilterId() {
        return this.filterId;
    }

    public final String getFilterType() {
        return this.filterType;
    }

    public final String getFilterTypeIconUrl() {
        return this.filterTypeIconUrl;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final String getInitValue() {
        return this.initValue;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final String getNewImgUrl() {
        return this.newImgUrl;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final String getResUrl() {
        return this.resUrl;
    }

    public final List<String> getSupportDeviceList() {
        return this.supportDeviceList;
    }

    public final List<String> getUnSupportDeviceList() {
        return this.unSupportDeviceList;
    }

    public int hashCode() {
        return this.unSupportDeviceList.hashCode() + ((this.supportDeviceList.hashCode() + H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(Integer.hashCode(this.filterId) * 31, 31, this.imgUrl), 31, this.newImgUrl), 31, this.initValue), 31, this.renderType), 31, this.extra), 31, this.resUrl), 31, this.name), 31, this.nameId), 31, this.isLeicaFilter), 31, this.filterType), 31, this.filterTypeIconUrl)) * 31);
    }

    public final String isLeicaFilter() {
        return this.isLeicaFilter;
    }

    public final void setFilterId(int i10) {
        this.filterId = i10;
    }

    public String toString() {
        int i10 = this.filterId;
        String str = this.imgUrl;
        String str2 = this.newImgUrl;
        String str3 = this.initValue;
        String str4 = this.renderType;
        String str5 = this.extra;
        String str6 = this.resUrl;
        String str7 = this.name;
        String str8 = this.nameId;
        String str9 = this.isLeicaFilter;
        String str10 = this.filterType;
        String str11 = this.filterTypeIconUrl;
        List<String> list = this.supportDeviceList;
        List<String> list2 = this.unSupportDeviceList;
        StringBuilder sb2 = new StringBuilder("CloudFilter(filterId=");
        sb2.append(i10);
        sb2.append(", imgUrl=");
        sb2.append(str);
        sb2.append(", newImgUrl=");
        X.o(sb2, str2, ", initValue=", str3, ", renderType=");
        X.o(sb2, str4, ", extra=", str5, ", resUrl=");
        X.o(sb2, str6, ", name=", str7, ", nameId=");
        X.o(sb2, str8, ", isLeicaFilter=", str9, ", filterType=");
        X.o(sb2, str10, ", filterTypeIconUrl=", str11, ", supportDeviceList=");
        sb2.append(list);
        sb2.append(", unSupportDeviceList=");
        sb2.append(list2);
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CloudFilter(@k(name = "filterId") int i10, @k(name = "imgUrl") String imgUrl, @k(name = "newImgUrl") String newImgUrl, @k(name = "initValue") String initValue, @k(name = "renderType") String renderType, @k(name = "extra") String extra, @k(name = "resUrl") String resUrl, @k(name = "name") String name, @k(name = "nameId") String nameId, @k(name = "isLeicaFilter") String isLeicaFilter, @k(name = "filterType") String filterType, @k(name = "filterTypeIconUrl") String filterTypeIconUrl, @k(name = "supportDeviceList") List<String> supportDeviceList, @k(name = "unSupportDeviceList") List<String> unSupportDeviceList) {
        l.f(imgUrl, "imgUrl");
        l.f(newImgUrl, "newImgUrl");
        l.f(initValue, "initValue");
        l.f(renderType, "renderType");
        l.f(extra, "extra");
        l.f(resUrl, "resUrl");
        l.f(name, "name");
        l.f(nameId, "nameId");
        l.f(isLeicaFilter, "isLeicaFilter");
        l.f(filterType, "filterType");
        l.f(filterTypeIconUrl, "filterTypeIconUrl");
        l.f(supportDeviceList, "supportDeviceList");
        l.f(unSupportDeviceList, "unSupportDeviceList");
        this.filterId = i10;
        this.imgUrl = imgUrl;
        this.newImgUrl = newImgUrl;
        this.initValue = initValue;
        this.renderType = renderType;
        this.extra = extra;
        this.resUrl = resUrl;
        this.name = name;
        this.nameId = nameId;
        this.isLeicaFilter = isLeicaFilter;
        this.filterType = filterType;
        this.filterTypeIconUrl = filterTypeIconUrl;
        this.supportDeviceList = supportDeviceList;
        this.unSupportDeviceList = unSupportDeviceList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CloudFilter(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12 = (i11 & 1) != 0 ? 1 : i10;
        String str12 = (i11 & 2) != 0 ? "" : str;
        String str13 = (i11 & 4) != 0 ? "" : str2;
        String str14 = (i11 & 8) != 0 ? "100" : str3;
        String str15 = (i11 & 16) != 0 ? "LUT" : str4;
        String str16 = (i11 & 32) != 0 ? "" : str5;
        String str17 = (i11 & 64) != 0 ? "" : str6;
        String str18 = (i11 & 128) != 0 ? "" : str7;
        String str19 = (i11 & 256) != 0 ? "" : str8;
        String str20 = (i11 & 512) != 0 ? "false" : str9;
        String str21 = (i11 & 1024) != 0 ? "" : str10;
        String str22 = (i11 & 2048) == 0 ? str11 : "";
        int i13 = i11 & 4096;
        List list3 = w.f10168a;
        this(i12, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, i13 != 0 ? list3 : list, (i11 & 8192) == 0 ? list2 : list3);
    }
}
