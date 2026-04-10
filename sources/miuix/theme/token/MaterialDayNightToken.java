package miuix.theme.token;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public class MaterialDayNightToken implements Parcelable {
    public static final Parcelable.Creator<MaterialDayNightToken> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialToken f26543a;
    public final MaterialToken b;

    public class a implements Parcelable.Creator<MaterialDayNightToken> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final MaterialDayNightToken createFromParcel(Parcel parcel) {
            return new MaterialDayNightToken(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final MaterialDayNightToken[] newArray(int i10) {
            return new MaterialDayNightToken[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MaterialDayNightToken(Parcel parcel) {
        int i10 = parcel.readInt();
        if (i10 < 1) {
            this.f26543a = null;
            this.b = null;
        } else if (i10 == 1) {
            this.f26543a = new MaterialToken(parcel);
            this.b = null;
        } else {
            this.f26543a = new MaterialToken(parcel);
            this.b = new MaterialToken(parcel);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        MaterialToken materialToken = this.b;
        MaterialToken materialToken2 = this.f26543a;
        if (materialToken2 != null && materialToken != null) {
            parcel.writeInt(2);
            materialToken2.writeToParcel(parcel, i10);
            materialToken.writeToParcel(parcel, i10);
        } else if (materialToken2 != null) {
            parcel.writeInt(1);
            materialToken2.writeToParcel(parcel, i10);
        } else if (materialToken == null) {
            parcel.writeInt(0);
        }
    }

    public MaterialDayNightToken(MaterialToken materialToken) {
        this.f26543a = materialToken;
        this.b = null;
    }

    public MaterialDayNightToken(MaterialToken materialToken, MaterialToken materialToken2) {
        this.f26543a = materialToken;
        this.b = materialToken2;
    }
}
