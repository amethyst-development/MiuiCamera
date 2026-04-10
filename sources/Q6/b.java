package Q6;

import java.nio.file.Path;

/* JADX INFO: loaded from: classes2.dex */
public class b extends a {
    public final Class<?> b = Path.class;

    @Override // Q6.a
    public final e a(Class cls) {
        if (cls == this.b) {
            return new e(Path.class);
        }
        return null;
    }

    @Override // Q6.a
    public final f b(Class cls) {
        if (this.b.isAssignableFrom(cls)) {
            return new f(Path.class);
        }
        return null;
    }
}
