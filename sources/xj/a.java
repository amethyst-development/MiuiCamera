package xj;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import vj.f;
import vj.v;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gson f30204a;

    public a(Gson gson) {
        this.f30204a = gson;
    }

    @Override // vj.f.a
    public final f a(Type type, Annotation[] annotationArr) {
        TypeToken<?> typeToken = TypeToken.get(type);
        Gson gson = this.f30204a;
        return new b(gson, gson.getAdapter(typeToken));
    }

    @Override // vj.f.a
    public final f<ResponseBody, ?> b(Type type, Annotation[] annotationArr, v vVar) {
        TypeToken<?> typeToken = TypeToken.get(type);
        Gson gson = this.f30204a;
        return new c(gson, gson.getAdapter(typeToken));
    }
}
