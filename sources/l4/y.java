package l4;

import A.W;
import io.reactivex.functions.Action;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements Action {
    @Override // io.reactivex.functions.Action
    public final void run() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C.f23452f);
        File file = new File(W.h(sb2, File.separator, ".nomedia"));
        if (file.exists()) {
            file.delete();
        }
    }
}
