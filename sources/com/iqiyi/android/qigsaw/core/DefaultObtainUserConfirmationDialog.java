package com.iqiyi.android.qigsaw.core;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class DefaultObtainUserConfirmationDialog extends ObtainUserConfirmationDialog {
    private boolean fromUserClick;

    @Override // com.iqiyi.android.qigsaw.core.ObtainUserConfirmationDialog, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (checkInternParametersIllegal()) {
            finish();
        }
    }
}
