package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class TextStatusData implements Parcelable {
    public static final Parcelable.Creator<TextStatusData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15333a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15334c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f15336g;

    public class a implements Parcelable.Creator<TextStatusData> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TextStatusData createFromParcel(Parcel parcel) {
            TextStatusData textStatusData = new TextStatusData();
            textStatusData.f15333a = parcel.readInt();
            textStatusData.b = parcel.readFloat();
            textStatusData.f15334c = parcel.readByte() != 0;
            textStatusData.d = parcel.readByte() != 0;
            textStatusData.e = parcel.readByte() != 0;
            textStatusData.f15335f = parcel.readByte() != 0;
            textStatusData.f15336g = parcel.readString();
            return textStatusData;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TextStatusData[] newArray(int i10) {
            return new TextStatusData[i10];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f15333a);
        parcel.writeFloat(this.b);
        parcel.writeByte(this.f15334c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f15336g);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f15335f ? (byte) 1 : (byte) 0);
    }
}
