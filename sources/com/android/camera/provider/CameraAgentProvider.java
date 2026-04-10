package com.android.camera.provider;

import A.C0638v2;
import A.C0644w3;
import A.N;
import A.N2;
import Ag.c;
import Ti.b;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.xiaomi.camera.utils.lifecycle.FreshLiveData;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import org.json.JSONObject;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class CameraAgentProvider extends ContentProvider {
    public static final FreshLiveData<FunctionInput> b = new FreshLiveData<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f15864a;

    public static final class FunctionInput implements Parcelable {
        public static final Parcelable.Creator<FunctionInput> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f15865a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f15866c;
        public String d;
        public String e;

        public class a implements Parcelable.Creator<FunctionInput> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final FunctionInput createFromParcel(Parcel parcel) {
                FunctionInput functionInput = new FunctionInput();
                functionInput.f15865a = parcel.readString();
                functionInput.b = parcel.readString();
                functionInput.f15866c = parcel.readString();
                functionInput.d = parcel.readString();
                functionInput.e = parcel.readString();
                return functionInput;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final FunctionInput[] newArray(int i10) {
                return new FunctionInput[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeString(this.f15865a);
            parcel.writeString(this.b);
            parcel.writeString(this.f15866c);
            parcel.writeString(this.d);
            parcel.writeString(this.e);
        }
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        boolean zContains;
        Bundle bundle2 = new Bundle();
        Log.e("CameraAgentProvider", N2.g("call ", str), new Object[0]);
        str.getClass();
        if (str.equals("watermark_leica_supported")) {
            boolean z4 = C3593b.f29847h;
            bundle2.putBoolean("watermark_leica_supported", C3593b.C0436b.f29857a.v1());
        } else if (!str.equals("execute_action")) {
            boolean z7 = C3593b.f29847h;
            int iX = C3593b.C0436b.f29857a.e.x();
            Log.d("CameraAgentProvider", C0644w3.i("dynamic_ddfid: ", iX), new Object[0]);
            bundle2.putLong("dynamic_ddfid", iX);
        } else if (bundle == null) {
            Log.e("CameraAgentProvider", "extras null", new Object[0]);
        } else {
            for (String str3 : bundle.keySet()) {
                StringBuilder sbI = N.i("foreground_input: ", str3, " | ");
                sbI.append(bundle.get(str3).toString());
                Log.d("CameraAgentProvider", sbI.toString(), new Object[0]);
            }
            String callingPackage = getCallingPackage();
            if (C0638v2.b(callingPackage)) {
                if (C3594c.b) {
                    Log.d("CameraAgentProvider", "debuggable, bypass", new Object[0]);
                } else {
                    if (this.f15864a == null) {
                        this.f15864a = new ArrayList();
                    }
                    if (!this.f15864a.contains(callingPackage)) {
                        callingPackage.getClass();
                        if (callingPackage.equals("com.miui.camera.test.agent")) {
                            Context context = getContext();
                            l.f(context, "<this>");
                            zContains = c.r(context, callingPackage).contains("04AE3124F9AD716EB027B92D59DE8C86C9CF589E");
                        } else {
                            zContains = b.m(getContext(), callingPackage);
                        }
                        if (zContains) {
                            this.f15864a.add(callingPackage);
                        } else {
                            Log.d("CameraAgentProvider", "signatureVerify, failed", new Object[0]);
                        }
                    }
                }
                String string = bundle.getString("in");
                String string2 = bundle.getString("action_request_id");
                String string3 = bundle.getString("action_callback_uri");
                FunctionInput functionInput = new FunctionInput();
                functionInput.d = string2;
                functionInput.e = string3;
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    functionInput.f15865a = jSONObject.optString("specified_key");
                    functionInput.b = jSONObject.optString("specified_value");
                    functionInput.f15866c = jSONObject.optString("specified_control");
                } catch (Exception e) {
                    Log.e("CameraAgentProvider", e.toString(), new Object[0]);
                    functionInput = null;
                }
                if (functionInput == null) {
                    Log.e("CameraAgentProvider", "input parse null", new Object[0]);
                } else {
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.x() <= 0) {
                        C0638v2.a(1, functionInput.d, functionInput.e);
                    } else {
                        FreshLiveData<FunctionInput> freshLiveData = b;
                        if (freshLiveData.hasActiveObservers()) {
                            freshLiveData.postValue(functionInput);
                        } else {
                            Log.e("CameraAgentProvider", "null observer", new Object[0]);
                            C0638v2.a(-1, functionInput.d, functionInput.e);
                        }
                    }
                }
            } else {
                Log.d("CameraAgentProvider", "callerVerify, failed", new Object[0]);
            }
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final String getType(@NonNull Uri uri) {
        return "";
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
