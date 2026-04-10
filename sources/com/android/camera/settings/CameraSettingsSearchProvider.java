package com.android.camera.settings;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import h4.C2682a;
import h4.C2683b;
import java.util.ArrayList;
import l4.C;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class CameraSettingsSearchProvider extends ContentProvider {

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15871a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f15872c;
        public String d;
    }

    @Override // android.content.ContentProvider
    @JacocoForceIgnore
    public final int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    @JacocoForceIgnore
    public final String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    @JacocoForceIgnore
    public final Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        MatrixCursor matrixCursor = new MatrixCursor(C2682a.f22320a);
        Log.d("CameraSettingsSearchProvider", "prepare data.start", new Object[0]);
        ArrayList<C2683b> arrayList = new ArrayList(30);
        C2683b c2683b = new C2683b();
        c2683b.f22321a = R.string.g_p;
        arrayList.add(c2683b);
        arrayList.add(new C2683b(R.string.ggp, "target_tag:com.android.camera.fragment.settings.CameraCamcorderPreferenceFragment"));
        arrayList.add(new C2683b(R.string.gcg, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        arrayList.add(new C2683b(R.string.gav, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.y()) {
            arrayList.add(new C2683b(R.string.gba, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        }
        if (c3593b.H0()) {
            arrayList.add(new C2683b(R.string.gao, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        }
        arrayList.add(new C2683b(R.string.gff, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        arrayList.add(new C2683b(R.string.g5v, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        if (C.l()) {
            arrayList.add(new C2683b(R.string.get, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        }
        if (c3593b.j0()) {
            arrayList.add(new C2683b(R.string.geu, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        }
        arrayList.add(new C2683b(R.string.fdv, "target_tag:com.android.camera.fragment.settings.CameraCommonPreferenceFragment"));
        ArrayList<a> arrayList2 = new ArrayList(arrayList.size());
        Context context = getContext();
        for (C2683b c2683b2 : arrayList) {
            String string = context.getString(c2683b2.f22321a);
            String packageName = context.getPackageName();
            String str3 = c2683b2.b ? c2683b2.f22322c : "com.android.camera.CameraPreferenceActivity";
            a aVar = new a();
            aVar.f15871a = string;
            aVar.b = packageName;
            aVar.f15872c = str3;
            aVar.d = c2683b2.d;
            arrayList2.add(aVar);
        }
        for (a aVar2 : arrayList2) {
            matrixCursor.newRow().add("title", aVar2.f15871a).add("intentAction", "miui.intent.action.CAMERA_SETTINGS").add("intentTargetPackage", aVar2.b).add("intentTargetClass", aVar2.f15872c).add("extras", aVar2.d);
        }
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    @JacocoForceIgnore
    public final int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
