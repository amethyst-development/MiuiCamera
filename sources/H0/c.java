package H0;

import A.C0565g3;
import io.reactivex.functions.Function;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function {
    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        return Boolean.valueOf(Arrays.stream((Object[]) obj).allMatch(new C0565g3(1)));
    }
}
