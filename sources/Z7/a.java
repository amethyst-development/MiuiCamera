package Z7;

import A.W;
import We.n;
import a8.e;
import a8.g;
import android.R;
import android.content.Context;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import b8.C1362b;
import b8.EnumC1361a;
import c8.c;
import com.miui.camerainfra.dynamicstring.core.SupportRequestFragment;
import java.io.File;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static Context b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f10491a = Ag.a.w(b.f10494a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f10492c = Ag.a.w(C0157a.f10493a);

    /* JADX INFO: renamed from: Z7.a$a, reason: collision with other inner class name */
    public static final class C0157a extends Lambda implements InterfaceC2906a<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0157a f10493a = new C0157a(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final c invoke() {
            StringBuilder sb2 = new StringBuilder();
            n nVar = a.f10491a;
            Context context = a.b;
            if (context == null) {
                l.n("applicationContext");
                throw null;
            }
            sb2.append(context.getCacheDir().getAbsolutePath());
            String strH = W.h(sb2, File.separator, "dynamic_string");
            long jMaxMemory = Runtime.getRuntime().maxMemory() / ((long) 8);
            Context context2 = a.b;
            if (context2 != null) {
                return new c(context2, strH, jMaxMemory);
            }
            l.n("applicationContext");
            throw null;
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10494a = new b(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final g invoke() {
            n nVar = a.f10491a;
            return new g();
        }
    }

    public static final e a(View view) {
        e eVar;
        l.f(view, "view");
        Context applicationContext = view.getContext().getApplicationContext();
        l.e(applicationContext, "view.context.applicationContext");
        b = applicationContext;
        g gVar = (g) f10491a.getValue();
        gVar.getClass();
        if (!Looper.getMainLooper().isCurrentThread()) {
            throw new IllegalArgumentException("Only ui thread can operate RequestManager");
        }
        Context context = view.getContext();
        boolean z4 = context instanceof FragmentActivity;
        n nVar = f10492c;
        e eVar2 = null;
        if (z4) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            ArrayMap<View, Fragment> arrayMap = gVar.f10783a;
            arrayMap.clear();
            g.a(fragmentActivity.getSupportFragmentManager().getFragments(), arrayMap);
            View viewFindViewById = fragmentActivity.findViewById(R.id.content);
            View view2 = view;
            Fragment fragment = null;
            while (!view2.equals(viewFindViewById) && (fragment = arrayMap.get(view2)) == null && (view2.getParent() instanceof View)) {
                Object parent = view2.getParent();
                l.d(parent, "null cannot be cast to non-null type android.view.View");
                view2 = (View) parent;
            }
            arrayMap.clear();
            if (fragment != null) {
                if (!Looper.getMainLooper().isCurrentThread()) {
                    throw new IllegalArgumentException("Only ui thread can operate RequestManager");
                }
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                l.e(childFragmentManager, "fragment.childFragmentManager");
                Context contextRequireContext = fragment.requireContext();
                l.e(contextRequireContext, "fragment.requireContext()");
                final SupportRequestFragment supportRequestFragment = (SupportRequestFragment) childFragmentManager.findFragmentByTag("com.miui.camerainfra.dynamicstring.core.RequestFragment");
                if (supportRequestFragment == null) {
                    supportRequestFragment = gVar.b.get(Integer.valueOf(System.identityHashCode(childFragmentManager)));
                    if (supportRequestFragment == null) {
                        supportRequestFragment = new SupportRequestFragment();
                        childFragmentManager.beginTransaction().add(supportRequestFragment, "com.miui.camerainfra.dynamicstring.core.RequestFragment").commitAllowingStateLoss();
                        gVar.f10784c.obtainMessage(1, Integer.valueOf(System.identityHashCode(childFragmentManager))).sendToTarget();
                    }
                }
                e eVar3 = supportRequestFragment.f18084a;
                if (eVar3 == null) {
                    final C1362b c1362b = new C1362b();
                    supportRequestFragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.miui.camerainfra.dynamicstring.core.lifecycle.FragmentRequestLifecycleOwner$1
                        @Override // androidx.view.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                            l.f(source, "source");
                            l.f(event, "event");
                            Lifecycle.Event event2 = Lifecycle.Event.ON_CREATE;
                            C1362b c1362b2 = c1362b;
                            if (event == event2) {
                                c1362b2.a(EnumC1361a.f11459a);
                            } else if (event == Lifecycle.Event.ON_DESTROY) {
                                c1362b2.a(EnumC1361a.b);
                                supportRequestFragment.getLifecycle().removeObserver(this);
                            }
                        }
                    });
                    eVar3 = new e(contextRequireContext, c1362b, (c) nVar.getValue());
                    supportRequestFragment.f18084a = eVar3;
                }
                eVar2 = eVar3;
            }
        }
        if (eVar2 != null) {
            return eVar2;
        }
        int i10 = Z7.b.dynamic_string_view_request_manager;
        Object tag = view.getTag(i10);
        if (tag == null) {
            Context context2 = view.getContext();
            l.e(context2, "view.context");
            eVar = new e(context2, new b8.e(view), (c) nVar.getValue());
            view.setTag(i10, eVar);
        } else if (tag instanceof e) {
            eVar = (e) tag;
        } else {
            Log.e("RequestManagerRetriever", "check why the value of KEY_VIEW_REQUEST_MANAGER is ".concat(tag.getClass().getName()));
            Context context22 = view.getContext();
            l.e(context22, "view.context");
            eVar = new e(context22, new b8.e(view), (c) nVar.getValue());
            view.setTag(i10, eVar);
        }
        return eVar;
    }
}
