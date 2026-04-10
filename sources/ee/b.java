package ee;

import android.view.View;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseListAdapter;
import td.AbstractViewOnClickListenerC3382a;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends AbstractViewOnClickListenerC3382a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f21686c;
    public final /* synthetic */ int d;
    public final /* synthetic */ BaseListAdapter e;

    public b(BaseListAdapter baseListAdapter, View view, int i10) {
        this.e = baseListAdapter;
        this.f21686c = view;
        this.d = i10;
    }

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
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v3 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @Override // td.AbstractViewOnClickListenerC3382a
    public final void a() {
        /*
            r3 = this;
            com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseListAdapter r0 = r3.e
            com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate<T> r1 = r0.b
            java.util.ArrayList r0 = r0.f19515a
            int r2 = r3.d
            java.lang.Object r0 = r0.get(r2)
            android.view.View r3 = r3.f21686c
            r1.onItemClickListener(r3, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ee.b.a():void");
    }
}
