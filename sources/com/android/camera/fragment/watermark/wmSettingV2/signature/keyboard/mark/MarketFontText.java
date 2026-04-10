package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark;

import androidx.annotation.Keep;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class MarketFontText {
    private List<MarketFontResponse> cards;
    private String fileServer;
    private boolean hasMore;
    private boolean homePage;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f15324id;
    private boolean online;

    @Keep
    public static class MarketFontResponse {
        private String cardType;
        private int cardTypeOrdinal;
        private String downloadUrl;
        private boolean hasMore;
        private boolean hidden;
        private String icon;
        private int index;
        private boolean isSubjectResourceRandom;
        private String lang;
        private String name;
        private int productCountPerCard;
        private String productId;
        private String selectedIcon;
        private String sourceUrl;
        private String trackId;
        private String type;

        public String getCardType() {
            return this.cardType;
        }

        public int getCardTypeOrdinal() {
            return this.cardTypeOrdinal;
        }

        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public String getIcon() {
            return this.icon;
        }

        public int getIndex() {
            return this.index;
        }

        public String getLang() {
            return this.lang;
        }

        public String getName() {
            return this.name;
        }

        public int getProductCountPerCard() {
            return this.productCountPerCard;
        }

        public String getProductId() {
            return this.productId;
        }

        public String getSelectedIcon() {
            return this.selectedIcon;
        }

        public String getSourceUrl() {
            return this.sourceUrl;
        }

        public String getTrackId() {
            return this.trackId;
        }

        public String getType() {
            return this.type;
        }

        public boolean isHasMore() {
            return this.hasMore;
        }

        public boolean isHidden() {
            return this.hidden;
        }

        public boolean isIsSubjectResourceRandom() {
            return this.isSubjectResourceRandom;
        }

        public void setCardType(String str) {
            this.cardType = str;
        }

        public void setCardTypeOrdinal(int i10) {
            this.cardTypeOrdinal = i10;
        }

        public void setDownloadUrl(String str) {
            this.downloadUrl = str;
        }

        public void setHasMore(boolean z4) {
            this.hasMore = z4;
        }

        public void setHidden(boolean z4) {
            this.hidden = z4;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setIndex(int i10) {
            this.index = i10;
        }

        public void setIsSubjectResourceRandom(boolean z4) {
            this.isSubjectResourceRandom = z4;
        }

        public void setLang(String str) {
            this.lang = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setProductCountPerCard(int i10) {
            this.productCountPerCard = i10;
        }

        public void setProductId(String str) {
            this.productId = str;
        }

        public void setSelectedIcon(String str) {
            this.selectedIcon = str;
        }

        public void setSourceUrl(String str) {
            this.sourceUrl = str;
        }

        public void setTrackId(String str) {
            this.trackId = str;
        }

        public void setType(String str) {
            this.type = str;
        }
    }

    public List<MarketFontResponse> getCards() {
        return this.cards;
    }

    public String getFileServer() {
        return this.fileServer;
    }

    public int getId() {
        return this.f15324id;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public boolean isHomePage() {
        return this.homePage;
    }

    public boolean isOnline() {
        return this.online;
    }

    public void setCards(List<MarketFontResponse> list) {
        this.cards = list;
    }

    public void setFileServer(String str) {
        this.fileServer = str;
    }

    public void setHasMore(boolean z4) {
        this.hasMore = z4;
    }

    public void setHomePage(boolean z4) {
        this.homePage = z4;
    }

    public void setId(int i10) {
        this.f15324id = i10;
    }

    public void setOnline(boolean z4) {
        this.online = z4;
    }
}
