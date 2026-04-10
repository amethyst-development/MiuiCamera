package z6;

/* JADX INFO: renamed from: z6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3744e extends C3749j {
    public final transient AbstractC3745f b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3744e(String str, AbstractC3745f abstractC3745f, int i10) {
        super(str, null, null);
        this.b = abstractC3745f;
    }

    @Override // z6.AbstractC3742c
    public final Object c() {
        return this.b;
    }

    public C3744e(String str, AbstractC3745f abstractC3745f) {
        this(str, abstractC3745f, 0);
        this.b = abstractC3745f;
    }
}
