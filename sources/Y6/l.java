package Y6;

import J6.C;
import J6.InterfaceC0893c;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    public static final class a extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f10274a;
        public final Class<?> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final J6.n<Object> f10275c;
        public final J6.n<Object> d;

        public a(e eVar, Class cls, J6.n nVar, Class cls2, J6.n nVar2) {
            this.f10274a = cls;
            this.f10275c = nVar;
            this.b = cls2;
            this.d = nVar2;
        }

        @Override // Y6.l
        public final l b(Class<?> cls, J6.n<Object> nVar) {
            return new c(this, new f[]{new f(this.f10274a, this.f10275c), new f(this.b, this.d), new f(cls, nVar)});
        }

        @Override // Y6.l
        public final J6.n<Object> c(Class<?> cls) {
            if (cls == this.f10274a) {
                return this.f10275c;
            }
            if (cls == this.b) {
                return this.d;
            }
            return null;
        }
    }

    public static final class b extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10276a = new b();

        @Override // Y6.l
        public final l b(Class<?> cls, J6.n<Object> nVar) {
            return new e(this, cls, nVar);
        }

        @Override // Y6.l
        public final J6.n<Object> c(Class<?> cls) {
            return null;
        }
    }

    public static final class c extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f[] f10277a;

        public c(l lVar, f[] fVarArr) {
            this.f10277a = fVarArr;
        }

        @Override // Y6.l
        public final l b(Class<?> cls, J6.n<Object> nVar) {
            f[] fVarArr = this.f10277a;
            int length = fVarArr.length;
            if (length == 8) {
                return this;
            }
            f[] fVarArr2 = (f[]) Arrays.copyOf(fVarArr, length + 1);
            fVarArr2[length] = new f(cls, nVar);
            return new c(this, fVarArr2);
        }

        @Override // Y6.l
        public final J6.n<Object> c(Class<?> cls) {
            f[] fVarArr = this.f10277a;
            f fVar = fVarArr[0];
            if (fVar.f10280a == cls) {
                return fVar.b;
            }
            f fVar2 = fVarArr[1];
            if (fVar2.f10280a == cls) {
                return fVar2.b;
            }
            f fVar3 = fVarArr[2];
            if (fVar3.f10280a == cls) {
                return fVar3.b;
            }
            switch (fVarArr.length) {
                case 8:
                    f fVar4 = fVarArr[7];
                    if (fVar4.f10280a == cls) {
                        return fVar4.b;
                    }
                case 7:
                    f fVar5 = fVarArr[6];
                    if (fVar5.f10280a == cls) {
                        return fVar5.b;
                    }
                case 6:
                    f fVar6 = fVarArr[5];
                    if (fVar6.f10280a == cls) {
                        return fVar6.b;
                    }
                case 5:
                    f fVar7 = fVarArr[4];
                    if (fVar7.f10280a == cls) {
                        return fVar7.b;
                    }
                case 4:
                    f fVar8 = fVarArr[3];
                    if (fVar8.f10280a == cls) {
                        return fVar8.b;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J6.n<Object> f10278a;
        public final l b;

        public d(J6.n<Object> nVar, l lVar) {
            this.f10278a = nVar;
            this.b = lVar;
        }
    }

    public static final class e extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f10279a;
        public final J6.n<Object> b;

        public e(l lVar, Class<?> cls, J6.n<Object> nVar) {
            this.f10279a = cls;
            this.b = nVar;
        }

        @Override // Y6.l
        public final l b(Class<?> cls, J6.n<Object> nVar) {
            return new a(this, this.f10279a, this.b, cls, nVar);
        }

        @Override // Y6.l
        public final J6.n<Object> c(Class<?> cls) {
            if (cls == this.f10279a) {
                return this.b;
            }
            return null;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f10280a;
        public final J6.n<Object> b;

        public f(Class<?> cls, J6.n<Object> nVar) {
            this.f10280a = cls;
            this.b = nVar;
        }
    }

    public final d a(J6.i iVar, C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<Object> nVarP = c6.p(iVar, interfaceC0893c);
        return new d(nVarP, b(iVar.f3983a, nVarP));
    }

    public abstract l b(Class<?> cls, J6.n<Object> nVar);

    public abstract J6.n<Object> c(Class<?> cls);
}
