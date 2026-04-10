package bg;

import java.io.IOException;

/* JADX INFO: renamed from: bg.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1385j extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1391p f11526a;

    public C1385j(String str) {
        super(str);
        this.f11526a = null;
    }

    public static C1385j a() {
        return new C1385j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }
}
