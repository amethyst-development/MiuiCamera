package com.xiaomi.camera.cloudfilter.database.entity;

import A.W;
import A3.H2;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Entity(tableName = "filter_resource_downloads")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/database/entity/ResourceDownloadInfo;", "", "filterId", "", "savedPath", "", "md5", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getFilterId", "()I", "getSavedPath", "()Ljava/lang/String;", "getMd5", TtmlNode.ATTR_ID, "getId", "setId", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResourceDownloadInfo {

    @ColumnInfo(name = "filterId")
    private final int filterId;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = TtmlNode.ATTR_ID)
    private int id;

    @ColumnInfo(name = "md5")
    private final String md5;

    @ColumnInfo(name = "savedPath")
    private final String savedPath;

    public ResourceDownloadInfo(int i10, String savedPath, String md5) {
        l.f(savedPath, "savedPath");
        l.f(md5, "md5");
        this.filterId = i10;
        this.savedPath = savedPath;
        this.md5 = md5;
    }

    public static /* synthetic */ ResourceDownloadInfo copy$default(ResourceDownloadInfo resourceDownloadInfo, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = resourceDownloadInfo.filterId;
        }
        if ((i11 & 2) != 0) {
            str = resourceDownloadInfo.savedPath;
        }
        if ((i11 & 4) != 0) {
            str2 = resourceDownloadInfo.md5;
        }
        return resourceDownloadInfo.copy(i10, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFilterId() {
        return this.filterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSavedPath() {
        return this.savedPath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    public final ResourceDownloadInfo copy(int filterId, String savedPath, String md5) {
        l.f(savedPath, "savedPath");
        l.f(md5, "md5");
        return new ResourceDownloadInfo(filterId, savedPath, md5);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceDownloadInfo)) {
            return false;
        }
        ResourceDownloadInfo resourceDownloadInfo = (ResourceDownloadInfo) other;
        return this.filterId == resourceDownloadInfo.filterId && l.a(this.savedPath, resourceDownloadInfo.savedPath) && l.a(this.md5, resourceDownloadInfo.md5);
    }

    public final int getFilterId() {
        return this.filterId;
    }

    public final int getId() {
        return this.id;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getSavedPath() {
        return this.savedPath;
    }

    public int hashCode() {
        return this.md5.hashCode() + H2.b(Integer.hashCode(this.filterId) * 31, 31, this.savedPath);
    }

    public final void setId(int i10) {
        this.id = i10;
    }

    public String toString() {
        int i10 = this.filterId;
        String str = this.savedPath;
        String str2 = this.md5;
        StringBuilder sb2 = new StringBuilder("ResourceDownloadInfo(filterId=");
        sb2.append(i10);
        sb2.append(", savedPath=");
        sb2.append(str);
        sb2.append(", md5=");
        return W.h(sb2, str2, ")");
    }
}
