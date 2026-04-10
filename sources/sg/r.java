package sg;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends Lambda implements InterfaceC2906a<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f28374a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LinkedHashSet linkedHashSet) {
        super(0);
        this.f28374a = linkedHashSet;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final String invoke() {
        return "This collections cannot be empty! input types: " + Xe.u.a0(this.f28374a, null, null, null, null, 63);
    }
}
