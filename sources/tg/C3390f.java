package tg;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.J;
import rg.Y;
import rg.a0;
import rg.f0;
import rg.q0;

/* JADX INFO: renamed from: tg.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3390f extends J {
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3389e f28545c;
    public final EnumC3392h d;
    public final List<f0> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f28547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f28548h;

    public C3390f(a0 constructor, C3389e memberScope, EnumC3392h kind, List arguments, boolean z4, String... formatParams) {
        l.f(constructor, "constructor");
        l.f(memberScope, "memberScope");
        l.f(kind, "kind");
        l.f(arguments, "arguments");
        l.f(formatParams, "formatParams");
        this.b = constructor;
        this.f28545c = memberScope;
        this.d = kind;
        this.e = arguments;
        this.f28546f = z4;
        this.f28547g = formatParams;
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f28548h = String.format(kind.f28579a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // rg.AbstractC3250C
    public final List<f0> B0() {
        return this.e;
    }

    @Override // rg.AbstractC3250C
    public final Y C0() {
        Y.b.getClass();
        return Y.f27991c;
    }

    @Override // rg.AbstractC3250C
    public final a0 D0() {
        return this.b;
    }

    @Override // rg.AbstractC3250C
    public final boolean E0() {
        return this.f28546f;
    }

    @Override // rg.AbstractC3250C
    /* JADX INFO: renamed from: F0 */
    public final AbstractC3250C I0(sg.g kotlinTypeRefiner) {
        l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // rg.q0
    /* JADX INFO: renamed from: I0 */
    public final q0 F0(sg.g kotlinTypeRefiner) {
        l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // rg.J, rg.q0
    public final q0 J0(Y newAttributes) {
        l.f(newAttributes, "newAttributes");
        return this;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        String[] strArr = this.f28547g;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        return new C3390f(this.b, this.f28545c, this.d, this.e, z4, strArr2);
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        l.f(newAttributes, "newAttributes");
        return this;
    }

    @Override // rg.AbstractC3250C
    public final kg.i l() {
        return this.f28545c;
    }
}
