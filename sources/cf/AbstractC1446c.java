package cf;

import af.InterfaceC1188e;
import af.InterfaceC1189f;
import af.InterfaceC1191h;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: cf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "completion", "Lkotlin/coroutines/Continuation;", "", "_context", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V", "(Lkotlin/coroutines/Continuation;)V", "context", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "intercepted", "releaseIntercepted", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractC1446c extends AbstractC1444a {
    private final InterfaceC1191h _context;
    private transient InterfaceC1188e<Object> intercepted;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC1446c(InterfaceC1188e<Object> interfaceC1188e, InterfaceC1191h interfaceC1191h) {
        super(interfaceC1188e);
        this._context = interfaceC1191h;
    }

    @Override // af.InterfaceC1188e
    public InterfaceC1191h getContext() {
        InterfaceC1191h interfaceC1191h = this._context;
        l.c(interfaceC1191h);
        return interfaceC1191h;
    }

    public final InterfaceC1188e<Object> intercepted() {
        InterfaceC1188e<Object> interfaceC1188eInterceptContinuation = this.intercepted;
        if (interfaceC1188eInterceptContinuation == null) {
            InterfaceC1189f interfaceC1189f = (InterfaceC1189f) getContext().get(InterfaceC1189f.a.f10856a);
            if (interfaceC1189f == null || (interfaceC1188eInterceptContinuation = interfaceC1189f.interceptContinuation(this)) == null) {
                interfaceC1188eInterceptContinuation = this;
            }
            this.intercepted = interfaceC1188eInterceptContinuation;
        }
        return interfaceC1188eInterceptContinuation;
    }

    @Override // cf.AbstractC1444a
    public void releaseIntercepted() {
        InterfaceC1188e<?> interfaceC1188e = this.intercepted;
        if (interfaceC1188e != null && interfaceC1188e != this) {
            InterfaceC1191h.a aVar = getContext().get(InterfaceC1189f.a.f10856a);
            l.c(aVar);
            ((InterfaceC1189f) aVar).releaseInterceptedContinuation(interfaceC1188e);
        }
        this.intercepted = C1445b.f11835a;
    }

    public AbstractC1446c(InterfaceC1188e<Object> interfaceC1188e) {
        this(interfaceC1188e, interfaceC1188e != null ? interfaceC1188e.getContext() : null);
    }
}
