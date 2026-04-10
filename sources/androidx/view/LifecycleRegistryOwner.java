package androidx.view;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface LifecycleRegistryOwner extends LifecycleOwner {
    /* JADX DEBUG: Method merged with bridge method: getLifecycle()Landroidx/lifecycle/Lifecycle; */
    @Override // androidx.view.LifecycleOwner
    @NonNull
    LifecycleRegistry getLifecycle();
}
