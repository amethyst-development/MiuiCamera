package com.iqiyi.android.qigsaw.core.splitload;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public final class SplitLoad {
    public static final int MULTIPLE_CLASSLOADER = 1;
    public static final int SINGLE_CLASSLOADER = 2;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public @interface SplitLoadMode {
    }
}
