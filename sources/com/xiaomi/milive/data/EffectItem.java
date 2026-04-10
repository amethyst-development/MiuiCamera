package com.xiaomi.milive.data;

import A.W;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.resource.BaseResourceItem;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import j6.C2797b;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ParcelCreator"})
public class EffectItem extends BaseResourceItem {
    public static final Parcelable.Creator<EffectItem> CREATOR = new Parcelable.Creator<EffectItem>() { // from class: com.xiaomi.milive.data.EffectItem.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EffectItem createFromParcel(Parcel parcel) {
            return new EffectItem(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EffectItem[] newArray(int i10) {
            return new EffectItem[i10];
        }
    };
    private String background;
    private String bgLayout;
    private String bgParam;
    private String excludeRegion;
    private String filter;
    private String fxBg;
    private String fxParam;
    private String iconUrl;
    private String includeRegion;
    public boolean isValid;
    private String lut;
    private String mixMode;
    private int type;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EffectItem() {
        this.isValid = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void fillDetailData(JSONObject jSONObject) {
    }

    public String getBackground() {
        return this.background;
    }

    public String getBgLayout() {
        return this.bgLayout;
    }

    public String getBgParam() {
        return this.bgParam;
    }

    public String getFilter() {
        return this.filter;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public String getIDPrefix() {
        return "";
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getLut() {
        return this.lut;
    }

    public String getMixMode() {
        return this.mixMode;
    }

    public int getType() {
        return this.type;
    }

    public String getUri() {
        return this.uri;
    }

    public boolean isCloudItem() {
        return !TextUtils.isEmpty(this.uri);
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void onDecompressFailed(String str, String str2) {
        if (isCloudItem()) {
            this.mZipPath = str;
            this.baseArchivesFolder = str2;
            setState(0);
        }
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void onDecompressFinished(String str, boolean z4) {
        this.baseArchivesFolder = str;
        this.lut = androidx.concurrent.futures.a.g(str, "lut.png");
        if (!TextUtils.isEmpty(this.fxBg)) {
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
            sbG.append(this.fxBg);
            this.background = sbG.toString();
        }
        if (!TextUtils.isEmpty(this.fxParam)) {
            StringBuilder sbG2 = androidx.constraintlayout.core.a.g(str);
            sbG2.append(this.fxParam);
            this.bgParam = sbG2.toString();
        }
        if (isCloudItem()) {
            this.iconUrl = W.h(androidx.constraintlayout.core.a.g(str), this.f15870id, FUMediaConstants.IMAGE_FORMAT_PNG);
        } else {
            setState(7);
        }
        if (z4) {
            onUpToDate(str);
            setState(7);
        }
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void parseSummaryData(JSONObject jSONObject, int i10) {
        this.index = i10;
        this.f15870id = jSONObject.optString(TtmlNode.ATTR_ID);
        this.type = jSONObject.optInt("type");
        String strOptString = jSONObject.optString("excludeRegion");
        this.excludeRegion = strOptString;
        if (!TextUtils.isEmpty(strOptString) && C2797b.f22987c0.equalsIgnoreCase(this.excludeRegion)) {
            this.isValid = false;
            return;
        }
        String strOptString2 = jSONObject.optString("includeRegion");
        this.includeRegion = strOptString2;
        if (!TextUtils.isEmpty(strOptString2) && !C2797b.f22987c0.equalsIgnoreCase(this.includeRegion)) {
            this.isValid = false;
            return;
        }
        this.iconUrl = jSONObject.optString("iconUrl");
        this.uri = jSONObject.optString("uri");
        this.fxParam = jSONObject.optString("fxParam");
        this.filter = jSONObject.optString("filter");
        this.fxBg = jSONObject.optString("fxBg");
        this.mixMode = jSONObject.optString("mixMode");
        this.bgLayout = jSONObject.optString("bgLayout");
    }

    public void setBackground(String str) {
        this.background = str;
    }

    public void setBgLayout(String str) {
        this.bgLayout = str;
    }

    public void setFilter(String str) {
        this.filter = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setLut(String str) {
        this.lut = str;
    }

    public void setMixMode(String str) {
        this.mixMode = str;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public boolean simpleVerification(String str) {
        return TextUtils.isEmpty(this.uri) || new File(str, "lut.png").exists();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f15870id);
        parcel.writeString(this.f15870id);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.uri);
        parcel.writeString(this.baseArchivesFolder);
    }

    public EffectItem(Parcel parcel) {
        this.f15870id = parcel.readString();
        this.mixMode = parcel.readString();
        this.f15870id = parcel.readString();
        this.versionCode = parcel.readInt();
        this.uri = parcel.readString();
        this.baseArchivesFolder = parcel.readString();
    }
}
