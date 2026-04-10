package Za;

import b0.C1309l0;
import com.android.camera.ui.AbstractC1571c;
import e0.p;
import java.util.ArrayList;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10548a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(int i10, int i11) {
        this.f10548a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10548a) {
            case 0:
                return Boolean.valueOf(((T3.b) obj).gg(this.b));
            case 1:
                return Float.valueOf(Float.parseFloat(((C1309l0) obj).getDefaultValue(this.b)));
            case 2:
                return AbstractC1571c.a.lambda$drawLineLite$2(this.b, (ArrayList) obj);
            default:
                return Boolean.valueOf(((p) obj).v(this.b));
        }
    }
}
