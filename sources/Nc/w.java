package Nc;

import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceAdapter;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5790a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w(Object obj, int i10) {
        this.f5790a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object p02) {
        switch (this.f5790a) {
            case 0:
                return ((VPWorkspaceAdapter) this.b).f19155f.getText().toString().trim();
            default:
                kotlin.jvm.internal.l.f(p02, "p0");
                return (ObservableSource) ((Tb.i) this.b).invoke(p02);
        }
    }
}
