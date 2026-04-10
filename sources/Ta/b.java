package Ta;

import A.C0644w3;
import com.android.camera.log.Log;
import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements IntUnaryOperator {
    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i10) {
        if (i10 <= 0) {
            return 0;
        }
        int i11 = i10 - 1;
        Log.d("DocumentManager", C0644w3.i("onShotEnd: decrease count to ", i11), new Object[0]);
        return i11;
    }
}
