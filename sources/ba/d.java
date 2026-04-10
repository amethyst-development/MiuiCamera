package ba;

import We.s;
import X6.o;
import Xb.t;
import Xe.k;
import android.app.Application;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static final boolean e = Wb.f.c("camera.preview_decode.dump", false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11469f = Wb.f.e("camera.preview_decode.dump_interval", 10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f11470a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f11471c;
    public int d;

    public static final class a {
        public static void a(h hVar, File rootDir, String subDirName, String fileNamePrefix, String fileNameSuffix) {
            int i10 = 0;
            l.f(hVar, "<this>");
            l.f(rootDir, "rootDir");
            l.f(subDirName, "subDirName");
            l.f(fileNamePrefix, "fileNamePrefix");
            l.f(fileNameSuffix, "fileNameSuffix");
            try {
                File file = new File(rootDir, subDirName);
                String str = fileNamePrefix + "_nv21_w_" + hVar.b + "_h_" + hVar.f11476c + "_" + hVar.d + "_" + fileNameSuffix;
                char[] cArr = {NameUtil.USCORE};
                l.f(str, "<this>");
                int length = str.length() - 1;
                boolean z4 = false;
                while (i10 <= length) {
                    boolean zC = k.C(cArr, str.charAt(!z4 ? i10 : length));
                    if (z4) {
                        if (!zC) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (zC) {
                        i10++;
                    } else {
                        z4 = true;
                    }
                }
                t.p(new File(file, str.subSequence(i10, length + 1).toString() + ".yuv"), hVar.f11475a);
                s sVar = s.f9920a;
            } catch (Throwable th2) {
                We.l.a(th2);
            }
        }
    }

    public d(Application context) {
        l.f(context, "context");
        this.f11470a = new LinkedHashMap();
        this.b = new i();
        this.f11471c = context.getExternalFilesDir(null);
    }

    public final synchronized void a(Class<? extends InterfaceC1365b> cls) {
        AbstractC1364a abstractC1364a = (AbstractC1364a) this.f11470a.get(cls);
        if (abstractC1364a != null) {
            abstractC1364a.f11465f = false;
        }
    }

    public final synchronized void b(InterfaceC1365b factory, f decoderParams) {
        l.f(factory, "factory");
        l.f(decoderParams, "decoderParams");
        Class<?> cls = factory.getClass();
        if (!this.f11470a.containsKey(cls)) {
            LinkedHashMap linkedHashMap = this.f11470a;
            AbstractC1364a abstractC1364aA = factory.a(decoderParams);
            if (!abstractC1364aA.d) {
                abstractC1364aA.d = true;
                abstractC1364aA.k();
                abstractC1364aA.f11465f = true;
            }
            linkedHashMap.put(cls, abstractC1364aA);
        }
    }

    public final synchronized void c(Class cls, f decoderParams) {
        l.f(decoderParams, "decoderParams");
        if (!this.f11470a.containsKey(cls)) {
            LinkedHashMap linkedHashMap = this.f11470a;
            AbstractC1364a abstractC1364aA = ((InterfaceC1365b) cls.getDeclaredConstructor(null).newInstance(null)).a(decoderParams);
            if (!abstractC1364aA.d) {
                abstractC1364aA.d = true;
                abstractC1364aA.k();
                abstractC1364aA.f11465f = true;
            }
            linkedHashMap.put(cls, abstractC1364aA);
        }
    }

    public final synchronized void d(Class<? extends InterfaceC1365b> cls) {
        AbstractC1364a abstractC1364a = (AbstractC1364a) this.f11470a.get(cls);
        if (abstractC1364a != null) {
            abstractC1364a.m();
        }
    }

    public final synchronized void e() {
        AbstractC1364a abstractC1364a = (AbstractC1364a) this.f11470a.get(Va.c.class);
        if (abstractC1364a != null) {
            abstractC1364a.f11465f = true;
        }
    }

    public final synchronized void f() {
        try {
            Iterator it = this.f11470a.values().iterator();
            while (it.hasNext()) {
                ((AbstractC1364a) it.next()).l();
            }
            this.f11470a.clear();
            i iVar = this.b;
            synchronized (iVar) {
                iVar.f11480c.clear();
                o oVar = iVar.d;
                oVar.f10074a = null;
                oVar.b = null;
                iVar.e = 0;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
