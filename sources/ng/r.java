package ng;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public interface r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26885a = new a();

    public static class a implements r {
        public static /* synthetic */ void c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i10 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // ng.r
        public final void a(InterfaceC0749b interfaceC0749b) {
            if (interfaceC0749b != null) {
                return;
            }
            c(2);
            throw null;
        }

        @Override // ng.r
        public final void b(InterfaceC0752e interfaceC0752e, ArrayList arrayList) {
            if (interfaceC0752e != null) {
                return;
            }
            c(0);
            throw null;
        }
    }

    void a(InterfaceC0749b interfaceC0749b);

    void b(InterfaceC0752e interfaceC0752e, ArrayList arrayList);
}
