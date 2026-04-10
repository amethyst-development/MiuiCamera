package org.apache.xmlbeans.impl.piccolo.util;

/* JADX INFO: loaded from: classes7.dex */
public final class IntStack {
    private int pos = -1;
    private int[] stack;

    public IntStack(int i10) {
        this.stack = new int[i10];
    }

    public void clear() {
        this.pos = -1;
    }

    public int pop() {
        int i10 = this.pos;
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException("stack underflow");
        }
        int[] iArr = this.stack;
        this.pos = i10 - 1;
        return iArr[i10];
    }

    public void push(int i10) {
        int i11 = this.pos;
        int i12 = i11 + 1;
        int[] iArr = this.stack;
        if (i12 < iArr.length) {
            int i13 = i11 + 1;
            this.pos = i13;
            iArr[i13] = i10;
        } else {
            setSize(iArr.length * 2);
            int[] iArr2 = this.stack;
            int i14 = this.pos + 1;
            this.pos = i14;
            iArr2[i14] = i10;
        }
    }

    public void setSize(int i10) {
        int[] iArr = this.stack;
        if (i10 != iArr.length) {
            int[] iArr2 = new int[i10];
            System.arraycopy(iArr, 0, iArr2, 0, Math.min(iArr.length, i10));
            this.stack = iArr2;
        }
    }

    public int size() {
        return this.pos + 1;
    }
}
