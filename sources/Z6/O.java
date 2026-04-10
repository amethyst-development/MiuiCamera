package Z6;

import Y6.l;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10438a;

    public static class a extends Q<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10439c;

        public a(int i10, Class<?> cls) {
            super(cls, 0);
            this.f10439c = i10;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            String strValueOf;
            switch (this.f10439c) {
                case 1:
                    Date date = (Date) obj;
                    c6.getClass();
                    if (!c6.f3931a.r(J6.B.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
                        abstractC3745f.r(c6.m().format(date));
                    } else {
                        abstractC3745f.r(String.valueOf(date.getTime()));
                    }
                    break;
                case 2:
                    long timeInMillis = ((Calendar) obj).getTimeInMillis();
                    c6.getClass();
                    if (!c6.f3931a.r(J6.B.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
                        abstractC3745f.r(c6.m().format(new Date(timeInMillis)));
                    } else {
                        abstractC3745f.r(String.valueOf(timeInMillis));
                    }
                    break;
                case 3:
                    abstractC3745f.r(((Class) obj).getName());
                    break;
                case 4:
                    if (c6.f3931a.r(J6.B.WRITE_ENUMS_USING_TO_STRING)) {
                        strValueOf = obj.toString();
                    } else {
                        Enum r32 = (Enum) obj;
                        strValueOf = c6.f3931a.r(J6.B.WRITE_ENUM_KEYS_USING_INDEX) ? String.valueOf(r32.ordinal()) : r32.name();
                    }
                    abstractC3745f.r(strValueOf);
                    break;
                case 5:
                case 6:
                    long jLongValue = ((Number) obj).longValue();
                    abstractC3745f.getClass();
                    abstractC3745f.r(Long.toString(jLongValue));
                    break;
                case 7:
                    abstractC3745f.r(c6.f3931a.b.f4763g.e((byte[]) obj));
                    break;
                default:
                    abstractC3745f.r(obj.toString());
                    break;
            }
        }
    }

    public static class b extends Q<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient Y6.l f10440c;

        public b() {
            super(String.class, 0);
            this.f10440c = l.b.f10276a;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            Class<?> cls = obj.getClass();
            Y6.l lVar = this.f10440c;
            J6.n<Object> nVarC = lVar.c(cls);
            if (nVarC == null) {
                if (cls == Object.class) {
                    nVarC = new a(8, cls);
                    this.f10440c = lVar.b(cls, nVarC);
                } else {
                    nVarC = c6.r(c6.f3931a.c(cls), null);
                    Y6.l lVarB = lVar.b(cls, nVarC);
                    if (lVar != lVarB) {
                        this.f10440c = lVarB;
                    }
                }
            }
            nVarC.f(obj, abstractC3745f, c6);
        }
    }

    public static class c extends Q<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b7.m f10441c;

        public c(Class<?> cls, b7.m mVar) {
            super(cls, 0);
            this.f10441c = mVar;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            if (c6.f3931a.r(J6.B.WRITE_ENUMS_USING_TO_STRING)) {
                abstractC3745f.r(obj.toString());
                return;
            }
            Enum r32 = (Enum) obj;
            if (c6.f3931a.r(J6.B.WRITE_ENUM_KEYS_USING_INDEX)) {
                abstractC3745f.r(String.valueOf(r32.ordinal()));
            } else {
                abstractC3745f.s(this.f10441c.b[r32.ordinal()]);
            }
        }
    }

    public static class d extends Q<Object> {
        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            abstractC3745f.r((String) obj);
        }
    }

    static {
        new N(Object.class);
        f10438a = new d(String.class, 0);
    }
}
