package rf;

import Xe.C;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: rf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3245c extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27965a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27966c;
    public int d;

    public C3245c(int i10, int i11, int i12) {
        this.f27965a = i12;
        this.b = i11;
        boolean z4 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z4 = true;
        }
        this.f27966c = z4;
        this.d = z4 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27966c;
    }

    @Override // Xe.C
    public final int nextInt() {
        int i10 = this.d;
        if (i10 != this.b) {
            this.d = this.f27965a + i10;
        } else {
            if (!this.f27966c) {
                throw new NoSuchElementException();
            }
            this.f27966c = false;
        }
        return i10;
    }
}
