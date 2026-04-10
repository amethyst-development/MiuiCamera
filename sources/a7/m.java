package a7;

import J6.C;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends J6.i implements J6.m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f10735i = n.f10740g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.i f10736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J6.i[] f10737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f10738h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(Class<?> cls, n nVar, J6.i iVar, J6.i[] iVarArr, int i10, Object obj, Object obj2, boolean z4) {
        super(cls, i10, obj, obj2, z4);
        this.f10738h = nVar == null ? f10735i : nVar;
        this.f10736f = iVar;
        this.f10737g = iVarArr;
    }

    public static void M(Class cls, StringBuilder sb2, boolean z4) {
        if (!cls.isPrimitive()) {
            sb2.append('L');
            String name = cls.getName();
            int length = name.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = name.charAt(i10);
                if (cCharAt == '.') {
                    cCharAt = '/';
                }
                sb2.append(cCharAt);
            }
            if (z4) {
                sb2.append(';');
                return;
            }
            return;
        }
        if (cls == Boolean.TYPE) {
            sb2.append('Z');
            return;
        }
        if (cls == Byte.TYPE) {
            sb2.append('B');
            return;
        }
        if (cls == Short.TYPE) {
            sb2.append('S');
            return;
        }
        if (cls == Character.TYPE) {
            sb2.append('C');
            return;
        }
        if (cls == Integer.TYPE) {
            sb2.append('I');
            return;
        }
        if (cls == Long.TYPE) {
            sb2.append('J');
            return;
        }
        if (cls == Float.TYPE) {
            sb2.append('F');
        } else if (cls == Double.TYPE) {
            sb2.append('D');
        } else {
            if (cls != Void.TYPE) {
                throw new IllegalStateException("Unrecognized primitive type: ".concat(cls.getName()));
            }
            sb2.append('V');
        }
    }

    public final boolean N(int i10) {
        return this.f3983a.getTypeParameters().length == i10;
    }

    public String O() {
        return this.f3983a.getName();
    }

    @Override // J6.m
    public final void b(AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        H6.c cVar = new H6.c(this, EnumC3751l.VALUE_STRING);
        hVar.e(abstractC3745f, cVar);
        f(abstractC3745f, c6);
        hVar.f(abstractC3745f, cVar);
    }

    @Override // H6.a
    public final String d() {
        return O();
    }

    @Override // J6.i
    public final J6.i e(int i10) {
        return this.f10738h.d(i10);
    }

    @Override // J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.O(O());
    }

    @Override // J6.i
    public final int g() {
        return this.f10738h.b.length;
    }

    @Override // J6.i
    public final J6.i i(Class<?> cls) {
        J6.i iVarI;
        J6.i[] iVarArr;
        if (cls == this.f3983a) {
            return this;
        }
        if (cls.isInterface() && (iVarArr = this.f10737g) != null) {
            for (J6.i iVar : iVarArr) {
                J6.i iVarI2 = iVar.i(cls);
                if (iVarI2 != null) {
                    return iVarI2;
                }
            }
        }
        J6.i iVar2 = this.f10736f;
        if (iVar2 == null || (iVarI = iVar2.i(cls)) == null) {
            return null;
        }
        return iVarI;
    }

    @Override // J6.i
    public n j() {
        return this.f10738h;
    }

    @Override // J6.i
    public final List<J6.i> n() {
        int length;
        J6.i[] iVarArr = this.f10737g;
        if (iVarArr != null && (length = iVarArr.length) != 0) {
            return length != 1 ? Arrays.asList(iVarArr) : Collections.singletonList(iVarArr[0]);
        }
        return Collections.emptyList();
    }

    @Override // J6.i
    public J6.i q() {
        return this.f10736f;
    }

    public m(m mVar) {
        super(mVar);
        this.f10736f = mVar.f10736f;
        this.f10737g = mVar.f10737g;
        this.f10738h = mVar.f10738h;
    }
}
