package u9;

import L0.C0927t;
import O1.C0967a;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Stack<WeakReference<Activity>> f28769a;
    public static final Stack<WeakReference<Activity>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Stack<WeakReference<Activity>> f28770c;

    @SuppressLint({"StaticFieldLeak"})
    public static final C0408a d;
    public static final AtomicBoolean e;

    /* JADX INFO: renamed from: u9.a$a, reason: collision with other inner class name */
    public static final class C0408a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<WeakReference<Activity>> f28771a;
        public final Stack<WeakReference<Activity>> b;

        public C0408a(Stack<WeakReference<Activity>> stack, Stack<WeakReference<Activity>> stack2) {
            this.f28771a = stack;
            this.b = stack2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            l.f(activity, "activity");
            this.b.push(new WeakReference<>(activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            l.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            l.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            l.f(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            l.f(activity, "activity");
            l.f(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            l.f(activity, "activity");
            Stack<WeakReference<Activity>> stack = a.f28770c;
            if (stack == null || !stack.isEmpty()) {
                Iterator<T> it = stack.iterator();
                while (it.hasNext()) {
                    if (l.a(((WeakReference) it.next()).get(), activity)) {
                        return;
                    }
                }
            }
            this.f28771a.push(new WeakReference<>(activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            l.f(activity, "activity");
            this.f28771a.removeIf(new C0927t(new C0967a(activity, 3), 7));
        }
    }

    static {
        Stack<WeakReference<Activity>> stack = new Stack<>();
        f28769a = stack;
        Stack<WeakReference<Activity>> stack2 = new Stack<>();
        b = stack2;
        f28770c = new Stack<>();
        d = new C0408a(stack, stack2);
        e = new AtomicBoolean(false);
    }

    public static final Stack<WeakReference<Activity>> a() {
        Stack<WeakReference<Activity>> stack = new Stack<>();
        stack.addAll(b);
        return stack;
    }

    public static final WeakReference<Activity> b() {
        Stack<WeakReference<Activity>> stack = f28769a;
        if (stack.isEmpty()) {
            return null;
        }
        return stack.peek();
    }
}
