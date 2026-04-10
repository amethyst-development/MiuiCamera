package com.xiaomi.microfilm.vlog.vv;

import A.X;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.android.camera.resource.BaseResourceItem;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public class VVItem extends BaseResourceItem implements com.android.camera.data.data.l {
    public static final Parcelable.Creator<VVItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18951a;
    public transient int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18952c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f18954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f18955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f18956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f18957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f18958k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f18959l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f18960m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f18961n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f18962o = true;

    public class a implements Parcelable.Creator<VVItem> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final VVItem createFromParcel(Parcel parcel) {
            VVItem vVItem = new VVItem();
            vVItem.f18951a = parcel.readString();
            vVItem.f18952c = parcel.readString();
            vVItem.d = parcel.readString();
            vVItem.e = parcel.readString();
            vVItem.f18953f = parcel.readString();
            vVItem.f18954g = parcel.readString();
            vVItem.f18955h = parcel.readString();
            ArrayList arrayList = new ArrayList();
            vVItem.f18959l = arrayList;
            parcel.readList(arrayList, Long.class.getClassLoader());
            vVItem.f18961n = parcel.readLong();
            vVItem.f15870id = parcel.readString();
            vVItem.versionCode = parcel.readInt();
            vVItem.uri = parcel.readString();
            vVItem.baseArchivesFolder = parcel.readString();
            return vVItem;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final VVItem[] newArray(int i10) {
            return new VVItem[i10];
        }
    }

    public static VVItem e(String str) {
        String strL;
        try {
            strL = Xb.t.l(new File(str));
        } catch (IOException e) {
            Log.e("VVItem", X.h(e, new StringBuilder("createFromRawInfo: ")), new Object[0]);
            strL = null;
        }
        if (TextUtils.isEmpty(strL)) {
            return null;
        }
        VVItem vVItem = new VVItem();
        try {
            vVItem.parseSummaryData(new JSONObject(strL), 0);
            String str2 = X.g.f9971g + vVItem.f15870id + File.separator;
            if (!vVItem.simpleVerification(str2)) {
                return null;
            }
            vVItem.onDecompressFinished(str2, false);
            return vVItem;
        } catch (JSONException e2) {
            Log.w("VVItem", e2);
            return null;
        }
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        Z.a.g().s(VVItem.class);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final long f(int i10) {
        return ((Long) this.f18959l.get(i10)).longValue();
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void fillDetailData(JSONObject jSONObject) {
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final String getIDPrefix() {
        return "vv";
    }

    public final boolean isCloudItem() {
        return !TextUtils.isEmpty(this.f18956i);
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void onDecompressFailed(String str, String str2) {
        if (isCloudItem()) {
            this.mZipPath = str;
            this.baseArchivesFolder = str2;
            setState(0);
        }
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void onDecompressFinished(String str, boolean z4) {
        this.baseArchivesFolder = str;
        this.f18952c = androidx.concurrent.futures.a.g(str, "pv/cover.jpg");
        this.d = androidx.concurrent.futures.a.g(str, "pv/preview.mov");
        this.e = androidx.concurrent.futures.a.g(str, "filter.png");
        this.f18953f = androidx.concurrent.futures.a.g(str, "config.json");
        this.f18954g = androidx.concurrent.futures.a.g(str, "compose.json");
        this.f18955h = androidx.concurrent.futures.a.g(str, "bgm.mp3");
        if (z4) {
            onUpToDate(str);
            setState(7);
        }
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void parseSummaryData(JSONObject jSONObject, int i10) {
        double dOptDouble;
        jSONObject.toString();
        this.b = i10;
        String strOptString = jSONObject.optString("exclude");
        if (!TextUtils.isEmpty(strOptString) && C3594c.f29858a.equalsIgnoreCase(strOptString)) {
            this.f18962o = false;
            return;
        }
        String strOptString2 = jSONObject.optString("include");
        if (!TextUtils.isEmpty(strOptString2) && !C3594c.f29858a.equalsIgnoreCase(strOptString2)) {
            this.f18962o = false;
            return;
        }
        this.f15870id = jSONObject.optString(TtmlNode.ATTR_ID);
        this.versionCode = jSONObject.optInt("versionCode", 0);
        this.uri = jSONObject.optString("uri");
        this.f18956i = jSONObject.optString("placeholder");
        this.f18957j = jSONObject.optString("iconUrl");
        this.f18958k = jSONObject.optLong("audioOffset", 0L);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fragments");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("speed");
        this.f18959l = new ArrayList();
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            if (jSONArrayOptJSONArray2 != null) {
                dOptDouble = jSONArrayOptJSONArray2.optDouble(i11);
                if (this.f18960m == null) {
                    this.f18960m = new ArrayList(jSONArrayOptJSONArray2.length());
                }
                this.f18960m.add(Float.valueOf((float) dOptDouble));
            } else {
                dOptDouble = 1.0d;
            }
            this.f18959l.add(Long.valueOf((long) (jSONArrayOptJSONArray.optLong(i11) * dOptDouble)));
            this.f18961n = jSONArrayOptJSONArray.optLong(i11) + this.f18961n;
        }
        this.f18961n += 2000;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("overlapping");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i12 = 0; i12 < jSONArrayOptJSONArray3.length(); i12++) {
                this.f18961n -= jSONArrayOptJSONArray3.optLong(i12);
            }
        }
        String country = Locale.getDefault().getCountry();
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("i18n");
        for (int i13 = 0; i13 < jSONArrayOptJSONArray4.length(); i13++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray4.optJSONObject(i13);
            String strOptString3 = jSONObjectOptJSONObject.optString("lang");
            if (strOptString3.equalsIgnoreCase("default")) {
                this.f18951a = jSONObjectOptJSONObject.optString("name");
            } else if (strOptString3.equalsIgnoreCase(country)) {
                this.f18951a = jSONObjectOptJSONObject.optString("name");
                return;
            }
        }
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final boolean simpleVerification(String str) {
        return new File(str, "config.json").exists() && new File(str, "compose.json").exists() && new File(str, "pv/preview.mov").exists();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f18951a);
        parcel.writeString(this.f18952c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f18953f);
        parcel.writeString(this.f18954g);
        parcel.writeString(this.f18955h);
        parcel.writeList(this.f18959l);
        parcel.writeLong(this.f18961n);
        parcel.writeString(this.f15870id);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.uri);
        parcel.writeString(this.baseArchivesFolder);
    }
}
