package com.xiaomi.camera.upgrade;

import A3.H2;
import K2.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\t\u00102\u001a\u00020\u000eHÆ\u0003Jm\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0006\u00104\u001a\u00020\u0003J\u0013\u00105\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u0003HÖ\u0001J\t\u00109\u001a\u00020\u0005HÖ\u0001J\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010&\"\u0004\b'\u0010(¨\u0006?"}, d2 = {"Lcom/xiaomi/camera/upgrade/UpgradeBean;", "Landroid/os/Parcelable;", "status", "", "updateLog", "", "versionName", "versionCode", "", al.f19770I, "apkSize", "apkHash", "diffSize", "matchLanguage", "", "isForceUpgrade", "<init>", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JZZ)V", "getStatus", "()I", "setStatus", "(I)V", "getUpdateLog", "()Ljava/lang/String;", "setUpdateLog", "(Ljava/lang/String;)V", "getVersionName", "getVersionCode", "()J", "setVersionCode", "(J)V", "getPath", "getApkSize", "setApkSize", "getApkHash", "getDiffSize", "setDiffSize", "getMatchLanguage", "()Z", "setForceUpgrade", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "upgrade_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpgradeBean implements Parcelable {
    public static final Parcelable.Creator<UpgradeBean> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18572a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18573c;
    public long d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f18575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f18576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f18577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f18578j;

    public static final class a implements Parcelable.Creator<UpgradeBean> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final UpgradeBean createFromParcel(Parcel parcel) {
            l.f(parcel, "parcel");
            return new UpgradeBean(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final UpgradeBean[] newArray(int i10) {
            return new UpgradeBean[i10];
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x002c: CONSTRUCTOR 
      (r16v0 int)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r23v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? ("") : (r17v0 java.lang.String))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x000a: ARITH (r23v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? ("") : (r18v0 java.lang.String))
      (wrap:long:?: TERNARY null = ((wrap:int:0x0012: ARITH (r23v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (0 long) : (r19v0 long))
      ("")
      (wrap:long:?: TERNARY null = ((wrap:int:0x001c: ARITH (r23v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (0 long) : (r21v0 long))
      ("")
      (0 long)
      false
      false
     A[MD:(int, java.lang.String, java.lang.String, long, java.lang.String, long, java.lang.String, long, boolean, boolean):void (m)] (LINE:1) call: com.xiaomi.camera.upgrade.UpgradeBean.<init>(int, java.lang.String, java.lang.String, long, java.lang.String, long, java.lang.String, long, boolean, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ UpgradeBean(int i10, String str, String str2, long j10, long j11, int i11) {
        this(i10, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? 0L : j10, "", (i11 & 32) != 0 ? 0L : j11, "", 0L, false, false);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpgradeBean)) {
            return false;
        }
        UpgradeBean upgradeBean = (UpgradeBean) other;
        return this.f18572a == upgradeBean.f18572a && l.a(this.b, upgradeBean.b) && l.a(this.f18573c, upgradeBean.f18573c) && this.d == upgradeBean.d && l.a(this.e, upgradeBean.e) && this.f18574f == upgradeBean.f18574f && l.a(this.f18575g, upgradeBean.f18575g) && this.f18576h == upgradeBean.f18576h && this.f18577i == upgradeBean.f18577i && this.f18578j == upgradeBean.f18578j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18578j) + j.e(j.d(H2.b(j.d(H2.b(j.d(H2.b(H2.b(Integer.hashCode(this.f18572a) * 31, 31, this.b), 31, this.f18573c), 31, this.d), 31, this.e), 31, this.f18574f), 31, this.f18575g), 31, this.f18576h), 31, this.f18577i);
    }

    public final String toString() {
        return "UpgradeBean(status=" + this.f18572a + ", updateLog=" + this.b + ", versionName=" + this.f18573c + ", versionCode=" + this.d + ", path=" + this.e + ", apkSize=" + this.f18574f + ", apkHash=" + this.f18575g + ", diffSize=" + this.f18576h + ", matchLanguage=" + this.f18577i + ", isForceUpgrade=" + this.f18578j + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        l.f(dest, "dest");
        dest.writeInt(this.f18572a);
        dest.writeString(this.b);
        dest.writeString(this.f18573c);
        dest.writeLong(this.d);
        dest.writeString(this.e);
        dest.writeLong(this.f18574f);
        dest.writeString(this.f18575g);
        dest.writeLong(this.f18576h);
        dest.writeInt(this.f18577i ? 1 : 0);
        dest.writeInt(this.f18578j ? 1 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public UpgradeBean(int i10, String updateLog, String versionName, long j10, String path, long j11, String apkHash, long j12, boolean z4, boolean z7) {
        l.f(updateLog, "updateLog");
        l.f(versionName, "versionName");
        l.f(path, "path");
        l.f(apkHash, "apkHash");
        this.f18572a = i10;
        this.b = updateLog;
        this.f18573c = versionName;
        this.d = j10;
        this.e = path;
        this.f18574f = j11;
        this.f18575g = apkHash;
        this.f18576h = j12;
        this.f18577i = z4;
        this.f18578j = z7;
    }
}
