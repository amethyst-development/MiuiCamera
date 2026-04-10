package y6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: y6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC3682f {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: y6.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30266a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f30267c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("ANY", 0);
            f30266a = aVar;
            a aVar2 = new a("NON_PRIVATE", 1);
            a aVar3 = new a("PROTECTED_AND_PUBLIC", 2);
            a aVar4 = new a("PUBLIC_ONLY", 3);
            b = aVar4;
            a aVar5 = new a("NONE", 4);
            f30267c = aVar5;
            a aVar6 = new a(com.android.camera.data.data.c.VALUE_SELECT_DEFAULT, 5);
            d = aVar6;
            e = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }

        public final boolean a(Member member) {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return true;
            }
            if (iOrdinal == 1) {
                return !Modifier.isPrivate(member.getModifiers());
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return false;
                }
            } else if (Modifier.isProtected(member.getModifiers())) {
                return true;
            }
            return Modifier.isPublic(member.getModifiers());
        }
    }

    a creatorVisibility() default a.d;

    a fieldVisibility() default a.d;

    a getterVisibility() default a.d;

    a isGetterVisibility() default a.d;

    a setterVisibility() default a.d;
}
