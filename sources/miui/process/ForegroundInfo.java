package miui.process;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class ForegroundInfo implements Parcelable {
    public static final Parcelable.Creator<ForegroundInfo> CREATOR = new Parcelable.Creator<ForegroundInfo>() { // from class: miui.process.ForegroundInfo.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        @Override // android.os.Parcelable.Creator
        public ForegroundInfo createFromParcel(Parcel parcel) {
            return new ForegroundInfo(parcel, 0);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        @Override // android.os.Parcelable.Creator
        public ForegroundInfo[] newArray(int i10) {
            return new ForegroundInfo[i10];
        }
    };
    public static final int FLAG_FOREGROUND_COLD_START = 1;
    public int mFlags;
    public String mForegroundPackageName;
    public int mForegroundPid;
    public int mForegroundUid;
    public String mLastForegroundPackageName;
    public int mLastForegroundPid;
    public int mLastForegroundUid;
    public String mMultiWindowForegroundPackageName;
    public int mMultiWindowForegroundUid;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 android.os.Parcel) A[MD:(android.os.Parcel):void (m)] (LINE:1) call: miui.process.ForegroundInfo.<init>(android.os.Parcel):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ForegroundInfo(Parcel parcel, int i10) {
        this(parcel);
    }

    public void addFlags(int i10) {
        this.mFlags = i10 | this.mFlags;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isColdStart() {
        return (this.mFlags & 1) != 0;
    }

    public void resetFlags() {
        this.mFlags = 0;
    }

    public String toString() {
        return "ForegroundInfo{mForegroundPackageName='" + this.mForegroundPackageName + "', mForegroundUid=" + this.mForegroundUid + ", mForegroundPid=" + this.mForegroundPid + ", mLastForegroundPackageName='" + this.mLastForegroundPackageName + "', mLastForegroundUid=" + this.mLastForegroundUid + ", mLastForegroundPid=" + this.mLastForegroundPid + ", mMultiWindowForegroundPackageName='" + this.mMultiWindowForegroundPackageName + "', mMultiWindowForegroundUid=" + this.mMultiWindowForegroundUid + ", mFlags=" + Integer.toHexString(this.mFlags) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.mForegroundPackageName);
        parcel.writeInt(this.mForegroundUid);
        parcel.writeInt(this.mForegroundPid);
        parcel.writeString(this.mLastForegroundPackageName);
        parcel.writeInt(this.mLastForegroundUid);
        parcel.writeInt(this.mLastForegroundPid);
        parcel.writeString(this.mMultiWindowForegroundPackageName);
        parcel.writeInt(this.mMultiWindowForegroundUid);
        parcel.writeInt(this.mFlags);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ForegroundInfo() {
        this.mForegroundUid = -1;
        this.mForegroundPid = -1;
        this.mLastForegroundUid = -1;
        this.mLastForegroundPid = -1;
        this.mMultiWindowForegroundUid = -1;
    }

    public ForegroundInfo(ForegroundInfo foregroundInfo) {
        this.mForegroundUid = -1;
        this.mForegroundPid = -1;
        this.mLastForegroundUid = -1;
        this.mLastForegroundPid = -1;
        this.mMultiWindowForegroundUid = -1;
        this.mForegroundPackageName = foregroundInfo.mForegroundPackageName;
        this.mForegroundUid = foregroundInfo.mForegroundUid;
        this.mForegroundPid = foregroundInfo.mForegroundPid;
        this.mLastForegroundPackageName = foregroundInfo.mLastForegroundPackageName;
        this.mLastForegroundUid = foregroundInfo.mLastForegroundUid;
        this.mLastForegroundPid = foregroundInfo.mLastForegroundPid;
        this.mMultiWindowForegroundPackageName = foregroundInfo.mMultiWindowForegroundPackageName;
        this.mMultiWindowForegroundUid = foregroundInfo.mMultiWindowForegroundUid;
        this.mFlags = foregroundInfo.mFlags;
    }

    private ForegroundInfo(Parcel parcel) {
        this.mForegroundUid = -1;
        this.mForegroundPid = -1;
        this.mLastForegroundUid = -1;
        this.mLastForegroundPid = -1;
        this.mMultiWindowForegroundUid = -1;
        this.mForegroundPackageName = parcel.readString();
        this.mForegroundUid = parcel.readInt();
        this.mForegroundPid = parcel.readInt();
        this.mLastForegroundPackageName = parcel.readString();
        this.mLastForegroundUid = parcel.readInt();
        this.mLastForegroundPid = parcel.readInt();
        this.mMultiWindowForegroundPackageName = parcel.readString();
        this.mMultiWindowForegroundUid = parcel.readInt();
        this.mFlags = parcel.readInt();
    }
}
