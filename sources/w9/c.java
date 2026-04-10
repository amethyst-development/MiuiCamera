package w9;

import A.N;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Cloneable {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29895c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f29896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f29897g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29894a = 126;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29898h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29899i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29900j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f29901k = 92;

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c clone() {
        try {
            return (c) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public final byte[] b(boolean z4) {
        if (z4) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f29901k);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(this.b);
            byteBufferAllocate.putInt(this.f29895c);
            byteBufferAllocate.putInt(this.d);
            byteBufferAllocate.putInt(this.e);
            byteBufferAllocate.putFloat(this.f29896f);
            return byteBufferAllocate.array();
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(this.f29894a);
        byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate2.putInt(this.b);
        byteBufferAllocate2.putInt(this.f29895c);
        byteBufferAllocate2.putInt(this.d);
        byteBufferAllocate2.putInt(this.e);
        byteBufferAllocate2.putFloat(this.f29896f);
        byteBufferAllocate2.putFloat(this.f29897g);
        byteBufferAllocate2.putInt(this.f29898h);
        byteBufferAllocate2.putInt(1);
        byteBufferAllocate2.putInt(this.f29899i);
        byteBufferAllocate2.putInt(0);
        byteBufferAllocate2.putInt(0);
        byteBufferAllocate2.putInt(0);
        byteBufferAllocate2.putInt(0);
        byteBufferAllocate2.putInt(this.f29900j);
        return byteBufferAllocate2.array();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.b == cVar.b && this.f29895c == cVar.f29895c && this.d == cVar.d && this.e == cVar.e && this.f29896f == cVar.f29896f && this.f29897g == cVar.f29897g && this.f29898h == cVar.f29898h && this.f29899i == cVar.f29899i && this.f29900j == cVar.f29900j;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BokehRequestInfo{sizeofBokehConfigRequestInfoList=");
        sb2.append(this.f29894a);
        sb2.append(", sizeofBokehConfigStreamInfoList=");
        sb2.append(this.f29901k);
        sb2.append(", mask=");
        sb2.append(this.b);
        sb2.append(", version=");
        sb2.append(this.f29895c);
        sb2.append(", length=");
        sb2.append(this.d);
        sb2.append(", crc32=");
        sb2.append(this.e);
        sb2.append(", zoomFocal=");
        sb2.append(this.f29896f);
        sb2.append(", aperture=");
        sb2.append(this.f29897g);
        sb2.append(", madridMode=");
        sb2.append(this.f29898h);
        sb2.append(", bokehEnable=1, hdrEnableMask=");
        sb2.append(this.f29899i);
        sb2.append(", nightEnableMask=0, mfnrEnableMask=0, beautyEnableMask=0, tfnrEnableMask=0, isSmartAperture=");
        return N.h(sb2, this.f29900j, '}');
    }
}
