package com.xiaomi.camera.rcs.service;

import A.N;
import A3.H2;
import Wb.f;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.hardware.input.InputManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLong;
import nb.C3032d;
import nb.InterfaceC3030b;
import nb.InterfaceC3031c;
import nb.g;
import nb.h;
import net.majorkernelpanic.streaming.Session;
import org.apache.xmlbeans.impl.common.NameUtil;
import sb.C3325a;
import sb.C3325a.c;
import tb.C3377a;

/* JADX INFO: loaded from: classes4.dex */
public class RemoteControlService extends Service implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f18551i = C3377a.a("RemoteControlService");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicLong f18552j = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18553a = new Object();
    public final a b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<IBinder, b> f18554c = new HashMap<>();
    public InputManager d;
    public C3325a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashSet f18555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18557h;

    public class a extends InterfaceC3030b.a {
        public HashMap<String, String[]> b;

        public a() {
            attachInterface(this, "com.xiaomi.camera.rcs.IRemoteControl");
        }

        @Override // nb.InterfaceC3030b
        public final void K(InterfaceC3031c interfaceC3031c) {
            synchronized (RemoteControlService.this.f18553a) {
                try {
                    IBinder iBinderAsBinder = interfaceC3031c.asBinder();
                    b bVar = RemoteControlService.this.f18554c.get(iBinderAsBinder);
                    String str = RemoteControlService.f18551i;
                    Log.println(4, str, "unregister: " + bVar);
                    if (bVar == null) {
                        return;
                    }
                    boolean z4 = bVar.d;
                    int i10 = bVar.f18563g;
                    String str2 = bVar.f18562f;
                    Bundle bundle = bVar.b != null ? new Bundle(bVar.b) : new Bundle();
                    RemoteControlService.this.c(iBinderAsBinder);
                    Log.println(4, str, "unregister: alive clients = " + RemoteControlService.this.f18554c.size());
                    if (z4) {
                        Iterator<IBinder> it = RemoteControlService.this.f18554c.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                RemoteControlService.this.g(i10, str2);
                                break;
                            }
                            IBinder next = it.next();
                            b bVar2 = RemoteControlService.this.f18554c.get(next);
                            if (bVar2 != null && bVar2.d && next.isBinderAlive()) {
                                Log.println(3, RemoteControlService.f18551i, "unregister: streaming server is currently shared with more than one group");
                                break;
                            }
                        }
                        for (IBinder iBinder : RemoteControlService.this.f18554c.keySet()) {
                            b bVar3 = RemoteControlService.this.f18554c.get(iBinder);
                            if (bVar3 != null && bVar3.f18562f.equals(str2) && iBinder.isBinderAlive()) {
                                Log.println(4, RemoteControlService.f18551i, "unregister: sending group-owner-died event to " + bVar3);
                                bVar3.c(Bundle.EMPTY, "com.xiaomi.wearable.onGroupOwnerDied");
                            }
                        }
                    } else if (i10 >= 3) {
                        for (IBinder iBinder2 : RemoteControlService.this.f18554c.keySet()) {
                            b bVar4 = RemoteControlService.this.f18554c.get(iBinder2);
                            if (bVar4 != null && bVar4.f18562f.equals(str2) && iBinder2.isBinderAlive()) {
                                Log.println(4, RemoteControlService.f18551i, "unregister: sending session-state-stop event to " + bVar4);
                                bVar4.b(3, bundle);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // nb.InterfaceC3030b
        public final void M(InterfaceC3031c interfaceC3031c, Bundle bundle) {
            String str = RemoteControlService.f18551i;
            Log.println(3, str, "startStreaming: E");
            synchronized (RemoteControlService.this.f18553a) {
                try {
                    b bVar = RemoteControlService.this.f18554c.get(interfaceC3031c.asBinder());
                    Log.println(3, str, "startStreaming: " + bVar);
                    if (bVar == null) {
                        return;
                    }
                    boolean z4 = bVar.d;
                    int i10 = bVar.f18563g;
                    String str2 = bVar.f18562f;
                    if (z4) {
                        RemoteControlService.b(RemoteControlService.this, i10, str2);
                    } else if (i10 >= 3) {
                        if (bundle != null) {
                            bVar.b = new Bundle(bundle);
                        } else {
                            bVar.b = new Bundle();
                        }
                        Bundle bundle2 = bVar.b;
                        String str3 = bVar.f18561c + "/" + bVar.hashCode();
                        String str4 = h.f26751a;
                        bundle2.putString("session_client_url", str3);
                        for (IBinder iBinder : RemoteControlService.this.f18554c.keySet()) {
                            b bVar2 = RemoteControlService.this.f18554c.get(iBinder);
                            if (bVar2 != null && bVar2.f18562f.equals(str2) && iBinder.isBinderAlive()) {
                                Log.println(4, RemoteControlService.f18551i, "startStreaming: sending session-state-started event to " + bVar2);
                                bVar2.b(2, bVar.b);
                            }
                        }
                    }
                    Log.println(3, RemoteControlService.f18551i, "startStreaming: X");
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // nb.InterfaceC3030b
        public final boolean P(InterfaceC3031c interfaceC3031c) {
            synchronized (RemoteControlService.this.f18553a) {
                try {
                    b bVar = RemoteControlService.this.f18554c.get(interfaceC3031c.asBinder());
                    Log.println(3, RemoteControlService.f18551i, "isStreaming: " + bVar);
                    boolean z4 = false;
                    if (bVar == null) {
                        return false;
                    }
                    if (bVar.f18563g >= 3) {
                        return RemoteControlService.this.f18557h;
                    }
                    C3325a c3325a = RemoteControlService.this.e;
                    if (c3325a != null && c3325a.d() != null) {
                        z4 = true;
                    }
                    return z4;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // nb.InterfaceC3030b
        public final Bundle Z(InterfaceC3031c interfaceC3031c, String str, Bundle bundle) {
            synchronized (RemoteControlService.this.f18553a) {
                try {
                    b bVar = RemoteControlService.this.f18554c.get(interfaceC3031c.asBinder());
                    Log.println(4, RemoteControlService.f18551i, "customClientRequest: " + bVar);
                    if (bVar == null) {
                        return null;
                    }
                    return bVar.d(bundle, str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // nb.InterfaceC3030b
        public final void e0(InterfaceC3031c interfaceC3031c, Bundle bundle) {
            String str = RemoteControlService.f18551i;
            Log.println(3, str, "stopStreaming: E");
            synchronized (RemoteControlService.this.f18553a) {
                try {
                    b bVar = RemoteControlService.this.f18554c.get(interfaceC3031c.asBinder());
                    Log.println(4, str, "stopStreaming: " + bVar);
                    if (bVar == null) {
                        return;
                    }
                    boolean z4 = bVar.d;
                    int i10 = bVar.f18563g;
                    String str2 = bVar.f18562f;
                    if (z4) {
                        Iterator<IBinder> it = RemoteControlService.this.f18554c.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                RemoteControlService.this.g(i10, str2);
                                break;
                            }
                            b bVar2 = RemoteControlService.this.f18554c.get(it.next());
                            if (bVar2 != null && bVar2.d && bVar2 != bVar) {
                                Log.println(3, RemoteControlService.f18551i, "stopStreaming: streaming server is currently shared with more than one group");
                                break;
                            }
                        }
                    } else if (i10 >= 3) {
                        Bundle bundle2 = bVar.b != null ? new Bundle(bVar.b) : new Bundle();
                        String str3 = bVar.f18561c + "/" + bVar.hashCode();
                        String str4 = h.f26751a;
                        bundle2.putString("session_client_url", str3);
                        for (IBinder iBinder : RemoteControlService.this.f18554c.keySet()) {
                            b bVar3 = RemoteControlService.this.f18554c.get(iBinder);
                            if (bVar3 != null && bVar3.f18562f.equals(str2) && iBinder.isBinderAlive()) {
                                Log.println(4, RemoteControlService.f18551i, "stopStreaming: sending session-state-stopped event to " + bVar3);
                                bVar3.b(3, bundle2);
                            }
                        }
                    }
                    Log.println(3, RemoteControlService.f18551i, "stopStreaming: X");
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // nb.InterfaceC3030b
        public final int q0(InterfaceC3031c interfaceC3031c) throws SecurityException {
            synchronized (RemoteControlService.this.f18553a) {
                try {
                    if (this.b == null) {
                        u0();
                    }
                    String[] packagesForUid = RemoteControlService.this.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                    if (packagesForUid == null || packagesForUid.length != 1) {
                        throw new SecurityException("Access denied: " + Arrays.toString(packagesForUid));
                    }
                    HashSet<String> hashSet = new HashSet(RemoteControlService.this.f18555f);
                    String str = packagesForUid[0];
                    String[] strArr = this.b.get("certificates_" + str.replace(NameUtil.PERIOD, NameUtil.USCORE));
                    if (strArr != null && strArr.length > 0) {
                        Collections.addAll(hashSet, strArr);
                    }
                    boolean zC = C3377a.f28533a ? f.c("camera.rcs.isAuthorised.default", false) : false;
                    HashSet hashSetE = RemoteControlService.e(RemoteControlService.this.getBaseContext(), str);
                    if (!hashSet.isEmpty()) {
                        for (String str2 : hashSet) {
                            Iterator it = hashSetE.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (TextUtils.equals(str2, (String) it.next())) {
                                    zC = true;
                                    break;
                                }
                            }
                        }
                    }
                    if (!zC) {
                        C3377a.b(RemoteControlService.f18551i, "register: access denied: " + str);
                        throw new SecurityException("Access denied: " + str);
                    }
                    IBinder iBinderAsBinder = interfaceC3031c.asBinder();
                    if (RemoteControlService.this.f18554c.containsKey(iBinderAsBinder)) {
                        C3377a.b(RemoteControlService.f18551i, "register: already registered: " + RemoteControlService.this.f18554c.get(iBinderAsBinder));
                        throw new IllegalStateException("Already registered: " + iBinderAsBinder);
                    }
                    b bVar = RemoteControlService.this.new b(interfaceC3031c, str);
                    int i10 = bVar.f18563g;
                    if (i10 >= 1) {
                        RemoteControlService remoteControlService = RemoteControlService.this;
                        if (i10 <= remoteControlService.f18556g) {
                            remoteControlService.f18554c.put(iBinderAsBinder, bVar);
                            Log.println(3, RemoteControlService.f18551i, "register: " + bVar);
                            try {
                                iBinderAsBinder.linkToDeath(RemoteControlService.this, 0);
                            } catch (RemoteException unused) {
                                C3377a.b(RemoteControlService.f18551i, "register: failed to link to death");
                            }
                            if (bVar.f18564h) {
                                RemoteControlService.a(RemoteControlService.this, bVar);
                            }
                        }
                    }
                    C3377a.b(RemoteControlService.f18551i, "register: illegal target ability level: " + i10);
                    throw new IllegalStateException("Target ability level should be an integer between 1 and " + RemoteControlService.this.f18556g);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return 0;
        }

        public final void u0() {
            String[] stringArray;
            RemoteControlService remoteControlService = RemoteControlService.this;
            try {
                TypedArray typedArrayObtainTypedArray = remoteControlService.getResources().obtainTypedArray(C3032d.rcs_allow_list);
                try {
                    int length = typedArrayObtainTypedArray.length();
                    this.b = new HashMap<>();
                    for (int i10 = 0; i10 < length; i10++) {
                        int resourceId = typedArrayObtainTypedArray.getResourceId(i10, 0);
                        if (resourceId != 0) {
                            String resourceEntryName = remoteControlService.getResources().getResourceEntryName(resourceId);
                            if (!TextUtils.isEmpty(resourceEntryName) && (stringArray = remoteControlService.getResources().getStringArray(resourceId)) != null && stringArray.length > 0) {
                                this.b.put(resourceEntryName, stringArray);
                            }
                        }
                    }
                    typedArrayObtainTypedArray.recycle();
                } finally {
                }
            } catch (Resources.NotFoundException unused) {
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
        @Override // nb.InterfaceC3030b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Bundle y(Bundle bundle, String str) {
            byte b;
            String str2 = RemoteControlService.f18551i;
            StringBuilder sbI = N.i("customRequest: ", str, " -> ");
            sbI.append(h.b(bundle));
            Log.println(3, str2, sbI.toString());
            if (str == null) {
                return null;
            }
            synchronized (RemoteControlService.this.f18553a) {
                try {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1445445645) {
                        if (iHashCode != -1389503085) {
                            b = (iHashCode == -739491086 && str.equals("com.xiaomi.camera.rcs.setCameraFacing")) ? (byte) 2 : (byte) -1;
                        } else if (str.equals("com.xiaomi.camera.rcs.setCapturingMode")) {
                            b = 0;
                        }
                    } else if (str.equals("com.xiaomi.camera.rcs.setRecordingState")) {
                        b = 1;
                    }
                    String str3 = b != 0 ? b != 1 ? b != 2 ? null : "com.xiaomi.wearable.onCameraFacingChanged" : "com.xiaomi.wearable.onRecordingStateChanged" : "com.xiaomi.wearable.onCapturingModeChanged";
                    if (str3 == null) {
                        return null;
                    }
                    for (IBinder iBinder : RemoteControlService.this.f18554c.keySet()) {
                        b bVar = RemoteControlService.this.f18554c.get(iBinder);
                        if (bVar != null && !bVar.d && iBinder.isBinderAlive()) {
                            bVar.c(bundle, str3);
                        }
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("errno", 0);
                    return bundle2;
                } finally {
                }
            }
        }
    }

    public class b implements C3325a.e {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f18559j = C3377a.a("RemoteControlClient");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC3031c f18560a;
        public Bundle b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f18561c;
        public final boolean d;
        public final Bundle e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f18562f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f18563g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f18564h;

        public b(InterfaceC3031c interfaceC3031c, String str) {
            Bundle bundle;
            Log.println(4, f18559j, "create: E");
            this.f18560a = interfaceC3031c;
            this.f18561c = str;
            this.d = "com.android.camera".equals(str);
            if ("com.xiaomi.wearable".equals(str)) {
                this.e = new Bundle();
            } else {
                try {
                    bundle = interfaceC3031c.J();
                } catch (RemoteException e) {
                    C3377a.c(f18559j, "failed to query custom options", e);
                    bundle = new Bundle();
                }
                this.e = bundle;
            }
            Bundle bundle2 = this.e;
            String str2 = h.f26751a;
            int i10 = bundle2.getInt("target_ability_level", 1);
            this.f18563g = i10;
            boolean z4 = this.e.getBoolean("start_camera_activity", false);
            this.f18564h = z4;
            if (this.d) {
                this.f18562f = this.e.getString("group_id", "default/0");
            } else if (!z4 || i10 < 3) {
                this.f18562f = "default/0";
            } else {
                StringBuilder sbI = H2.i(str, "/");
                sbI.append(RemoteControlService.f18552j.incrementAndGet());
                this.f18562f = sbI.toString();
            }
            C3325a c3325a = RemoteControlService.this.e;
            if (c3325a != null) {
                synchronized (c3325a.b) {
                    try {
                        if (c3325a.b.isEmpty()) {
                            c3325a.b.add(this);
                        } else {
                            Iterator<C3325a.e> it = c3325a.b.iterator();
                            while (it.hasNext()) {
                                if (it.next() == this) {
                                }
                            }
                            c3325a.b.add(this);
                        }
                    } finally {
                    }
                }
            }
            Log.println(4, f18559j, "create: X");
        }

        @Override // sb.C3325a.e
        public final void a(int i10, Bundle bundle) {
            Log.println(3, f18559j, "onStreamingServerStateChanged: " + i10 + " -> " + this);
            try {
                InterfaceC3031c interfaceC3031c = this.f18560a;
                if (interfaceC3031c != null) {
                    interfaceC3031c.g(i10, bundle);
                }
            } catch (RemoteException unused) {
            }
        }

        @Override // sb.C3325a.e
        public final void b(int i10, Bundle bundle) {
            Log.println(3, f18559j, "onStreamingSessionStateChanged: " + i10 + " -> " + this);
            try {
                InterfaceC3031c interfaceC3031c = this.f18560a;
                if (interfaceC3031c != null) {
                    interfaceC3031c.A(i10, bundle);
                }
            } catch (RemoteException unused) {
            }
        }

        public final void c(Bundle bundle, String str) {
            Log.println(3, f18559j, "customCallback: " + str + " -> " + this);
            try {
                this.f18560a.L(bundle, str);
            } catch (RemoteException unused) {
            }
        }

        public final Bundle d(Bundle bundle, String str) {
            Log.println(4, f18559j, "customClientRequest: " + str + " -> " + this);
            if (!"com.xiaomi.camera.rcs.setHdrExtData".equals(str)) {
                if (!"com.xiaomi.wearable.getAbilityLevel".equals(str)) {
                    return null;
                }
                Bundle bundle2 = new Bundle();
                int i10 = RemoteControlService.this.f18556g;
                String str2 = h.f26751a;
                bundle2.putInt("com.xiaomi.camera.rcs.abilityLevel", i10);
                bundle2.putInt("errno", 0);
                return bundle2;
            }
            C3325a c3325a = RemoteControlService.this.e;
            byte[] byteArray = bundle.getByteArray("audio_stream_header_ext");
            byte[] byteArray2 = bundle.getByteArray("video_stream_header_ext");
            synchronized (c3325a.f28313a) {
                try {
                    Iterator it = c3325a.f28313a.entrySet().iterator();
                    while (it.hasNext()) {
                        ((Session) ((Map.Entry) it.next()).getValue()).setHdrExtData(byteArray, byteArray2);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Bundle bundle3 = new Bundle();
            String str3 = h.f26751a;
            bundle3.putInt("errno", 0);
            return bundle3;
        }

        @NonNull
        public final String toString() {
            Locale locale = Locale.ROOT;
            Integer numValueOf = Integer.valueOf(hashCode());
            Boolean boolValueOf = Boolean.valueOf(this.d);
            InterfaceC3031c interfaceC3031c = this.f18560a;
            return String.format(locale, "RCC(ID=%d, CN=%s, GN=%s, GO=%s, BP=%s, EX=%s)", numValueOf, this.f18561c, this.f18562f, boolValueOf, interfaceC3031c == null ? "NULL" : Integer.valueOf(interfaceC3031c.hashCode()), this.e);
        }
    }

    public static void a(RemoteControlService remoteControlService, b bVar) {
        remoteControlService.getClass();
        String str = f18551i;
        Log.println(4, str, "startCameraActivity: " + bVar);
        try {
            Intent intent = new Intent();
            intent.setAction("android.media.action.STILL_IMAGE_CAMERA");
            intent.setPackage("com.android.camera");
            intent.setFlags(276856832);
            intent.putExtra("ShowCameraWhenLocked", true);
            intent.putExtra("StartActivityWhenLocked", true);
            Bundle bundle = bVar.e;
            String str2 = h.f26751a;
            intent.putExtra("com.android.systemui.camera_launch_source", bundle.getString("camera_launch_source", "unknown"));
            intent.putExtra("com.xiaomi.camera.rcs.target_ability_level", bVar.f18563g);
            intent.putExtra("com.xiaomi.camera.rcs.group_id", bVar.f18562f);
            remoteControlService.startActivity(intent);
        } catch (Exception e) {
            C3377a.e(3, str, "failed to start camera activity", e);
        }
    }

    public static void b(RemoteControlService remoteControlService, int i10, String str) {
        remoteControlService.getClass();
        String str2 = f18551i;
        Log.println(3, str2, "startStreamingServer: E");
        if (i10 < 3) {
            C3325a c3325a = remoteControlService.e;
            if (c3325a != null) {
                boolean z4 = c3325a.d;
                if (!z4) {
                    c3325a.g();
                }
                if (z4) {
                    if (c3325a.e == null) {
                        try {
                            C3325a.c cVar = c3325a.new c();
                            c3325a.e = cVar;
                            cVar.a();
                        } catch (Exception e) {
                            C3377a.c(C3325a.f28309l, "failed to start streaming server", e);
                            c3325a.e = null;
                        }
                    }
                    if (c3325a.e != null) {
                        c3325a.e(2);
                    }
                }
            }
        } else {
            remoteControlService.f18557h = true;
            HashMap<IBinder, b> map = remoteControlService.f18554c;
            for (IBinder iBinder : map.keySet()) {
                b bVar = map.get(iBinder);
                if (bVar != null && bVar.f18562f.equals(str) && iBinder.isBinderAlive()) {
                    Log.println(4, str2, "sending server-state-started event to " + bVar);
                    bVar.a(2, Bundle.EMPTY);
                }
            }
        }
        Log.println(3, str2, "startStreamingServer: X");
    }

    public static String d(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b4 : bArr) {
            sb2.append(Integer.toString((b4 & 255) + 256, 16).substring(1));
        }
        return sb2.toString();
    }

    public static HashSet e(Context context, String str) {
        SigningInfo signingInfo;
        String str2 = f18551i;
        PackageManager packageManager = context.getPackageManager();
        HashSet hashSet = new HashSet();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            Signature[] apkContentsSigners = (packageInfo == null || (signingInfo = packageInfo.signingInfo) == null) ? null : signingInfo.getApkContentsSigners();
            StringBuilder sb2 = new StringBuilder("Found ");
            sb2.append(apkContentsSigners == null ? 0 : apkContentsSigners.length);
            sb2.append(" signing keys for ");
            sb2.append(str);
            Log.println(4, str2, sb2.toString());
            if (apkContentsSigners != null) {
                for (int i10 = 0; i10 < apkContentsSigners.length; i10++) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    messageDigest.update(apkContentsSigners[i10].toByteArray());
                    String strD = d(messageDigest.digest());
                    hashSet.add(strD);
                    Log.println(4, str2, "\t[" + i10 + "]: " + strD);
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            C3377a.b(str2, "Failed to find package for getting signing keys");
        } catch (NoSuchAlgorithmException unused2) {
            C3377a.b(str2, "Failed to find algorithm for getting signing keys");
        }
        return hashSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
    }

    public final void c(IBinder iBinder) {
        try {
            iBinder.unlinkToDeath(this, 0);
        } catch (NoSuchElementException unused) {
            C3377a.b(f18551i, "cleanupClient: failed to unlink to death");
        }
        b bVarRemove = this.f18554c.remove(iBinder);
        if (bVarRemove != null) {
            String str = b.f18559j;
            Log.println(4, str, "release: E " + bVarRemove);
            bVarRemove.f18560a = null;
            C3325a c3325a = RemoteControlService.this.e;
            if (c3325a != null) {
                synchronized (c3325a.b) {
                    c3325a.b.remove(bVarRemove);
                }
            }
            Bundle bundle = bVarRemove.b;
            if (bundle != null) {
                bundle.clear();
            }
            Log.println(4, str, "release: X " + bVarRemove);
        }
    }

    public final int f(Bundle bundle, String str) {
        synchronized (this.f18553a) {
            try {
                for (IBinder iBinder : this.f18554c.keySet()) {
                    b bVar = this.f18554c.get(iBinder);
                    if (bVar != null && bVar.d && iBinder.isBinderAlive()) {
                        Log.println(4, f18551i, "sendPayload: " + str + " -> " + bVar);
                        bVar.c(bundle, str);
                        return 0;
                    }
                }
                return 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g(int i10, String str) {
        String str2 = f18551i;
        Log.println(3, str2, "stopStreamingServer: E");
        if (i10 < 3) {
            C3325a c3325a = this.e;
            if (c3325a != null) {
                c3325a.g();
            }
        } else {
            this.f18557h = false;
            HashMap<IBinder, b> map = this.f18554c;
            for (IBinder iBinder : map.keySet()) {
                b bVar = map.get(iBinder);
                if (bVar != null && bVar.f18562f.equals(str) && iBinder.isBinderAlive()) {
                    Log.println(4, str2, "sending server-state-stopped event to " + bVar);
                    bVar.a(3, Bundle.EMPTY);
                }
            }
        }
        Log.println(3, str2, "stopStreamingServer: X");
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Log.println(3, f18551i, "onBind");
        return this.b;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        String str = f18551i;
        Log.println(3, str, "onCreate: E");
        this.f18556g = g.d(this);
        this.f18555f = e(this, "android");
        this.d = (InputManager) getSystemService("input");
        this.e = new C3325a(this, this);
        this.f18557h = false;
        Log.println(3, str, "onCreate: X");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        String str = f18551i;
        Log.println(3, str, "onDestroy: E");
        synchronized (this.f18553a) {
            try {
                this.f18557h = false;
                C3325a c3325a = this.e;
                if (c3325a != null) {
                    c3325a.g();
                    this.e = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.println(3, str, "onDestroy: X");
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        Log.println(3, f18551i, "onRebind");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Log.println(3, f18551i, "onUnbind");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied(@NonNull IBinder iBinder) {
        synchronized (this.f18553a) {
            try {
                b bVar = this.f18554c.get(iBinder);
                String str = f18551i;
                Log.println(3, str, "binderDied: " + bVar);
                if (bVar == null) {
                    return;
                }
                boolean z4 = bVar.d;
                int i10 = bVar.f18563g;
                String str2 = bVar.f18562f;
                c(iBinder);
                Log.println(4, str, "binderDied: alive clients = " + this.f18554c.size());
                if (z4) {
                    Iterator<IBinder> it = this.f18554c.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            g(i10, str2);
                            break;
                        }
                        IBinder next = it.next();
                        b bVar2 = this.f18554c.get(next);
                        if (bVar2 != null && bVar2.d && next.isBinderAlive()) {
                            Log.println(3, f18551i, "binderDied: streaming server is currently shared with more than one group");
                            break;
                        }
                    }
                    for (IBinder iBinder2 : this.f18554c.keySet()) {
                        b bVar3 = this.f18554c.get(iBinder2);
                        if (bVar3 != null && bVar3.f18562f.equals(str2) && iBinder2.isBinderAlive()) {
                            Log.println(3, f18551i, "binderDied: sending group-owner-died event to " + bVar3);
                            bVar3.c(Bundle.EMPTY, "com.xiaomi.wearable.onGroupOwnerDied");
                        }
                    }
                } else if (i10 >= 3) {
                    for (IBinder iBinder3 : this.f18554c.keySet()) {
                        b bVar4 = this.f18554c.get(iBinder3);
                        if (bVar4 != null && bVar4.f18562f.equals(str2) && iBinder3.isBinderAlive()) {
                            Log.println(3, f18551i, "binderDied: sending session-state-stopped event to " + bVar4);
                            bVar4.b(3, Bundle.EMPTY);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
