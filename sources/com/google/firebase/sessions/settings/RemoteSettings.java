package com.google.firebase.sessions.settings;

import Ag.d;
import Cg.g;
import Dg.c;
import Ng.a;
import Ng.e;
import We.j;
import We.s;
import Xe.G;
import af.InterfaceC1188e;
import android.os.Build;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.ApplicationInfo;
import com.google.firebase.sessions.FirebaseSessions;
import com.google.firebase.sessions.InstallationId;
import com.google.firebase.sessions.TimeProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0001\u0018\u0000 -2\u00020\u0001:\u0001-B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0012H\u0081@¢\u0006\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010(\u001a\u0004\u0018\u00010%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010,\u001a\u0004\u0018\u00010)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/google/firebase/sessions/settings/RemoteSettings;", "Lcom/google/firebase/sessions/settings/SettingsProvider;", "Lcom/google/firebase/sessions/TimeProvider;", "timeProvider", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "firebaseInstallationsApi", "Lcom/google/firebase/sessions/ApplicationInfo;", "appInfo", "Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;", "configsFetcher", "Lcom/google/firebase/sessions/settings/SettingsCache;", "settingsCache", "<init>", "(Lcom/google/firebase/sessions/TimeProvider;Lcom/google/firebase/installations/FirebaseInstallationsApi;Lcom/google/firebase/sessions/ApplicationInfo;Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;Lcom/google/firebase/sessions/settings/SettingsCache;)V", "", "s", "sanitize", "(Ljava/lang/String;)Ljava/lang/String;", "LWe/s;", "updateSettings", "(Laf/e;)Ljava/lang/Object;", "", "isSettingsStale", "()Z", "clearCachedSettings$com_google_firebase_firebase_sessions", "clearCachedSettings", "Lcom/google/firebase/sessions/TimeProvider;", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "Lcom/google/firebase/sessions/ApplicationInfo;", "Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;", "Lcom/google/firebase/sessions/settings/SettingsCache;", "LNg/a;", "fetchInProgress", "LNg/a;", "getSessionEnabled", "()Ljava/lang/Boolean;", "sessionEnabled", "LDg/a;", "getSessionRestartTimeout-FghU774", "()LDg/a;", "sessionRestartTimeout", "", "getSamplingRate", "()Ljava/lang/Double;", "samplingRate", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteSettings implements SettingsProvider {
    private static final Companion Companion = new Companion(null);
    private static final int defaultCacheDuration;
    private static final g sanitizeRegex;
    private final ApplicationInfo appInfo;
    private final CrashlyticsSettingsFetcher configsFetcher;
    private final a fetchInProgress;
    private final FirebaseInstallationsApi firebaseInstallationsApi;
    private final SettingsCache settingsCache;
    private final TimeProvider timeProvider;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/sessions/settings/RemoteSettings$Companion;", "", "<init>", "()V", "", "defaultCacheDuration", "I", "getDefaultCacheDuration", "()I", "LCg/g;", "sanitizeRegex", "LCg/g;", "getSanitizeRegex", "()LCg/g;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.google.firebase.sessions.settings.RemoteSettings.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getDefaultCacheDuration() {
            return RemoteSettings.defaultCacheDuration;
        }

        public final g getSanitizeRegex() {
            return RemoteSettings.sanitizeRegex;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.settings.RemoteSettings$updateSettings$1, reason: invalid class name */
    @InterfaceC1448e(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", l = {165, 78, 95}, m = "updateSettings")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteSettings.this.updateSettings(this);
        }
    }

    static {
        int i10 = Dg.a.d;
        defaultCacheDuration = (int) Dg.a.e(d.p(24, c.f1988f), c.d);
        sanitizeRegex = new g("/");
    }

    public RemoteSettings(TimeProvider timeProvider, FirebaseInstallationsApi firebaseInstallationsApi, ApplicationInfo appInfo, CrashlyticsSettingsFetcher configsFetcher, SettingsCache settingsCache) {
        l.f(timeProvider, "timeProvider");
        l.f(firebaseInstallationsApi, "firebaseInstallationsApi");
        l.f(appInfo, "appInfo");
        l.f(configsFetcher, "configsFetcher");
        l.f(settingsCache, "settingsCache");
        this.timeProvider = timeProvider;
        this.firebaseInstallationsApi = firebaseInstallationsApi;
        this.appInfo = appInfo;
        this.configsFetcher = configsFetcher;
        this.settingsCache = settingsCache;
        this.fetchInProgress = e.a();
    }

    private final String sanitize(String s9) {
        g gVar = sanitizeRegex;
        gVar.getClass();
        l.f(s9, "input");
        String strReplaceAll = gVar.f1797a.matcher(s9).replaceAll("");
        l.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    @VisibleForTesting
    public final Object clearCachedSettings$com_google_firebase_firebase_sessions(InterfaceC1188e<? super s> interfaceC1188e) {
        Object objUpdateConfigs = this.settingsCache.updateConfigs(SessionConfigsSerializer.INSTANCE.getDefaultValue(), interfaceC1188e);
        return objUpdateConfigs == EnumC1371a.f11494a ? objUpdateConfigs : s.f9920a;
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Double getSamplingRate() {
        return this.settingsCache.sessionSamplingRate();
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public Boolean getSessionEnabled() {
        return this.settingsCache.sessionsEnabled();
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    /* JADX INFO: renamed from: getSessionRestartTimeout-FghU774 */
    public Dg.a mo32getSessionRestartTimeoutFghU774() {
        Integer numSessionRestartTimeout = this.settingsCache.sessionRestartTimeout();
        if (numSessionRestartTimeout == null) {
            return null;
        }
        int i10 = Dg.a.d;
        return new Dg.a(d.p(numSessionRestartTimeout.intValue(), c.d));
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    public boolean isSettingsStale() {
        return this.settingsCache.hasCacheExpired();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0035 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bb A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:14:0x0030, B:52:0x0142, B:21:0x0048, B:44:0x00ad, B:46:0x00bb, B:49:0x00c6), top: B:58:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c6 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #1 {all -> 0x0035, blocks: (B:14:0x0030, B:52:0x0142, B:21:0x0048, B:44:0x00ad, B:46:0x00bb, B:49:0x00c6), top: B:58:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.google.firebase.sessions.settings.RemoteSettings, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [Ng.a] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.google.firebase.sessions.settings.RemoteSettings, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.google.firebase.sessions.settings.RemoteSettings] */
    @Override // com.google.firebase.sessions.settings.SettingsProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updateSettings(InterfaceC1188e<? super s> interfaceC1188e) throws Throwable {
        AnonymousClass1 anonymousClass1;
        a aVar;
        ?? r13;
        ?? r22;
        a aVar2;
        String fid;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
            }
        }
        Object obj = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = anonymousClass1.label;
        try {
            try {
                if (i11 == 0) {
                    We.l.b(obj);
                    if (!this.fetchInProgress.isLocked() && !this.settingsCache.hasCacheExpired()) {
                        return s.f9920a;
                    }
                    aVar = this.fetchInProgress;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = aVar;
                    anonymousClass1.label = 1;
                    this = this;
                    if (aVar.b(anonymousClass1) == enumC1371a) {
                        return enumC1371a;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            aVar2 = (a) anonymousClass1.L$0;
                            We.l.b(obj);
                            s sVar = s.f9920a;
                            aVar2.c(null);
                            return s.f9920a;
                        }
                        aVar2 = (a) anonymousClass1.L$1;
                        RemoteSettings remoteSettings = (RemoteSettings) anonymousClass1.L$0;
                        We.l.b(obj);
                        r22 = remoteSettings;
                        fid = ((InstallationId) obj).getFid();
                        if (!l.a(fid, "")) {
                            Log.w(FirebaseSessions.TAG, "Error getting Firebase Installation ID. Skipping this Session Event.");
                            s sVar2 = s.f9920a;
                            aVar2.c(null);
                            return sVar2;
                        }
                        j jVar = new j("X-Crashlytics-Installation-ID", fid);
                        j jVar2 = new j("X-Crashlytics-Device-Model", r22.sanitize(Build.MANUFACTURER + Build.MODEL));
                        String INCREMENTAL = Build.VERSION.INCREMENTAL;
                        l.e(INCREMENTAL, "INCREMENTAL");
                        j jVar3 = new j("X-Crashlytics-OS-Build-Version", r22.sanitize(INCREMENTAL));
                        String RELEASE = Build.VERSION.RELEASE;
                        l.e(RELEASE, "RELEASE");
                        Map<String, String> mapL = G.L(jVar, jVar2, jVar3, new j("X-Crashlytics-OS-Display-Version", r22.sanitize(RELEASE)), new j("X-Crashlytics-API-Client-Version", r22.appInfo.getSessionSdkVersion()));
                        Log.d(FirebaseSessions.TAG, "Fetching settings from server.");
                        CrashlyticsSettingsFetcher crashlyticsSettingsFetcher = r22.configsFetcher;
                        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(r22, null);
                        RemoteSettings$updateSettings$2$2 remoteSettings$updateSettings$2$2 = new RemoteSettings$updateSettings$2$2(null);
                        anonymousClass1.L$0 = aVar2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 3;
                        if (crashlyticsSettingsFetcher.doConfigFetch(mapL, remoteSettings$updateSettings$2$1, remoteSettings$updateSettings$2$2, anonymousClass1) == enumC1371a) {
                            return enumC1371a;
                        }
                        s sVar3 = s.f9920a;
                        aVar2.c(null);
                        return s.f9920a;
                    }
                    a aVar3 = (a) anonymousClass1.L$1;
                    RemoteSettings remoteSettings2 = (RemoteSettings) anonymousClass1.L$0;
                    We.l.b(obj);
                    aVar = aVar3;
                    r13 = remoteSettings2;
                }
                if (!r13.settingsCache.hasCacheExpired()) {
                    Log.d(FirebaseSessions.TAG, "Remote settings cache not expired. Using cached values.");
                    s sVar4 = s.f9920a;
                    aVar.c(null);
                    return sVar4;
                }
                InstallationId.Companion companion = InstallationId.INSTANCE;
                FirebaseInstallationsApi firebaseInstallationsApi = r13.firebaseInstallationsApi;
                anonymousClass1.L$0 = r13;
                anonymousClass1.L$1 = aVar;
                anonymousClass1.label = 2;
                Object objCreate = companion.create(firebaseInstallationsApi, anonymousClass1);
                if (objCreate == enumC1371a) {
                    return enumC1371a;
                }
                r22 = r13;
                aVar2 = aVar;
                obj = objCreate;
                fid = ((InstallationId) obj).getFid();
                if (!l.a(fid, "")) {
                }
            } catch (Throwable th2) {
                a aVar4 = aVar;
                th = th2;
                this = aVar4;
                this.c(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
