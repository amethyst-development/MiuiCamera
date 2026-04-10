package org.apache.xmlbeans.impl.piccolo.util;

/* JADX INFO: loaded from: classes7.dex */
public class StringStack {
    private int pos = -1;
    private String[] stack;

    public StringStack(int i10) {
        this.stack = new String[i10];
    }

    public void clear() {
        this.pos = -1;
    }

    public String pop() {
        int i10 = this.pos;
        if (i10 < 0) {
            return null;
        }
        String[] strArr = this.stack;
        this.pos = i10 - 1;
        return strArr[i10];
    }

    public void push(String str) {
        int i10 = this.pos;
        int i11 = i10 + 1;
        String[] strArr = this.stack;
        if (i11 < strArr.length) {
            int i12 = i10 + 1;
            this.pos = i12;
            strArr[i12] = str;
        } else {
            setSize(strArr.length * 2);
            String[] strArr2 = this.stack;
            int i13 = this.pos + 1;
            this.pos = i13;
            strArr2[i13] = str;
        }
    }

    public void setSize(int i10) {
        String[] strArr = this.stack;
        if (i10 != strArr.length) {
            String[] strArr2 = new String[i10];
            System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i10));
            this.stack = strArr2;
        }
    }

    public int size() {
        return this.pos + 1;
    }
}
