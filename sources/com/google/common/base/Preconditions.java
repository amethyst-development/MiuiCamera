package com.google.common.base;

import A.C0542c0;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Preconditions {
    private Preconditions() {
    }

    private static String badElementIndex(int i10, int i11, String str) {
        if (i10 < 0) {
            return Strings.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return Strings.lenientFormat("%s (%s) must be less than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(C0542c0.i(26, "negative size: ", i11));
    }

    private static String badPositionIndex(int i10, int i11, String str) {
        if (i10 < 0) {
            return Strings.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return Strings.lenientFormat("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(C0542c0.i(26, "negative size: ", i11));
    }

    private static String badPositionIndexes(int i10, int i11, int i12) {
        return (i10 < 0 || i10 > i12) ? badPositionIndex(i10, i12, "start index") : (i11 < 0 || i11 > i12) ? badPositionIndex(i11, i12, "end index") : Strings.lenientFormat("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void checkArgument(boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @CanIgnoreReturnValue
    public static int checkElementIndex(int i10, int i11) {
        return checkElementIndex(i10, i11, "index");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10) {
        t10.getClass();
        return t10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @CanIgnoreReturnValue
    public static int checkPositionIndex(int i10, int i11) {
        return checkPositionIndex(i10, i11, "index");
    }

    public static void checkPositionIndexes(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException(badPositionIndexes(i10, i11, i12));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void checkState(boolean z4) {
        if (!z4) {
            throw new IllegalStateException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void checkArgument(boolean z4, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @CanIgnoreReturnValue
    public static int checkElementIndex(int i10, int i11, String str) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(badElementIndex(i10, i11, str));
        }
        return i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, @CheckForNull Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @CanIgnoreReturnValue
    public static int checkPositionIndex(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(badPositionIndex(i10, i11, str));
        }
        return i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void checkState(boolean z4, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void checkArgument(boolean z4, String str, @CheckForNull Object... objArr) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, objArr));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, @CheckForNull Object... objArr) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, objArr));
    }

    public static void checkState(boolean z4, @CheckForNull String str, @CheckForNull Object... objArr) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, objArr));
        }
    }

    public static void checkArgument(boolean z4, String str, char c6) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c6)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, char c6) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c6)));
    }

    public static void checkState(boolean z4, String str, char c6) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c6)));
        }
    }

    public static void checkArgument(boolean z4, String str, int i10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, int i10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i10)));
    }

    public static void checkState(boolean z4, String str, int i10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i10)));
        }
    }

    public static void checkArgument(boolean z4, String str, long j10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, long j10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j10)));
    }

    public static void checkState(boolean z4, String str, long j10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j10)));
        }
    }

    public static void checkArgument(boolean z4, String str, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, obj));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, @CheckForNull Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, obj));
    }

    public static void checkState(boolean z4, String str, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj));
        }
    }

    public static void checkArgument(boolean z4, String str, char c6, char c10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c6), Character.valueOf(c10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, char c6, char c10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c6), Character.valueOf(c10)));
    }

    public static void checkState(boolean z4, String str, char c6, char c10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c6), Character.valueOf(c10)));
        }
    }

    public static void checkArgument(boolean z4, String str, char c6, int i10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c6), Integer.valueOf(i10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, char c6, int i10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c6), Integer.valueOf(i10)));
    }

    public static void checkState(boolean z4, String str, char c6, int i10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c6), Integer.valueOf(i10)));
        }
    }

    public static void checkArgument(boolean z4, String str, char c6, long j10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c6), Long.valueOf(j10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, char c6, long j10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c6), Long.valueOf(j10)));
    }

    public static void checkState(boolean z4, String str, char c6, long j10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c6), Long.valueOf(j10)));
        }
    }

    public static void checkArgument(boolean z4, String str, char c6, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Character.valueOf(c6), obj));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, char c6, @CheckForNull Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Character.valueOf(c6), obj));
    }

    public static void checkState(boolean z4, String str, char c6, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Character.valueOf(c6), obj));
        }
    }

    public static void checkArgument(boolean z4, String str, int i10, char c6) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i10), Character.valueOf(c6)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, int i10, char c6) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i10), Character.valueOf(c6)));
    }

    public static void checkState(boolean z4, String str, int i10, char c6) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i10), Character.valueOf(c6)));
        }
    }

    public static void checkArgument(boolean z4, String str, int i10, int i11) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i10), Integer.valueOf(i11)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, int i10, int i11) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    public static void checkState(boolean z4, String str, int i10, int i11) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i10), Integer.valueOf(i11)));
        }
    }

    public static void checkArgument(boolean z4, String str, int i10, long j10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i10), Long.valueOf(j10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, int i10, long j10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i10), Long.valueOf(j10)));
    }

    public static void checkState(boolean z4, String str, int i10, long j10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i10), Long.valueOf(j10)));
        }
    }

    public static void checkArgument(boolean z4, String str, int i10, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Integer.valueOf(i10), obj));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, int i10, @CheckForNull Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Integer.valueOf(i10), obj));
    }

    public static void checkState(boolean z4, String str, int i10, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Integer.valueOf(i10), obj));
        }
    }

    public static void checkArgument(boolean z4, String str, long j10, char c6) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j10), Character.valueOf(c6)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, long j10, char c6) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j10), Character.valueOf(c6)));
    }

    public static void checkState(boolean z4, String str, long j10, char c6) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j10), Character.valueOf(c6)));
        }
    }

    public static void checkArgument(boolean z4, String str, long j10, int i10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j10), Integer.valueOf(i10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, long j10, int i10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j10), Integer.valueOf(i10)));
    }

    public static void checkState(boolean z4, String str, long j10, int i10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j10), Integer.valueOf(i10)));
        }
    }

    public static void checkArgument(boolean z4, String str, long j10, long j11) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j10), Long.valueOf(j11)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, long j10, long j11) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j10), Long.valueOf(j11)));
    }

    public static void checkState(boolean z4, String str, long j10, long j11) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j10), Long.valueOf(j11)));
        }
    }

    public static void checkArgument(boolean z4, String str, long j10, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, Long.valueOf(j10), obj));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, long j10, @CheckForNull Object obj) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, Long.valueOf(j10), obj));
    }

    public static void checkState(boolean z4, String str, long j10, @CheckForNull Object obj) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, Long.valueOf(j10), obj));
        }
    }

    public static void checkArgument(boolean z4, String str, @CheckForNull Object obj, char c6) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, obj, Character.valueOf(c6)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, @CheckForNull Object obj, char c6) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, obj, Character.valueOf(c6)));
    }

    public static void checkState(boolean z4, String str, @CheckForNull Object obj, char c6) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj, Character.valueOf(c6)));
        }
    }

    public static void checkArgument(boolean z4, String str, @CheckForNull Object obj, int i10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, obj, Integer.valueOf(i10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, @CheckForNull Object obj, int i10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, obj, Integer.valueOf(i10)));
    }

    public static void checkState(boolean z4, String str, @CheckForNull Object obj, int i10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj, Integer.valueOf(i10)));
        }
    }

    public static void checkArgument(boolean z4, String str, @CheckForNull Object obj, long j10) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, obj, Long.valueOf(j10)));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, @CheckForNull Object obj, long j10) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, obj, Long.valueOf(j10)));
    }

    public static void checkState(boolean z4, String str, @CheckForNull Object obj, long j10) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj, Long.valueOf(j10)));
        }
    }

    public static void checkArgument(boolean z4, String str, @CheckForNull Object obj, @CheckForNull Object obj2) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, obj, obj2));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, @CheckForNull Object obj, @CheckForNull Object obj2) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, obj, obj2));
    }

    public static void checkState(boolean z4, String str, @CheckForNull Object obj, @CheckForNull Object obj2) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj, obj2));
        }
    }

    public static void checkArgument(boolean z4, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, obj, obj2, obj3));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, obj, obj2, obj3));
    }

    public static void checkState(boolean z4, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj, obj2, obj3));
        }
    }

    public static void checkArgument(boolean z4, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3, @CheckForNull Object obj4) {
        if (!z4) {
            throw new IllegalArgumentException(Strings.lenientFormat(str, obj, obj2, obj3, obj4));
        }
    }

    @CanIgnoreReturnValue
    public static <T> T checkNotNull(@CheckForNull T t10, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3, @CheckForNull Object obj4) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(Strings.lenientFormat(str, obj, obj2, obj3, obj4));
    }

    public static void checkState(boolean z4, String str, @CheckForNull Object obj, @CheckForNull Object obj2, @CheckForNull Object obj3, @CheckForNull Object obj4) {
        if (!z4) {
            throw new IllegalStateException(Strings.lenientFormat(str, obj, obj2, obj3, obj4));
        }
    }
}
