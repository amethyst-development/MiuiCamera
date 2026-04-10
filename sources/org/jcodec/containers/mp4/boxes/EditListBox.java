package org.jcodec.containers.mp4.boxes;

import A.S;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class EditListBox extends FullBox {
    private List<a> edits;

    public EditListBox(b bVar) {
        super(bVar);
    }

    public static EditListBox createEditListBox(List<a> list) {
        EditListBox editListBox = new EditListBox(new b(fourcc()));
        editListBox.edits = list;
        return editListBox;
    }

    public static String fourcc() {
        return "elst";
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        super.doWrite(byteBuffer);
        byteBuffer.putInt(this.edits.size());
        for (a aVar : this.edits) {
            byteBuffer.putInt((int) aVar.f27320a);
            byteBuffer.putInt((int) aVar.b);
            byteBuffer.putInt((int) (aVar.f27321c * 65536.0f));
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return S.c(12, 16, this.edits);
    }

    public List<a> getEdits() {
        return this.edits;
    }

    @Override // org.jcodec.containers.mp4.boxes.FullBox, org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        super.parse(byteBuffer);
        this.edits = new ArrayList();
        long j10 = byteBuffer.getInt();
        for (int i10 = 0; i10 < j10; i10++) {
            int i11 = byteBuffer.getInt();
            int i12 = byteBuffer.getInt();
            List<a> list = this.edits;
            a aVar = new a();
            aVar.f27320a = i11;
            aVar.b = i12;
            aVar.f27321c = byteBuffer.getInt() / 65536.0f;
            list.add(aVar);
        }
    }
}
