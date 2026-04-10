package org.jcodec.containers.mp4.boxes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class MetaBox extends NodeBox {
    private static final String FOURCC = "meta";

    public MetaBox(b bVar) {
        super(bVar);
    }

    public static MetaBox createMetaBox() {
        return new MetaBox(b.a(0L, fourcc()));
    }

    private void dropChildBox(List<Box> list, String str) {
        ListIterator<Box> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (str.equals(listIterator.next().getFourcc())) {
                listIterator.remove();
            }
        }
    }

    public static String fourcc() {
        return FOURCC;
    }

    private DataBox getDataBox(List<Box> list) {
        for (Box box : list) {
            if (box instanceof DataBox) {
                return (DataBox) box;
            }
        }
        return null;
    }

    public Map<Integer, c> getItunesMeta() {
        DataBox dataBox;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IListBox iListBox = (IListBox) NodeBox.findFirst(this, IListBox.class, IListBox.fourcc());
        if (iListBox == null) {
            return linkedHashMap;
        }
        for (Map.Entry<Integer, List<Box>> entry : iListBox.getValues().entrySet()) {
            Integer key = entry.getKey();
            if (key != null && (dataBox = getDataBox(entry.getValue())) != null) {
                linkedHashMap.put(key, new c(dataBox.getType(), dataBox.getLocale(), dataBox.getData()));
            }
        }
        return linkedHashMap;
    }

    public Map<String, c> getKeyedMeta() {
        DataBox dataBox;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IListBox iListBox = (IListBox) NodeBox.findFirst(this, IListBox.class, IListBox.fourcc());
        MdtaBox[] mdtaBoxArr = (MdtaBox[]) NodeBox.findAllPath(this, MdtaBox.class, new String[]{KeysBox.fourcc(), MdtaBox.fourcc()});
        if (iListBox != null && mdtaBoxArr.length != 0) {
            for (Map.Entry<Integer, List<Box>> entry : iListBox.getValues().entrySet()) {
                Integer key = entry.getKey();
                if (key != null && (dataBox = getDataBox(entry.getValue())) != null) {
                    c cVar = new c(dataBox.getType(), dataBox.getLocale(), dataBox.getData());
                    if (key.intValue() > 0 && key.intValue() <= mdtaBoxArr.length) {
                        linkedHashMap.put(mdtaBoxArr[key.intValue() - 1].getKey(), cVar);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public void setItunesMeta(Map<Integer, c> map) {
        Map values;
        if (map.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        IListBox iListBox = (IListBox) NodeBox.findFirst(this, IListBox.class, IListBox.fourcc());
        if (iListBox == null) {
            values = new LinkedHashMap();
        } else {
            values = iListBox.getValues();
            for (Map.Entry entry : values.entrySet()) {
                Integer num = (Integer) entry.getKey();
                num.intValue();
                c cVar = (c) linkedHashMap.get(num);
                if (cVar != null) {
                    DataBox dataBoxCreateDataBox = DataBox.createDataBox(cVar.f27324a, cVar.b, cVar.f27325c);
                    dropChildBox((List) entry.getValue(), DataBox.fourcc());
                    ((List) entry.getValue()).add(dataBoxCreateDataBox);
                    linkedHashMap.remove(num);
                }
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Integer num2 = (Integer) entry2.getKey();
            num2.intValue();
            c cVar2 = (c) entry2.getValue();
            DataBox dataBoxCreateDataBox2 = DataBox.createDataBox(cVar2.f27324a, cVar2.b, cVar2.f27325c);
            ArrayList arrayList = new ArrayList();
            values.put(num2, arrayList);
            arrayList.add(dataBoxCreateDataBox2);
        }
        HashSet hashSet = new HashSet(values.keySet());
        hashSet.removeAll(map.keySet());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            values.remove((Integer) it.next());
        }
        replaceBox(IListBox.createIListBox(values));
    }

    public void setKeyedMeta(Map<String, c> map) {
        if (map.isEmpty()) {
            return;
        }
        KeysBox keysBoxCreateKeysBox = KeysBox.createKeysBox();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 1;
        for (Map.Entry<String, c> entry : map.entrySet()) {
            keysBoxCreateKeysBox.add(MdtaBox.createMdtaBox(entry.getKey()));
            c value = entry.getValue();
            ArrayList arrayList = new ArrayList();
            arrayList.add(DataBox.createDataBox(value.f27324a, value.b, value.f27325c));
            linkedHashMap.put(Integer.valueOf(i10), arrayList);
            i10++;
        }
        Box boxCreateIListBox = IListBox.createIListBox(linkedHashMap);
        replaceBox(keysBoxCreateKeysBox);
        replaceBox(boxCreateIListBox);
    }
}
