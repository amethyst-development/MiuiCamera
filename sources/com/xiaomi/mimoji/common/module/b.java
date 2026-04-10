package com.xiaomi.mimoji.common.module;

import V3.V;
import androidx.fragment.app.FragmentActivity;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19437a;
    public final /* synthetic */ MimojiModule b;

    public /* synthetic */ b(MimojiModule mimojiModule, int i10) {
        this.f19437a = i10;
        this.b = mimojiModule;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f19437a;
        MimojiModule mimojiModule = this.b;
        switch (i10) {
            case 0:
                mimojiModule.lambda$onReviewCancelClicked$17((FragmentActivity) obj);
                break;
            default:
                mimojiModule.lambda$stopScreenLight$12((V) obj);
                break;
        }
    }
}
