package Xb;

import A.C0560f3;
import A.N;
import A.N2;
import A.O;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.basic.Global;
import java.util.Set;
import w7.C3593b;

/* JADX INFO: renamed from: Xb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1116f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Intent f10117a;
    public Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f10118c = null;

    /* JADX INFO: renamed from: Xb.f$a */
    @JacocoForceIgnore
    public static final class a {
        public static void a(Bundle bundle) {
            if (bundle == null) {
                return;
            }
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof Bundle) {
                    a((Bundle) obj);
                } else {
                    try {
                        Log.v("CameraIntentManager", "Extra[" + str + "] :" + bundle.get(str));
                    } catch (BadParcelableException e) {
                        Log.w("CameraIntentManager", "Extra contains unknown class instance for [" + str + "]: ", e);
                    }
                }
            }
        }
    }

    public static int f(Intent intent) {
        if (intent == null || !intent.hasExtra("android.intent.extra.videoQuality")) {
            return -1;
        }
        return intent.getIntExtra("android.intent.extra.videoQuality", 0);
    }

    @JacocoForceIgnore
    public static String g(Intent intent) {
        String stringExtra;
        return (intent == null || !intent.hasExtra("android.intent.extras.VOICE_CONTROL_ACTION") || (stringExtra = intent.getStringExtra("android.intent.extras.VOICE_CONTROL_ACTION")) == null) ? "NONE" : stringExtra;
    }

    public static boolean j(Intent intent) {
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        return "android.media.action.IMAGE_CAPTURE".equals(action) || "android.media.action.IMAGE_CAPTURE_SECURE".equals(action) || "com.android.camera.action.IDPHOTO".equals(action) || "android.provider.action.MOTION_PHOTO_CAPTURE".equals(action) || "android.provider.action.MOTION_PHOTO_CAPTURE_SECURE".equals(action);
    }

    public static boolean k(Intent intent) {
        return l(intent == null ? null : intent.getStringExtra("com.android.systemui.camera_launch_source"));
    }

    public static boolean l(String str) {
        LogC.v("CameraIntentManager", N2.g("camera_launch_source = ", str), new Object[0]);
        return "miwatch".equalsIgnoreCase(str);
    }

    public static boolean m(Intent intent) {
        String stringExtra = intent == null ? null : intent.getStringExtra("com.android.systemui.camera_launch_source");
        LogC.v("CameraIntentManager", N2.g("camera_launch_source = ", stringExtra), new Object[0]);
        return "polaroid".equalsIgnoreCase(stringExtra);
    }

    public static boolean n(Intent intent) {
        if (intent == null) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.w();
        c3593b.v();
        return r(intent) || s(intent);
    }

    public static boolean p(Intent intent) {
        return intent != null && intent.getBooleanExtra("quick_video_handle_key", false);
    }

    public static boolean r(Intent intent) {
        boolean z4 = intent != null && (intent.getBooleanExtra("StartActivityWhenLocked", false) || intent.getBooleanExtra("from_keyguard_shortcut", false) || "android.media.action.STILL_IMAGE_CAMERA_SECURE".equals(intent.getAction()) || p(intent));
        Log.d("CameraIntentManager", O.b("start activity when locked: ", z4), new Object[0]);
        return z4;
    }

    public static boolean s(Intent intent) {
        if (intent == null) {
            return false;
        }
        return TextUtils.equals(intent.getStringExtra("com.android.systemui.camera_launch_source"), "launch_camera_and_take_photo");
    }

    public static boolean t(Intent intent) {
        if (intent == null) {
            return false;
        }
        return "android.media.action.VIDEO_CAPTURE".equals(intent.getAction());
    }

    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public static boolean u(Intent intent) {
        return "com.xiaomi.camera.action.VIDEO_CAST".equals(intent == null ? null : intent.getAction());
    }

    @JacocoForceIgnore
    public static Uri v(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER");
            if (uri != null) {
                return uri;
            }
            String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
            if (stringExtra != null) {
                return Uri.parse(stringExtra);
            }
        } catch (BadParcelableException unused) {
            Log.w("CameraIntentManager", "Cannot read referrer from intent; intent extras contain unknown custom Parcelable objects", new Object[0]);
        }
        return null;
    }

    public static void w(Intent intent, boolean z4) {
        intent.putExtra("StartActivityWhenLocked", z4);
    }

    public final boolean a(FragmentActivity fragmentActivity) {
        boolean z4;
        Uri uri;
        PackageManager packageManager = Global.getApplication().getPackageManager();
        Bundle extras = fragmentActivity.getIntent().getExtras();
        if (extras == null || (uri = (Uri) extras.getParcelable("output")) == null) {
            Intent intent = this.f10117a;
            if ("android.intent.action.MAIN".equals(intent == null ? "" : intent.getAction()) && this.f10117a.hasCategory("android.intent.category.LAUNCHER")) {
                z4 = (j(this.f10117a) || t(this.f10117a)) ? false : true;
                Log.d("CameraIntentManager", O.b("canUseLocationPermission from launcher !isImageCaptureIntent&&!isVideoCaptureIntent is ", z4), new Object[0]);
                return z4;
            }
            String callingPackage = fragmentActivity.getCallingPackage();
            if (TextUtils.isEmpty(callingPackage)) {
                z4 = (j(this.f10117a) || t(this.f10117a)) ? false : true;
                Log.d("CameraIntentManager", O.b("canUseLocationPermission !isImageCaptureIntent&&!isVideoCaptureIntent is ", z4), new Object[0]);
                return z4;
            }
            int iCheckPermission = packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", callingPackage);
            Log.d("CameraIntentManager", "canUseLocationPermission callingPackage is " + callingPackage + ",checkPermission is " + iCheckPermission, new Object[0]);
            return iCheckPermission == 0;
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            Log.d("CameraIntentManager", "canUseLocationPermission from saveUri = " + uri + ",checkPermission is false,authority is null", new Object[0]);
            return false;
        }
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(authority, 0);
        if (providerInfoResolveContentProvider == null) {
            Log.d("CameraIntentManager", "canUseLocationPermission from saveUri = " + uri + ",checkPermission is false", new Object[0]);
            return false;
        }
        z4 = packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", providerInfoResolveContentProvider.packageName) == 0;
        Log.d("CameraIntentManager", "canUseLocationPermission from saveUri = " + uri + ",checkPermission is " + z4 + ",callingPackage is " + providerInfoResolveContentProvider.packageName, new Object[0]);
        return z4;
    }

    public final void b() {
        Intent intent;
        if (!q() || (intent = this.f10117a) == null) {
            return;
        }
        intent.removeExtra("from_keyguard_shortcut");
        this.f10117a.putExtra("StartActivityWhenLocked", true);
        Log.d("CameraIntentManager", "changeKeyguardShortCutToLock", new Object[0]);
    }

    public final boolean c() {
        if (this.f10118c == null) {
            String strD = d();
            Log.d("CameraIntentManager", N2.g("The caller:", strD), new Object[0]);
            if (strD != null) {
                switch (strD) {
                    case "com.google.android.googlequicksearchbox":
                    case "com.mi.android.globallauncher":
                    case "com.amazon.dee.app":
                    case "com.android.camera":
                    case "com.xiaomi.shop":
                    case "com.xiaomi.voiceassistant":
                    case "com.miui.voiceassist":
                    case "com.miui.home":
                        this.f10118c = Boolean.TRUE;
                        break;
                    default:
                        Log.e("CameraIntentManager", "checkCallerLegality: Unknown caller: ".concat(strD), new Object[0]);
                        this.f10118c = Boolean.FALSE;
                        break;
                }
            } else {
                this.f10118c = Boolean.FALSE;
            }
        }
        return this.f10118c.booleanValue();
    }

    public final String d() {
        if (this.b == null) {
            this.b = v(this.f10117a);
        }
        Uri uri = this.b;
        if (uri == null) {
            return null;
        }
        return uri.getHost();
    }

    @JacocoForceIgnore
    public final String e() {
        Intent intent = this.f10117a;
        if (intent == null) {
            return "UNSPECIFIED";
        }
        if (intent.hasExtra("android.intent.extra.CAMERA_MODE") || this.f10117a.hasExtra("com.google.assistant.extra.CAMERA_MODE")) {
            String stringExtra = this.f10117a.getStringExtra("com.google.assistant.extra.CAMERA_MODE");
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = this.f10117a.getStringExtra("android.intent.extra.CAMERA_MODE");
            }
            return !TextUtils.isEmpty(stringExtra) ? stringExtra : "UNSPECIFIED";
        }
        if ("android.media.action.VIDEO_CAMERA".equals(this.f10117a.getAction()) || this.f10117a.getBooleanExtra("com.google.assistant.extra.OPEN_IN_VIDEO_MODE", false)) {
            return "VIDEO";
        }
        if (!"android.media.action.STILL_IMAGE_CAMERA".equals(this.f10117a.getAction()) && !"android.media.action.STILL_IMAGE_CAMERA_SECURE".equals(this.f10117a.getAction())) {
            return "UNSPECIFIED";
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.W();
        return "CAPTURE";
    }

    public final boolean h() {
        return j(this.f10117a) || t(this.f10117a);
    }

    public final boolean i() {
        Intent intent = this.f10117a;
        if (intent == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra("com.android.systemui.camera_launch_source");
        StringBuilder sbI = N.i("camera_launch_source = ", stringExtra, "  ");
        sbI.append(this.f10117a.getFlags());
        Log.d("CameraIntentManager", sbI.toString(), new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.w();
        return TextUtils.equals(stringExtra, "power_double_tap") || TextUtils.equals(stringExtra, "double_click_volume_down") || TextUtils.equals(stringExtra, "stabilizer") || TextUtils.equals(stringExtra, "miwatch");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o() {
        boolean z4;
        ComponentName component;
        Intent intent = this.f10117a;
        if (intent == null) {
            return false;
        }
        String action = intent.getAction();
        if (action == null) {
            action = "<unknown>";
        }
        switch (action) {
            case "android.media.action.VOICE_COMMAND":
            case "android.intent.action.MAIN":
                z4 = true;
                break;
            case "android.media.action.STILL_IMAGE_CAMERA":
            case "android.media.action.STILL_IMAGE_CAMERA_SECURE":
                if ("com.google.android.googlequicksearchbox".equals(d())) {
                    Set<String> categories = this.f10117a.getCategories();
                    if (categories != null && categories.contains("android.intent.category.VOICE")) {
                        Intent intent2 = this.f10117a;
                        if ((intent2 != null && C0560f3.a.f301a.f300a == intent2.getIntExtra("com.android.camera.ASSISTANT_HASH", -1)) ? this.f10117a.getBooleanExtra("com.android.camera.FROM_VOICE_ROOT", false) : false) {
                            Log.d("CameraIntentManager", "isOpenOnly: from voice root, not open only", new Object[0]);
                        }
                        z4 = false;
                    } else {
                        Intent intent3 = this.f10117a;
                        if (intent3 != null && intent3.getBooleanExtra("NoUiQuery", false)) {
                            Log.d("CameraIntentManager", "isOpenOnly: not from voice root, just open", new Object[0]);
                        }
                        z4 = false;
                    }
                    break;
                } else {
                    Log.d("CameraIntentManager", "isOpenOnly: not from google assistant, open only", new Object[0]);
                }
                z4 = true;
                break;
            default:
                z4 = false;
                break;
        }
        if (p(this.f10117a)) {
            return false;
        }
        if ("com.google.android.googlequicksearchbox".equals(d()) || (TextUtils.equals("android.media.action.VOICE_COMMAND", action) && (component = this.f10117a.getComponent()) != null && TextUtils.equals("com.android.camera.VoiceCamera", component.getClassName()))) {
            return this.f10117a.hasExtra("com.google.assistant.extra.CAMERA_OPEN_ONLY") ? this.f10117a.getBooleanExtra("com.google.assistant.extra.CAMERA_OPEN_ONLY", z4) : this.f10117a.getBooleanExtra("android.intent.extra.CAMERA_OPEN_ONLY", z4);
        }
        return true;
    }

    public final boolean q() {
        Intent intent = this.f10117a;
        boolean z4 = intent != null && intent.getBooleanExtra("from_keyguard_shortcut", false);
        Log.d("CameraIntentManager", O.b("isStartActivityWhenKeyguardShortCut: ", z4), new Object[0]);
        return z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(@NonNull Intent intent) {
        boolean z4;
        this.f10117a = intent;
        this.b = v(intent);
        if (!android.util.Log.isLoggable("DUMP_CAMERA_INTENT", 3)) {
            Log.v("CameraIntentManager", "dumpIntent is not enable on this device.");
            return;
        }
        if (intent == null) {
            Log.v("CameraIntentManager", "intent is null.");
            return;
        }
        Log.v("CameraIntentManager", "=================================================================");
        Log.v("CameraIntentManager", "Intent[@" + Integer.toHexString(intent.hashCode()) + "] content:");
        StringBuilder sb2 = new StringBuilder("Action   : ");
        sb2.append(intent.getAction());
        Log.v("CameraIntentManager", sb2.toString());
        Log.v("CameraIntentManager", "Category : " + intent.getCategories());
        Log.v("CameraIntentManager", "Data     : " + intent.getDataString());
        ComponentName component = intent.getComponent();
        if (component != null) {
            Log.v("CameraIntentManager", "Component: " + component.getPackageName() + "/" + component.getClassName());
        } else {
            Log.v("CameraIntentManager", "Component: null");
        }
        Bundle extras = intent.getExtras();
        StringBuilder sb3 = new StringBuilder("HasExtras: ");
        if (extras != null) {
            z4 = true;
            try {
                if (extras.isEmpty()) {
                    z4 = false;
                }
            } catch (BadParcelableException e) {
                Log.w("IntentLogger", "Extra contains unknown class instance: ", e);
            }
        }
        sb3.append(z4);
        Log.v("CameraIntentManager", sb3.toString());
        a.a(extras);
        Log.v("CameraIntentManager", "=================================================================");
    }
}
