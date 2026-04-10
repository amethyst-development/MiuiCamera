package org.jcodec.containers.mp4.boxes;

import com.xiaomi.onetrack.util.ab;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import oj.f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
public class NodeBox extends Box {
    protected List<Box> boxes;
    protected f factory;

    public NodeBox(b bVar) {
        super(bVar);
        this.boxes = new LinkedList();
    }

    public static Box cloneBox(Box box, int i10, f fVar) {
        return doCloneBox(box, i10, fVar);
    }

    public static Box doCloneBox(Box box, int i10, f fVar) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        box.write(byteBufferAllocate);
        byteBufferAllocate.flip();
        return parseChildBox(byteBufferAllocate, fVar);
    }

    public static <T extends Box> T[] findAll(Box box, Class<T> cls, String str) {
        return (T[]) findAllPath(box, cls, new String[]{str});
    }

    public static <T extends Box> T[] findAllPath(Box box, Class<T> cls, String[] strArr) {
        LinkedList linkedList = new LinkedList();
        findBox(box, new ArrayList(Arrays.asList(strArr)), linkedList);
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            Box box2 = (Box) listIterator.next();
            if (box2 == null) {
                listIterator.remove();
            } else {
                Class<?> cls2 = box2.getClass();
                HashMap map = sj.a.f28378a;
                if (!((cls == cls2 || cls.equals(cls2)) ? true : cls.isAssignableFrom(cls2))) {
                    try {
                        listIterator.set(Box.asBox(cls, box2));
                    } catch (Exception unused) {
                        listIterator.remove();
                    }
                }
            }
        }
        return (T[]) ((Box[]) linkedList.toArray((Box[]) Array.newInstance((Class<?>) cls, 0)));
    }

    public static void findBox(Box box, List<String> list, Collection<Box> collection) {
        if (list.size() <= 0) {
            collection.add(box);
            return;
        }
        String strRemove = list.remove(0);
        if (box instanceof NodeBox) {
            for (Box box2 : ((NodeBox) box).getBoxes()) {
                if (strRemove == null || strRemove.equals(box2.header.f27322a)) {
                    findBox(box2, list, collection);
                }
            }
        }
        list.add(0, strRemove);
    }

    public static <T extends Box> T[] findDeep(Box box, Class<T> cls, String str) {
        ArrayList arrayList = new ArrayList();
        findDeepInner(box, cls, str, arrayList);
        return (T[]) ((Box[]) arrayList.toArray((Box[]) Array.newInstance((Class<?>) cls, 0)));
    }

    public static <T extends Box> void findDeepInner(Box box, Class<T> cls, String str, List<T> list) {
        if (box == null) {
            return;
        }
        if (str.equals(box.getHeader().f27322a)) {
            list.add(box);
        } else if (box instanceof NodeBox) {
            Iterator<Box> it = ((NodeBox) box).getBoxes().iterator();
            while (it.hasNext()) {
                findDeepInner(it.next(), cls, str, list);
            }
        }
    }

    public static <T extends Box> T findFirst(NodeBox nodeBox, Class<T> cls, String str) {
        return (T) findFirstPath(nodeBox, cls, new String[]{str});
    }

    public static <T extends Box> T findFirstPath(NodeBox nodeBox, Class<T> cls, String[] strArr) {
        Box[] boxArrFindAllPath = findAllPath(nodeBox, cls, strArr);
        if (boxArrFindAllPath.length > 0) {
            return (T) boxArrFindAllPath[0];
        }
        return null;
    }

    public static Box parseChildBox(ByteBuffer byteBuffer, f fVar) {
        b bVarD;
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        while (byteBuffer.remaining() >= 4 && byteBufferDuplicate.getInt() == 0) {
            byteBuffer.getInt();
        }
        if (byteBuffer.remaining() >= 4 && (bVarD = b.d(byteBuffer)) != null && byteBuffer.remaining() >= bVarD.b()) {
            return Box.parseBox(mj.b.c(byteBuffer, (int) bVarD.b()), bVarD, fVar);
        }
        return null;
    }

    public void add(Box box) {
        this.boxes.add(box);
    }

    public void addFirst(MovieHeaderBox movieHeaderBox) {
        this.boxes.add(0, movieHeaderBox);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        Iterator<Box> it = this.boxes.iterator();
        while (it.hasNext()) {
            it.next().write(byteBuffer);
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void dump(StringBuilder sb2) {
        sb2.append("{\"tag\":\"" + this.header.f27322a + "\",");
        sb2.append("\"boxes\": [");
        dumpBoxes(sb2);
        sb2.append("]");
        sb2.append("}");
    }

    public void dumpBoxes(StringBuilder sb2) {
        for (int i10 = 0; i10 < this.boxes.size(); i10++) {
            this.boxes.get(i10).dump(sb2);
            if (i10 < this.boxes.size() - 1) {
                sb2.append(ab.b);
            }
        }
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        Iterator<Box> it = this.boxes.iterator();
        int iEstimateSize = 0;
        while (it.hasNext()) {
            iEstimateSize += it.next().estimateSize();
        }
        return (((long) (iEstimateSize + 8)) > IjkMediaMeta.AV_CH_WIDE_RIGHT ? 16 : 8) + iEstimateSize;
    }

    public List<Box> getBoxes() {
        return this.boxes;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        while (byteBuffer.remaining() >= 8) {
            Box childBox = parseChildBox(byteBuffer, this.factory);
            if (childBox != null) {
                this.boxes.add(childBox);
            }
        }
    }

    public void removeChildren(String[] strArr) {
        Iterator<Box> it = this.boxes.iterator();
        while (it.hasNext()) {
            String fourcc = it.next().getFourcc();
            int i10 = 0;
            while (true) {
                if (i10 >= strArr.length) {
                    break;
                }
                if (strArr[i10].equals(fourcc)) {
                    it.remove();
                    break;
                }
                i10++;
            }
        }
    }

    public void replace(String str, Box box) {
        removeChildren(new String[]{str});
        add(box);
    }

    public void replaceBox(Box box) {
        removeChildren(new String[]{box.getFourcc()});
        add(box);
    }

    public void setFactory(f fVar) {
        this.factory = fVar;
    }
}
