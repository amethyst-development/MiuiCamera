package com.google.android.play.core.remote;

import android.os.IBinder;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface IRemote<T> {
    T asInterface(IBinder iBinder);
}
