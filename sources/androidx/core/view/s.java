package androidx.core.view;

import Eg.p0;
import androidx.view.Lifecycle;
import androidx.view.LifecycleController;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11074a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11075c;

    public /* synthetic */ s(int i10, Object obj, Object obj2) {
        this.f11074a = i10;
        this.b = obj;
        this.f11075c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.lifecycle.LifecycleController.a(androidx.lifecycle.LifecycleController, Eg.p0, androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void */
    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.f11074a) {
            case 0:
                ((MenuHostHelper) this.b).lambda$addMenuProvider$0((MenuProvider) this.f11075c, lifecycleOwner, event);
                break;
            default:
                LifecycleController.observer$lambda$0((LifecycleController) this.b, (p0) this.f11075c, lifecycleOwner, event);
                break;
        }
    }
}
