package miuix.appcompat.app.floatingactivity;

import A.S;
import A3.H2;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import bi.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.m;
import oh.C3113a;
import qh.b;
import qh.e;
import qh.f;
import rh.AbstractC3279a;
import rh.C3280b;

/* JADX INFO: loaded from: classes6.dex */
public final class FloatingActivitySwitcher {
    public static FloatingActivitySwitcher e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap<String, ActivitySpec> f24655f = new HashMap<>();
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<View> f24657c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<ArrayList<AppCompatActivity>> f24656a = new SparseArray<>();
    public final ArrayList<AppCompatActivity> d = new ArrayList<>();

    public static class ActivitySpec implements Parcelable {
        public static final Parcelable.Creator<ActivitySpec> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24658a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f24659c;
        public int d;
        public boolean e = false;

        public class a implements Parcelable.Creator<ActivitySpec> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final ActivitySpec createFromParcel(Parcel parcel) {
                ActivitySpec activitySpec = new ActivitySpec();
                activitySpec.f24658a = "";
                activitySpec.b = 0;
                activitySpec.d = 0;
                activitySpec.e = false;
                activitySpec.f24658a = parcel.readString();
                activitySpec.b = parcel.readInt();
                activitySpec.f24659c = parcel.readString();
                activitySpec.d = parcel.readInt();
                activitySpec.e = parcel.readByte() != 0;
                return activitySpec;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final ActivitySpec[] newArray(int i10) {
                return new ActivitySpec[i10];
            }
        }

