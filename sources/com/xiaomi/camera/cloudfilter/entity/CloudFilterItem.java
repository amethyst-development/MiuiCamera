package com.xiaomi.camera.cloudfilter.entity;

import A.C0594m2;
import A.X;
import A3.H2;
import Cg.m;
import K2.j;
import Xe.w;
import android.os.Build;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.cloudfilter.constant.RenderType;
import com.xiaomi.camera.cloudfilter.util.DeviceHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b;\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 V2\u00020\u0001:\u0001VB³\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0006\u0010:\u001a\u00020\u0013J\u0010\u0010:\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0005H\u0002J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0013HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017HÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017HÆ\u0003J×\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017HÆ\u0001J\u0013\u0010Q\u001a\u00020\u00132\b\u0010R\u001a\u0004\u0018\u00010SHÖ\u0003J\t\u0010T\u001a\u00020\u0003HÖ\u0001J\t\u0010U\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0014\u0010\f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0014\u0010\u000f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u00102R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0014\u00108\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u001c¨\u0006W"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/CloudFilterItem;", "Lcom/xiaomi/camera/cloudfilter/entity/AbstractFilterItem;", "cameraId", "", "modeName", "", "modeType", "categoryType", "extra", "filterId", "imgUrl", "newImgUrl", "initValue", "name", "nameId", "renderType", "resUrl", "stringResUrl", "isLeicaFilter", "", "filterType", "filterTypeIconUrl", "supportDeviceList", "", "unSupportDeviceList", "<init>", "(ILjava/lang/String;IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCameraId", "()I", "setCameraId", "(I)V", "getModeName", "()Ljava/lang/String;", "setModeName", "(Ljava/lang/String;)V", "getModeType", "setModeType", "getCategoryType", "setCategoryType", "getExtra", "getFilterId", "setFilterId", "getImgUrl", "getNewImgUrl", "getInitValue", "getName", "getNameId", "getRenderType", "getResUrl", "getStringResUrl", "()Z", "getFilterType", "getFilterTypeIconUrl", "getSupportDeviceList", "()Ljava/util/List;", "getUnSupportDeviceList", TtmlNode.ATTR_ID, "getId", "supported", "device", "unSupported", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CloudFilterItem extends AbstractFilterItem {
    public static final String FILTER_TYPE_ALL = "*";
    public static final String FILTER_TYPE_LEICA = "leica_support_devices";
    public static final String FILTER_TYPE_NOT_LEICA = "not_leica_support_devices";
    private int cameraId;
    private int categoryType;
    private final String extra;
    private int filterId;
    private final String filterType;
    private final String filterTypeIconUrl;
    private final String imgUrl;
    private final String initValue;
    private final boolean isLeicaFilter;
    private String modeName;
    private int modeType;
    private final String name;
    private final String nameId;
    private final String newImgUrl;
    private final String renderType;
    private final String resUrl;
    private final String stringResUrl;
    private final List<String> supportDeviceList;
    private final List<String> unSupportDeviceList;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CloudFilterItem(int i10, String str, int i11, int i12, String str2, int i13, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z4, String str11, String str12, List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        int i15 = i14 & 131072;
        w wVar = w.f10168a;
        this(i10, str, i11, i12, str2, i13, str3, str4, str5, str6, str7, str8, str9, str10, z4, str11, str12, i15 != 0 ? wVar : list, (i14 & 262144) != 0 ? wVar : list2);
    }

    private final boolean unSupported(String device) {
        for (String str : this.unSupportDeviceList) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1290439632) {
                if (iHashCode != 42) {
                    if (iHashCode == 395163804 && str.equals(FILTER_TYPE_LEICA)) {
                        return DeviceHelper.isLeiCaDevice();
                    }
                } else if (str.equals(FILTER_TYPE_ALL)) {
                    return true;
                }
            } else if (str.equals(FILTER_TYPE_NOT_LEICA)) {
                return DeviceHelper.isNotLeiCaDevice();
            }
            if (m.I(device, str, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCameraId() {
        return this.cameraId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRenderType() {
        return this.renderType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getResUrl() {
        return this.resUrl;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getStringResUrl() {
        return this.stringResUrl;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsLeicaFilter() {
        return this.isLeicaFilter;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getFilterType() {
        return this.filterType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getFilterTypeIconUrl() {
        return this.filterTypeIconUrl;
    }

    public final List<String> component18() {
        return this.supportDeviceList;
    }

    public final List<String> component19() {
        return this.unSupportDeviceList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModeName() {
        return this.modeName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getModeType() {
        return this.modeType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCategoryType() {
        return this.categoryType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFilterId() {
        return this.filterId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNewImgUrl() {
        return this.newImgUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getInitValue() {
        return this.initValue;
    }

    public final CloudFilterItem copy(int cameraId, String modeName, int modeType, int categoryType, String extra, int filterId, String imgUrl, String newImgUrl, String initValue, String name, String nameId, String renderType, String resUrl, String stringResUrl, boolean isLeicaFilter, String filterType, String filterTypeIconUrl, List<String> supportDeviceList, List<String> unSupportDeviceList) {
        l.f(modeName, "modeName");
        l.f(extra, "extra");
        l.f(imgUrl, "imgUrl");
        l.f(newImgUrl, "newImgUrl");
        l.f(initValue, "initValue");
        l.f(name, "name");
        l.f(nameId, "nameId");
        l.f(renderType, "renderType");
        l.f(resUrl, "resUrl");
        l.f(stringResUrl, "stringResUrl");
        l.f(supportDeviceList, "supportDeviceList");
        l.f(unSupportDeviceList, "unSupportDeviceList");
        return new CloudFilterItem(cameraId, modeName, modeType, categoryType, extra, filterId, imgUrl, newImgUrl, initValue, name, nameId, renderType, resUrl, stringResUrl, isLeicaFilter, filterType, filterTypeIconUrl, supportDeviceList, unSupportDeviceList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudFilterItem)) {
            return false;
        }
        CloudFilterItem cloudFilterItem = (CloudFilterItem) other;
        return this.cameraId == cloudFilterItem.cameraId && l.a(this.modeName, cloudFilterItem.modeName) && this.modeType == cloudFilterItem.modeType && this.categoryType == cloudFilterItem.categoryType && l.a(this.extra, cloudFilterItem.extra) && this.filterId == cloudFilterItem.filterId && l.a(this.imgUrl, cloudFilterItem.imgUrl) && l.a(this.newImgUrl, cloudFilterItem.newImgUrl) && l.a(this.initValue, cloudFilterItem.initValue) && l.a(this.name, cloudFilterItem.name) && l.a(this.nameId, cloudFilterItem.nameId) && l.a(this.renderType, cloudFilterItem.renderType) && l.a(this.resUrl, cloudFilterItem.resUrl) && l.a(this.stringResUrl, cloudFilterItem.stringResUrl) && this.isLeicaFilter == cloudFilterItem.isLeicaFilter && l.a(this.filterType, cloudFilterItem.filterType) && l.a(this.filterTypeIconUrl, cloudFilterItem.filterTypeIconUrl) && l.a(this.supportDeviceList, cloudFilterItem.supportDeviceList) && l.a(this.unSupportDeviceList, cloudFilterItem.unSupportDeviceList);
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public int getCameraId() {
        return this.cameraId;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public int getCategoryType() {
        return this.categoryType;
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

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public int getId() {
        return this.filterId;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public String getInitValue() {
        return this.initValue;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public String getModeName() {
        return this.modeName;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public int getModeType() {
        return this.modeType;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public String getName() {
        return this.name;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final String getNewImgUrl() {
        return this.newImgUrl;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public String getRenderType() {
        return this.renderType;
    }

    public final String getResUrl() {
        return this.resUrl;
    }

    public final String getStringResUrl() {
        return this.stringResUrl;
    }

    public final List<String> getSupportDeviceList() {
        return this.supportDeviceList;
    }

    public final List<String> getUnSupportDeviceList() {
        return this.unSupportDeviceList;
    }

    public int hashCode() {
        int iE = j.e(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(H2.b(C0594m2.a(this.filterId, H2.b(C0594m2.a(this.categoryType, C0594m2.a(this.modeType, H2.b(Integer.hashCode(this.cameraId) * 31, 31, this.modeName), 31), 31), 31, this.extra), 31), 31, this.imgUrl), 31, this.newImgUrl), 31, this.initValue), 31, this.name), 31, this.nameId), 31, this.renderType), 31, this.resUrl), 31, this.stringResUrl), 31, this.isLeicaFilter);
        String str = this.filterType;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.filterTypeIconUrl;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        return this.unSupportDeviceList.hashCode() + ((this.supportDeviceList.hashCode() + ((iHashCode + iHashCode2) * 31)) * 31);
    }

    public final boolean isLeicaFilter() {
        return this.isLeicaFilter;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public void setCameraId(int i10) {
        this.cameraId = i10;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public void setCategoryType(int i10) {
        this.categoryType = i10;
    }

    public final void setFilterId(int i10) {
        this.filterId = i10;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public void setModeName(String str) {
        l.f(str, "<set-?>");
        this.modeName = str;
    }

    @Override // com.xiaomi.camera.cloudfilter.entity.AbstractFilterItem
    public void setModeType(int i10) {
        this.modeType = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean supported() {
        if (!RenderType.TYPE_LUT.isSupport(getRenderType()) && !RenderType.TYPE_ALGORITHM.isSupport(getRenderType())) {
            return false;
        }
        String str = Build.DEVICE;
        l.c(str);
        return supported(str) && !unSupported(str);
    }

    public String toString() {
        int i10 = this.cameraId;
        String str = this.modeName;
        int i11 = this.modeType;
        int i12 = this.categoryType;
        String str2 = this.extra;
        int i13 = this.filterId;
        String str3 = this.imgUrl;
        String str4 = this.newImgUrl;
        String str5 = this.initValue;
        String str6 = this.name;
        String str7 = this.nameId;
        String str8 = this.renderType;
        String str9 = this.resUrl;
        String str10 = this.stringResUrl;
        boolean z4 = this.isLeicaFilter;
        String str11 = this.filterType;
        String str12 = this.filterTypeIconUrl;
        List<String> list = this.supportDeviceList;
        List<String> list2 = this.unSupportDeviceList;
        StringBuilder sb2 = new StringBuilder("CloudFilterItem(cameraId=");
        sb2.append(i10);
        sb2.append(", modeName=");
        sb2.append(str);
        sb2.append(", modeType=");
        a.h(sb2, i11, ", categoryType=", i12, ", extra=");
        sb2.append(str2);
        sb2.append(", filterId=");
        sb2.append(i13);
        sb2.append(", imgUrl=");
        X.o(sb2, str3, ", newImgUrl=", str4, ", initValue=");
        X.o(sb2, str5, ", name=", str6, ", nameId=");
        X.o(sb2, str7, ", renderType=", str8, ", resUrl=");
        X.o(sb2, str9, ", stringResUrl=", str10, ", isLeicaFilter=");
        sb2.append(z4);
        sb2.append(", filterType=");
        sb2.append(str11);
        sb2.append(", filterTypeIconUrl=");
        sb2.append(str12);
        sb2.append(", supportDeviceList=");
        sb2.append(list);
        sb2.append(", unSupportDeviceList=");
        sb2.append(list2);
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CloudFilterItem(int i10, String modeName, int i11, int i12, String extra, int i13, String imgUrl, String newImgUrl, String initValue, String name, String nameId, String renderType, String resUrl, String stringResUrl, boolean z4, String str, String str2, List<String> supportDeviceList, List<String> unSupportDeviceList) {
        l.f(modeName, "modeName");
        l.f(extra, "extra");
        l.f(imgUrl, "imgUrl");
        l.f(newImgUrl, "newImgUrl");
        l.f(initValue, "initValue");
        l.f(name, "name");
        l.f(nameId, "nameId");
        l.f(renderType, "renderType");
        l.f(resUrl, "resUrl");
        l.f(stringResUrl, "stringResUrl");
        l.f(supportDeviceList, "supportDeviceList");
        l.f(unSupportDeviceList, "unSupportDeviceList");
        this.cameraId = i10;
        this.modeName = modeName;
        this.modeType = i11;
        this.categoryType = i12;
        this.extra = extra;
        this.filterId = i13;
        this.imgUrl = imgUrl;
        this.newImgUrl = newImgUrl;
        this.initValue = initValue;
        this.name = name;
        this.nameId = nameId;
        this.renderType = renderType;
        this.resUrl = resUrl;
        this.stringResUrl = stringResUrl;
        this.isLeicaFilter = z4;
        this.filterType = str;
        this.filterTypeIconUrl = str2;
        this.supportDeviceList = supportDeviceList;
        this.unSupportDeviceList = unSupportDeviceList;
    }

    private final boolean supported(String device) {
        for (String str : this.supportDeviceList) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1290439632) {
                if (iHashCode != 42) {
                    if (iHashCode == 395163804 && str.equals(FILTER_TYPE_LEICA)) {
                        return DeviceHelper.isLeiCaDevice();
                    }
                } else if (str.equals(FILTER_TYPE_ALL)) {
                    return true;
                }
            } else if (str.equals(FILTER_TYPE_NOT_LEICA)) {
                return DeviceHelper.isNotLeiCaDevice();
            }
            if (m.I(device, str, true)) {
                return true;
            }
        }
        return false;
    }
}
