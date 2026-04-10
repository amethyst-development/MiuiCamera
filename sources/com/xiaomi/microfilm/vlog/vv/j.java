package com.xiaomi.microfilm.vlog.vv;

import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import l4.C;
import p4.C3134a;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements CompletableOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18994a;
    public final /* synthetic */ FragmentVVProcess b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public j(FragmentVVProcess fragmentVVProcess, String str) {
        this.b = fragmentVVProcess;
        this.f18994a = str;
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public final void subscribe(CompletableEmitter completableEmitter) throws Exception {
        Y3.a aVarA = Y3.a.a();
        if (aVarA != null) {
            String str = this.f18994a;
            if (C.B(str)) {
                FragmentVVProcess fragmentVVProcess = this.b;
                C3134a c3134a = fragmentVVProcess.f18938s0;
                if (c3134a == null) {
                    Log.d(((BaseFragmentV2) fragmentVVProcess).TAG, "videoFile is NULL, will not save", new Object[0]);
                    return;
                } else {
                    c3134a.h();
                    aVarA.u(fragmentVVProcess.f18938s0);
                }
            } else {
                aVarA.r(str);
            }
        }
        completableEmitter.onComplete();
    }
}
