package Zh;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TypedValue f10631a = new TypedValue();
    public static final ThreadLocal<TypedValue> b = new ThreadLocal<>();

    public d() throws InstantiationException {
        throw new InstantiationException("Cannot instantiate utility class");
    }

    public static TypedValue a(Context context) {
        if (context.getMainLooper().getThread() == Thread.currentThread()) {
            return f10631a;
        }
        ThreadLocal<TypedValue> threadLocal = b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static Integer b(Context context, int i10) {
        TypedValue typedValueA = a(context);
        if (!context.getTheme().resolveAttribute(i10, typedValueA, true)) {
            return null;
        }
        if (typedValueA.resourceId > 0) {
            return Integer.valueOf(context.getResources().getColor(typedValueA.resourceId));
        }
        int i11 = typedValueA.type;
        if (i11 < 28 || i11 > 31) {
            return null;
        }
        return Integer.valueOf(typedValueA.data);
    }

    public static int c(Context context, int i10) {
        TypedValue typedValueA = a(context);
        if (context.getTheme().resolveAttribute(i10, typedValueA, true)) {
            return typedValueA.resourceId;
        }
        return -1;
    }

    public static boolean d(Context context, int i10, boolean z4) {
        TypedValue typedValueA = a(context);
        return (context.getTheme().resolveAttribute(i10, typedValueA, true) && typedValueA.type == 18) ? typedValueA.resourceId > 0 ? context.getResources().getBoolean(typedValueA.resourceId) : typedValueA.data != 0 : z4;
    }

    public static int e(Context context, int i10) {
        Integer numB = b(context, i10);
        return numB != null ? numB.intValue() : context.getResources().getColor(-1);
    }

    public static int f(Context context, int i10) {
        TypedValue typedValueJ = j(context, i10);
        if (typedValueJ != null && typedValueJ.type == 5) {
            return typedValueJ.resourceId > 0 ? context.getResources().getDimensionPixelSize(typedValueJ.resourceId) : TypedValue.complexToDimensionPixelSize(typedValueJ.data, context.getResources().getDisplayMetrics());
        }
        return 0;
    }

    public static Drawable g(Context context, int i10) {
        TypedValue typedValueA = a(context);
        if (!context.getTheme().resolveAttribute(i10, typedValueA, true)) {
            return null;
        }
        if (typedValueA.resourceId > 0) {
            return context.getResources().getDrawable(typedValueA.resourceId, context.getTheme());
        }
        int i11 = typedValueA.type;
        if (i11 < 28 || i11 > 31) {
            return null;
        }
        return new ColorDrawable(typedValueA.data);
    }

    public static float h(Context context, int i10, float f10) {
        TypedValue typedValueA = a(context);
        return (context.getTheme().resolveAttribute(i10, typedValueA, true) && typedValueA.type == 4) ? typedValueA.resourceId > 0 ? context.getResources().getFloat(typedValueA.resourceId) : typedValueA.data : f10;
    }

    public static int i(int i10, Context context, int i11) {
        TypedValue typedValueA = a(context);
        if (!context.getTheme().resolveAttribute(i10, typedValueA, true)) {
            return i11;
        }
        if (typedValueA.resourceId > 0) {
            return context.getResources().getInteger(typedValueA.resourceId);
        }
        int i12 = typedValueA.type;
        return (i12 < 16 || i12 > 31) ? i11 : typedValueA.data;
    }

    @Nullable
    public static TypedValue j(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }
}
