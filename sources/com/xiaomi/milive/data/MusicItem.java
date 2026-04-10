package com.xiaomi.milive.data;

import Cg.p;
import Xb.t;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.resource.BaseResourceItem;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.l;
import org.apache.poi.openxml4j.opc.ContentTypes;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public class MusicItem extends BaseResourceItem {
    public static final Parcelable.Creator<MusicItem> CREATOR = new Parcelable.Creator<MusicItem>() { // from class: com.xiaomi.milive.data.MusicItem.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MusicItem createFromParcel(Parcel parcel) {
            return new MusicItem(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MusicItem[] newArray(int i10) {
            return new MusicItem[i10];
        }
    };
    private long albumId;
    private String codeName;
    private long cutDuration;
    private String cutMusicPath;
    private long cutStartTime;
    private long duration;
    private String format;
    private String iconUrl;
    private boolean isCut;
    private boolean isLoop;
    private boolean isValid;
    private long musicId;
    private String musicPath;
    private int playState;
    private int scrollX;
    private String soundFramePath;
    private String thumbnailPath;
    private int thumbnailRes;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MusicItem() {
        this.isValid = true;
    }

    @NonNull
    public MusicItem copy() {
        MusicItem musicItem = new MusicItem();
        musicItem.cutStartTime = this.cutStartTime;
        musicItem.musicPath = this.musicPath;
        musicItem.f15870id = this.f15870id;
        musicItem.format = this.format;
        musicItem.duration = this.duration;
        musicItem.isCut = this.isCut;
        musicItem.isLoop = this.isLoop;
        musicItem.soundFramePath = this.soundFramePath;
        musicItem.scrollX = this.scrollX;
        musicItem.codeName = this.codeName;
        return musicItem;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || (str = this.f15870id) == null) {
            return false;
        }
        return str.equals(((MusicItem) obj).f15870id);
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void fillDetailData(JSONObject jSONObject) {
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public String getCodeName() {
        return this.codeName;
    }

    public long getCutDuration() {
        return this.cutDuration;
    }

    public String getCutMusicPath() {
        return this.cutMusicPath;
    }

    public long getCutStartTime() {
        return this.cutStartTime;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getFormat() {
        return this.format;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public String getIDPrefix() {
        return "";
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public boolean getIsValid() {
        return this.isValid;
    }

    public long getMusicId() {
        return this.musicId;
    }

    public String getMusicPath() {
        return this.musicPath;
    }

    public String getName() {
        return this.f15870id;
    }

    public int getPlayState() {
        return this.playState;
    }

    public int getScrollX() {
        return this.scrollX;
    }

    public String getSoundFramePath() {
        return this.soundFramePath;
    }

    public String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public int getThumbnailRes() {
        return this.thumbnailRes;
    }

    public int hashCode() {
        return Objects.hash(this.f15870id, this.musicPath);
    }

    public boolean isCloudItem() {
        return !TextUtils.isEmpty(this.uri);
    }

    public boolean isCut() {
        return this.isCut;
    }

    public boolean isLoop() {
        return this.isLoop;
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
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(t.d(this.f15870id, this.format));
        this.musicPath = sbG.toString();
        StringBuilder sbG2 = androidx.constraintlayout.core.a.g(str);
        sbG2.append(t.d(this.f15870id, ContentTypes.EXTENSION_PNG));
        this.thumbnailPath = sbG2.toString();
        StringBuilder sbG3 = androidx.constraintlayout.core.a.g(str);
        sbG3.append(t.d(this.f15870id, "txt"));
        this.soundFramePath = sbG3.toString();
        if (z4) {
            onUpToDate(str);
            setState(7);
        }
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public void parseSummaryData(JSONObject jSONObject, int i10) {
        String strOptString = jSONObject.optString("exclude");
        if (!TextUtils.isEmpty(strOptString) && C3594c.f29858a.equalsIgnoreCase(strOptString)) {
            this.isValid = false;
            return;
        }
        String strOptString2 = jSONObject.optString("include");
        if (!TextUtils.isEmpty(strOptString2) && !C3594c.f29858a.equalsIgnoreCase(strOptString2)) {
            this.isValid = false;
            return;
        }
        this.f15870id = jSONObject.optString(TtmlNode.ATTR_ID);
        this.versionCode = jSONObject.optInt("versionCode", 0);
        this.uri = jSONObject.optString("uri");
        String strOptString3 = jSONObject.optString(IjkMediaMeta.IJKM_KEY_FORMAT);
        l.f(strOptString3, "<this>");
        this.format = p.k0(NameUtil.PERIOD, strOptString3, strOptString3);
        this.iconUrl = jSONObject.optString("iconUrl");
        this.codeName = jSONObject.optString("codeName");
        this.duration = jSONObject.optLong("duration");
    }

    public void setAlbumId(long j10) {
        this.albumId = j10;
    }

    public void setCut(boolean z4) {
        this.isCut = z4;
    }

    public void setCutDuration(long j10) {
        this.cutDuration = j10;
    }

    public void setCutMusicPath(String str) {
        this.cutMusicPath = str;
    }

    public void setCutStartTime(long j10) {
        this.cutStartTime = j10;
    }

    public void setDuration(long j10) {
        this.duration = j10;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setLoop(boolean z4) {
        this.isLoop = z4;
    }

    public void setMusicId(long j10) {
        this.musicId = j10;
    }

    public void setMusicPath(String str) {
        this.musicPath = str;
    }

    public void setName(String str) {
        this.f15870id = str;
    }

    public void setPlayState(int i10) {
        this.playState = i10;
    }

    public void setScrollX(int i10) {
        this.scrollX = i10;
    }

    public void setSoundFramePath(String str) {
        this.soundFramePath = str;
    }

    public void setThumbnailRes(int i10) {
        this.thumbnailRes = i10;
    }

    @Override // com.android.camera.resource.BaseResourceItem
    public boolean simpleVerification(String str) {
        return new File(str, t.d(this.f15870id, this.format)).exists() && new File(str, t.d(this.f15870id, ContentTypes.EXTENSION_PNG)).exists();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f15870id);
        parcel.writeString(this.musicPath);
        parcel.writeLong(this.duration);
        parcel.writeString(this.f15870id);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.uri);
        parcel.writeString(this.baseArchivesFolder);
    }

    public MusicItem(Parcel parcel) {
        this.f15870id = parcel.readString();
        this.musicPath = parcel.readString();
        this.duration = parcel.readLong();
        this.f15870id = parcel.readString();
        this.versionCode = parcel.readInt();
        this.uri = parcel.readString();
        this.baseArchivesFolder = parcel.readString();
    }
}
