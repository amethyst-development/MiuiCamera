package ij;

import com.android.camera.log.Log;
import fj.AbstractC2614a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ja.b f22805a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fj.d[] f22806c;
    public final String[] d;
    public final String[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final fj.d f22807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f22809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public hj.a<?, ?> f22810i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(Ja.b bVar, Class<? extends AbstractC2614a<?, ?>> cls) {
        this.f22805a = bVar;
        try {
            this.b = (String) cls.getField("TABLENAME").get(null);
            fj.d[] dVarArrB = b(cls);
            this.f22806c = dVarArrB;
            this.d = new String[dVarArrB.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            fj.d dVar = null;
            for (int i10 = 0; i10 < dVarArrB.length; i10++) {
                fj.d dVar2 = dVarArrB[i10];
                String str = dVar2.e;
                this.d[i10] = str;
                if (dVar2.d) {
                    arrayList.add(str);
                    dVar = dVar2;
                } else {
                    arrayList2.add(str);
                }
            }
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.e = strArr;
            fj.d dVar3 = strArr.length == 1 ? dVar : null;
            this.f22807f = dVar3;
            this.f22809h = new e(bVar, this.b, this.d, strArr);
            if (dVar3 == null) {
                this.f22808g = false;
            } else {
                Class<?> cls2 = dVar3.b;
                this.f22808g = cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class);
            }
        } catch (Exception e) {
            fj.c cVar = new fj.c("Could not init DAOConfig");
            try {
                cVar.initCause(e);
                throw cVar;
            } catch (Throwable th2) {
                Log.e("greenDAO", "Could not set initial cause", th2);
                Log.e("greenDAO", "Initial cause is:", e);
                throw cVar;
            }
        }
    }

    public static fj.d[] b(Class<? extends AbstractC2614a<?, ?>> cls) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        Field[] declaredFields = Class.forName(cls.getName().concat("$Properties")).getDeclaredFields();
        ArrayList<fj.d> arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof fj.d) {
                    arrayList.add((fj.d) obj);
                }
            }
        }
        fj.d[] dVarArr = new fj.d[arrayList.size()];
        for (fj.d dVar : arrayList) {
            int i10 = dVar.f22190a;
            if (dVarArr[i10] != null) {
                throw new fj.c("Duplicate property ordinals");
            }
            dVarArr[i10] = dVar;
        }
        return dVarArr;
    }

    public final void a() {
        if (this.f22808g) {
            this.f22810i = new hj.b();
            return;
        }
        Ib.c cVar = new Ib.c();
        cVar.f3741a = new HashMap();
        cVar.b = new ReentrantLock();
        this.f22810i = cVar;
    }

    public final Object clone() throws CloneNotSupportedException {
        return new a(this);
    }

    public a(a aVar) {
        this.f22805a = aVar.f22805a;
        this.b = aVar.b;
        this.f22806c = aVar.f22806c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f22807f = aVar.f22807f;
        this.f22809h = aVar.f22809h;
        this.f22808g = aVar.f22808g;
    }
}
