package com.google.firebase.sessions;

import Eg.C0833f;
import Eg.F;
import Eg.G;
import We.l;
import We.s;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import android.util.Log;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.InstallationId;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.google.firebase.sessions.api.SessionSubscriber;
import com.google.firebase.sessions.settings.SessionsSettings;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 !2\u00020\u0001:\u0001!B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 ¨\u0006\""}, d2 = {"Lcom/google/firebase/sessions/SessionFirelogPublisherImpl;", "Lcom/google/firebase/sessions/SessionFirelogPublisher;", "Lcom/google/firebase/FirebaseApp;", "firebaseApp", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "firebaseInstallations", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "sessionSettings", "Lcom/google/firebase/sessions/EventGDTLoggerInterface;", "eventGDTLogger", "Laf/h;", "backgroundDispatcher", "<init>", "(Lcom/google/firebase/FirebaseApp;Lcom/google/firebase/installations/FirebaseInstallationsApi;Lcom/google/firebase/sessions/settings/SessionsSettings;Lcom/google/firebase/sessions/EventGDTLoggerInterface;Laf/h;)V", "Lcom/google/firebase/sessions/SessionEvent;", "sessionEvent", "LWe/s;", "attemptLoggingSessionEvent", "(Lcom/google/firebase/sessions/SessionEvent;)V", "", "shouldLogSession", "(Laf/e;)Ljava/lang/Object;", "shouldCollectEvents", "()Z", "Lcom/google/firebase/sessions/SessionDetails;", "sessionDetails", "mayLogSession", "(Lcom/google/firebase/sessions/SessionDetails;)V", "Lcom/google/firebase/FirebaseApp;", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "Lcom/google/firebase/sessions/EventGDTLoggerInterface;", "Laf/h;", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionFirelogPublisherImpl implements SessionFirelogPublisher {
    private static final double randomValueForSampling = Math.random();
    private final InterfaceC1191h backgroundDispatcher;
    private final EventGDTLoggerInterface eventGDTLogger;
    private final FirebaseApp firebaseApp;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final SessionsSettings sessionSettings;

    /* JADX INFO: renamed from: com.google.firebase.sessions.SessionFirelogPublisherImpl$mayLogSession$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {2, 0, 0})
    @InterfaceC1448e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$mayLogSession$1", f = "SessionFirelogPublisher.kt", l = {70, 71, 77}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ SessionDetails $sessionDetails;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SessionDetails sessionDetails, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$sessionDetails = sessionDetails;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return SessionFirelogPublisherImpl.this.new AnonymousClass1(this.$sessionDetails, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((AnonymousClass1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0092 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
        @Override // cf.AbstractC1444a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FirebaseApp firebaseApp;
            Object registeredSubscribers$com_google_firebase_firebase_sessions;
            SessionEvents sessionEvents;
            SessionFirelogPublisherImpl sessionFirelogPublisherImpl;
            SessionDetails sessionDetails;
            SessionsSettings sessionsSettings;
            InstallationId installationId;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                SessionFirelogPublisherImpl sessionFirelogPublisherImpl2 = SessionFirelogPublisherImpl.this;
                this.label = 1;
                obj = sessionFirelogPublisherImpl2.shouldLogSession(this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        SessionsSettings sessionsSettings2 = (SessionsSettings) this.L$5;
                        SessionDetails sessionDetails2 = (SessionDetails) this.L$4;
                        FirebaseApp firebaseApp2 = (FirebaseApp) this.L$3;
                        SessionEvents sessionEvents2 = (SessionEvents) this.L$2;
                        SessionFirelogPublisherImpl sessionFirelogPublisherImpl3 = (SessionFirelogPublisherImpl) this.L$1;
                        installationId = (InstallationId) this.L$0;
                        l.b(obj);
                        sessionFirelogPublisherImpl = sessionFirelogPublisherImpl3;
                        sessionsSettings = sessionsSettings2;
                        sessionEvents = sessionEvents2;
                        sessionDetails = sessionDetails2;
                        firebaseApp = firebaseApp2;
                        sessionFirelogPublisherImpl.attemptLoggingSessionEvent(sessionEvents.buildSession(firebaseApp, sessionDetails, sessionsSettings, (Map) obj, installationId.getFid(), installationId.getAuthToken()));
                        return s.f9920a;
                    }
                    l.b(obj);
                    InstallationId installationId2 = (InstallationId) obj;
                    SessionFirelogPublisherImpl sessionFirelogPublisherImpl4 = SessionFirelogPublisherImpl.this;
                    SessionEvents sessionEvents3 = SessionEvents.INSTANCE;
                    firebaseApp = sessionFirelogPublisherImpl4.firebaseApp;
                    SessionDetails sessionDetails3 = this.$sessionDetails;
                    SessionsSettings sessionsSettings3 = SessionFirelogPublisherImpl.this.sessionSettings;
                    FirebaseSessionsDependencies firebaseSessionsDependencies = FirebaseSessionsDependencies.INSTANCE;
                    this.L$0 = installationId2;
                    this.L$1 = sessionFirelogPublisherImpl4;
                    this.L$2 = sessionEvents3;
                    this.L$3 = firebaseApp;
                    this.L$4 = sessionDetails3;
                    this.L$5 = sessionsSettings3;
                    this.label = 3;
                    registeredSubscribers$com_google_firebase_firebase_sessions = firebaseSessionsDependencies.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
                    if (registeredSubscribers$com_google_firebase_firebase_sessions != enumC1371a) {
                        return enumC1371a;
                    }
                    sessionEvents = sessionEvents3;
                    sessionFirelogPublisherImpl = sessionFirelogPublisherImpl4;
                    sessionDetails = sessionDetails3;
                    sessionsSettings = sessionsSettings3;
                    obj = registeredSubscribers$com_google_firebase_firebase_sessions;
                    installationId = installationId2;
                    sessionFirelogPublisherImpl.attemptLoggingSessionEvent(sessionEvents.buildSession(firebaseApp, sessionDetails, sessionsSettings, (Map) obj, installationId.getFid(), installationId.getAuthToken()));
                    return s.f9920a;
                }
                l.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                InstallationId.Companion companion = InstallationId.INSTANCE;
                FirebaseInstallationsApi firebaseInstallationsApi = SessionFirelogPublisherImpl.this.firebaseInstallations;
                this.label = 2;
                obj = companion.create(firebaseInstallationsApi, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
                InstallationId installationId22 = (InstallationId) obj;
                SessionFirelogPublisherImpl sessionFirelogPublisherImpl42 = SessionFirelogPublisherImpl.this;
                SessionEvents sessionEvents32 = SessionEvents.INSTANCE;
                firebaseApp = sessionFirelogPublisherImpl42.firebaseApp;
                SessionDetails sessionDetails32 = this.$sessionDetails;
                SessionsSettings sessionsSettings32 = SessionFirelogPublisherImpl.this.sessionSettings;
                FirebaseSessionsDependencies firebaseSessionsDependencies2 = FirebaseSessionsDependencies.INSTANCE;
                this.L$0 = installationId22;
                this.L$1 = sessionFirelogPublisherImpl42;
                this.L$2 = sessionEvents32;
                this.L$3 = firebaseApp;
                this.L$4 = sessionDetails32;
                this.L$5 = sessionsSettings32;
                this.label = 3;
                registeredSubscribers$com_google_firebase_firebase_sessions = firebaseSessionsDependencies2.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
                if (registeredSubscribers$com_google_firebase_firebase_sessions != enumC1371a) {
                }
            }
            return s.f9920a;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.SessionFirelogPublisherImpl$shouldLogSession$1, reason: invalid class name and case insensitive filesystem */
    @InterfaceC1448e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", f = "SessionFirelogPublisher.kt", l = {98, 104}, m = "shouldLogSession")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class C21641 extends AbstractC1446c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C21641(InterfaceC1188e<? super C21641> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionFirelogPublisherImpl.this.shouldLogSession(this);
        }
    }

    public SessionFirelogPublisherImpl(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallations, SessionsSettings sessionSettings, EventGDTLoggerInterface eventGDTLogger, @Background InterfaceC1191h backgroundDispatcher) {
        kotlin.jvm.internal.l.f(firebaseApp, "firebaseApp");
        kotlin.jvm.internal.l.f(firebaseInstallations, "firebaseInstallations");
        kotlin.jvm.internal.l.f(sessionSettings, "sessionSettings");
        kotlin.jvm.internal.l.f(eventGDTLogger, "eventGDTLogger");
        kotlin.jvm.internal.l.f(backgroundDispatcher, "backgroundDispatcher");
        this.firebaseApp = firebaseApp;
        this.firebaseInstallations = firebaseInstallations;
        this.sessionSettings = sessionSettings;
        this.eventGDTLogger = eventGDTLogger;
        this.backgroundDispatcher = backgroundDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attemptLoggingSessionEvent(SessionEvent sessionEvent) {
        try {
            this.eventGDTLogger.log(sessionEvent);
            Log.d(FirebaseSessions.TAG, "Successfully logged Session Start event.");
        } catch (RuntimeException e) {
            Log.e(FirebaseSessions.TAG, "Error logging Session Start event to DataTransport: ", e);
        }
    }

    private final boolean shouldCollectEvents() {
        return randomValueForSampling <= this.sessionSettings.getSamplingRate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object shouldLogSession(InterfaceC1188e<? super Boolean> interfaceC1188e) {
        C21641 c21641;
        if (interfaceC1188e instanceof C21641) {
            c21641 = (C21641) interfaceC1188e;
            int i10 = c21641.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21641.label = i10 - Integer.MIN_VALUE;
            } else {
                c21641 = new C21641(interfaceC1188e);
            }
        }
        Object registeredSubscribers$com_google_firebase_firebase_sessions = c21641.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = c21641.label;
        if (i11 == 0) {
            l.b(registeredSubscribers$com_google_firebase_firebase_sessions);
            FirebaseSessionsDependencies firebaseSessionsDependencies = FirebaseSessionsDependencies.INSTANCE;
            c21641.L$0 = this;
            c21641.label = 1;
            registeredSubscribers$com_google_firebase_firebase_sessions = firebaseSessionsDependencies.getRegisteredSubscribers$com_google_firebase_firebase_sessions(c21641);
            if (registeredSubscribers$com_google_firebase_firebase_sessions == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (SessionFirelogPublisherImpl) c21641.L$0;
                l.b(registeredSubscribers$com_google_firebase_firebase_sessions);
                if (this.sessionSettings.getSessionsEnabled()) {
                    Log.d(FirebaseSessions.TAG, "Sessions SDK disabled through settings API. Events will not be sent.");
                    return Boolean.FALSE;
                }
                if (this.shouldCollectEvents()) {
                    return Boolean.TRUE;
                }
                Log.d(FirebaseSessions.TAG, "Sessions SDK has dropped this session due to sampling.");
                return Boolean.FALSE;
            }
            this = (SessionFirelogPublisherImpl) c21641.L$0;
            l.b(registeredSubscribers$com_google_firebase_firebase_sessions);
        }
        Collection collectionValues = ((Map) registeredSubscribers$com_google_firebase_firebase_sessions).values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((SessionSubscriber) it.next()).isDataCollectionEnabled()) {
                    SessionsSettings sessionsSettings = this.sessionSettings;
                    c21641.L$0 = this;
                    c21641.label = 2;
                    if (sessionsSettings.updateSettings(c21641) == enumC1371a) {
                        return enumC1371a;
                    }
                    if (this.sessionSettings.getSessionsEnabled()) {
                    }
                }
            }
        }
        Log.d(FirebaseSessions.TAG, "Sessions SDK disabled through data collection. Events will not be sent.");
        return Boolean.FALSE;
    }

    @Override // com.google.firebase.sessions.SessionFirelogPublisher
    public void mayLogSession(SessionDetails sessionDetails) {
        kotlin.jvm.internal.l.f(sessionDetails, "sessionDetails");
        C0833f.b(G.a(this.backgroundDispatcher), null, new AnonymousClass1(sessionDetails, null), 3);
    }
}
