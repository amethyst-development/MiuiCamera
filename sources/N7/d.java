package N7;

import D7.i;
import com.miui.camerainfra.cloudconfig.data.http.bean.Data;
import io.reactivex.Observable;
import kotlin.jvm.internal.Lambda;
import lf.l;
import z8.C3763c;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends Lambda implements l<Throwable, C3763c<i<? extends Data>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5695a = new d(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final C3763c<i<? extends Data>> invoke(Throwable th2) {
        Throwable it = th2;
        kotlin.jvm.internal.l.f(it, "it");
        Observable observableJust = Observable.just(new i(new i.a(it)));
        kotlin.jvm.internal.l.e(observableJust, "just(Result.failure(it))");
        return new C3763c<>(observableJust);
    }
}
