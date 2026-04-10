package com.android.camera.fragment.clone;

import android.view.View;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class VideoViewHolderMM extends VideoViewHolder {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f13923j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f13924k;

    public VideoViewHolderMM(View view) {
        super(view);
        this.f13923j = view.findViewById(R.id.clone_guide_spacer_view);
        this.f13924k = view.findViewById(R.id.user_guide_item);
    }

    @Override // com.android.camera.fragment.clone.VideoViewHolder
    public final void c(View view) {
    }
}
