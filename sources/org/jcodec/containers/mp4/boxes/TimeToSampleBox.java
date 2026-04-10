package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class TimeToSampleBox extends FullBox {
    private a[] entries;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27317a;
        public int b;
    }

    public TimeToSampleBox(b bVar) {
        super(bVar);
    }

    public static TimeToSampleBox createTimeToSampleBox(a[] aVarArr) {
        TimeToSampleBox timeToSampleBox = new TimeToSampleBox(new b(fourcc()));
        timeToSampleBox.entries = aVarArr;
        return timeToSampleBox;
    }

    public static String fourcc() {
        return "stts";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(this.entries.length);
        int i10 = 0;
        while (true) {
            a[] aVarArr = this.entries;
            if (i10 >= aVarArr.length) {
                return;
            }
            a aVar = aVarArr[i10];
            byteBuffer.putInt(aVar.f27317a);
            byteBuffer.putInt(aVar.b);
            i10++;
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return (this.entries.length * 8) + 16;
    }

    public a[] getEntries() {
        return this.entries;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        int i10 = byteBuffer.getInt();
        this.entries = new a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            a[] aVarArr = this.entries;
            int i12 = byteBuffer.getInt();
            int i13 = byteBuffer.getInt();
            a aVar = new a();
            aVar.f27317a = i12;
            aVar.b = i13;
            aVarArr[i11] = aVar;
        }
    }

    public void setEntries(a[] aVarArr) {
        this.entries = aVarArr;
    }
}
