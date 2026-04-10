package Sf;

import Kf.C0904e;
import Kf.EnumC0902c;
import Sf.a;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends Lambda implements lf.l<Object, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f8425a;
    public final /* synthetic */ a.C0099a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(u uVar, a.C0099a c0099a) {
        super(1);
        this.f8425a = uVar;
        this.b = c0099a;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    @Override // lf.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean invoke(Object extractNullability) {
        boolean z4;
        boolean z7 = true;
        kotlin.jvm.internal.l.f(extractNullability, "$this$extractNullability");
        a.C0099a c0099a = this.b;
        u uVar = this.f8425a;
        Cf.c annotation = (Cf.c) extractNullability;
        if (!(annotation instanceof Mf.h) || !((Mf.h) annotation).a()) {
            boolean z10 = annotation instanceof Of.d;
            Nf.g gVar = uVar.f8478c;
            if (z10) {
                gVar.f5867a.f5856t.getClass();
                if (!((Of.d) annotation).f6284h) {
                    if (uVar.d != EnumC0902c.TYPE_PARAMETER_BOUNDS) {
                        ug.g gVar2 = c0099a.f8422a;
                        if (gVar2 == null || !yf.j.F((AbstractC3250C) gVar2)) {
                            z7 = false;
                        } else {
                            C0904e c0904eE = uVar.e();
                            c0904eE.getClass();
                            kotlin.jvm.internal.l.f(annotation, "annotation");
                            Cf.c cVarD = c0904eE.d(annotation, m.a.f30500t);
                            if (cVarD == null) {
                                z4 = false;
                                if (!z4) {
                                    gVar.f5867a.f5856t.getClass();
                                }
                            } else {
                                ArrayList<String> arrayListA = c0904eE.a(cVarD, false);
                                if (!arrayListA.isEmpty()) {
                                    for (String str : arrayListA) {
                                        HashMap<String, Cf.n> map = Cf.n.b;
                                        if (kotlin.jvm.internal.l.a(str, "TYPE")) {
                                            z4 = true;
                                            break;
                                        }
                                    }
                                    z4 = false;
                                    if (!z4) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return Boolean.valueOf(z7);
    }
}
