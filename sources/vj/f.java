package vj;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes8.dex */
public interface f<F, T> {

    public static abstract class a {
        @Nullable
        public f a(Type type, Annotation[] annotationArr) {
            return null;
        }

        @Nullable
        public f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, v vVar) {
            return null;
        }
    }

    @Nullable
    T convert(F f10) throws IOException;
}
