package com.google.firebase.sessions;

import Pg.e;
import Tg.g;
import Tg.h;
import Tg.k;
import Tg.t;
import Tg.u;
import Tg.y;
import Vg.p;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/firebase/sessions/SessionDetails.$serializer", "LTg/g;", "Lcom/google/firebase/sessions/SessionDetails;", "<init>", "()V", "LSg/c;", "encoder", "value", "LWe/s;", "serialize", "(LSg/c;Lcom/google/firebase/sessions/SessionDetails;)V", "LSg/b;", "decoder", "deserialize", "(LSg/b;)Lcom/google/firebase/sessions/SessionDetails;", "", "LPg/a;", "childSerializers", "()[LPg/a;", "LRg/d;", "descriptor", "LRg/d;", "getDescriptor", "()LRg/d;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public /* synthetic */ class SessionDetails$$serializer implements g<SessionDetails> {
    public static final SessionDetails$$serializer INSTANCE;
    private static final Rg.d descriptor;

    static {
        SessionDetails$$serializer sessionDetails$$serializer = new SessionDetails$$serializer();
        INSTANCE = sessionDetails$$serializer;
        t tVar = new t("com.google.firebase.sessions.SessionDetails", sessionDetails$$serializer, 4);
        tVar.j("sessionId", false);
        tVar.j("firstSessionId", false);
        tVar.j("sessionIndex", false);
        tVar.j("sessionStartTimestampUs", false);
        descriptor = tVar;
    }

    private SessionDetails$$serializer() {
    }

    @Override // Tg.g
    public final Pg.a<?>[] childSerializers() {
        y yVar = y.f8714a;
        return new Pg.a[]{yVar, yVar, h.f8691a, k.f8693a};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(LSg/b;)Ljava/lang/Object; */
    @Override // Pg.a
    public final SessionDetails deserialize(Sg.b decoder) throws Throwable {
        l.f(decoder, "decoder");
        Rg.d dVar = descriptor;
        p pVarA = decoder.a(dVar);
        int i10 = 0;
        int iJ = 0;
        String strN = null;
        String strN2 = null;
        long jK = 0;
        boolean z4 = true;
        while (z4) {
            int i11 = pVarA.i(dVar);
            if (i11 == -1) {
                z4 = false;
            } else if (i11 == 0) {
                strN = pVarA.n(dVar, 0);
                i10 |= 1;
            } else if (i11 == 1) {
                strN2 = pVarA.n(dVar, 1);
                i10 |= 2;
            } else if (i11 == 2) {
                iJ = pVarA.j(dVar, 2);
                i10 |= 4;
            } else {
                if (i11 != 3) {
                    throw new e(i11);
                }
                jK = pVarA.k(dVar, 3);
                i10 |= 8;
            }
        }
        pVarA.o(dVar);
        return new SessionDetails(i10, strN, strN2, iJ, jK, null);
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(LSg/c;Ljava/lang/Object;)V */
    @Override // Pg.a
    public final void serialize(Sg.c encoder, SessionDetails value) {
        l.f(encoder, "encoder");
        l.f(value, "value");
        Rg.d dVar = descriptor;
        Sg.a aVarA = encoder.a(dVar);
        SessionDetails.write$Self$com_google_firebase_firebase_sessions(value, aVarA, dVar);
        aVarA.p(dVar);
    }

    @Override // Tg.g
    public Pg.a<?>[] typeParametersSerializers() {
        return u.f8710a;
    }
}
