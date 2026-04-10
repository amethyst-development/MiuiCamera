package Tf;

import Tf.n;
import androidx.exifinterface.media.ExifInterface;
import ig.EnumC2777c;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f8672a = new o();

    public static n a(String representation) {
        EnumC2777c enumC2777c;
        n bVar;
        kotlin.jvm.internal.l.f(representation, "representation");
        char cCharAt = representation.charAt(0);
        EnumC2777c[] enumC2777cArrValues = EnumC2777c.values();
        int length = enumC2777cArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                enumC2777c = null;
                break;
            }
            enumC2777c = enumC2777cArrValues[i10];
            if (enumC2777c.c().charAt(0) == cCharAt) {
                break;
            }
            i10++;
        }
        if (enumC2777c != null) {
            return new n.c(enumC2777c);
        }
        if (cCharAt == 'V') {
            return new n.c(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            bVar = new n.a(a(strSubstring));
        } else {
            if (cCharAt == 'L') {
                Cg.p.S(representation, ';');
            }
            String strSubstring2 = representation.substring(1, representation.length() - 1);
            kotlin.jvm.internal.l.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            bVar = new n.b(strSubstring2);
        }
        return bVar;
    }

    public static String c(n type) {
        String strC;
        kotlin.jvm.internal.l.f(type, "type");
        if (type instanceof n.a) {
            return "[" + c(((n.a) type).f8669i);
        }
        if (type instanceof n.c) {
            EnumC2777c enumC2777c = ((n.c) type).f8671i;
            return (enumC2777c == null || (strC = enumC2777c.c()) == null) ? ExifInterface.GPS_MEASUREMENT_INTERRUPTED : strC;
        }
        if (type instanceof n.b) {
            return androidx.appcompat.widget.a.h(new StringBuilder("L"), ((n.b) type).f8670i, ';');
        }
        throw new We.h();
    }

    public final n.b b(String internalName) {
        kotlin.jvm.internal.l.f(internalName, "internalName");
        return new n.b(internalName);
    }
}
