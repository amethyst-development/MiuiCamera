package com.google.firebase.sessions;

import Pg.e;
import Tg.g;
import Tg.t;
import Tg.u;
import Tg.x;
import Vg.p;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/firebase/sessions/SessionData.$serializer", "LTg/g;", "Lcom/google/firebase/sessions/SessionData;", "<init>", "()V", "LSg/c;", "encoder", "value", "LWe/s;", "serialize", "(LSg/c;Lcom/google/firebase/sessions/SessionData;)V", "LSg/b;", "decoder", "deserialize", "(LSg/b;)Lcom/google/firebase/sessions/SessionData;", "", "LPg/a;", "childSerializers", "()[LPg/a;", "LRg/d;", "descriptor", "LRg/d;", "getDescriptor", "()LRg/d;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public /* synthetic */ class SessionData$$serializer implements g<SessionData> {
    public static final SessionData$$serializer INSTANCE;
    private static final Rg.d descriptor;

    static {
        SessionData$$serializer sessionData$$serializer = new SessionData$$serializer();
        INSTANCE = sessionData$$serializer;
        t tVar = new t("com.google.firebase.sessions.SessionData", sessionData$$serializer, 3);
        tVar.j("sessionDetails", false);
        tVar.j("backgroundTime", true);
        tVar.j("processDataMap", true);
        descriptor = tVar;
    }

    private SessionData$$serializer() {
    }

    @Override // Tg.g
    public final Pg.a<?>[] childSerializers() {
        return new Pg.a[]{SessionDetails$$serializer.INSTANCE, Qg.a.a(Time$$serializer.INSTANCE), Qg.a.a(SessionData.$childSerializers[2])};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(LSg/b;)Ljava/lang/Object; */
    @Override // Pg.a
    public final SessionData deserialize(Sg.b decoder) throws Throwable {
        l.f(decoder, "decoder");
        Rg.d dVar = descriptor;
        p pVarA = decoder.a(dVar);
        Pg.a[] aVarArr = SessionData.$childSerializers;
        int i10 = 0;
        SessionDetails sessionDetails = null;
        Time time = null;
        Map map = null;
        boolean z4 = true;
        while (z4) {
            int i11 = pVarA.i(dVar);
            if (i11 == -1) {
                z4 = false;
            } else if (i11 == 0) {
                sessionDetails = (SessionDetails) pVarA.m(dVar, 0, SessionDetails$$serializer.INSTANCE, sessionDetails);
                i10 |= 1;
            } else if (i11 == 1) {
                time = (Time) pVarA.l(dVar, 1, Time$$serializer.INSTANCE, time);
                i10 |= 2;
            } else {
                if (i11 != 2) {
                    throw new e(i11);
                }
                map = (Map) pVarA.l(dVar, 2, aVarArr[2], map);
                i10 |= 4;
            }
        }
        pVarA.o(dVar);
        return new SessionData(i10, sessionDetails, time, map, (x) null);
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(LSg/c;Ljava/lang/Object;)V */
    @Override // Pg.a
    public final void serialize(Sg.c encoder, SessionData value) {
        l.f(encoder, "encoder");
        l.f(value, "value");
        Rg.d dVar = descriptor;
        Sg.a aVarA = encoder.a(dVar);
        SessionData.write$Self$com_google_firebase_firebase_sessions(value, aVarA, dVar);
        aVarA.p(dVar);
    }

    @Override // Tg.g
    public Pg.a<?>[] typeParametersSerializers() {
        return u.f8710a;
    }
}
