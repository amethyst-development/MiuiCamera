package yi;

import android.content.Context;
import android.content.res.TypedArray;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static int a(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i10});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }
}
