package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oj.f;

/* JADX INFO: loaded from: classes7.dex */
public class IListBox extends Box {
    private static final String FOURCC = "ilst";
    private f factory;
    private Map<Integer, List<Box>> values;

    public static class a extends A5.a {
    }

    public IListBox(b bVar) {
        super(bVar);
        a aVar = new a(2);
        ((HashMap) aVar.b).put(DataBox.fourcc(), DataBox.class);
        this.factory = new d(aVar);
        this.values = new LinkedHashMap();
    }

    public static IListBox createIListBox(Map<Integer, List<Box>> map) {
        IListBox iListBox = new IListBox(b.a(0L, FOURCC));
        iListBox.values = map;
        return iListBox;
    }

    public static String fourcc() {
        return FOURCC;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        for (Map.Entry<Integer, List<Box>> entry : this.values.entrySet()) {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBuffer.putInt(0);
            byteBuffer.putInt(entry.getKey().intValue());
            Iterator<Box> it = entry.getValue().iterator();
            while (it.hasNext()) {
                it.next().write(byteBuffer);
            }
            byteBufferDuplicate.putInt(byteBuffer.position() - byteBufferDuplicate.position());
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        Iterator<Map.Entry<Integer, List<Box>>> it = this.values.entrySet().iterator();
        int iEstimateSize = 8;
        while (it.hasNext()) {
            Iterator<Box> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                iEstimateSize += it2.next().estimateSize() + 8;
            }
        }
        return iEstimateSize;
    }

    public Map<Integer, List<Box>> getValues() {
        return this.values;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        while (byteBuffer.remaining() >= 4) {
            ByteBuffer byteBufferC = mj.b.c(byteBuffer, byteBuffer.getInt() - 4);
            int i10 = byteBufferC.getInt();
            ArrayList arrayList = new ArrayList();
            this.values.put(Integer.valueOf(i10), arrayList);
            while (byteBufferC.hasRemaining()) {
                b bVarD = b.d(byteBufferC);
                if (bVarD != null && byteBufferC.remaining() >= bVarD.b()) {
                    arrayList.add(Box.parseBox(mj.b.c(byteBufferC, (int) bVarD.b()), bVarD, this.factory));
                }
            }
        }
    }
}
