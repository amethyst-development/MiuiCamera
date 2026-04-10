package org.apache.poi.openxml4j.util;

/* JADX INFO: loaded from: classes7.dex */
public final class Nullable<E> {
    private E value;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Nullable() {
    }

    public E getValue() {
        return this.value;
    }

    public boolean hasValue() {
        return this.value != null;
    }

    public void nullify() {
        this.value = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Nullable(E e) {
        this.value = e;
    }
}
