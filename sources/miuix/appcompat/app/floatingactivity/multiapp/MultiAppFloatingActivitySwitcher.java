package miuix.appcompat.app.floatingactivity.multiapp;

import A.S;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.MemoryFile;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.floatingactivity.FloatingActivitySwitcher;
import miuix.appcompat.app.floatingactivity.multiapp.a;
import miuix.appcompat.app.floatingactivity.multiapp.b;
import miuix.appcompat.app.m;
import oh.C3113a;
import qh.e;
import qh.f;
import rh.AbstractC3279a;
import rh.C3280b;

/* JADX INFO: loaded from: classes6.dex */
public final class MultiAppFloatingActivitySwitcher {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static MultiAppFloatingActivitySwitcher f24664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String[] f24665l;
    public miuix.appcompat.app.floatingactivity.multiapp.a d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f24668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f24669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<View> f24670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f24671i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f24666a = new Handler(Looper.getMainLooper());
    public final SparseArray<ArrayList<ActivitySpec>> b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24667c = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f24672j = new a();

    public static class ActivitySpec implements Parcelable {
        public static final Parcelable.Creator<ActivitySpec> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24673a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f24674c;
        public int d;
        public boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public LinkedList f24675f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public AppCompatActivity f24676g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f24677h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f24678i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f24679j;

