package T9;

import A.P;
import A.W;
import com.android.camera.data.data.p;
import com.android.camera.log.Log;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<C, I> extends T9.a {
    public Wg.b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f8516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C f8517g;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<String, Object> f8518a = new HashMap<>();
        public final HashMap<String, Object> b = new HashMap<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap<String, Object> f8519c = new HashMap<>();
        public Wg.b d;

        public static String b(HashMap map) {
            StringBuilder sb2 = new StringBuilder();
            try {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    sb2.append((String) ((Map.Entry) it.next()).getKey());
                    sb2.append("\n");
                }
            } catch (ConcurrentModificationException unused) {
                Log.v("DataItemPluginBase", "handle ConcurrentModificationException");
                Iterator it2 = new HashMap(map).entrySet().iterator();
                while (it2.hasNext()) {
                    sb2.append((String) ((Map.Entry) it2.next()).getKey());
                    sb2.append("\n");
                }
            }
            String string = sb2.toString();
            l.e(string, "toString(...)");
            return string;
        }

        public final String a(Class<?> cls) {
            Wg.b bVar = this.d;
            if (bVar != null) {
                String strU = bVar.u(cls);
                return strU == null ? cls.getName() : cls.getName().concat(strU);
            }
            l.n("register");
            throw null;
        }

        public final String toString() {
            String strB = b(this.f8518a);
            String strB2 = b(this.b);
            return W.h(P.g("PluginMap(\nnormalPlugin=", strB, ", \nreInitPlugin=", strB2, ", \nclearPlugin="), b(this.f8519c), ")");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b() {
        this.f8516f = new a();
    }

    public final <T> void s(Class<T> cls) {
        a aVar = this.f8516f;
        aVar.getClass();
        String strA = aVar.a(cls);
        aVar.b.remove(strA);
        aVar.f8519c.remove(strA);
        aVar.f8518a.remove(strA);
    }

    public final <T> Optional<T> t(Class<T> cls) {
        Optional<T> optionalOfNullable = Optional.ofNullable(v(cls));
        l.e(optionalOfNullable, "ofNullable(...)");
        return optionalOfNullable;
    }

    public abstract C u();

    public final <T> T v(Class<T> tClass) {
        l.f(tClass, "tClass");
        a aVar = this.f8516f;
        aVar.getClass();
        String strA = aVar.a(tClass);
        Object objL = aVar.b.get(strA);
        if (objL == null && (objL = aVar.f8518a.get(strA)) == null) {
            objL = aVar.f8519c.get(strA);
        }
        if (objL == null) {
            Wg.b bVarW = w();
            C c6 = this.f8517g;
            l.c(c6);
            objL = bVarW.l(tClass, c6);
            y(objL);
        }
        if (tClass.isInstance(objL)) {
            return tClass.cast(objL);
        }
        if (objL == null) {
            Log.w("DataItemPluginBase", getClass().getName().concat(" getDataObject null"), new Object[0]);
        } else {
            Log.w("DataItemPluginBase", getClass().getName() + " getDataObject valueType = " + objL.getClass().getName() + ", tClassType = " + tClass.getName(), new Object[0]);
        }
        return null;
    }

    public final Wg.b w() {
        Wg.b bVar = this.e;
        if (bVar != null) {
            return bVar;
        }
        l.n("register");
        throw null;
    }

    public final void x(Wg.b register) {
        l.f(register, "register");
        this.e = register;
        a aVar = this.f8516f;
        aVar.getClass();
        aVar.d = register;
        C cU = u();
        this.f8517g = cU;
        List listK = register.k(cU);
        int size = listK.size();
        for (int i10 = 0; i10 < size; i10++) {
            y(listK.get(i10));
        }
    }

    public final void y(Object obj) {
        boolean z4;
        if (obj != null) {
            a aVar = this.f8516f;
            aVar.getClass();
            String strA = aVar.a(obj.getClass());
            boolean z7 = true;
            if (obj instanceof p) {
                aVar.b.put(strA, obj);
                z4 = true;
            } else {
                z4 = false;
            }
            if (obj instanceof com.android.camera.data.data.l) {
                aVar.f8519c.put(strA, obj);
            } else {
                z7 = z4;
            }
            if (z7) {
                return;
            }
            aVar.f8518a.put(strA, obj);
        }
    }

    public b(Wg.b register) {
        l.f(register, "register");
        this.f8516f = new a();
        x(register);
    }
}
