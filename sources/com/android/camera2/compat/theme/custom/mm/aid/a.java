package com.android.camera2.compat.theme.custom.mm.aid;

import V3.InterfaceC1087o0;
import V3.c1;
import java.util.function.Consumer;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17267a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17268c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ a(FragmentFriendDisplay fragmentFriendDisplay, boolean z4) {
        this.f17268c = fragmentFriendDisplay;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17267a) {
            case 0:
                ((FragmentFriendDisplay) this.f17268c).lambda$refreshTopTips$6(this.b, (c1) obj);
                break;
            default:
                ((InterfaceC1087o0) obj).y4(((InterfaceC3314j) this.f17268c).l(), true, true, this.b, true);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ a(InterfaceC3314j interfaceC3314j, boolean z4) {
        this.b = z4;
        this.f17268c = interfaceC3314j;
    }
}
