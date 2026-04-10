package com.xiaomi.camera.cloudconfig.mivi.data.entity;

import P8.k;
import P8.m;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@m(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/Preview;", "", "width", "", "height", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getWidth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeight", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/xiaomi/camera/cloudconfig/mivi/data/entity/Preview;", "equals", "", "other", "hashCode", "toString", "", "cloudconfig-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Preview {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f18309a;
    public final Integer b;

    public Preview(@k(name = "width") Integer num, @k(name = "height") Integer num2) {
        this.f18309a = num;
        this.b = num2;
    }

    public final Preview copy(@k(name = "width") Integer width, @k(name = "height") Integer height) {
        return new Preview(width, height);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Preview)) {
            return false;
        }
        Preview preview = (Preview) other;
        return l.a(this.f18309a, preview.f18309a) && l.a(this.b, preview.b);
    }

    public final int hashCode() {
        Integer num = this.f18309a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Preview(width=" + this.f18309a + ", height=" + this.b + ")";
    }
}
