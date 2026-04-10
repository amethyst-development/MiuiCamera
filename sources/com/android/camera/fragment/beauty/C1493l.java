package com.android.camera.fragment.beauty;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: com.android.camera.fragment.beauty.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1493l implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BeautyLevelFragment f13701a;

    public C1493l(BeautyLevelFragment beautyLevelFragment) {
        this.f13701a = beautyLevelFragment;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        BeautyLevelFragment.Cf(this.f13701a, i10);
    }
}
