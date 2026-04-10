package X;

import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public interface f {
    static int a(int i10) {
        int i11 = 1;
        if (i10 != 1) {
            i11 = 4;
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    return 2;
                }
                switch (i10) {
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        return 8;
                    default:
                        return 0;
                }
            }
        }
        return i11;
    }
}
