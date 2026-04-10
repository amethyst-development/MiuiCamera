package e6;

import com.android.camera.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21651a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21652c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21653f;

    public static ArrayList a(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        if (iArr == null || iArr.length < 5 || iArr.length % 5 > 0) {
            Log.d("UltraPixelCaptureDuration", "Expected values!", new Object[0]);
            return arrayList;
        }
        for (int i10 = 0; i10 < iArr.length; i10 += 5) {
            y yVar = new y();
            yVar.f21651a = iArr[i10];
            yVar.b = iArr[i10 + 1];
            yVar.f21652c = iArr[i10 + 2];
            yVar.d = iArr[i10 + 3];
            yVar.e = iArr[i10 + 4];
            arrayList.add(yVar);
        }
        return arrayList;
    }

    public final String toString() {
        return "level: " + this.f21651a + ",outerRingTime: " + this.b + ",innerRingTime: " + this.f21652c + ",remosicLimitNum: " + this.d + ",pixelLimitNum: " + this.e;
    }
}
