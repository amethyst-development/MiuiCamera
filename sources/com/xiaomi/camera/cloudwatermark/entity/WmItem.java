package com.xiaomi.camera.cloudwatermark.entity;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0019\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B»\u0001\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0003\u0010\n\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\f\u001a\u00020\u0003\u0012\b\b\u0003\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0003\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0003\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0003\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u000e\b\u0003\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0003\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0003\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*¨\u0006-"}, d2 = {"Lcom/xiaomi/camera/cloudwatermark/entity/WmItem;", "Ljava/io/Serializable;", "watermarkId", "", "name", "contentNameIds", "", "validFrom", "", "validTo", "imgUrl", "resUrl", "watermarkItemTranslate", "downloadSilently", "", "supportDeviceList", "unSupportDeviceList", "supportRegions", "unSupportRegions", "minWmVer", "", "minMiviPlgVer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;FF)V", "getWatermarkId", "()Ljava/lang/String;", "getName", "getContentNameIds", "()Ljava/util/List;", "getValidFrom", "()J", "getValidTo", "getImgUrl", "getResUrl", "getWatermarkItemTranslate", "getDownloadSilently", "()Z", "getSupportDeviceList", "getUnSupportDeviceList", "getSupportRegions", "getUnSupportRegions", "getMinWmVer", "()F", "getMinMiviPlgVer", "Companion", "cloud-watermark_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmItem implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18328a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f18329c;
    public final long d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f18332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f18333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<String> f18334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<String> f18335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List<String> f18336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<String> f18337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f18338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f18339o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WmItem() {
        this(null, null, null, 0L, 0L, null, null, null, false, null, null, null, null, 0.0f, 0.0f, 32767, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public WmItem(@k(name = "watermarkId") String watermarkId, @k(name = "name") String name, @k(name = "contentNameIds") List<String> contentNameIds, @k(name = "validFrom") long j10, @k(name = "validTo") long j11, @k(name = "imgUrl") String imgUrl, @k(name = "resUrl") String resUrl, @k(name = "watermarkItemTranslate") String watermarkItemTranslate, @k(name = "downloadSilently") boolean z4, @k(name = "supportDeviceList") List<String> supportDeviceList, @k(name = "unSupportDeviceList") List<String> unSupportDeviceList, @k(name = "supportRegions") List<String> supportRegions, @k(name = "unSupportRegions") List<String> unSupportRegions, @k(name = "minWmVer") float f10, @k(name = "minMiviPlgVer") float f11) {
        l.f(watermarkId, "watermarkId");
        l.f(name, "name");
        l.f(contentNameIds, "contentNameIds");
        l.f(imgUrl, "imgUrl");
        l.f(resUrl, "resUrl");
        l.f(watermarkItemTranslate, "watermarkItemTranslate");
        l.f(supportDeviceList, "supportDeviceList");
        l.f(unSupportDeviceList, "unSupportDeviceList");
        l.f(supportRegions, "supportRegions");
        l.f(unSupportRegions, "unSupportRegions");
        this.f18328a = watermarkId;
        this.b = name;
        this.f18329c = contentNameIds;
        this.d = j10;
        this.e = j11;
        this.f18330f = imgUrl;
        this.f18331g = resUrl;
        this.f18332h = watermarkItemTranslate;
        this.f18333i = z4;
        this.f18334j = supportDeviceList;
        this.f18335k = unSupportDeviceList;
        this.f18336l = supportRegions;
        this.f18337m = unSupportRegions;
        this.f18338n = f10;
        this.f18339o = f11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WmItem(String str, String str2, List list, long j10, long j11, String str3, String str4, String str5, boolean z4, List list2, List list3, List list4, List list5, float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String str6 = (i10 & 1) != 0 ? "" : str;
        String str7 = (i10 & 2) != 0 ? "" : str2;
        int i11 = i10 & 4;
        w wVar = w.f10168a;
        this(str6, str7, i11 != 0 ? wVar : list, (i10 & 8) != 0 ? 0L : j10, (i10 & 16) == 0 ? j11 : 0L, (i10 & 32) != 0 ? "" : str3, (i10 & 64) != 0 ? "" : str4, (i10 & 128) == 0 ? str5 : "", (i10 & 256) != 0 ? false : z4, (i10 & 512) != 0 ? wVar : list2, (i10 & 1024) != 0 ? wVar : list3, (i10 & 2048) != 0 ? wVar : list4, (i10 & 4096) != 0 ? wVar : list5, (i10 & 8192) != 0 ? 0.0f : f10, (i10 & 16384) == 0 ? f11 : 0.0f);
    }
}
