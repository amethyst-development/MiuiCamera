package androidx.datastore.core;

import Eg.C0833f;
import Gg.l;
import Gg.n;
import Gg.v;
import We.s;
import af.C1192i;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "fileName", "LWe/s;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class MulticastFileObserver$Companion$observe$1$flowObserver$1 extends Lambda implements l<String, s> {
    final /* synthetic */ v<s> $$this$channelFlow;
    final /* synthetic */ File $file;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Gg.v<? super We.s> */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MulticastFileObserver$Companion$observe$1$flowObserver$1(File file, v<? super s> vVar) {
        super(1);
        this.$file = file;
        this.$$this$channelFlow = vVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public /* bridge */ /* synthetic */ s invoke(String str) {
        invoke2(str);
        return s.f9920a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        if (kotlin.jvm.internal.l.a(str, this.$file.getName())) {
            v<s> vVar = this.$$this$channelFlow;
            s sVar = s.f9920a;
            Object objJ = vVar.j(sVar);
            if (!(objJ instanceof l.b)) {
            } else {
                Object obj = ((Gg.l) C0833f.c(C1192i.f10857a, new n(vVar, sVar, null))).f3189a;
            }
        }
    }
}
