package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: classes.dex */
interface ReadWriteBuf extends ReadBuf {
    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    int limit();

    void put(byte b);

    void put(byte[] bArr, int i10, int i11);

    void putBoolean(boolean z4);

    void putDouble(double d);

    void putFloat(float f10);

    void putInt(int i10);

    void putLong(long j10);

    void putShort(short s9);

    boolean requestCapacity(int i10);

    void set(int i10, byte b);

    void set(int i10, byte[] bArr, int i11, int i12);

    void setBoolean(int i10, boolean z4);

    void setDouble(int i10, double d);

    void setFloat(int i10, float f10);

    void setInt(int i10, int i11);

    void setLong(int i10, long j10);

    void setShort(int i10, short s9);

    int writePosition();
}
