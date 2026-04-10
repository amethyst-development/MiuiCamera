package com.google.android.play.core.splitinstall;

import android.content.Intent;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface SplitSessionLoader {
    void load(List<Intent> list, SplitSessionStatusChanger splitSessionStatusChanger);
}
