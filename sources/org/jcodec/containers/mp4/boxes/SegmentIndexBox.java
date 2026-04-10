package org.jcodec.containers.mp4.boxes;

import A.M;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class SegmentIndexBox extends FullBox {
    public long earliest_presentation_time;
    public long first_offset;
    public long reference_ID;
    public int reference_count;
    public a[] references;
    public int reserved;
    public long timescale;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f27314a;
        public long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f27315c;
        public boolean d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f27316f;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Reference [reference_type=");
            sb2.append(this.f27314a);
            sb2.append(", referenced_size=");
            sb2.append(this.b);
            sb2.append(", subsegment_duration=");
            sb2.append(this.f27315c);
            sb2.append(", starts_with_SAP=");
            sb2.append(this.d);
            sb2.append(", SAP_type=");
            sb2.append(this.e);
            sb2.append(", SAP_delta_time=");
            return M.e(this.f27316f, "]", sb2);
        }
    }

    public SegmentIndexBox(b bVar) {
        super(bVar);
    }

    public static SegmentIndexBox createSegmentIndexBox() {
        return new SegmentIndexBox(new b(fourcc()));
    }

    public static String fourcc() {
        return "sidx";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt((int) this.reference_ID);
        byteBuffer.putInt((int) this.timescale);
        if (this.version == 0) {
            byteBuffer.putInt((int) this.earliest_presentation_time);
            byteBuffer.putInt((int) this.first_offset);
        } else {
            byteBuffer.putLong(this.earliest_presentation_time);
            byteBuffer.putLong(this.first_offset);
        }
        byteBuffer.putShort((short) this.reserved);
        byteBuffer.putShort((short) this.reference_count);
        for (int i10 = 0; i10 < this.reference_count; i10++) {
            a aVar = this.references[i10];
            int i11 = (int) (((long) ((aVar.f27314a ? 1 : 0) << 31)) | aVar.b);
            int i12 = (int) aVar.f27315c;
            int i13 = (int) (((long) ((aVar.d ? Integer.MIN_VALUE : 0) | ((aVar.e & 7) << 28))) | (aVar.f27316f & 268435455));
            byteBuffer.putInt(i11);
            byteBuffer.putInt(i12);
            byteBuffer.putInt(i13);
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return (this.reference_count * 12) + 40;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        int i10 = byteBuffer.getInt();
        HashMap map = sj.a.f28378a;
        this.reference_ID = ((long) i10) & 4294967295L;
        this.timescale = ((long) byteBuffer.getInt()) & 4294967295L;
        if (this.version == 0) {
            this.earliest_presentation_time = ((long) byteBuffer.getInt()) & 4294967295L;
            this.first_offset = ((long) byteBuffer.getInt()) & 4294967295L;
        } else {
            this.earliest_presentation_time = byteBuffer.getLong();
            this.first_offset = byteBuffer.getLong();
        }
        this.reserved = byteBuffer.getShort();
        int i11 = byteBuffer.getShort() & 65535;
        this.reference_count = i11;
        this.references = new a[i11];
        for (int i12 = 0; i12 < this.reference_count; i12++) {
            long j10 = byteBuffer.getInt();
            long j11 = ((long) byteBuffer.getInt()) & 4294967295L;
            long j12 = byteBuffer.getInt();
            long j13 = j12 & 4294967295L;
            a aVar = new a();
            aVar.f27314a = (((j10 & 4294967295L) >>> 31) & 1) == 1;
            aVar.b = j10 & 2147483647L;
            aVar.f27315c = j11;
            aVar.d = ((j13 >>> 31) & 1) == 1;
            aVar.e = (int) ((j13 >>> 28) & 7);
            aVar.f27316f = 268435455 & j12;
            this.references[i12] = aVar;
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SegmentIndexBox [reference_ID=");
        sb2.append(this.reference_ID);
        sb2.append(", timescale=");
        sb2.append(this.timescale);
        sb2.append(", earliest_presentation_time=");
        sb2.append(this.earliest_presentation_time);
        sb2.append(", first_offset=");
        sb2.append(this.first_offset);
        sb2.append(", reserved=");
        sb2.append(this.reserved);
        sb2.append(", reference_count=");
        sb2.append(this.reference_count);
        sb2.append(", references=");
        a[] aVarArr = this.references;
        HashMap map = sj.a.f28378a;
        sb2.append(Arrays.toString(aVarArr));
        sb2.append(", version=");
        sb2.append((int) this.version);
        sb2.append(", flags=");
        sb2.append(this.flags);
        sb2.append(", header=");
        sb2.append(this.header);
        sb2.append("]");
        return sb2.toString();
    }
}
