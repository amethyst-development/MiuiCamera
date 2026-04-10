package com.xiaomi.continuity.channel;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes5.dex */
public class ChannelFeatureInfo implements Parcelable {
    public static final String CHANNEL_STATUS_FEATURE_TRANSFER = "transfer";
    public static final String CHANNEL_STATUS_FEATURE_WIRELESS = "wireless";
    public static final String CHANNEL_STATUS_TRANSFER_AVG_RTT = "transfer.rtt.avg";
    public static final String CHANNEL_STATUS_TRANSFER_BLOCK_TIME = "transfer.block.time";
    public static final String CHANNEL_STATUS_TRANSFER_MAX_RTT = "transfer.rtt.max";
    public static final String CHANNEL_STATUS_TRANSFER_MIN_RTT = "transfer.rtt.min";
    public static final String CHANNEL_STATUS_TRANSFER_SMOOTH_RTT = "transfer.rtt.smooth";
    public static final String CHANNEL_STATUS_TRANSFER_THROUGHPUT = "transfer.throughput.kbps";
    public static final String CHANNEL_STATUS_TRANSFER_WINDOWS_SEND = "transfer.window.send";
    public static final String CHANNEL_STATUS_TRANSFER_WINDOWS_WAIT = "transfer.rtt.windows.wait";
    public static final String CHANNEL_STATUS_WIRELESS_LocalMcc = "wireless.local.mcc";
    public static final String CHANNEL_STATUS_WIRELESS_RemoteMcc = "wireless.remote.mcc";
    public static final Parcelable.Creator<ChannelFeatureInfo> CREATOR = new a();
    private static final int localVer = 0;
    private final String mFeatures;
    private final Bundle mFeaturesValues;
    private final int mMediumType;

    public class a implements Parcelable.Creator<ChannelFeatureInfo> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ChannelFeatureInfo createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int iDataPosition = parcel.dataPosition();
            ChannelFeatureInfo channelFeatureInfo = new ChannelFeatureInfo(parcel);
            parcel.setDataPosition(iDataPosition + i10);
            return channelFeatureInfo;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
        @Override // android.os.Parcelable.Creator
        public final ChannelFeatureInfo[] newArray(int i10) {
            return new ChannelFeatureInfo[i10];
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ChannelFeatureInfo(int i10, String str, Bundle bundle) {
        this.mMediumType = i10;
        this.mFeatures = str;
        this.mFeaturesValues = bundle;
    }

    private /* synthetic */ void lambda$writeToParcel$0(Parcel parcel, Parcel parcel2, int i10) {
        parcel.writeInt(0);
        parcel.writeInt(this.mMediumType);
        parcel.writeString(this.mFeatures);
        parcel.writeBundle(this.mFeaturesValues);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFeatures() {
        return this.mFeatures;
    }

    public Bundle getFeaturesValues() {
        return this.mFeaturesValues;
    }

    public int getMediumType() {
        return this.mMediumType;
    }

    public String toString() {
        return "ChannelFeatureInfo{mMediumType=" + this.mMediumType + ", mFeatures=" + this.mFeatures + ", mFeaturesValues=" + this.mFeaturesValues + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(0);
        int iDataPosition2 = parcel.dataPosition();
        lambda$writeToParcel$0(parcel, parcel, i10);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ChannelFeatureInfo(Parcel parcel) {
        parcel.readInt();
        this.mMediumType = parcel.readInt();
        this.mFeatures = parcel.readString();
        this.mFeaturesValues = parcel.readBundle();
    }
}
