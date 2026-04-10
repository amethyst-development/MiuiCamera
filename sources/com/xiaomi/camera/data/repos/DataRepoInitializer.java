package com.xiaomi.camera.data.repos;

import We.s;
import Xe.w;
import Y9.d;
import android.app.Application;
import android.content.Context;
import androidx.startup.Initializer;
import com.android.camera.log.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xiaomi/camera/data/repos/DataRepoInitializer;", "Landroidx/startup/Initializer;", "", "<init>", "()V", "create", "context", "Landroid/content/Context;", "dependencies", "", "Ljava/lang/Class;", "data-repo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DataRepoInitializer implements Initializer<s> {
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // androidx.startup.Initializer
    public final s create(Context context) {
        l.f(context, "context");
        Application application = (Application) context;
        if (d.f10293a == null) {
            d.f10293a = application;
        }
        Log.d("DataRepoInitializer", "create: init done", new Object[0]);
        return s.f9920a;
    }

    @Override // androidx.startup.Initializer
    public final List<Class<? extends Initializer<?>>> dependencies() {
        return w.f10168a;
    }
}
