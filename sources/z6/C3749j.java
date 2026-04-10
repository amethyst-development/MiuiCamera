package z6;

/* JADX INFO: renamed from: z6.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3749j extends AbstractC3742c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3746g f30616a;

    public C3749j(String str, C3746g c3746g, Throwable th2) {
        super(str, th2);
        this.f30616a = c3746g;
    }

    @Override // z6.AbstractC3742c
    public final C3746g a() {
        return this.f30616a;
    }

    @Override // z6.AbstractC3742c
    public final String b() {
        return super.getMessage();
    }

    public String d() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        C3746g c3746g = this.f30616a;
        String strD = d();
        if (c3746g == null && strD == null) {
            return message;
        }
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append(message);
        if (strD != null) {
            sb2.append(strD);
        }
        if (c3746g != null) {
            sb2.append("\n at ");
            sb2.append(c3746g.toString());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }
}
