package P6;

import java.util.Collection;
import java.util.Iterator;
import z6.AbstractC3748i;
import z6.C3746g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends f {
    public final Collection<Object> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient String f7575f;

    public g(AbstractC3748i abstractC3748i, String str, C3746g c3746g, Collection collection) {
        super(abstractC3748i, str, c3746g);
        this.e = collection;
    }

    @Override // z6.C3749j
    public final String d() {
        Collection<Object> collection;
        String str = this.f7575f;
        if (str != null || (collection = this.e) == null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(100);
        int size = collection.size();
        if (size != 1) {
            sb2.append(" (");
            sb2.append(size);
            sb2.append(" known properties: ");
            Iterator<Object> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                sb2.append('\"');
                sb2.append(String.valueOf(it.next()));
                sb2.append('\"');
                if (sb2.length() > 1000) {
                    sb2.append(" [truncated]");
                    break;
                }
                if (it.hasNext()) {
                    sb2.append(", ");
                }
            }
        } else {
            sb2.append(" (one known property: \"");
            sb2.append(String.valueOf(collection.iterator().next()));
            sb2.append('\"');
        }
        sb2.append("])");
        String string = sb2.toString();
        this.f7575f = string;
        return string;
    }
}
