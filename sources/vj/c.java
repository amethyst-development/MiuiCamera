package vj;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface c<R, T> {

    public static abstract class a {
        @Nullable
        public abstract c<?, ?> a(Type type, Annotation[] annotationArr, v vVar);
    }

    Object a(m mVar);

    Type b();
}
