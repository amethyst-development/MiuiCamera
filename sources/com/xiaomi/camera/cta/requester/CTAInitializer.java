package com.xiaomi.camera.cta.requester;

import We.s;
import Xe.w;
import android.app.Application;
import android.content.Context;
import androidx.startup.AppInitializer;
import androidx.startup.Initializer;
import com.xiaomi.camera.data.repos.DataRepoInitializer;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/xiaomi/camera/cta/requester/CTAInitializer;", "Landroidx/startup/Initializer;", "", "<init>", "()V", "create", "context", "Landroid/content/Context;", "dependencies", "", "Ljava/lang/Class;", "cta-requester_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CTAInitializer implements Initializer<s> {
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // androidx.startup.Initializer
    public final s create(Context context) {
        l.f(context, "context");
        ConcurrentHashMap concurrentHashMap = c.f18356a;
        AppInitializer.getInstance((Application) context).initializeComponent(DataRepoInitializer.class);
        return s.f9920a;
    }

    @Override // androidx.startup.Initializer
    public final List<Class<? extends Initializer<?>>> dependencies() {
        return w.f10168a;
    }
}
