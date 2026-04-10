package com.google.firebase.sessions;

import Eg.E0;
import We.l;
import af.InterfaceC1188e;
import android.util.Log;
import bf.EnumC1371a;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/sessions/InstallationId;", "", "fid", "", "authToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFid", "()Ljava/lang/String;", "getAuthToken", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InstallationId {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String authToken;
    private final String fid;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/firebase/sessions/InstallationId$Companion;", "", "<init>", "()V", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "firebaseInstallations", "Lcom/google/firebase/sessions/InstallationId;", "create", "(Lcom/google/firebase/installations/FirebaseInstallationsApi;Laf/e;)Ljava/lang/Object;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.google.firebase.sessions.InstallationId.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0024 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5, types: [com.google.firebase.installations.FirebaseInstallationsApi] */
        /* JADX WARN: Type inference failed for: r8v0, types: [com.google.firebase.installations.FirebaseInstallationsApi, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v1 */
        /* JADX WARN: Type inference failed for: r8v14 */
        /* JADX WARN: Type inference failed for: r8v15 */
        /* JADX WARN: Type inference failed for: r8v16 */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v18 */
        /* JADX WARN: Type inference failed for: r8v19 */
        /* JADX WARN: Type inference failed for: r8v2 */
        /* JADX WARN: Type inference failed for: r8v20 */
        /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object create(FirebaseInstallationsApi firebaseInstallationsApi, InterfaceC1188e<? super InstallationId> interfaceC1188e) {
            InstallationId$Companion$create$1 installationId$Companion$create$1;
            ?? r72;
            String token;
            ?? r82;
            String str;
            if (interfaceC1188e instanceof InstallationId$Companion$create$1) {
                installationId$Companion$create$1 = (InstallationId$Companion$create$1) interfaceC1188e;
                int i10 = installationId$Companion$create$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    installationId$Companion$create$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    installationId$Companion$create$1 = new InstallationId$Companion$create$1(this, interfaceC1188e);
                }
            }
            Object objC = installationId$Companion$create$1.result;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i11 = installationId$Companion$create$1.label;
            String str2 = "";
            try {
                try {
                } catch (Exception e) {
                    Log.w(FirebaseSessions.TAG, "Error getting authentication token.", e);
                    r72 = firebaseInstallationsApi;
                    token = "";
                }
            } catch (Exception e2) {
                Log.w(FirebaseSessions.TAG, "Error getting Firebase installation id .", e2);
                r82 = firebaseInstallationsApi;
            }
            if (i11 == 0) {
                l.b(objC);
                Task<InstallationTokenResult> token2 = firebaseInstallationsApi.getToken(false);
                kotlin.jvm.internal.l.e(token2, "getToken(...)");
                installationId$Companion$create$1.L$0 = firebaseInstallationsApi;
                installationId$Companion$create$1.label = 1;
                objC = E0.c(token2, installationId$Companion$create$1);
                firebaseInstallationsApi = firebaseInstallationsApi;
                if (objC == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str3 = (String) installationId$Companion$create$1.L$0;
                    l.b(objC);
                    firebaseInstallationsApi = str3;
                    str = (String) objC;
                    r82 = firebaseInstallationsApi;
                    if (str != null) {
                        str2 = str;
                        r82 = firebaseInstallationsApi;
                    }
                    return new InstallationId(str2, r82, null);
                }
                FirebaseInstallationsApi firebaseInstallationsApi2 = (FirebaseInstallationsApi) installationId$Companion$create$1.L$0;
                l.b(objC);
                firebaseInstallationsApi = firebaseInstallationsApi2;
            }
            ?? r62 = firebaseInstallationsApi;
            token = ((InstallationTokenResult) objC).getToken();
            r72 = r62;
            Task<String> id2 = r72.getId();
            kotlin.jvm.internal.l.e(id2, "getId(...)");
            installationId$Companion$create$1.L$0 = token;
            installationId$Companion$create$1.label = 2;
            objC = E0.c(id2, installationId$Companion$create$1);
            firebaseInstallationsApi = token;
            if (objC == enumC1371a) {
                return enumC1371a;
            }
            str = (String) objC;
            r82 = firebaseInstallationsApi;
            if (str != null) {
            }
            return new InstallationId(str2, r82, null);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR (r1v0 java.lang.String), (r2v0 java.lang.String) A[MD:(java.lang.String, java.lang.String):void (m)] (LINE:1) call: com.google.firebase.sessions.InstallationId.<init>(java.lang.String, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ InstallationId(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final String getFid() {
        return this.fid;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private InstallationId(String str, String str2) {
        this.fid = str;
        this.authToken = str2;
    }
}
