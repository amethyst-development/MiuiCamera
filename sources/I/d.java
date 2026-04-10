package I;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f3627c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f3628a;
    public H.b b = null;

    public abstract H.m a();

    public final H.m b() {
        H.m mVarA = a();
        if (mVarA != null) {
            return mVarA;
        }
        d dVar = this.f3628a;
        return dVar != null ? dVar.b() : null;
    }
}
