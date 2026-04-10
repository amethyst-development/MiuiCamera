package b0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11246a;
    public final String[] b;

    public X0(float f10, ArrayList<Float> arrayList) {
        this.f11246a = a(f10);
        String[] strArr = new String[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            strArr[i10] = a(arrayList.get(i10).floatValue());
        }
        this.b = strArr;
    }

    public static String a(float f10) {
        return (f10 % 1.0f != 0.0f || f10 < 10.0f) ? String.valueOf(f10) : String.valueOf((int) f10);
    }
}
