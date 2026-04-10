package com.xiaomi.continuity.channel;

import android.net.Uri;
import android.os.Bundle;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import mc.C2974a;
import nc.C3034a;

/* JADX INFO: loaded from: classes5.dex */
public interface Packet {
    public static final String TAG = "Packet";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Packet fromBytes(byte[] bArr) {
        return NPacket.fromBytes(bArr, 0, bArr.length);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Packet fromFile(File file) {
        return NPacket.fromFile(file, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Packet fromFileStream(InputStream inputStream) {
        return NPacket.fromInputStream(inputStream, -1L, "", "", "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Packet fromMessage(byte[] bArr) {
        return fromMessage(bArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Packet fromUri(Uri uri) {
        return fromUri(uri, "");
    }

    int GetMsgId();

    byte[] asBytes();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    default void asFile(Uri uri) {
        asFile(new File(uri.getPath()));
    }

    void asFile(File file);

    InputStream asInputStream();

    void asOutput(OutputStream outputStream);

    void discard();

    long getContentLength();

    default int getExFlag() {
        return 0;
    }

    Bundle getExtras();

    String getFilename();

    int getMsgType();

    default int getPacketId() {
        return 0;
    }

    int getPacketType();

    String getTag();

    boolean isDiscarded();

    boolean isReceived();

    void putExtras(Bundle bundle);

    default void setExFlag(int i10) {
    }

    default void setPacketId(int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    static Packet fromBytes(byte[] bArr, int i10) {
        return NPacket.fromBytes(bArr, 0, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    static Packet fromFile(File file, String str) {
        return NPacket.fromFile(file, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    static Packet fromFileStream(InputStream inputStream, String str) {
        return NPacket.fromInputStream(inputStream, -1L, "", "", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    static Packet fromMessage(byte[] bArr, int i10) {
        return NPacket.fromMessage(bArr, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    static Packet fromUri(Uri uri, String str) {
        C2974a.c(TAG, "fromUri:fileUri = " + uri + ", tag = " + str, new Object[0]);
        try {
            String strB = C3034a.b(uri);
            String strC = C3034a.c(uri);
            return "file".equals(uri.getScheme()) ? NPacket.fromInputStream(new FileInputStream(uri.getPath()), -1L, strC, strB, str) : NPacket.fromInputStream(C3034a.a().getContentResolver().openInputStream(uri), -1L, strC, strB, str);
        } catch (FileNotFoundException e) {
            C2974a.b(TAG, null, "fromUri:" + e.getMessage(), new Object[0]);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    default void asFile(FileDescriptor fileDescriptor) {
        asOutput(new FileOutputStream(fileDescriptor));
    }

    static Packet fromBytes(byte[] bArr, int i10, int i11) {
        return NPacket.fromBytes(bArr, i10, i11);
    }

    static Packet fromFile(FileDescriptor fileDescriptor) {
        return fromFileStream(new FileInputStream(fileDescriptor));
    }

    static Packet fromFileStream(InputStream inputStream, String str, String str2) {
        return NPacket.fromInputStream(inputStream, -1L, "", str, str2);
    }

    static Packet fromFile(FileDescriptor fileDescriptor, String str) {
        return fromFileStream(new FileInputStream(fileDescriptor), str);
    }
}
