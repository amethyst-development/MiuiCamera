package ga;

import We.n;
import android.content.Context;
import android.os.Bundle;
import com.android.camera.log.Log;
import com.xiaomi.camera.distribution.DistributionProvider;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f22230a = Ag.a.w(C0305a.f22231a);

    /* JADX INFO: renamed from: ga.a$a, reason: collision with other inner class name */
    public static final class C0305a extends Lambda implements InterfaceC2906a<Set<c>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0305a f22231a = new C0305a(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Set<c> invoke() {
            return new LinkedHashSet();
        }
    }

    public static void a(Context context, Bundle bundle, DistributionProvider distributionProvider) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        try {
            String string = context.getString(d.xiaomi_distribution);
            l.e(string, "context.getString(R.string.xiaomi_distribution)");
            ArrayList arrayList = new ArrayList();
            Set<String> setKeySet = bundle.keySet();
            l.e(setKeySet, "metadata.keySet()");
            for (String str : setKeySet) {
                if (l.a(bundle.getString(str, null), string)) {
                    Log.i("AppDistributor", "Discovered: " + str, new Object[0]);
                    Class<?> cls = Class.forName(str);
                    if (c.class.isAssignableFrom(cls)) {
                        Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                        l.d(objNewInstance, "null cannot be cast to non-null type com.xiaomi.camera.distribution.Distributor");
                        c cVar = (c) objNewInstance;
                        for (String str2 : cVar.methods()) {
                            if (arrayList.contains(str2)) {
                                throw new b("This method has been defined by other distributors!");
                            }
                            arrayList.add(str2);
                        }
                        cVar.create(context, distributionProvider);
                        ((Set) f22230a.getValue()).add(cVar);
                    } else {
                        continue;
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            throw new b(e);
        }
    }
}
