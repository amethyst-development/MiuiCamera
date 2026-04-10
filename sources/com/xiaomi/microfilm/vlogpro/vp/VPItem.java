package com.xiaomi.microfilm.vlogpro.vp;

import A.W;
import Nc.o;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.android.camera.data.data.k;
import com.android.camera.data.data.l;
import com.android.camera.data.data.t;
import com.android.camera.jacoco.JacocoForceIgnore;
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
@SuppressLint({"ParcelCreator"})
public class VPItem extends BaseResourceItem implements k, l {
    public static final Parcelable.Creator<VPItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19133a;
    public transient int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19134c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f19136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f19137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f19138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f19139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<Long> f19140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f19141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f19142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19143n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f19144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f19145p;

    public class a implements Parcelable.Creator<VPItem> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        @JacocoForceIgnore
        public final VPItem createFromParcel(Parcel parcel) {
            VPItem vPItem = new VPItem();
            vPItem.f19133a = parcel.readString();
            vPItem.f19134c = parcel.readString();
            vPItem.d = parcel.readString();
            vPItem.e = parcel.readString();
            vPItem.f19135f = parcel.readString();
            vPItem.f19136g = parcel.readString();
            ArrayList arrayList = new ArrayList();
            vPItem.f19139j = arrayList;
            parcel.readList(arrayList, Long.class.getClassLoader());
            vPItem.f19142m = parcel.readLong();
            vPItem.f15870id = parcel.readString();
            vPItem.versionCode = parcel.readInt();
            vPItem.uri = parcel.readString();
            vPItem.baseArchivesFolder = parcel.readString();
            return vPItem;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        @JacocoForceIgnore
        public final VPItem[] newArray(int i10) {
            return new VPItem[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VPItem() {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final /* bridge */ /* synthetic */ void c(t tVar) {
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        Z.a.g().s(VPItem.class);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void fillDetailData(JSONObject jSONObject) {
    }

    @Override // com.android.camera.resource.BaseResourceItem
    @JacocoForceIgnore
    public final String getIDPrefix() {
        return "vp";
    }

    public final boolean isCloudItem() {
        return !TextUtils.isEmpty(this.f19137h);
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
        JSONArray jSONArray;
        this.baseArchivesFolder = str;
        this.d = androidx.concurrent.futures.a.g(str, "pv/preview.mp4");
        this.f19135f = androidx.concurrent.futures.a.g(str, "info.json");
        try {
            JSONObject jSONObject = new JSONObject(Xb.t.l(new File(this.f19135f)));
            this.f19136g = this.baseArchivesFolder + jSONObject.optString("music");
            this.f19134c = this.baseArchivesFolder + "pv/" + jSONObject.optString("cover");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("trackFilter");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("clipList");
            if (jSONArrayOptJSONArray2 != null) {
                this.f19141l = new ArrayList(jSONArrayOptJSONArray2.length());
                this.f19139j = new ArrayList(jSONArrayOptJSONArray2.length());
                this.f19142m = 0L;
                int i10 = 0;
                while (i10 < jSONArrayOptJSONArray2.length()) {
                    o oVar = new o();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i10);
                    int iOptInt = jSONObjectOptJSONObject.optInt("index");
                    oVar.f5782a = jSONObjectOptJSONObject.optInt("index");
                    long jOptLong = jSONObjectOptJSONObject.optLong("duration");
                    oVar.b = jOptLong;
                    this.f19139j.add(Long.valueOf(jOptLong));
                    this.f19142m += jOptLong;
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        int i11 = 0;
                        while (i11 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                            boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("filterIsFile");
                            String strOptString = jSONObjectOptJSONObject2.optString("filterParam");
                            JSONArray jSONArray2 = jSONArrayOptJSONArray2;
                            if (zOptBoolean) {
                                strOptString = W.h(new StringBuilder(), this.baseArchivesFolder, strOptString);
                            }
                            String strOptString2 = jSONObjectOptJSONObject2.optString("filterName");
                            o.a aVar = new o.a();
                            aVar.f5784a = zOptBoolean;
                            aVar.b = strOptString;
                            aVar.f5785c = strOptString2;
                            oVar.e.add(i11, aVar);
                            i11++;
                            jSONArrayOptJSONArray2 = jSONArray2;
                        }
                    }
                    JSONArray jSONArray3 = jSONArrayOptJSONArray2;
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("filterList");
                    if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                        int i12 = 0;
                        while (i12 < jSONArrayOptJSONArray3.length()) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray3.optJSONObject(i12);
                            boolean zOptBoolean2 = jSONObjectOptJSONObject3.optBoolean("filterIsFile");
                            String strOptString3 = jSONObjectOptJSONObject3.optString("filterParam");
                            if (zOptBoolean2) {
                                jSONArray = jSONArrayOptJSONArray3;
                                strOptString3 = W.h(new StringBuilder(), this.baseArchivesFolder, strOptString3);
                            } else {
                                jSONArray = jSONArrayOptJSONArray3;
                            }
                            String strOptString4 = jSONObjectOptJSONObject3.optString("filterName");
                            o.a aVar2 = new o.a();
                            aVar2.f5784a = zOptBoolean2;
                            aVar2.b = strOptString3;
                            aVar2.f5785c = strOptString4;
                            oVar.f5783c.add(i12, aVar2);
                            i12++;
                            jSONArrayOptJSONArray3 = jSONArray;
                        }
                    }
                    JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("transition");
                    if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                        for (int i13 = 0; i13 < jSONArrayOptJSONArray4.length(); i13++) {
                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray4.optJSONObject(i13);
                            boolean zOptBoolean3 = jSONObjectOptJSONObject4.optBoolean("filterIsFile");
                            String strOptString5 = jSONObjectOptJSONObject4.optString("filterParam");
                            if (zOptBoolean3) {
                                strOptString5 = W.h(new StringBuilder(), this.baseArchivesFolder, strOptString5);
                            }
                            String strOptString6 = jSONObjectOptJSONObject4.optString("filterName");
                            o.a aVar3 = new o.a();
                            aVar3.f5784a = zOptBoolean3;
                            aVar3.b = strOptString5;
                            aVar3.f5785c = strOptString6;
                            oVar.d.add(i13, aVar3);
                        }
                    }
                    this.f19141l.add(iOptInt, oVar);
                    i10++;
                    jSONArrayOptJSONArray2 = jSONArray3;
                }
            }
            if (this.f19140k == null) {
                ArrayList<Long> arrayList = new ArrayList<>(this.f19139j.size() + 1);
                this.f19140k = arrayList;
                arrayList.add(0L);
                for (int i14 = 0; i14 < this.f19139j.size(); i14++) {
                    this.f19140k.add(Long.valueOf(((Long) this.f19139j.get(i14)).longValue() + this.f19140k.get(i14).longValue()));
                }
                Log.d("VPItem", "loadClipTimePoint " + this.f19140k.toString(), new Object[0]);
            }
            StringBuilder sb2 = new StringBuilder("loadDataFromConfigJson dataInfoList: ");
            ArrayList arrayList2 = this.f19141l;
            sb2.append(arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null);
            Log.d("VPItem", sb2.toString(), new Object[0]);
        } catch (IOException | JSONException e) {
            Log.w("VPItem", e);
        }
        if (z4) {
            onUpToDate(str);
            setState(7);
        }
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final void parseSummaryData(JSONObject jSONObject, int i10) {
        this.f19145p = jSONObject.toString();
        this.b = i10;
        String strOptString = jSONObject.optString("exclude");
        if (!TextUtils.isEmpty(strOptString) && C3594c.f29858a.equalsIgnoreCase(strOptString)) {
            this.f19143n = false;
            return;
        }
        String strOptString2 = jSONObject.optString("include");
        if (!TextUtils.isEmpty(strOptString2) && !C3594c.f29858a.equalsIgnoreCase(strOptString2)) {
            this.f19143n = false;
            return;
        }
        this.f15870id = jSONObject.optString(TtmlNode.ATTR_ID);
        this.versionCode = jSONObject.optInt("versionCode", 0);
        this.uri = jSONObject.optString("uri");
        this.f19137h = jSONObject.optString("placeholder");
        this.f19138i = jSONObject.optString("iconUrl");
        String country = Locale.getDefault().getCountry();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("i18n");
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
            String strOptString3 = jSONObjectOptJSONObject.optString("lang");
            if (strOptString3.equalsIgnoreCase("default")) {
                this.f19133a = jSONObjectOptJSONObject.optString("name");
            } else if (strOptString3.equalsIgnoreCase(country)) {
                this.f19133a = jSONObjectOptJSONObject.optString("name");
                return;
            }
        }
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final boolean simpleVerification(String str) {
        return new File(str, "info.json").exists() && new File(str, "pv/preview.mp4").exists();
    }

    @Override // android.os.Parcelable
    @JacocoForceIgnore
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19133a);
        parcel.writeString(this.f19134c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f19135f);
        parcel.writeString(this.f19136g);
        parcel.writeList(this.f19139j);
        parcel.writeLong(this.f19142m);
        parcel.writeString(this.f15870id);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.uri);
        parcel.writeString(this.baseArchivesFolder);
    }

    public VPItem(String str, Drawable drawable) {
        this.f19133a = str;
        this.f19144o = drawable;
    }
}
