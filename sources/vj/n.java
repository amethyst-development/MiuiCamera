package vj;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import vj.f;

/* JADX INFO: loaded from: classes8.dex */
@IgnoreJRERequirement
public final class n extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f29700a = new n();

    @IgnoreJRERequirement
    public static final class a<T> implements f<ResponseBody, Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f<ResponseBody, T> f29701a;

        public a(f<ResponseBody, T> fVar) {
            this.f29701a = fVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // vj.f
        public final Object convert(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.f29701a.convert(responseBody));
        }
    }

    @Override // vj.f.a
    @Nullable
    public final f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, v vVar) {
        if (z.e(type) != Optional.class) {
            return null;
        }
        return new a(vVar.d(z.d(0, (ParameterizedType) type), annotationArr));
    }
}
