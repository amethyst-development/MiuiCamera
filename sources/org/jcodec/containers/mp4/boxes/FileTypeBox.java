package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes7.dex */
public class FileTypeBox extends Box {
    private Collection<String> compBrands;
    private String majorBrand;
    private int minorVersion;

    public FileTypeBox(b bVar) {
        super(bVar);
        this.compBrands = new LinkedList();
    }

    public static FileTypeBox createFileTypeBox(String str, int i10, Collection<String> collection) {
        FileTypeBox fileTypeBox = new FileTypeBox(new b(fourcc()));
        fileTypeBox.majorBrand = str;
        fileTypeBox.minorVersion = i10;
        fileTypeBox.compBrands = collection;
        return fileTypeBox;
    }

    public static String fourcc() {
        return "ftyp";
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.put(sj.a.a(this.majorBrand));
        byteBuffer.putInt(this.minorVersion);
        Iterator<String> it = this.compBrands.iterator();
        while (it.hasNext()) {
            byteBuffer.put(sj.a.a(it.next()));
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        Iterator<String> it = this.compBrands.iterator();
        int length = 13;
        while (it.hasNext()) {
            length += sj.a.a(it.next()).length;
        }
        return length;
    }

    public Collection<String> getCompBrands() {
        return this.compBrands;
    }

    public String getMajorBrand() {
        return this.majorBrand;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        String strD;
        this.majorBrand = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)));
        this.minorVersion = byteBuffer.getInt();
        while (byteBuffer.hasRemaining() && (strD = sj.a.d(mj.b.h(mj.b.c(byteBuffer, 4)))) != null) {
            this.compBrands.add(strD);
        }
    }
}
