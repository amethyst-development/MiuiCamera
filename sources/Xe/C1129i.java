package Xe;

import java.util.RandomAccess;

/* JADX INFO: renamed from: Xe.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1129i extends AbstractC1123c<Integer> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f10160a;

    public C1129i(int[] iArr) {
        this.f10160a = iArr;
    }

    @Override // Xe.AbstractC1121a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        return k.D(this.f10160a, ((Number) obj).intValue());
    }

    @Override // Xe.AbstractC1123c, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(this.f10160a[i10]);
    }

    @Override // Xe.AbstractC1123c, Xe.AbstractC1121a
    public final int getSize() {
        return this.f10160a.length;
    }

    @Override // Xe.AbstractC1123c, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f10160a;
        kotlin.jvm.internal.l.f(iArr, "<this>");
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (iIntValue == iArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    @Override // Xe.AbstractC1121a, java.util.Collection
    public final boolean isEmpty() {
        return this.f10160a.length == 0;
    }

    @Override // Xe.AbstractC1123c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f10160a;
        kotlin.jvm.internal.l.f(iArr, "<this>");
        int length = iArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i10 = length - 1;
            if (iIntValue == iArr[length]) {
                return length;
            }
            if (i10 < 0) {
                return -1;
            }
            length = i10;
        }
    }
}
