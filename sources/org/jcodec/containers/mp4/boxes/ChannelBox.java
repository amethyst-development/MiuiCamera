package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class ChannelBox extends FullBox {
    private int channelBitmap;
    private int channelLayout;
    private a[] descriptions;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27307a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f27308c;

        public a(int i10, int i11, float[] fArr) {
            this.f27307a = i10;
            this.b = i11;
            this.f27308c = fArr;
        }
    }

    public ChannelBox(b bVar) {
        super(bVar);
    }

    public static ChannelBox createChannelBox() {
        return new ChannelBox(new b(fourcc()));
    }

    public static String fourcc() {
        return "chan";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(this.channelLayout);
        byteBuffer.putInt(this.channelBitmap);
        byteBuffer.putInt(this.descriptions.length);
        int i10 = 0;
        while (true) {
            a[] aVarArr = this.descriptions;
            if (i10 >= aVarArr.length) {
                return;
            }
            a aVar = aVarArr[i10];
            byteBuffer.putInt(aVar.f27307a);
            byteBuffer.putInt(aVar.b);
            float[] fArr = aVar.f27308c;
            byteBuffer.putFloat(fArr[0]);
            byteBuffer.putFloat(fArr[1]);
            byteBuffer.putFloat(fArr[2]);
            i10++;
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return (this.descriptions.length * 20) + 24;
    }

    public int getChannelBitmap() {
        return this.channelBitmap;
    }

    public int getChannelLayout() {
        return this.channelLayout;
    }

    public a[] getDescriptions() {
        return this.descriptions;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.channelLayout = byteBuffer.getInt();
        this.channelBitmap = byteBuffer.getInt();
        int i10 = byteBuffer.getInt();
        this.descriptions = new a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.descriptions[i11] = new a(byteBuffer.getInt(), byteBuffer.getInt(), new float[]{Float.intBitsToFloat(byteBuffer.getInt()), Float.intBitsToFloat(byteBuffer.getInt()), Float.intBitsToFloat(byteBuffer.getInt())});
        }
    }

    public void setChannelLayout(int i10) {
        this.channelLayout = i10;
    }

    public void setDescriptions(a[] aVarArr) {
        this.descriptions = aVarArr;
    }
}
