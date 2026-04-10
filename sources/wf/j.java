package wf;

import Xe.w;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f29942a = new j();

    @Override // wf.f
    public final /* bridge */ /* synthetic */ Member a() {
        return null;
    }

    @Override // wf.f
    public final Object call(Object[] args) {
        l.f(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // wf.f
    public final List<Type> getParameterTypes() {
        return w.f10168a;
    }

    @Override // wf.f
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        l.e(TYPE, "TYPE");
        return TYPE;
    }
}
