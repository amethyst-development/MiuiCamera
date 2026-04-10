package android.support.v4.media.session;

import A.M;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10955a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10956c;
    public final float d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f10958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f10959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f10960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f10961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bundle f10962k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10963a;
        public final CharSequence b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10964c;
        public final Bundle d;

        public class a implements Parcelable.Creator<CustomAction> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        public CustomAction(Parcel parcel) {
            this.f10963a = parcel.readString();
            this.b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f10964c = parcel.readInt();
            this.d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.b) + ", mIcon=" + this.f10964c + ", mExtras=" + this.d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f10963a);
            TextUtils.writeToParcel(this.b, parcel, i10);
            parcel.writeInt(this.f10964c);
            parcel.writeBundle(this.d);
        }
    }

    public class a implements Parcelable.Creator<PlaybackStateCompat> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f10955a = parcel.readInt();
        this.b = parcel.readLong();
        this.d = parcel.readFloat();
        this.f10959h = parcel.readLong();
        this.f10956c = parcel.readLong();
        this.e = parcel.readLong();
        this.f10958g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f10960i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f10961j = parcel.readLong();
        this.f10962k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f10957f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f10955a);
        sb2.append(", position=");
        sb2.append(this.b);
        sb2.append(", buffered position=");
        sb2.append(this.f10956c);
        sb2.append(", speed=");
        sb2.append(this.d);
        sb2.append(", updated=");
        sb2.append(this.f10959h);
        sb2.append(", actions=");
        sb2.append(this.e);
        sb2.append(", error code=");
        sb2.append(this.f10957f);
        sb2.append(", error message=");
        sb2.append(this.f10958g);
        sb2.append(", custom actions=");
        sb2.append(this.f10960i);
        sb2.append(", active item id=");
        return M.e(this.f10961j, "}", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10955a);
        parcel.writeLong(this.b);
        parcel.writeFloat(this.d);
        parcel.writeLong(this.f10959h);
        parcel.writeLong(this.f10956c);
        parcel.writeLong(this.e);
        TextUtils.writeToParcel(this.f10958g, parcel, i10);
        parcel.writeTypedList(this.f10960i);
        parcel.writeLong(this.f10961j);
        parcel.writeBundle(this.f10962k);
        parcel.writeInt(this.f10957f);
    }
}
