package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard;

import A.C0594m2;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.TextStatusData;
import com.android.camera.log.Log;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class DialogStatusData extends TextStatusData implements Parcelable {
    public static final Parcelable.Creator<DialogStatusData> CREATOR = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f15279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f15280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f15281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f15282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f15284m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f15285n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextStatusData[] f15286o;

    public class a implements Parcelable.Creator<DialogStatusData> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DialogStatusData createFromParcel(Parcel parcel) {
            DialogStatusData dialogStatusData = new DialogStatusData();
            dialogStatusData.f15279h = parcel.readFloat();
            dialogStatusData.f15280i = parcel.readFloat();
            dialogStatusData.f15281j = parcel.readFloat();
            dialogStatusData.f15282k = parcel.readFloat();
            dialogStatusData.f15283l = parcel.readByte() != 0;
            dialogStatusData.f15284m = parcel.createIntArray();
            int i10 = parcel.readInt();
            Parcelable[] parcelableArr = null;
            if (i10 != -1) {
                try {
                    Class<?> cls = Class.forName(parcel.readString());
                    Parcelable[] parcelableArr2 = (Parcelable[]) Array.newInstance(cls, i10);
                    for (int i11 = 0; i11 < i10; i11++) {
                        try {
                            parcelableArr2[i11] = parcel.readParcelable(cls.getClassLoader());
                        } catch (ClassNotFoundException e) {
                            e = e;
                            parcelableArr = parcelableArr2;
                            Log.e("ParcelableGenericUtils", "readArray: ", e);
                            dialogStatusData.f15286o = (TextStatusData[]) parcelableArr;
                            dialogStatusData.f15285n = parcel.readString();
                            return dialogStatusData;
                        }
                    }
                    parcelableArr = parcelableArr2;
                } catch (ClassNotFoundException e2) {
                    e = e2;
                }
            }
            dialogStatusData.f15286o = (TextStatusData[]) parcelableArr;
            dialogStatusData.f15285n = parcel.readString();
            return dialogStatusData;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final DialogStatusData[] newArray(int i10) {
            return new DialogStatusData[i10];
        }
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.TextStatusData, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DialogStatusData{textStatusDatas=");
        sb2.append(Arrays.toString(this.f15286o));
        sb2.append(", itemPositionX=");
        sb2.append(this.f15279h);
        sb2.append(", itemPositionY=");
        sb2.append(this.f15280i);
        sb2.append(", itemScale=");
        sb2.append(this.f15281j);
        sb2.append(", itemDegree=");
        sb2.append(this.f15282k);
        sb2.append(", isReverseColor=");
        sb2.append(this.f15283l);
        sb2.append(", mIsWatermark=false, mSubstrateColors=");
        sb2.append(Arrays.toString(this.f15284m));
        sb2.append(", mName='");
        sb2.append(this.f15285n);
        sb2.append("', color=");
        sb2.append(this.f15333a);
        sb2.append(", text='");
        sb2.append(this.f15336g);
        sb2.append("', isSubstrate=");
        sb2.append(this.f15335f);
        sb2.append(", textShadow=");
        sb2.append(this.d);
        sb2.append(", isStroke=");
        sb2.append(this.e);
        sb2.append(", textBold=");
        sb2.append(this.f15334c);
        sb2.append(", textStyle=null, transparentProgress=");
        return C0594m2.g(sb2, ", gradientsColor=0}", this.b);
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.TextStatusData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f15279h);
        parcel.writeFloat(this.f15280i);
        parcel.writeFloat(this.f15281j);
        parcel.writeFloat(this.f15282k);
        parcel.writeByte(this.f15283l ? (byte) 1 : (byte) 0);
        parcel.writeIntArray(this.f15284m);
        parcel.writeString(this.f15285n);
        TextStatusData[] textStatusDataArr = this.f15286o;
        if (textStatusDataArr == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(textStatusDataArr.length);
        parcel.writeString(TextStatusData.class.getName());
        for (TextStatusData textStatusData : textStatusDataArr) {
            parcel.writeParcelable(textStatusData, i10);
        }
    }
}
