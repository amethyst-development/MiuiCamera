package z2;

import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import java.util.function.IntSupplier;
import s0.C3290b;

/* JADX INFO: renamed from: z2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3737d implements IntSupplier {
    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        return (int) (Global.getApplication().getResources().getDimension(R.dimen.dj5) + Global.getApplication().getResources().getDimension(R.dimen.ccs) + C3290b.z());
    }
}
