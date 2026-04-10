package Fg;

import Jg.o;
import android.os.Looper;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements o {
    @Override // Jg.o
    public int a() {
        return 1073741823;
    }

    @Override // Jg.o
    public String b() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // Jg.o
    public g c(List<? extends o> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new f(h.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }
}
