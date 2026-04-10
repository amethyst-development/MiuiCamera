package org.apache.poi.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class IntMapper<T> {
    private static final int _default_size = 10;
    private List<T> elements;
    private Map<T, Integer> valueKeyMap;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IntMapper() {
        this(10);
    }

    public boolean add(T t10) {
        int size = this.elements.size();
        this.elements.add(t10);
        this.valueKeyMap.put(t10, Integer.valueOf(size));
        return true;
    }

    public T get(int i10) {
        return this.elements.get(i10);
    }

    public int getIndex(T t10) {
        Integer num = this.valueKeyMap.get(t10);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Iterator<T> iterator() {
        return this.elements.iterator();
    }

    public int size() {
        return this.elements.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public IntMapper(int i10) {
        this.elements = new ArrayList(i10);
        this.valueKeyMap = new HashMap(i10);
    }
}
