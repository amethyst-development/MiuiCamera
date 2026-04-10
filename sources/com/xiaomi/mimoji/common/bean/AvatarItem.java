package com.xiaomi.mimoji.common.bean;

import A.C0542c0;
import A3.H2;
import Tc.t;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import hf.C2712j;
import java.io.File;
import java.util.Objects;
import org.json.JSONObject;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
public class AvatarItem extends MimojiItem implements Comparable<AvatarItem> {
    public static final Parcelable.Creator<AvatarItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19352a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19353c;
    public String d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f19354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f19355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f19356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f19357i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f19359k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19362n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f19358j = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19360l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19361m = true;

    public class a implements Parcelable.Creator<AvatarItem> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AvatarItem createFromParcel(Parcel parcel) {
            AvatarItem avatarItem = new AvatarItem();
            avatarItem.f19358j = "";
            avatarItem.f19360l = false;
            avatarItem.f19361m = true;
            avatarItem.f19355g = parcel.readString();
            avatarItem.f15870id = parcel.readString();
            avatarItem.versionCode = parcel.readInt();
            avatarItem.uri = parcel.readString();
            avatarItem.baseArchivesFolder = parcel.readString();
            return avatarItem;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final AvatarItem[] newArray(int i10) {
            return new AvatarItem[i10];
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(AvatarItem avatarItem) {
        avatarItem.getClass();
        return Long.compare(0L, 0L);
    }

    public final boolean e() {
        return this.f19360l || this.f15870id.contains("human") || this.f15870id.contains("MIMOJI_CREATE");
    }

    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || (str = this.f15870id) == null) {
            return false;
        }
        return str.equals(((AvatarItem) obj).f15870id);
    }

    @Override // com.xiaomi.mimoji.common.bean.MimojiItem, com.android.camera.resource.BaseResourceItem
    public final String getIDPrefix() {
        return "mimoji";
    }

    public final int hashCode() {
        return Objects.hash(this.f19358j);
    }

    @Override // com.xiaomi.mimoji.common.bean.MimojiItem, com.android.camera.resource.BaseResourceItem
    public final void onDecompressFailed(String str, String str2) {
        if ((TextUtils.isEmpty(this.f19356h) || this.f19361m) && simpleVerification(str2)) {
            return;
        }
        this.mZipPath = str;
        File file = new File(this.mZipPath);
        if (file.exists()) {
            Log.d("AvatarItem", "onDecompressFailed: " + this.mZipPath, new Object[0]);
            C2712j.I(file);
        }
        this.baseArchivesFolder = str2;
        if (this.f19361m) {
            return;
        }
        setState(0);
    }

    @Override // com.xiaomi.mimoji.common.bean.MimojiItem, com.android.camera.resource.BaseResourceItem
    public final void onDecompressFinished(String str, boolean z4) {
        if ("add_state".equals(this.f15870id) || "close_state".equals(this.f15870id)) {
            return;
        }
        this.f19358j = str;
        this.baseArchivesFolder = str;
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(TextUtils.isEmpty(this.b) ? "originPhoto.jpg" : "avatar.png");
        this.f19355g = sbG.toString();
        this.f19359k = androidx.concurrent.futures.a.g(str, "avatarIcon.png");
        this.d = androidx.concurrent.futures.a.g(str, "avatar.json");
        if (this.f15870id.contains("MIMOJI_CREATE")) {
            this.f19360l = true;
        }
        setState(7);
    }

    @Override // com.xiaomi.mimoji.common.bean.MimojiItem, com.android.camera.resource.BaseResourceItem
    public final void parseSummaryData(JSONObject jSONObject, int i10) {
        this.f19354f = i10;
        this.f15870id = jSONObject.optString(TtmlNode.ATTR_ID);
        this.f19356h = jSONObject.optString("iconUrl");
        if ("add_state".equals(this.f15870id) || "close_state".equals(this.f15870id) || !TextUtils.isEmpty(this.f19356h)) {
            this.f19358j = this.f15870id;
        }
        if (this.f15870id.contains("human")) {
            this.f19360l = true;
        }
        this.uri = jSONObject.optString("uri");
        this.f19352a = jSONObject.optString("avatarIconUrl");
        this.f19357i = jSONObject.optString("itemVersion");
        this.f19361m = jSONObject.optBoolean("downloadState");
        this.b = jSONObject.optString("uuId");
        this.isEdited = jSONObject.optBoolean("isEdited");
        if (this.f19361m) {
            setState(7);
        }
    }

    @Override // com.xiaomi.mimoji.common.bean.MimojiItem, com.android.camera.resource.BaseResourceItem
    public final boolean simpleVerification(String str) {
        File file;
        File file2;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.E0()) {
            file = new File(str, "avatar.json");
            file2 = new File(str, "avatar.png");
        } else {
            file = new File(str, "info.json");
            file2 = new File(str, "originPhoto.jpg");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(t.b);
        sb2.append(this.f15870id);
        sb2.append("_");
        String strK = C0542c0.k(sb2, SplitConstants.DOT_ZIP, this.versionCode);
        if (!H2.l(strK)) {
            return TextUtils.isEmpty(this.f19356h) || (file.exists() && file2.exists());
        }
        FileUtil.deleteDir(new File(str));
        FileUtil.deleteDir(new File(strK));
        return false;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public final boolean versionVerification(String str) {
        return true;
    }

    @Override // com.xiaomi.mimoji.common.bean.MimojiItem, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f19355g);
        parcel.writeString(this.f15870id);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.uri);
        parcel.writeString(this.baseArchivesFolder);
    }
}
