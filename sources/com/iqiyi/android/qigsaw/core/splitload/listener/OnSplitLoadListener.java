package com.iqiyi.android.qigsaw.core.splitload.listener;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface OnSplitLoadListener {
    void onCompleted();

    void onFailed(int i10);
}
