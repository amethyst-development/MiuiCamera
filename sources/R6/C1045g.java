package R6;

import J6.AbstractC0891a;
import R6.p;
import b7.i;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: R6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1045g extends u {
    public final C1042d d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1044f f8227f;

    public C1045g(AbstractC0891a abstractC0891a, C1042d c1042d, boolean z4) {
        super(abstractC0891a);
        this.d = c1042d;
        this.e = z4;
    }

    public final G1.l e(i.a aVar, i.a aVar2) {
        if (!this.e) {
            return new G1.l(2);
        }
        Annotation[] declaredAnnotations = aVar.b;
        if (declaredAnnotations == null) {
            declaredAnnotations = aVar.f11435a.getDeclaredAnnotations();
            aVar.b = declaredAnnotations;
        }
        p pVarB = b(declaredAnnotations);
        if (aVar2 != null) {
            Annotation[] declaredAnnotations2 = aVar2.b;
            if (declaredAnnotations2 == null) {
                declaredAnnotations2 = aVar2.f11435a.getDeclaredAnnotations();
                aVar2.b = declaredAnnotations2;
            }
            pVarB = a(pVarB, declaredAnnotations2);
        }
        return pVarB.b();
    }

    public final G1.l[] f(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        if (!this.e) {
            return u.b;
        }
        int length = annotationArr.length;
        G1.l[] lVarArr = new G1.l[length];
        for (int i10 = 0; i10 < length; i10++) {
            p pVarA = a(p.a.b, annotationArr[i10]);
            if (annotationArr2 != null) {
                pVarA = a(pVarA, annotationArr2[i10]);
            }
            lVarArr[i10] = pVarA.b();
        }
        return lVarArr;
    }

    public final k g(Method method, F f10, Method method2) {
        int parameterCount = method.getParameterCount();
        AbstractC0891a abstractC0891a = this.f8253a;
        G1.l[] lVarArr = u.b;
        if (abstractC0891a == null) {
            G1.l lVar = new G1.l(2);
            if (parameterCount != 0) {
                lVarArr = new G1.l[parameterCount];
                for (int i10 = 0; i10 < parameterCount; i10++) {
                    lVarArr[i10] = new G1.l(2);
                }
            }
            return new k(f10, method, lVar, lVarArr);
        }
        if (parameterCount == 0) {
            p pVarB = b(method.getDeclaredAnnotations());
            if (method2 != null) {
                pVarB = a(pVarB, method2.getDeclaredAnnotations());
            }
            return new k(f10, method, pVarB.b(), lVarArr);
        }
        p pVarB2 = b(method.getDeclaredAnnotations());
        if (method2 != null) {
            pVarB2 = a(pVarB2, method2.getDeclaredAnnotations());
        }
        return new k(f10, method, pVarB2.b(), f(method.getParameterAnnotations(), method2 == null ? null : method2.getParameterAnnotations()));
    }

    public final C1044f h(i.a aVar, i.a aVar2) {
        int parameterCount = aVar.d;
        Constructor<?> constructor = aVar.f11435a;
        if (parameterCount < 0) {
            parameterCount = constructor.getParameterCount();
            aVar.d = parameterCount;
        }
        C1042d c1042d = this.d;
        G1.l[] lVarArr = u.b;
        if (this.f8253a == null) {
            G1.l lVar = new G1.l(2);
            if (parameterCount != 0) {
                lVarArr = new G1.l[parameterCount];
                for (int i10 = 0; i10 < parameterCount; i10++) {
                    lVarArr[i10] = new G1.l(2);
                }
            }
            return new C1044f(c1042d, constructor, lVar, lVarArr);
        }
        if (parameterCount == 0) {
            return new C1044f(c1042d, constructor, e(aVar, aVar2), lVarArr);
        }
        Annotation[][] parameterAnnotations = aVar.f11436c;
        if (parameterAnnotations == null) {
            parameterAnnotations = constructor.getParameterAnnotations();
            aVar.f11436c = parameterAnnotations;
        }
        Annotation[][] annotationArr = null;
        lVarArrF = null;
        G1.l[] lVarArrF = null;
        if (parameterCount != parameterAnnotations.length) {
            Class<?> declaringClass = constructor.getDeclaringClass();
            Annotation[] annotationArr2 = b7.i.f11433a;
            if (Enum.class.isAssignableFrom(declaringClass) && parameterCount == parameterAnnotations.length + 2) {
                Annotation[][] annotationArr3 = new Annotation[parameterAnnotations.length + 2][];
                System.arraycopy(parameterAnnotations, 0, annotationArr3, 2, parameterAnnotations.length);
                lVarArrF = f(annotationArr3, null);
                parameterAnnotations = annotationArr3;
            } else if (declaringClass.isMemberClass() && parameterCount == parameterAnnotations.length + 1) {
                Annotation[][] annotationArr4 = new Annotation[parameterAnnotations.length + 1][];
                System.arraycopy(parameterAnnotations, 0, annotationArr4, 1, parameterAnnotations.length);
                annotationArr4[0] = u.f8252c;
                lVarArrF = f(annotationArr4, null);
                parameterAnnotations = annotationArr4;
            }
            if (lVarArrF == null) {
                throw new IllegalStateException(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", constructor.getDeclaringClass().getName(), Integer.valueOf(parameterCount), Integer.valueOf(parameterAnnotations.length)));
            }
        } else {
            if (aVar2 != null) {
                Annotation[][] parameterAnnotations2 = aVar2.f11436c;
                if (parameterAnnotations2 == null) {
                    parameterAnnotations2 = aVar2.f11435a.getParameterAnnotations();
                    aVar2.f11436c = parameterAnnotations2;
                }
                annotationArr = parameterAnnotations2;
            }
            lVarArrF = f(parameterAnnotations, annotationArr);
        }
        return new C1044f(c1042d, constructor, e(aVar, aVar2), lVarArrF);
    }
}
