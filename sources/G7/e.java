package G7;

import We.s;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Lambda implements InterfaceC2906a<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f3072a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3073c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, String str, boolean z4) {
        super(0);
        this.f3072a = fVar;
        this.b = str;
        this.f3073c = z4;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final s invoke() {
        f fVar = this.f3072a;
        fVar.getClass();
        ((ExecutorService) W7.b.b.getValue()).execute(new b(fVar, this.b, this.f3073c));
        return s.f9920a;
    }
}