        public class a implements Parcelable.Creator<ActivitySpec> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final ActivitySpec createFromParcel(Parcel parcel) {
                ActivitySpec activitySpec = new ActivitySpec();
                activitySpec.f24673a = -1;
                activitySpec.e = false;
                activitySpec.f24679j = false;
                activitySpec.f24673a = parcel.readInt();
                activitySpec.f24677h = parcel.readInt();
                activitySpec.f24678i = parcel.readString();
                activitySpec.b = parcel.readByte() != 0;
                activitySpec.d = parcel.readInt();
                activitySpec.e = parcel.readByte() != 0;
                activitySpec.f24679j = parcel.readByte() != 0;
                activitySpec.f24675f = new LinkedList();
                return activitySpec;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final ActivitySpec[] newArray(int i10) {
                return new ActivitySpec[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("{ index : ");
            sb2.append(this.f24673a);
            sb2.append("; taskId : ");
            sb2.append(this.f24677h);
            sb2.append("; taskId : ");
            sb2.append(this.f24677h);
            sb2.append("; identity : ");
            sb2.append(this.f24678i);
            sb2.append("; serviceNotifyIndex : ");
            sb2.append(this.d);
            sb2.append("; register : ");
            sb2.append(this.e);
            sb2.append("; isOpenEnterAnimExecuted : ");
            return S.j(sb2, this.f24679j, "; }");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f24673a);
            parcel.writeInt(this.f24677h);
            parcel.writeString(this.f24678i);
            parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.d);
            parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f24679j ? (byte) 1 : (byte) 0);
        }
    }

    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d("MFloatingSwitcher", "onServiceConnected");
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
            if (multiAppFloatingActivitySwitcher == null) {
                return;
            }
            int i10 = a.AbstractBinderC0343a.f24687a;
            multiAppFloatingActivitySwitcher.d = iBinder == null ? null : iBinder.queryLocalInterface("miuix.appcompat.app.floatingactivity.multiapp.IFloatingService") instanceof miuix.appcompat.app.floatingactivity.multiapp.a ? (miuix.appcompat.app.floatingactivity.multiapp.a) iBinder : new a.AbstractBinderC0343a.C0344a(iBinder);
            multiAppFloatingActivitySwitcher.f24671i = true;
            int i11 = 0;
            while (true) {
                MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher2 = MultiAppFloatingActivitySwitcher.this;
                SparseArray<ArrayList<ActivitySpec>> sparseArray = multiAppFloatingActivitySwitcher2.b;
                if (i11 >= sparseArray.size()) {
                    return;
                }
                for (ActivitySpec activitySpec : sparseArray.valueAt(i11)) {
                    if (!activitySpec.e) {
                        multiAppFloatingActivitySwitcher2.g(activitySpec);
                        multiAppFloatingActivitySwitcher2.b(activitySpec.f24677h, activitySpec.f24678i);
                    }
                }
                i11++;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.d("MFloatingSwitcher", "onServiceDisconnected");
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
            if (multiAppFloatingActivitySwitcher != null) {
                int i10 = 0;
                while (true) {
                    SparseArray<ArrayList<ActivitySpec>> sparseArray = multiAppFloatingActivitySwitcher.b;
                    if (i10 >= sparseArray.size()) {
                        break;
                    }
                    for (ActivitySpec activitySpec : sparseArray.valueAt(i10)) {
                        multiAppFloatingActivitySwitcher.k(activitySpec.f24677h, activitySpec.f24678i);
                    }
                    i10++;
                }
                MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher2 = MultiAppFloatingActivitySwitcher.this;
                multiAppFloatingActivitySwitcher2.b.clear();
                multiAppFloatingActivitySwitcher2.f24670h = null;
                if (multiAppFloatingActivitySwitcher2.b.size() == 0) {
                    MultiAppFloatingActivitySwitcher.f24664k = null;
                }
            }
        }
    }

    public class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f24681a;
        public final int b;

        public b(AppCompatActivity appCompatActivity) {
            this.f24681a = appCompatActivity.b.f24704g0;
            this.b = appCompatActivity.getTaskId();
        }

        @Override // qh.e
        public final void a(int i10) {
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.this;
            if (multiAppFloatingActivitySwitcher.f24667c || !(i10 == 1 || i10 == 2)) {
                if ((i10 == 4 || i10 == 3) && multiAppFloatingActivitySwitcher.e(this.b) > 1) {
                    return;
                }
                multiAppFloatingActivitySwitcher.i(5, null);
            }
        }

        @Override // qh.e
        public final void b() {
            MultiAppFloatingActivitySwitcher.this.i(11, null);
        }

        @Override // qh.e
        public final void c() {
            MultiAppFloatingActivitySwitcher.this.i(1, null);
        }

        @Override // qh.e
        public final boolean d() {
            ArrayList<ActivitySpec> arrayList = MultiAppFloatingActivitySwitcher.this.b.get(this.b);
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ActivitySpec activitySpec = arrayList.get(i10);
                    AppCompatActivity appCompatActivity = activitySpec.f24676g;
                    if (appCompatActivity != null && activitySpec.f24673a == 0) {
                        return appCompatActivity.b.f24704g0.equals(this.f24681a);
                    }
                }
            }
            return false;
        }

        @Override // qh.e
        public final void e(AppCompatActivity appCompatActivity) {
            ActivitySpec activitySpecC = MultiAppFloatingActivitySwitcher.this.c(appCompatActivity.getTaskId(), appCompatActivity.b.f24704g0);
            if (activitySpecC != null) {
                activitySpecC.f24679j = true;
            }
        }

        @Override // qh.e
        public final boolean f() {
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.this;
            int i10 = this.b;
            return Math.max(multiAppFloatingActivitySwitcher.e(i10), multiAppFloatingActivitySwitcher.d(i10)) == 1;
        }

        @Override // qh.e
        public final void g(AppCompatActivity appCompatActivity) {
            if (appCompatActivity != null) {
                try {
                    MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
                    if (multiAppFloatingActivitySwitcher != null) {
                        multiAppFloatingActivitySwitcher.j(f.b(appCompatActivity.Hi()), appCompatActivity.b.f24704g0, appCompatActivity.getTaskId());
                    }
                } catch (Exception e) {
                    Log.d("MFloatingSwitcher", "saveBitmap exception", e);
                }
            }
        }

        @Override // qh.e
        public final void h() {
            MultiAppFloatingActivitySwitcher.this.i(5, null);
        }

        @Override // qh.e
        public final boolean i() {
            ArrayList<ActivitySpec> arrayList = MultiAppFloatingActivitySwitcher.this.b.get(this.b);
            if (arrayList == null) {
                return false;
            }
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (arrayList.get(i10).f24673a == 0) {
                    return !r2.f24679j;
                }
            }
            return false;
        }

        @Override // qh.e
        public final void j() {
            MultiAppFloatingActivitySwitcher.this.i(2, null);
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<AppCompatActivity> f24683a;

        @Override // java.lang.Runnable
        public final void run() {
            AppCompatActivity appCompatActivity = this.f24683a.get();
            if (appCompatActivity != null) {
                appCompatActivity.L4();
            }
        }
    }

    public class d extends b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24684a;
        public int b;

        public d(AppCompatActivity appCompatActivity) {
            attachInterface(this, "miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify");
            this.f24684a = appCompatActivity.b.f24704g0;
            this.b = appCompatActivity.getTaskId();
        }

        @Nullable
        public final AppCompatActivity u0() {
            ActivitySpec activitySpecC;
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
            if (multiAppFloatingActivitySwitcher == null || (activitySpecC = multiAppFloatingActivitySwitcher.c(this.b, this.f24684a)) == null) {
                return null;
            }
            return activitySpecC.f24676g;
        }
    }

    public static void a(MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher) {
        AppCompatActivity appCompatActivity;
        if (h(multiAppFloatingActivitySwitcher.f24668f)) {
            return;
        }
        multiAppFloatingActivitySwitcher.f24668f = System.currentTimeMillis();
        int i10 = 0;
        while (true) {
            SparseArray<ArrayList<ActivitySpec>> sparseArray = multiAppFloatingActivitySwitcher.b;
            if (i10 >= sparseArray.size()) {
                return;
            }
            for (ActivitySpec activitySpec : sparseArray.valueAt(i10)) {
                if (!activitySpec.b && (appCompatActivity = activitySpec.f24676g) != null) {
                    appCompatActivity.runOnUiThread(new s4.d(appCompatActivity, 1));
                }
            }
            i10++;
        }
    }

    public static void f(AppCompatActivity appCompatActivity, Intent intent, Bundle bundle) {
        AbstractC3279a abstractC3279a;
        int i10;
        if (TextUtils.isEmpty(intent.getStringExtra("floating_service_pkg")) || TextUtils.isEmpty(intent.getStringExtra("floating_service_path"))) {
            FloatingActivitySwitcher.e(appCompatActivity, bundle);
            return;
        }
        if (f24664k == null) {
            f24664k = new MultiAppFloatingActivitySwitcher();
            if (f24665l == null) {
                f24665l = appCompatActivity.getResources().getStringArray(C3113a.b.multi_floating_package_allow_list);
            }
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = f24664k;
            multiAppFloatingActivitySwitcher.getClass();
            Intent intent2 = new Intent();
            String stringExtra = intent.getStringExtra("floating_service_pkg");
            String[] strArr = f24665l;
            int length = strArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    Log.w("MFloatingSwitcher", "Package is not allowed:" + stringExtra + ". Please contact the MIUIX developer!");
                    break;
                }
                if (strArr[i11].equals(stringExtra)) {
                    intent2.setPackage(stringExtra);
                    String stringExtra2 = intent.getStringExtra("floating_service_path");
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        intent2.setComponent(new ComponentName(stringExtra, stringExtra2));
                        appCompatActivity.getApplicationContext().bindService(intent2, multiAppFloatingActivitySwitcher.f24672j, 1);
                    }
                } else {
                    i11++;
                }
            }
        }
        MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher2 = f24664k;
        multiAppFloatingActivitySwitcher2.getClass();
        if (C3280b.a(appCompatActivity) == 0) {
            return;
        }
        SparseArray<ArrayList<ActivitySpec>> sparseArray = multiAppFloatingActivitySwitcher2.b;
        int taskId = appCompatActivity.getTaskId();
        m mVar = appCompatActivity.b;
        ActivitySpec activitySpecC = multiAppFloatingActivitySwitcher2.c(taskId, mVar.f24704g0);
        String str = mVar.f24704g0;
        if (activitySpecC == null) {
            ActivitySpec activitySpec = bundle != null ? (ActivitySpec) bundle.getParcelable("floating_switcher_saved_key") : null;
            if (activitySpec == null) {
                activitySpec = new ActivitySpec();
                activitySpec.f24673a = -1;
                activitySpec.e = false;
                activitySpec.f24679j = false;
                activitySpec.b = true;
                activitySpec.f24675f = new LinkedList();
                activitySpec.f24673a = intent.getIntExtra("service_page_index", 0);
            }
            activitySpec.f24676g = appCompatActivity;
            int taskId2 = appCompatActivity.getTaskId();
            activitySpec.f24677h = taskId2;
            activitySpec.f24678i = str;
            ArrayList<ActivitySpec> arrayList = sparseArray.get(taskId2);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                sparseArray.put(activitySpec.f24677h, arrayList);
            }
            int i12 = activitySpec.f24673a;
            int size = arrayList.size() - 1;
            while (true) {
                if (size < 0) {
                    i10 = 0;
                    break;
                } else {
                    if (i12 > arrayList.get(size).f24673a) {
                        i10 = size + 1;
                        break;
                    }
                    size--;
                }
            }
            arrayList.add(i10, activitySpec);
            int i13 = activitySpec.f24673a;
            boolean z4 = qh.b.f27775a;
            appCompatActivity.getWindow().getDecorView().setTag(C3113a.h.miuix_appcompat_floating_window_index, Integer.valueOf(i13));
        }
        ArrayList<ActivitySpec> arrayList2 = sparseArray.get(appCompatActivity.getTaskId());
        if (arrayList2 != null) {
            for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                int i15 = arrayList2.get(i14).f24673a;
                AppCompatActivity appCompatActivity2 = arrayList2.get(i14).f24676g;
                if (appCompatActivity2 != null && i15 != 0 && (abstractC3279a = appCompatActivity2.b.f24702e0) != null) {
                    abstractC3279a.e();
                }
            }
        }
        ActivitySpec activitySpecC2 = multiAppFloatingActivitySwitcher2.c(appCompatActivity.getTaskId(), str);
        if (activitySpecC2 != null && activitySpecC2.f24674c == null) {
            activitySpecC2.f24674c = multiAppFloatingActivitySwitcher2.new d(appCompatActivity);
        } else if (activitySpecC2 != null) {
            d dVar = activitySpecC2.f24674c;
            dVar.getClass();
            dVar.f24684a = str;
            dVar.b = appCompatActivity.getTaskId();
        }
        multiAppFloatingActivitySwitcher2.g(activitySpecC2);
        appCompatActivity.getLifecycle().addObserver(new MultiAppFloatingLifecycleObserver(appCompatActivity));
        boolean z7 = multiAppFloatingActivitySwitcher2.f24667c;
        AbstractC3279a abstractC3279a2 = appCompatActivity.b.f24702e0;
        if (abstractC3279a2 != null) {
            abstractC3279a2.k(z7);
        }
        b bVar = multiAppFloatingActivitySwitcher2.new b(appCompatActivity);
        AbstractC3279a abstractC3279a3 = appCompatActivity.b.f24702e0;
        if (abstractC3279a3 != null) {
            abstractC3279a3.m(bVar);
        }
    }

    public static boolean h(long j10) {
        return System.currentTimeMillis() - j10 <= 100;
    }

    public final void b(int i10, String str) {
        ActivitySpec activitySpecC;
        AppCompatActivity appCompatActivity;
        AbstractC3279a abstractC3279a;
        ArrayList<ActivitySpec> arrayList = this.b.get(i10);
        if (((arrayList == null || arrayList.size() <= 1) && e(i10) <= 1) || (activitySpecC = c(i10, str)) == null || activitySpecC.d <= 0 || (appCompatActivity = activitySpecC.f24676g) == null || (abstractC3279a = appCompatActivity.b.f24702e0) == null) {
            return;
        }
        abstractC3279a.e();
    }

    @Nullable
    public final ActivitySpec c(int i10, String str) {
        ArrayList<ActivitySpec> arrayList = this.b.get(i10);
        if (arrayList == null) {
            return null;
        }
        for (ActivitySpec activitySpec : arrayList) {
            if (TextUtils.equals(activitySpec.f24678i, str)) {
                return activitySpec;
            }
        }
        return null;
    }

    public final int d(int i10) {
        ArrayList<ActivitySpec> arrayList = this.b.get(i10);
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final int e(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("key_task_id", i10);
        Bundle bundleI = i(6, bundle);
        int i11 = bundleI != null ? bundleI.getInt(String.valueOf(6)) : 0;
        ArrayList<ActivitySpec> arrayList = this.b.get(i10);
        if (arrayList != null) {
            Iterator<ActivitySpec> it = arrayList.iterator();
            while (it.hasNext()) {
                int i12 = it.next().f24673a;
                if (i12 + 1 > i11) {
                    i11 = i12 + 1;
                }
            }
        }
        return i11;
    }

    public final void g(@Nullable ActivitySpec activitySpec) {
        miuix.appcompat.app.floatingactivity.multiapp.a aVar;
        if (activitySpec == null || (aVar = this.d) == null) {
            return;
        }
        try {
            d dVar = activitySpec.f24674c;
            aVar.h0(dVar, dVar.hashCode() + ":" + activitySpec.f24677h);
            d dVar2 = activitySpec.f24674c;
            String str = dVar2.hashCode() + ":" + activitySpec.f24677h;
            int i10 = activitySpec.f24673a;
            miuix.appcompat.app.floatingactivity.multiapp.a aVar2 = this.d;
            if (aVar2 != null) {
                try {
                    aVar2.r(i10, str);
                } catch (RemoteException e) {
                    Log.w("MFloatingSwitcher", "catch updateServerActivityIndex service notify exception", e);
                }
            }
            if (!activitySpec.e) {
                activitySpec.e = true;
                activitySpec.d = activitySpec.f24673a;
            }
            LinkedList linkedList = activitySpec.f24675f;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            linkedList.clear();
        } catch (RemoteException e2) {
            Log.w("MFloatingSwitcher", "catch register service notify exception", e2);
        }
    }

    public final Bundle i(int i10, Bundle bundle) {
        miuix.appcompat.app.floatingactivity.multiapp.a aVar = this.d;
        if (aVar == null) {
            Log.d("MFloatingSwitcher", "ifloatingservice is null");
            return null;
        }
        try {
            return aVar.o0(i10, bundle);
        } catch (RemoteException e) {
            Log.w("MFloatingSwitcher", "catch call service method exception", e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Bitmap bitmap, String str, int i10) throws Exception {
        ActivitySpec activitySpecC;
        MemoryFile memoryFile;
        if (bitmap == null || (activitySpecC = c(i10, str)) == null) {
            return;
        }
        int byteCount = bitmap.getByteCount();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteCount);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        miuix.appcompat.app.floatingactivity.multiapp.a aVar = this.d;
        byte[] bArrArray = byteBufferAllocate.array();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        String strValueOf = String.valueOf(activitySpecC.f24674c.hashCode());
        MemoryFile memoryFile2 = null;
        parcelFileDescriptorDup = null;
        ParcelFileDescriptor parcelFileDescriptorDup = null;
        try {
            try {
                memoryFile = new MemoryFile("", byteCount);
                try {
                    memoryFile.writeBytes(bArrArray, 0, 0, byteCount);
                    Method declaredMethod = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
                    declaredMethod.setAccessible(true);
                    parcelFileDescriptorDup = ParcelFileDescriptor.dup((FileDescriptor) declaredMethod.invoke(memoryFile, null));
                } catch (Exception e) {
                    e = e;
                    Log.w("MemoryFileUtil", "catch write to memory error", e);
                    if (memoryFile != null) {
                    }
                    HashMap map = new HashMap(1);
                    map.put("parcelFile", parcelFileDescriptorDup);
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("parcelFile", map);
                    bundle.putInt("parcelFileLength", byteCount);
                    bundle.putInt("key_width", width);
                    bundle.putInt("key_height", height);
                    bundle.putInt("key_task_id", i10);
                    bundle.putString("key_request_identity", strValueOf);
                    if (aVar == null) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                memoryFile2 = memoryFile;
                if (memoryFile2 != null) {
                    memoryFile2.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            memoryFile = null;
        } catch (Throwable th3) {
            th = th3;
            if (memoryFile2 != null) {
            }
            throw th;
        }
        memoryFile.close();
        HashMap map2 = new HashMap(1);
        map2.put("parcelFile", parcelFileDescriptorDup);
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("parcelFile", map2);
        bundle2.putInt("parcelFileLength", byteCount);
        bundle2.putInt("key_width", width);
        bundle2.putInt("key_height", height);
        bundle2.putInt("key_task_id", i10);
        bundle2.putString("key_request_identity", strValueOf);
        if (aVar == null) {
            try {
                aVar.o0(7, bundle2);
            } catch (RemoteException e4) {
                Log.w("MemoryFileUtil", "catch stash snapshot to service error", e4);
            }
        }
    }

    public final void k(int i10, String str) {
        if (this.d != null) {
            try {
                ActivitySpec activitySpecC = c(i10, str);
                if (activitySpecC != null) {
                    miuix.appcompat.app.floatingactivity.multiapp.a aVar = this.d;
                    d dVar = activitySpecC.f24674c;
                    aVar.B(dVar, String.valueOf(dVar.hashCode()));
                }
            } catch (RemoteException e) {
                Log.w("MFloatingSwitcher", "catch unregister service notify exception", e);
            }
        }
    }
}
