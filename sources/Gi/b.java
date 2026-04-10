package Gi;

import Fi.a;
import Ih.n;
import android.content.Context;
import android.content.res.Configuration;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.view.LayoutInflaterCompat;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.LifecycleOwner;
import androidx.view.OnLifecycleEvent;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public miuix.appcompat.app.d f3208c;
    public final ArrayMap<View, C0044b> d;
    public final ArrayMap<View, List<Fi.c>> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayMap<Integer, Fi.c> f3209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f3210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayMap<Integer, Ei.b> f3211h;

    public class a implements LifecycleObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f3212a;

        @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
        public void onCreate() {
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy() {
            b bVar = this.f3212a;
            bVar.getClass();
            Fi.b bVarA = Fi.b.a();
            Context contextA = bVar.a();
            bVarA.getClass();
            Fi.b.f2967a.remove(Integer.valueOf(contextA.hashCode()));
            bVar.f3208c = null;
            bVar.d.clear();
            bVar.e.clear();
            this.f3212a = null;
        }
    }

    /* JADX INFO: renamed from: Gi.b$b, reason: collision with other inner class name */
    public class C0044b implements Ei.a<View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f3213a;

        public C0044b(View view) {
            this.f3213a = view;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Ei.a
        public final /* bridge */ /* synthetic */ View Pf() {
            return null;
        }

        @Override // Ei.a
        public final void s9(Configuration configuration, Fi.d dVar, boolean z4) {
            b bVar = b.this;
            ArrayMap<View, List<Fi.c>> arrayMap = bVar.e;
            View view = this.f3213a;
            List<Fi.c> list = arrayMap.get(view);
            int i10 = bVar.f3209f.get(Integer.valueOf(view.getId())).d;
            if (configuration == null) {
                configuration = bVar.a().getResources().getConfiguration();
            }
            int i11 = configuration.orientation;
            if (list == null || list.isEmpty()) {
                return;
            }
            if (i10 != 3 && i11 != i10) {
                Iterator<Fi.c> it = list.iterator();
                while (it.hasNext()) {
                    View view2 = it.next().f2969c;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
                return;
            }
            for (Fi.c cVar : list) {
                cVar.getClass();
                int i12 = dVar.f2970a & 7;
                View view3 = cVar.f2969c;
                if (view3 != null) {
                    view3.setVisibility(cVar.b < i12 ? 0 : 8);
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: Ei.a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14, types: [Ei.a, miuix.appcompat.app.d] */
    public b(Ei.a aVar) {
        this.f3208c = (miuix.appcompat.app.d) aVar;
        if (aVar.Pf() instanceof LifecycleOwner) {
            Lifecycle lifecycle = ((LifecycleOwner) this.f3208c.Pf()).getLifecycle();
            a aVar2 = new a();
            aVar2.f3212a = this;
            lifecycle.addObserver(aVar2);
        }
        this.d = new ArrayMap<>();
        this.e = new ArrayMap<>();
        this.f3209f = new ArrayMap<>();
        this.f3211h = new ArrayMap<>();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(a());
        d dVar = new d(this);
        LayoutInflater.Factory2 factory2 = layoutInflaterFrom.getFactory2();
        if (factory2 == null && layoutInflaterFrom.getFactory() == null) {
            LayoutInflaterCompat.setFactory2(layoutInflaterFrom, dVar);
        } else if (factory2 instanceof Hi.a) {
            ((Hi.a) layoutInflaterFrom.getFactory2()).a(dVar);
        } else {
            dVar.f3622a = factory2;
            try {
                Ci.a.h(layoutInflaterFrom, layoutInflaterFrom.getClass().getSuperclass(), "mFactory2", dVar);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }
        Context contextA = a();
        n nVarD = Ih.a.d(a(), null);
        Fi.b bVarA = Fi.b.a();
        float f10 = contextA.getResources().getDisplayMetrics().density;
        a.C0037a c0037aB = Di.a.b(nVarD);
        bVarA.getClass();
        this.b = Fi.b.b(contextA, c0037aB);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [Ei.a, miuix.appcompat.app.d] */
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
    public final void b(Configuration configuration) {
        Context contextA = a();
        n nVarD = Ih.a.d(a(), null);
        Fi.b bVarA = Fi.b.a();
        int i10 = configuration.densityDpi;
        a.C0037a c0037aB = Di.a.b(nVarD);
        bVarA.getClass();
        Fi.a aVarB = Fi.b.b(contextA, c0037aB);
        this.b = aVarB;
        boolean zEquals = Objects.equals(aVarB, this.f3214a);
        Fi.a aVar = this.b;
        boolean z4 = !zEquals;
        Fi.d dVar = new Fi.d();
        dVar.f2970a = 4103;
        if (aVar != null) {
            dVar.f2970a = aVar.f2959a;
        }
        this.f3208c.he(configuration, dVar, z4);
        Iterator<View> it = this.d.keySet().iterator();
        while (it.hasNext()) {
            C0044b c0044b = this.d.get(it.next());
            if (c0044b != null) {
                c0044b.he(configuration, dVar, z4);
            }
        }
        for (Integer num : this.f3211h.keySet()) {
            Ei.b bVar = this.f3211h.get(num);
            if (bVar == null) {
                bVar = (Ei.b) this.f3210g.findViewById(num.intValue());
                this.f3211h.put(num, bVar);
            }
            bVar.a();
        }
    }

    public final void c() {
        Fi.a aVar = this.f3214a;
        Fi.a aVar2 = this.b;
        aVar.getClass();
        if (aVar2 != null) {
            aVar.b = aVar2.b;
            aVar.f2959a = aVar2.f2959a;
            aVar.e = aVar2.e;
            aVar.f2961f = aVar2.f2961f;
            aVar.f2960c = aVar2.f2960c;
            aVar.d = aVar2.d;
        }
    }
}
