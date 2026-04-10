package B6;

import z6.AbstractC3748i;
import z6.C3749j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends C3749j {
    public transient AbstractC3748i b;

    public b(AbstractC3748i abstractC3748i, String str) {
        super(str, abstractC3748i == null ? null : abstractC3748i.l(), null);
        this.b = abstractC3748i;
    }

    /* JADX DEBUG: Method merged with bridge method: c()Ljava/lang/Object; */
    @Override // z6.AbstractC3742c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC3748i c() {
        return this.b;
    }
}
