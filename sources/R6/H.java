package R6;

import R6.H;
import java.io.Serializable;
import y6.InterfaceC3682f;

/* JADX INFO: loaded from: classes2.dex */
public interface H<T extends H<T>> {

    public static class a implements H<a>, Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f8205f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f8206g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC3682f.a f8207a;
        public final InterfaceC3682f.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC3682f.a f8208c;
        public final InterfaceC3682f.a d;
        public final InterfaceC3682f.a e;

        static {
            InterfaceC3682f.a aVar = InterfaceC3682f.a.b;
            InterfaceC3682f.a aVar2 = InterfaceC3682f.a.f30266a;
            f8205f = new a(aVar, aVar, aVar2, aVar2, aVar);
            f8206g = new a(aVar, aVar, aVar, aVar, aVar);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(InterfaceC3682f.a aVar, InterfaceC3682f.a aVar2, InterfaceC3682f.a aVar3, InterfaceC3682f.a aVar4, InterfaceC3682f.a aVar5) {
            this.f8207a = aVar;
            this.b = aVar2;
            this.f8208c = aVar3;
            this.d = aVar4;
            this.e = aVar5;
        }

        public final String toString() {
            return "[Visibility: getter=" + this.f8207a + ",isGetter=" + this.b + ",setter=" + this.f8208c + ",creator=" + this.d + ",field=" + this.e + "]";
        }

        public a(InterfaceC3682f.a aVar) {
            if (aVar == InterfaceC3682f.a.d) {
                InterfaceC3682f.a aVar2 = InterfaceC3682f.a.b;
                this.f8207a = aVar2;
                this.b = aVar2;
                InterfaceC3682f.a aVar3 = InterfaceC3682f.a.f30266a;
                this.f8208c = aVar3;
                this.d = aVar3;
                this.e = aVar2;
                return;
            }
            this.f8207a = aVar;
            this.b = aVar;
            this.f8208c = aVar;
            this.d = aVar;
            this.e = aVar;
        }
    }
}
