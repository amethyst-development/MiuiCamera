package com.xiaomi.idm.api;

import com.android.camera.ActivityBase;
import f4.C2334a;
import ia.C2767a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18702a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18703c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c(Object obj, String str, int i10, int i11) {
        this.f18702a = i11;
        this.d = obj;
        this.b = i10;
        this.f18703c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18702a) {
            case 0:
                ((IDMClient) this.d).lambda$callOnInvitationConnection$2(this.b, this.f18703c);
                break;
            default:
                C2334a c2334a = (C2334a) this.d;
                int i10 = this.b;
                String str = this.f18703c;
                ActivityBase activityBase = c2334a.f21991a;
                if (activityBase != null && !activityBase.isFinishing() && !c2334a.f21991a.f11991m) {
                    ActivityBase activityBase2 = c2334a.f21991a;
                    activityBase2.getClass();
                    C2767a.c(activityBase2, i10, null, str);
                    break;
                }
                break;
        }
    }
}
