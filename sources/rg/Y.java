package rg;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import sf.InterfaceC3330b;
import xg.AbstractC3642e;
import xg.C3641d;
import xg.y;

/* JADX INFO: loaded from: classes6.dex */
public final class Y extends AbstractC3642e<W<?>, W<?>> {
    public static final a b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y f27991c = new Y(Xe.w.f10168a);

    public static final class a extends xg.y<W<?>, W<?>> {
        public static Y c(List list) {
            return list.isEmpty() ? Y.f27991c : new Y(list);
        }

        @Override // xg.y
        public final int a(ConcurrentHashMap concurrentHashMap, String str, y.a aVar) {
            int iIntValue;
            kotlin.jvm.internal.l.f(concurrentHashMap, "<this>");
            Integer num = (Integer) concurrentHashMap.get(str);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(str);
                    if (num2 == null) {
                        Object objInvoke = aVar.invoke(str);
                        concurrentHashMap.putIfAbsent(str, Integer.valueOf(((Number) objInvoke).intValue()));
                        num2 = (Integer) objInvoke;
                    }
                    iIntValue = num2.intValue();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iIntValue;
        }
    }

    public Y() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public Y(List<? extends W<?>> list) {
        xg.l lVar = xg.l.f30165a;
        kotlin.jvm.internal.l.d(lVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this.f30158a = lVar;
        for (W<?> w5 : list) {
            InterfaceC3330b tClass = w5.b();
            kotlin.jvm.internal.l.f(tClass, "tClass");
            int iB = b.b(tClass);
            int iC = this.f30158a.c();
            if (iC != 0) {
                if (iC == 1) {
                    Object obj = this.f30158a;
                    kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                    xg.r rVar = (xg.r) obj;
                    int i10 = rVar.b;
                    if (i10 == iB) {
                        this.f30158a = new xg.r(iB, w5);
                    } else {
                        C3641d c3641d = new C3641d();
                        c3641d.f30156a = new Object[20];
                        c3641d.b = 0;
                        this.f30158a = c3641d;
                        c3641d.d(i10, rVar.f30170a);
                    }
                }
                this.f30158a.d(iB, w5);
            } else {
                this.f30158a = new xg.r(iB, w5);
            }
        }
    }
}
