package com.xiaomi.continuity.channel;

/* JADX INFO: loaded from: classes5.dex */
public class PacketInfo {
    public final long contentLength;
    public final String contentType;
    public final String filename;
    public int mExFlag = 0;
    public int mPacketId = 0;
    public final int packetType;
    public final String tag;

    public PacketInfo(int i10, long j10, String str, String str2, String str3) {
        this.packetType = i10;
        this.contentLength = j10;
        this.contentType = str;
        this.filename = str2;
        this.tag = str3;
    }
}
