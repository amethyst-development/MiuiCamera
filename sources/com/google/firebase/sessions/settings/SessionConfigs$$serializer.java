package com.google.firebase.sessions.settings;

import Pg.a;
import Rg.d;
import Sg.b;
import Tg.c;
import Tg.e;
import Tg.g;
import Tg.h;
import Tg.k;
import Tg.t;
import Tg.u;
import Vg.p;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/firebase/sessions/settings/SessionConfigs.$serializer", "LTg/g;", "Lcom/google/firebase/sessions/settings/SessionConfigs;", "<init>", "()V", "LSg/c;", "encoder", "value", "LWe/s;", "serialize", "(LSg/c;Lcom/google/firebase/sessions/settings/SessionConfigs;)V", "LSg/b;", "decoder", "deserialize", "(LSg/b;)Lcom/google/firebase/sessions/settings/SessionConfigs;", "", "LPg/a;", "childSerializers", "()[LPg/a;", "LRg/d;", "descriptor", "LRg/d;", "getDescriptor", "()LRg/d;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public /* synthetic */ class SessionConfigs$$serializer implements g<SessionConfigs> {
    public static final SessionConfigs$$serializer INSTANCE;
    private static final d descriptor;

    static {
        SessionConfigs$$serializer sessionConfigs$$serializer = new SessionConfigs$$serializer();
        INSTANCE = sessionConfigs$$serializer;
        t tVar = new t("com.google.firebase.sessions.settings.SessionConfigs", sessionConfigs$$serializer, 5);
        tVar.j("sessionsEnabled", false);
        tVar.j("sessionSamplingRate", false);
        tVar.j("sessionTimeoutSeconds", false);
        tVar.j("cacheDurationSeconds", false);
        tVar.j("cacheUpdatedTimeSeconds", false);
        descriptor = tVar;
    }

    private SessionConfigs$$serializer() {
    }

    @Override // Tg.g
    public final a<?>[] childSerializers() {
        a<?> aVarA = Qg.a.a(c.f8687a);
        a<?> aVarA2 = Qg.a.a(e.f8688a);
        h hVar = h.f8691a;
        return new a[]{aVarA, aVarA2, Qg.a.a(hVar), Qg.a.a(hVar), Qg.a.a(k.f8693a)};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: deserialize(LSg/b;)Ljava/lang/Object; */
    @Override // Pg.a
    public final SessionConfigs deserialize(b decoder) throws Throwable {
        l.f(decoder, "decoder");
        d dVar = descriptor;
        p pVarA = decoder.a(dVar);
        int i10 = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l8 = null;
        boolean z4 = true;
        while (z4) {
            int i11 = pVarA.i(dVar);
            if (i11 == -1) {
                z4 = false;
            } else if (i11 == 0) {
                bool = (Boolean) pVarA.l(dVar, 0, c.f8687a, bool);
                i10 |= 1;
            } else if (i11 == 1) {
                d = (Double) pVarA.l(dVar, 1, e.f8688a, d);
                i10 |= 2;
            } else if (i11 == 2) {
                num = (Integer) pVarA.l(dVar, 2, h.f8691a, num);
                i10 |= 4;
            } else if (i11 == 3) {
                num2 = (Integer) pVarA.l(dVar, 3, h.f8691a, num2);
                i10 |= 8;
            } else {
                if (i11 != 4) {
                    throw new Pg.e(i11);
                }
                l8 = (Long) pVarA.l(dVar, 4, k.f8693a, l8);
                i10 |= 16;
            }
        }
        pVarA.o(dVar);
        return new SessionConfigs(i10, bool, d, num, num2, l8, null);
    }

    @Override // Pg.a
    public final d getDescriptor() {
        return descriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: serialize(LSg/c;Ljava/lang/Object;)V */
    @Override // Pg.a
    public final void serialize(Sg.c encoder, SessionConfigs value) {
        l.f(encoder, "encoder");
        l.f(value, "value");
        d dVar = descriptor;
        Sg.a aVarA = encoder.a(dVar);
        SessionConfigs.write$Self$com_google_firebase_firebase_sessions(value, aVarA, dVar);
        aVarA.p(dVar);
    }

    @Override // Tg.g
    public a<?>[] typeParametersSerializers() {
        return u.f8710a;
    }
}
