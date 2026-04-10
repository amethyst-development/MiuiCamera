package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0001\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0016\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/SupportSizeObject;", "", "preview", "", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/Preview;", "captureYuv", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/CaptureYuv;", "video", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/Video;", "capture", "Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/Capture;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPreview", "()Ljava/util/List;", "getCaptureYuv", "getVideo", "getCapture", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SupportSizeObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Preview> f18311a;
    public final List<CaptureYuv> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Video> f18312c;
    public final List<Capture> d;

    public SupportSizeObject(@k(name = "preview") List<Preview> list, @k(name = "captureYuv") List<CaptureYuv> list2, @k(name = "video") List<Video> list3, @k(name = "capture") List<Capture> list4) {
        this.f18311a = list;
        this.b = list2;
        this.f18312c = list3;
        this.d = list4;
    }

    public final SupportSizeObject copy(@k(name = "preview") List<Preview> preview, @k(name = "captureYuv") List<CaptureYuv> captureYuv, @k(name = "video") List<Video> video, @k(name = "capture") List<Capture> capture) {
        return new SupportSizeObject(preview, captureYuv, video, capture);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportSizeObject)) {
            return false;
        }
        SupportSizeObject supportSizeObject = (SupportSizeObject) other;
        return l.a(this.f18311a, supportSizeObject.f18311a) && l.a(this.b, supportSizeObject.b) && l.a(this.f18312c, supportSizeObject.f18312c) && l.a(this.d, supportSizeObject.d);
    }

    public final int hashCode() {
        List<Preview> list = this.f18311a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<CaptureYuv> list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Video> list3 = this.f18312c;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Capture> list4 = this.d;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        return "SupportSizeObject(preview=" + this.f18311a + ", captureYuv=" + this.b + ", video=" + this.f18312c + ", capture=" + this.d + ")";
    }
}
