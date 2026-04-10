package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle;

import A.C0594m2;
import Hg.g;
import Z2.b;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class TextStyle extends b implements Parcelable, Comparable<TextStyle> {
    public static final Parcelable.Creator<TextStyle> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Typeface f15345f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15347h;
    public int e = R.string.g46;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15346g = 0;

    public class a implements Parcelable.Creator<TextStyle> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TextStyle createFromParcel(Parcel parcel) {
            TextStyle textStyle = new TextStyle();
            textStyle.e = R.string.g46;
            textStyle.f15346g = 0;
            textStyle.e = parcel.readInt();
            textStyle.f15346g = parcel.readInt();
            return textStyle;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final TextStyle[] newArray(int i10) {
            return new TextStyle[i10];
        }
    }

    public static TextStyle j() {
        TextStyle textStyle = new TextStyle();
        textStyle.f15346g = 1;
        textStyle.b = "type_local";
        textStyle.e = R.string.g46;
        textStyle.f10413c = Global.getContext().getString(R.string.g46);
        textStyle.f15345f = Typeface.create("mipro-medium", 0);
        return textStyle;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(@NonNull TextStyle textStyle) {
        return this.f15347h - textStyle.f15347h;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextStyle textStyle = (TextStyle) obj;
        Typeface typeface = textStyle.f15345f;
        Typeface typeface2 = this.f15345f;
        return (typeface == typeface2 || typeface.equals(typeface2)) && TextUtils.equals((String) this.b, (String) textStyle.b) && TextUtils.equals((String) this.f10413c, (String) textStyle.f10413c);
    }

    public String h() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(g.f3582a);
        return C0594m2.c(0L, File.separator, sb2);
    }

    public final String i() {
        return h() + ".ttf";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.e);
        parcel.writeInt(this.f15346g);
    }
}