        public ActivitySpec(String str, int i10, String str2, int i11) {
            this.f24658a = str;
            this.b = i10;
            this.f24659c = str2;
            this.d = i11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("{ activityClassName : ");
            sb2.append(this.f24658a);
            sb2.append("; index : ");
            sb2.append(this.b);
            sb2.append("; identity : ");
            sb2.append(this.f24659c);
            sb2.append("; taskId : ");
            sb2.append(this.d);
            sb2.append("; isOpenEnterAnimExecuted : ");
            return S.j(sb2, this.e, "; }");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f24658a);
            parcel.writeInt(this.b);
            parcel.writeString(this.f24659c);
            parcel.writeInt(this.d);
            parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        }
    }

    public class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24660a;
        public final int b;

        public a(AppCompatActivity appCompatActivity) {
            this.f24660a = appCompatActivity.b.f24704g0;
            this.b = appCompatActivity.getTaskId();
        }

        @Override // qh.e
        public final void a(int i10) {
            ArrayList<AppCompatActivity> arrayList;
            ArrayList<AppCompatActivity> arrayList2;
            FloatingActivitySwitcher floatingActivitySwitcher = FloatingActivitySwitcher.this;
            if (floatingActivitySwitcher.b || !(i10 == 1 || i10 == 2)) {
                SparseArray<ArrayList<AppCompatActivity>> sparseArray = floatingActivitySwitcher.f24656a;
                ArrayList<AppCompatActivity> arrayList3 = sparseArray.get(this.b);
                boolean z4 = false;
                if (arrayList3 != null && arrayList3.size() > 1) {
                    z4 = true;
                }
                String str = this.f24660a;
                if ((i10 == 4 || i10 == 3) && z4) {
                    ActivitySpec activitySpec = FloatingActivitySwitcher.f24655f.get(str);
                    if (activitySpec == null || (arrayList = sparseArray.get(activitySpec.d)) == null || arrayList.size() <= 0) {
                        return;
                    }
                    ((AppCompatActivity) H2.f(1, arrayList)).Ii();
                    return;
                }
                HashMap<String, ActivitySpec> map = FloatingActivitySwitcher.f24655f;
                ActivitySpec activitySpec2 = map.get(str);
                if (activitySpec2 == null || (arrayList2 = sparseArray.get(activitySpec2.d)) == null) {
                    return;
                }
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    AppCompatActivity appCompatActivity = arrayList2.get(size);
                    if (!appCompatActivity.b.f24704g0.equals(str)) {
                        AbstractC3279a abstractC3279a = appCompatActivity.b.f24702e0;
                        if (abstractC3279a != null) {
                            abstractC3279a.d();
                        }
                        floatingActivitySwitcher.d.add(appCompatActivity);
                        arrayList2.remove(appCompatActivity);
                        map.remove(appCompatActivity.b.f24704g0);
                    }
                }
            }
        }

        @Override // qh.e
        public final void b() {
            FloatingActivitySwitcher floatingActivitySwitcher = FloatingActivitySwitcher.this;
            Iterator<AppCompatActivity> it = floatingActivitySwitcher.d.iterator();
            while (it.hasNext()) {
                it.next().Ii();
            }
            floatingActivitySwitcher.d.clear();
        }

        @Override // qh.e
        public final void c() {
            FloatingActivitySwitcher.a(FloatingActivitySwitcher.this, this.f24660a);
        }

        @Override // qh.e
        public final boolean d() {
            ArrayList<AppCompatActivity> arrayList;
            HashMap<String, ActivitySpec> map = FloatingActivitySwitcher.f24655f;
            String str = this.f24660a;
            ActivitySpec activitySpec = map.get(str);
            if (activitySpec != null && (arrayList = FloatingActivitySwitcher.this.f24656a.get(activitySpec.d)) != null) {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    AppCompatActivity appCompatActivity = arrayList.get(i10);
                    if (!appCompatActivity.isFinishing()) {
                        return appCompatActivity.b.f24704g0.equals(str);
                    }
                }
            }
            return false;
        }

        @Override // qh.e
        public final void e(AppCompatActivity appCompatActivity) {
            FloatingActivitySwitcher.this.getClass();
            FloatingActivitySwitcher.f(appCompatActivity);
        }

        @Override // qh.e
        public final boolean f() {
            ArrayList<AppCompatActivity> arrayList;
            ActivitySpec activitySpec = FloatingActivitySwitcher.f24655f.get(this.f24660a);
            if (activitySpec == null || (arrayList = FloatingActivitySwitcher.this.f24656a.get(activitySpec.d)) == null) {
                return true;
            }
            Iterator<AppCompatActivity> it = arrayList.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (!it.next().isFinishing()) {
                    i10++;
                }
            }
            return i10 == 1;
        }

        @Override // qh.e
        public final void g(AppCompatActivity appCompatActivity) {
            FloatingActivitySwitcher floatingActivitySwitcher;
            AppCompatActivity appCompatActivityD;
            o oVarA;
            ViewGroup viewGroup;
            if (appCompatActivity == null || (floatingActivitySwitcher = FloatingActivitySwitcher.e) == null || (appCompatActivityD = floatingActivitySwitcher.d(appCompatActivity)) == null) {
                return;
            }
            int i10 = 0;
            do {
                View viewHi = appCompatActivity.Hi();
                oVarA = f.a(appCompatActivityD, viewHi, f.b(viewHi));
                i10++;
                if (oVarA != null) {
                    break;
                }
            } while (i10 < 3);
            floatingActivitySwitcher.f24657c = new WeakReference<>(oVarA);
            FloatingActivitySwitcher floatingActivitySwitcher2 = FloatingActivitySwitcher.e;
            if (floatingActivitySwitcher2 != null) {
                WeakReference<View> weakReference = floatingActivitySwitcher2.f24657c;
                View view = weakReference == null ? null : weakReference.get();
                if (view == null || (viewGroup = (ViewGroup) appCompatActivityD.Hi().getParent()) == null) {
                    return;
                }
                viewGroup.getOverlay().clear();
                viewGroup.getOverlay().add(view);
            }
        }

        @Override // qh.e
        public final void h() {
            FloatingActivitySwitcher.a(FloatingActivitySwitcher.this, this.f24660a);
        }

        @Override // qh.e
        public final boolean i() {
            ArrayList<AppCompatActivity> arrayList;
            ActivitySpec activitySpec = FloatingActivitySwitcher.f24655f.get(this.f24660a);
            if (activitySpec == null || (arrayList = FloatingActivitySwitcher.this.f24656a.get(activitySpec.d)) == null) {
                return true;
            }
            if (arrayList.size() > 1) {
                Iterator<AppCompatActivity> it = arrayList.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (!it.next().isFinishing()) {
                        i10++;
                    }
                    if (i10 > 1) {
                        return false;
                    }
                }
            }
            AppCompatActivity appCompatActivity = arrayList.size() == 0 ? null : arrayList.get(0);
            if (appCompatActivity == null || appCompatActivity.isFinishing() || FloatingActivitySwitcher.f24655f.get(appCompatActivity.b.f24704g0) == null) {
                return true;
            }
            return !activitySpec.e;
        }

        @Override // qh.e
        public final void j() {
            FloatingActivitySwitcher floatingActivitySwitcher = FloatingActivitySwitcher.this;
            floatingActivitySwitcher.getClass();
            HashMap<String, ActivitySpec> map = FloatingActivitySwitcher.f24655f;
            String str = this.f24660a;
            ActivitySpec activitySpec = map.get(str);
            if (activitySpec != null) {
                ArrayList<AppCompatActivity> arrayList = floatingActivitySwitcher.f24656a.get(activitySpec.d);
                int i10 = -1;
                if (arrayList != null) {
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        if (arrayList.get(i11).b.f24704g0.equals(str)) {
                            i10 = i11;
                        }
                    }
                }
                for (int i12 = i10 - 1; i12 >= 0; i12--) {
                    AbstractC3279a abstractC3279a = arrayList.get(i12).b.f24702e0;
                    if (abstractC3279a != null) {
                        abstractC3279a.o();
                    }
                }
            }
        }
    }

    public static void a(FloatingActivitySwitcher floatingActivitySwitcher, String str) {
        floatingActivitySwitcher.getClass();
        ActivitySpec activitySpec = f24655f.get(str);
        if (activitySpec != null) {
            ArrayList<AppCompatActivity> arrayList = floatingActivitySwitcher.f24656a.get(activitySpec.d);
            int i10 = -1;
            if (arrayList != null) {
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    if (arrayList.get(i11).b.f24704g0.equals(str)) {
                        i10 = i11;
                    }
                }
            }
            for (int i12 = i10 - 1; i12 >= 0; i12--) {
                AbstractC3279a abstractC3279a = arrayList.get(i12).b.f24702e0;
                if (abstractC3279a != null) {
                    abstractC3279a.d();
                }
            }
        }
    }

    public static void e(AppCompatActivity appCompatActivity, Bundle bundle) {
        int i10;
        if (e == null) {
            FloatingActivitySwitcher floatingActivitySwitcher = new FloatingActivitySwitcher();
            e = floatingActivitySwitcher;
            floatingActivitySwitcher.b = true;
        }
        FloatingActivitySwitcher floatingActivitySwitcher2 = e;
        floatingActivitySwitcher2.getClass();
        if (C3280b.a(appCompatActivity) == 0) {
            return;
        }
        HashMap<String, ActivitySpec> map = f24655f;
        m mVar = appCompatActivity.b;
        ActivitySpec activitySpec = map.get(mVar.f24704g0);
        SparseArray<ArrayList<AppCompatActivity>> sparseArray = floatingActivitySwitcher2.f24656a;
        int i11 = 0;
        String str = mVar.f24704g0;
        if (activitySpec == null) {
            int taskId = appCompatActivity.getTaskId();
            ArrayList<AppCompatActivity> arrayList = sparseArray.get(taskId);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                sparseArray.put(taskId, arrayList);
            }
            if (bundle != null) {
                ActivitySpec activitySpec2 = (ActivitySpec) bundle.getParcelable("miuix_floating_activity_info_key");
                if (activitySpec2 == null) {
                    Log.w("FloatingActivity", "FloatingActivitySwitcher restore a full ActivitySpec instance with savedInstanceState fail, Check if you have replaced the theme in the float window !");
                    activitySpec2 = new ActivitySpec(appCompatActivity.getClass().getSimpleName(), 0, str, appCompatActivity.getTaskId());
                }
                activitySpec2.f24658a = appCompatActivity.getClass().getSimpleName();
                activitySpec2.f24659c = str;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size < 0) {
                        i10 = 0;
                        break;
                    }
                    ActivitySpec activitySpec3 = map.get(arrayList.get(size).b.f24704g0);
                    if (activitySpec2.b > (activitySpec3 != null ? activitySpec3.b : 0)) {
                        i10 = size + 1;
                        break;
                    }
                    size--;
                }
                arrayList.add(i10, appCompatActivity);
                map.put(str, activitySpec2);
            } else {
                arrayList.add(appCompatActivity);
                FloatingActivitySwitcher floatingActivitySwitcher3 = e;
                map.put(str, new ActivitySpec(appCompatActivity.getClass().getSimpleName(), floatingActivitySwitcher3 == null ? 0 : floatingActivitySwitcher3.c(appCompatActivity), str, appCompatActivity.getTaskId()));
            }
        }
        ActivitySpec activitySpec4 = map.get(str);
        if (activitySpec4 != null) {
            int i12 = activitySpec4.b;
            boolean z4 = b.f27775a;
            appCompatActivity.getWindow().getDecorView().setTag(C3113a.h.miuix_appcompat_floating_window_index, Integer.valueOf(i12));
        }
        if (!b.f27775a && !mVar.q()) {
            appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_normal_rom_enter, C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_normal_rom_exit);
        }
        ArrayList<AppCompatActivity> arrayList2 = sparseArray.get(appCompatActivity.getTaskId());
        if (arrayList2 != null) {
            while (true) {
                if (i11 >= arrayList2.size()) {
                    i11 = -1;
                    break;
                } else if (!arrayList2.get(i11).isFinishing()) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 != -1) {
                while (true) {
                    i11++;
                    if (i11 >= arrayList2.size()) {
                        break;
                    }
                    AbstractC3279a abstractC3279a = arrayList2.get(i11).b.f24702e0;
                    if (abstractC3279a != null) {
                        abstractC3279a.e();
                    }
                }
            }
        }
        appCompatActivity.getLifecycle().addObserver(new SingleAppFloatingLifecycleObserver(appCompatActivity));
        boolean z7 = floatingActivitySwitcher2.b;
        AbstractC3279a abstractC3279a2 = appCompatActivity.b.f24702e0;
        if (abstractC3279a2 != null) {
            abstractC3279a2.k(z7);
        }
        a aVar = floatingActivitySwitcher2.new a(appCompatActivity);
        AbstractC3279a abstractC3279a3 = appCompatActivity.b.f24702e0;
        if (abstractC3279a3 != null) {
            abstractC3279a3.m(aVar);
        }
    }

    public static void f(AppCompatActivity appCompatActivity) {
        ActivitySpec activitySpec = f24655f.get(appCompatActivity.b.f24704g0);
        if (activitySpec != null) {
            activitySpec.e = true;
        }
    }

    public static void g(AppCompatActivity appCompatActivity, Bundle bundle) {
        if (e == null || bundle == null) {
            return;
        }
        ActivitySpec activitySpec = f24655f.get(appCompatActivity.b.f24704g0);
        FloatingActivitySwitcher floatingActivitySwitcher = e;
        if (activitySpec == null) {
            activitySpec = new ActivitySpec(appCompatActivity.getClass().getSimpleName(), floatingActivitySwitcher == null ? 0 : floatingActivitySwitcher.c(appCompatActivity), appCompatActivity.b.f24704g0, appCompatActivity.getTaskId());
        }
        bundle.putParcelable("miuix_floating_activity_info_key", activitySpec);
    }

    public final AppCompatActivity b(int i10, String str) {
        ArrayList<AppCompatActivity> arrayList = this.f24656a.get(i10);
        if (arrayList == null) {
            return null;
        }
        for (AppCompatActivity appCompatActivity : arrayList) {
            if (appCompatActivity.b.f24704g0.equals(str)) {
                return appCompatActivity;
            }
        }
        return null;
    }

    public final int c(AppCompatActivity appCompatActivity) {
        ArrayList<AppCompatActivity> arrayList;
        if (appCompatActivity == null || (arrayList = this.f24656a.get(appCompatActivity.getTaskId())) == null) {
            return -1;
        }
        return arrayList.indexOf(appCompatActivity);
    }

    public final AppCompatActivity d(AppCompatActivity appCompatActivity) {
        if (appCompatActivity == null) {
            return null;
        }
        ArrayList<AppCompatActivity> arrayList = this.f24656a.get(appCompatActivity.getTaskId());
        int iIndexOf = arrayList != null ? arrayList.indexOf(appCompatActivity) : -1;
        if (iIndexOf <= 0) {
            return null;
        }
        int i10 = iIndexOf - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            AppCompatActivity appCompatActivity2 = arrayList.get(i10);
            if (!appCompatActivity2.isFinishing()) {
                return appCompatActivity2;
            }
        }
        return null;
    }
}
