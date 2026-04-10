package Af;

import Xe.I;
import ig.EnumC2777c;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f966a = I.C(Tf.x.d("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
    public static final LinkedHashSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f967c;
    public static final LinkedHashSet d;
    public static final LinkedHashSet e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LinkedHashSet f968f;

    static {
        List<EnumC2777c> listA = Xe.m.A(EnumC2777c.BOOLEAN, EnumC2777c.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC2777c enumC2777c : listA) {
            String strB = enumC2777c.f().f().b();
            kotlin.jvm.internal.l.e(strB, "it.wrapperFqName.shortName().asString()");
            Xe.q.H(linkedHashSet, Tf.x.c(strB, enumC2777c.b + "Value()" + enumC2777c.c()));
        }
        b = I.B(I.B(I.B(I.B(I.B(I.B(linkedHashSet, Tf.x.d("List", "sort(Ljava/util/Comparator;)V")), Tf.x.c("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), Tf.x.c("Double", "isInfinite()Z", "isNaN()Z")), Tf.x.c("Float", "isInfinite()Z", "isNaN()Z")), Tf.x.c("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), Tf.x.c("CharSequence", "isEmpty()Z"));
        f967c = I.B(I.B(I.B(I.B(I.B(I.B(Tf.x.c("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), Tf.x.d("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), Tf.x.c("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), Tf.x.c("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), Tf.x.d("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), Tf.x.d("List", "replaceAll(Ljava/util/function/UnaryOperator;)V")), Tf.x.d("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        d = I.B(I.B(Tf.x.d("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), Tf.x.d("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), Tf.x.d("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        EnumC2777c enumC2777c2 = EnumC2777c.BOOLEAN;
        EnumC2777c enumC2777c3 = EnumC2777c.BYTE;
        List listA2 = Xe.m.A(enumC2777c2, enumC2777c3, EnumC2777c.DOUBLE, EnumC2777c.FLOAT, enumC2777c3, EnumC2777c.INT, EnumC2777c.LONG, EnumC2777c.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = listA2.iterator();
        while (it.hasNext()) {
            String strB2 = ((EnumC2777c) it.next()).f().f().b();
            kotlin.jvm.internal.l.e(strB2, "it.wrapperFqName.shortName().asString()");
            String[] strArrA = Tf.x.a("Ljava/lang/String;");
            Xe.q.H(linkedHashSet2, Tf.x.c(strB2, (String[]) Arrays.copyOf(strArrA, strArrA.length)));
        }
        String[] strArrA2 = Tf.x.a("D");
        LinkedHashSet linkedHashSetB = I.B(linkedHashSet2, Tf.x.c("Float", (String[]) Arrays.copyOf(strArrA2, strArrA2.length)));
        String[] strArrA3 = Tf.x.a("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        e = I.B(linkedHashSetB, Tf.x.c("String", (String[]) Arrays.copyOf(strArrA3, strArrA3.length)));
        String[] strArrA4 = Tf.x.a("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f968f = Tf.x.c("Throwable", (String[]) Arrays.copyOf(strArrA4, strArrA4.length));
    }
}
