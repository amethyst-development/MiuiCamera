package com.android.camera.fragment;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.util.ListenerSet;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14955a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v(Object obj, int i10) {
        this.f14955a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.util.ListenerSet.b(com.google.android.exoplayer2.util.ListenerSet, android.os.Message):boolean */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        switch (this.f14955a) {
            case 0:
                kotlin.jvm.internal.l.f(msg, "msg");
                if (msg.what == 1) {
                    ((FragmentDeviceSlider) this.b).onBackEvent(5);
                }
                return true;
            default:
                return ((ListenerSet) this.b).handleMessage(msg);
        }
    }
}
