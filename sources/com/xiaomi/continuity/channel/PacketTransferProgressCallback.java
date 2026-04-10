package com.xiaomi.continuity.channel;

/* JADX INFO: loaded from: classes5.dex */
public interface PacketTransferProgressCallback {
    public static final int TRAN_TYPE_RECV = 1;
    public static final int TRAN_TYPE_SEND = 2;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    default void onPacketTransferProgressUpdate(int i10, int i11, int i12) {
    }

    void onPacketTransferProgressUpdate(Packet packet, PacketTransferProgress packetTransferProgress);
}
