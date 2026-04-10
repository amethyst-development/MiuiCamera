package com.android.camera.fragment.film;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.camera.resource.BaseResourceItem;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import d0.j;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;
import t9.c;

/* JADX INFO: loaded from: classes2.dex */
public class FilmItem extends BaseResourceItem {
    public static final Parcelable.Creator<FilmItem> CREATOR;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap<String, Integer> f14173g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14174a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14175c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14176f;

    public class a implements Parcelable.Creator<FilmItem> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final FilmItem createFromParcel(Parcel parcel) {
            FilmItem filmItem = new FilmItem();
            filmItem.f14174a = parcel.readString();
            filmItem.f14175c = parcel.readString();
            filmItem.d = parcel.readString();
            filmItem.f14176f = parcel.readLong();
            filmItem.f15870id = parcel.readString();
            filmItem.versionCode = parcel.readInt();
            filmItem.uri = parcel.readString();
            filmItem.baseArchivesFolder = parcel.readString();
            filmItem.e = parcel.readString();
            return filmItem;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final FilmItem[] newArray(int i10) {
            return new FilmItem[i10];
        }
    }

    static {
        HashMap<String, Integer> map = new HashMap<>();
        f14173g = map;
        map.put("video_a", Integer.valueOf(c.film_video_a));
        map.put("video_b", Integer.valueOf(c.film_video_b));
        map.put("video_c", Integer.valueOf(c.film_video_c));
        map.put("video_d", Integer.valueOf(c.film_video_d));
        map.put("video_e", Integer.valueOf(c.film_video_e));
        map.put("video_f", Integer.valueOf(c.film_video_f));
        CREATOR = new a();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void fillDetailData(JSONObject jSONObject) {
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final String getIDPrefix() {
        return null;
    }

    public final String getName() {
        HashMap<String, Integer> map = f14173g;
        int iIntValue = map != null ? map.get(this.f15870id).intValue() : 0;
        if (iIntValue > 0) {
            this.f14174a = Global.getApplication().getResources().getString(iIntValue);
        }
        return this.f14174a;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void onDecompressFailed(String str, String str2) {
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void onDecompressFinished(String str, boolean z4) {
        this.baseArchivesFolder = str;
        this.f14175c = androidx.concurrent.futures.a.g(str, "cover.jpg");
        this.d = androidx.concurrent.futures.a.g(str, "preview.mov");
        this.e = androidx.concurrent.futures.a.g(str, "config.json");
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void parseSummaryData(JSONObject jSONObject, int i10) {
        this.index = i10;
        this.f15870id = jSONObject.optString(TtmlNode.ATTR_ID);
        this.uri = jSONObject.optString("uri");
        this.f14176f = jSONObject.optLong("duration");
        this.b = jSONObject.optString("version");
        this.f14174a = this.f15870id;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final boolean simpleVerification(String str) {
        File file = new File(str, "cover.jpg");
        File file2 = new File(str, "preview.mov");
        if (file.exists() && file2.exists()) {
            if (this.b.equals(Z.a.g().l("film_version" + this.f15870id, ""))) {
                return true;
            }
        }
        j jVarG = Z.a.g();
        jVarG.f();
        jVarG.q("film_version" + this.f15870id, this.b);
        jVarG.b();
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f14174a);
        parcel.writeString(this.f14175c);
        parcel.writeString(this.d);
        parcel.writeLong(this.f14176f);
        parcel.writeString(this.f15870id);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.uri);
        parcel.writeString(this.baseArchivesFolder);
        parcel.writeString(this.e);
    }
}
