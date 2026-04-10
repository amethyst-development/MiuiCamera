package androidx.room;

import af.InterfaceC1189f;
import af.InterfaceC1191h;
import androidx.annotation.RestrictTo;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/room/TransactionElement;", "Laf/h$a;", "Laf/f;", "transactionDispatcher", "<init>", "(Laf/f;)V", "LWe/s;", "acquire", "()V", "release", "Laf/f;", "getTransactionDispatcher$room_ktx_release", "()Laf/f;", "Ljava/util/concurrent/atomic/AtomicInteger;", "referenceCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "Laf/h$b;", "getKey", "()Laf/h$b;", "key", "Key", "room-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class TransactionElement implements InterfaceC1191h.a {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AtomicInteger referenceCount = new AtomicInteger(0);
    private final InterfaceC1189f transactionDispatcher;

    /* JADX INFO: renamed from: androidx.room.TransactionElement$Key, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/TransactionElement$Key;", "Laf/h$b;", "Landroidx/room/TransactionElement;", "<init>", "()V", "room-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion implements InterfaceC1191h.b<TransactionElement> {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: androidx.room.TransactionElement.Key.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    public TransactionElement(InterfaceC1189f interfaceC1189f) {
        this.transactionDispatcher = interfaceC1189f;
    }

    public final void acquire() {
        this.referenceCount.incrementAndGet();
    }

    @Override // af.InterfaceC1191h
    public <R> R fold(R r10, p<? super R, ? super InterfaceC1191h.a, ? extends R> pVar) {
        return (R) InterfaceC1191h.a.C0167a.a(this, r10, pVar);
    }

    @Override // af.InterfaceC1191h
    public <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> bVar) {
        return (E) InterfaceC1191h.a.C0167a.b(this, bVar);
    }

    @Override // af.InterfaceC1191h.a
    public InterfaceC1191h.b<TransactionElement> getKey() {
        return INSTANCE;
    }

    /* JADX INFO: renamed from: getTransactionDispatcher$room_ktx_release, reason: from getter */
    public final InterfaceC1189f getTransactionDispatcher() {
        return this.transactionDispatcher;
    }

    @Override // af.InterfaceC1191h
    public InterfaceC1191h minusKey(InterfaceC1191h.b<?> bVar) {
        return InterfaceC1191h.a.C0167a.c(this, bVar);
    }

    @Override // af.InterfaceC1191h
    public InterfaceC1191h plus(InterfaceC1191h interfaceC1191h) {
        return InterfaceC1191h.a.C0167a.d(this, interfaceC1191h);
    }

    public final void release() {
        if (this.referenceCount.decrementAndGet() < 0) {
            throw new IllegalStateException("Transaction was never started or was already released.");
        }
    }
}
