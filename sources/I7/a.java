package I7;

import A3.H2;
import K2.j;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Entity(indices = {@Index(unique = true, value = {"ruleId"})}, tableName = "cloudConfigCache")
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ColumnInfo(name = "ruleId")
    public final String f3730a;

    @ColumnInfo(name = "version")
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColumnInfo(name = "moduleKey")
    public final String f3731c;

    @ColumnInfo(name = "content")
    public final String d;

    @PrimaryKey(autoGenerate = true)
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3732f;

    public a(String ruleId, String moduleKey, String content, long j10) {
        l.f(ruleId, "ruleId");
        l.f(moduleKey, "moduleKey");
        l.f(content, "content");
        this.f3730a = ruleId;
        this.b = j10;
        this.f3731c = moduleKey;
        this.d = content;
        this.f3732f = SessionDescription.SUPPORTED_SDP_VERSION;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f3730a, aVar.f3730a) && this.b == aVar.b && l.a(this.f3731c, aVar.f3731c) && l.a(this.d, aVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + H2.b(j.d(this.f3730a.hashCode() * 31, 31, this.b), 31, this.f3731c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DiskConfigBean(ruleId=");
        sb2.append(this.f3730a);
        sb2.append(", version=");
        sb2.append(this.b);
        sb2.append(", moduleKey=");
        sb2.append(this.f3731c);
        sb2.append(", content=");
        return androidx.appcompat.widget.a.h(sb2, this.d, ')');
    }
}
