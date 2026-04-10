package Sf;

import A.C0542c0;
import Xe.A;
import Xe.B;
import Xe.F;
import Xe.z;
import androidx.exifinterface.media.ExifInterface;
import ig.EnumC2777c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8473a = new LinkedHashMap();

    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8474a;
        public final /* synthetic */ t b;

        /* JADX INFO: renamed from: Sf.t$a$a, reason: collision with other inner class name */
        public final class C0101a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f8475a;
            public final ArrayList b = new ArrayList();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public We.j<String, w> f8476c = new We.j<>(ExifInterface.GPS_MEASUREMENT_INTERRUPTED, null);

            public C0101a(a aVar, String str) {
                this.f8475a = str;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            public final void a(String type, h... hVarArr) {
                w wVar;
                kotlin.jvm.internal.l.f(type, "type");
                ArrayList arrayList = this.b;
                if (hVarArr.length == 0) {
                    wVar = null;
                } else {
                    A a10 = new A(new Dd.b(hVarArr, 1));
                    int iH = F.H(Xe.m.y(a10, 10));
                    if (iH < 16) {
                        iH = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
                    Iterator it = a10.iterator();
                    while (true) {
                        B b = (B) it;
                        if (!b.f10149a.hasNext()) {
                            break;
                        }
                        z zVar = (z) b.next();
                        linkedHashMap.put(Integer.valueOf(zVar.f10171a), (h) zVar.b);
                    }
                    wVar = new w(linkedHashMap);
                }
                arrayList.add(new We.j(type, wVar));
            }

            public final void b(EnumC2777c type) {
                kotlin.jvm.internal.l.f(type, "type");
                String strC = type.c();
                kotlin.jvm.internal.l.e(strC, "type.desc");
                this.f8476c = new We.j<>(strC, null);
            }

            /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            public final void c(String type, h... hVarArr) {
                kotlin.jvm.internal.l.f(type, "type");
                A a10 = new A(new Dd.b(hVarArr, 1));
                int iH = F.H(Xe.m.y(a10, 10));
                if (iH < 16) {
                    iH = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
                Iterator it = a10.iterator();
                while (true) {
                    B b = (B) it;
                    if (!b.f10149a.hasNext()) {
                        this.f8476c = new We.j<>(type, new w(linkedHashMap));
                        return;
                    } else {
                        z zVar = (z) b.next();
                        linkedHashMap.put(Integer.valueOf(zVar.f10171a), (h) zVar.b);
                    }
                }
            }
        }

        public a(t tVar, String className) {
            kotlin.jvm.internal.l.f(className, "className");
            this.b = tVar;
            this.f8474a = className;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r12v6, resolved type: B */
        /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: A */
        /* JADX WARN: Multi-variable type inference failed */
        public final void a(String str, lf.l<? super C0101a, We.s> lVar) {
            LinkedHashMap linkedHashMap = this.b.f8473a;
            C0101a c0101a = new C0101a(this, str);
            lVar.invoke(c0101a);
            ArrayList arrayList = c0101a.b;
            ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((String) ((We.j) it.next()).f9910a);
            }
            String ret = c0101a.f8476c.f9910a;
            String str2 = c0101a.f8475a;
            kotlin.jvm.internal.l.f(ret, "ret");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append('(');
            sb2.append(Xe.u.a0(arrayList2, "", null, null, Tf.w.f8677a, 30));
            sb2.append(')');
            if (ret.length() > 1) {
                ret = C0542c0.h(';', "L", ret);
            }
            sb2.append(ret);
            String jvmDescriptor = sb2.toString();
            String internalName = this.f8474a;
            kotlin.jvm.internal.l.f(internalName, "internalName");
            kotlin.jvm.internal.l.f(jvmDescriptor, "jvmDescriptor");
            String str3 = internalName + NameUtil.PERIOD + jvmDescriptor;
            w wVar = c0101a.f8476c.b;
            ArrayList arrayList3 = new ArrayList(Xe.m.y(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add((w) ((We.j) it2.next()).b);
            }
            linkedHashMap.put(str3, new n(wVar, arrayList3));
        }
    }
}
