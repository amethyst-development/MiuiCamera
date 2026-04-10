package Sf;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends Lambda implements lf.l<Integer, h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f8424a;
    public final /* synthetic */ h[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(w wVar, h[] hVarArr) {
        super(1);
        this.f8424a = wVar;
        this.b = hVarArr;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final h invoke(Integer num) {
        h hVar;
        int iIntValue = num.intValue();
        w wVar = this.f8424a;
        if (wVar != null && (hVar = (h) wVar.f8481a.get(Integer.valueOf(iIntValue))) != null) {
            return hVar;
        }
        if (iIntValue >= 0) {
            h[] hVarArr = this.b;
            if (iIntValue <= hVarArr.length - 1) {
                return hVarArr[iIntValue];
            }
        }
        return h.e;
    }
}
