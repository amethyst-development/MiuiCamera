package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class HandlerBox extends FullBox {
    private int componentFlags;
    private int componentFlagsMask;
    private String componentManufacturer;
    private String componentName;
    private String componentSubType;
    private String componentType;

    public HandlerBox(b bVar) {
        super(bVar);
    }

    public static HandlerBox createHandlerBox(String str, String str2, String str3, int i10, int i11) {
        HandlerBox handlerBox = new HandlerBox(new b(fourcc()));
        handlerBox.componentType = str;
        handlerBox.componentSubType = str2;
        handlerBox.componentManufacturer = str3;
        handlerBox.componentFlags = i10;
        handlerBox.componentFlagsMask = i11;
        handlerBox.componentName = "";
        return handlerBox;
    }

    public static String fourcc() {
        return "hdlr";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.put(sj.a.a(this.componentType));
        byteBuffer.put(sj.a.a(this.componentSubType));
        byteBuffer.put(sj.a.a(this.componentManufacturer));
        byteBuffer.putInt(this.componentFlags);
        byteBuffer.putInt(this.componentFlagsMask);
        String str = this.componentName;
        if (str != null) {
            byteBuffer.put(sj.a.a(str));
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return sj.a.a(this.componentType).length + 12 + sj.a.a(this.componentSubType).length + sj.a.a(this.componentManufacturer).length + 9;
    }

    public int getComponentFlags() {
        return this.componentFlags;
    }

    public int getComponentFlagsMask() {
        return this.componentFlagsMask;
    }

    public String getComponentManufacturer() {
        return this.componentManufacturer;
    }

    public String getComponentSubType() {
        return this.componentSubType;
    }

    public String getComponentType() {
        return this.componentType;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.componentType = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        this.componentSubType = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        this.componentManufacturer = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        this.componentFlags = byteBuffer.getInt();
        this.componentFlagsMask = byteBuffer.getInt();
        this.componentName = sj.a.d(mj.b.h(mj.b.c(byteBuffer, byteBuffer.remaining())));
    }
}
