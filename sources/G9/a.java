package G9;

import P8.B;
import P8.y;
import Q1.d;
import Q8.c;
import S.d;
import java.util.Map;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3083a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f3083a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        Object obj = this.b;
        switch (this.f3083a) {
            case 0:
                c.b bVarD = B.d(Map.class, String.class, Object.class);
                y yVar = ((b) obj).f3084a;
                yVar.getClass();
                return yVar.b(bVarD, c.f8026a, null);
            default:
                final S.c cVar = (S.c) obj;
                return new d.InterfaceC0089d() { // from class: S.b
                    @Override // Q1.d.InterfaceC0089d
                    public final void onFoldStateChange(int i10, int i11, boolean z4) {
                        cVar.b.setValue(new d.b(i10));
                    }
                };
        }
    }
}
