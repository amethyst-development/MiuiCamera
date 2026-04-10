package Hf;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends Lambda implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3557a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, int i10) {
        super(1);
        this.f3557a = i10;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    @Override // lf.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        boolean zEquals;
        switch (this.f3557a) {
            case 0:
                Method method = (Method) obj;
                boolean z4 = false;
                if (!method.isSynthetic()) {
                    if (((r) this.b).f3559a.isEnum()) {
                        String name = method.getName();
                        if (kotlin.jvm.internal.l.a(name, "values")) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            kotlin.jvm.internal.l.e(parameterTypes, "method.parameterTypes");
                            zEquals = parameterTypes.length == 0;
                            if (!zEquals) {
                                z4 = true;
                            }
                        } else {
                            if (kotlin.jvm.internal.l.a(name, "valueOf")) {
                                zEquals = Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
                            }
                            if (!zEquals) {
                            }
                        }
                    }
                }
                return Boolean.valueOf(z4);
            default:
                ((vj.b) this.b).cancel();
                return We.s.f9920a;
        }
    }
}
