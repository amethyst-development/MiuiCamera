package com.xiaomi.mimoji.common.bean;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class AvatarBean {

    @SerializedName("data")
    public List<FUDataBean> avatarItem;

    @SerializedName("config_version")
    public String configVersion;

    @SerializedName("version")
    public String listVersion;

    @SerializedName("material_size")
    public String materialSize;

    @SerializedName("material_version")
    public String materialVersion;

    @Keep
    @SuppressLint({"ParcelCreator"})
    public static class FUDataBean extends MimojiItem {
        private String avatarIconUrl;
        private boolean downloadState;
        private String iconUrl;
        private boolean isPrefab;
        private String itemVersion;
        private String name;
        private String uuId;

        public String getAvatarIconUrl() {
            return this.avatarIconUrl;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public String getItemVersion() {
            return this.itemVersion;
        }

        public String getName() {
            return this.name;
        }

        public String getUuId() {
            return this.uuId;
        }

        public boolean isDownloadState() {
            return this.downloadState;
        }

        public boolean isPrefab() {
            return this.isPrefab;
        }

        public void setDownloadState(boolean z4) {
            this.downloadState = z4;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setPrefab(boolean z4) {
            this.isPrefab = z4;
        }

        public void setUuId(String str) {
            this.uuId = str;
        }
    }
}
