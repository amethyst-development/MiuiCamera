package P0;

import A.C0589l2;
import com.android.camera.log.LogC;
import f6.C2336a;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h extends C2336a {
    @Override // f6.C2336a
    public final void g(int i10, int i11) {
        super.g(i10, i11);
        StringBuilder sbB = C0589l2.b(i10, i11, "setSize: size=", "x", " modelMatrix=");
        float[] fArr = this.f21996c.b;
        int length = fArr.length;
        StringBuilder sb2 = new StringBuilder("[");
        for (int i12 = 0; i12 < length; i12++) {
            sb2.append(String.format(Locale.ENGLISH, "%f", Float.valueOf(fArr[i12])));
            if (i12 != length - 1) {
                sb2.append(" ");
            }
        }
        sb2.append("]");
        sbB.append(sb2.toString());
        LogC.v("VideoRecorderCanvas", sbB.toString(), new Object[0]);
    }
}
