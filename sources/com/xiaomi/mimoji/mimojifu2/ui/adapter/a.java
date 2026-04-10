package com.xiaomi.mimoji.mimojifu2.ui.adapter;

import L2.k;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import io.reactivex.disposables.CompositeDisposable;
import td.AbstractViewOnClickListenerC3382a;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AbstractViewOnClickListenerC3382a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19521c;
    public final /* synthetic */ EmoticonAdapter d;

    public a(EmoticonAdapter emoticonAdapter, int i10) {
        this.d = emoticonAdapter;
        this.f19521c = i10;
    }

    @Override // td.AbstractViewOnClickListenerC3382a
    public final void a() {
        EmoticonAdapter emoticonAdapter = this.d;
        boolean[] zArr = emoticonAdapter.f19519c;
        int i10 = this.f19521c;
        zArr[i10] = !zArr[i10];
        emoticonAdapter.notifyItemChanged(i10);
        k kVar = emoticonAdapter.e;
        if (kVar != null) {
            CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
            ((FragmentFu2Emoticon) kVar.b).Zc();
        }
    }
}
