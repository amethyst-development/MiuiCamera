package R5;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8164a;

    public a(int i10) {
        this.f8164a = i10;
    }

    public final boolean a() {
        return this.f8164a != 0;
    }

    public final boolean b() {
        return (this.f8164a & 4) != 0;
    }

    @NonNull
    public final String toString() {
        return String.format("status: 0x%x, isNightHDR: %b, isSrHDR: %b, isRawHDR: %b", Integer.valueOf(this.f8164a), Boolean.valueOf((this.f8164a & 2) != 0), Boolean.valueOf(b()), Boolean.valueOf((this.f8164a & 8) != 0));
    }
}
