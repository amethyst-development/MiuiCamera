package com.google.firebase;

import android.content.Context;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Provider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17961a = 1;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17962c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ a(Context context, String str) {
        this.b = context;
        this.f17962c = str;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.heartbeatinfo.DefaultHeartBeatController.b(android.content.Context, java.lang.String):com.google.firebase.heartbeatinfo.HeartBeatInfoStorage */
    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        switch (this.f17961a) {
            case 0:
                return ((FirebaseApp) this.f17962c).lambda$new$0(this.b);
            default:
                return DefaultHeartBeatController.lambda$new$2(this.b, (String) this.f17962c);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ a(FirebaseApp firebaseApp, Context context) {
        this.f17962c = firebaseApp;
        this.b = context;
    }
}
