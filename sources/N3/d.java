package N3;

import A.C0594m2;
import A.N2;
import A.R3;
import A.W;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f5600a;
    public static final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f5601c;
    public static final ArrayList d;
    public static final ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f5602f;

    static {
        ArrayList arrayList = new ArrayList();
        f5600a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        f5601c = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        d = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        e = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        f5602f = arrayList7;
        arrayList.add("android.permission.CAMERA");
        arrayList2.add("android.permission.ACCESS_FINE_LOCATION");
        arrayList2.add("android.permission.ACCESS_COARSE_LOCATION");
        arrayList3.add("android.permission.BLUETOOTH_CONNECT");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            arrayList6.add("android.permission.READ_MEDIA_AUDIO");
            arrayList5.add("android.permission.READ_MEDIA_IMAGES");
            arrayList5.add("android.permission.READ_MEDIA_VIDEO");
            arrayList4.add("android.permission.READ_MEDIA_AUDIO");
            arrayList4.add("android.permission.READ_MEDIA_IMAGES");
            arrayList4.add("android.permission.READ_MEDIA_VIDEO");
        } else {
            arrayList4.add("android.permission.READ_EXTERNAL_STORAGE");
            arrayList4.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        arrayList7.add("android.permission.CAMERA");
        if (i10 >= 33) {
            arrayList7.addAll(arrayList5);
            arrayList7.addAll(arrayList6);
        } else {
            arrayList7.addAll(arrayList4);
        }
        arrayList7.add("android.permission.RECORD_AUDIO");
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public static boolean a() {
        if (!f(f5601c).isEmpty()) {
            return false;
        }
        Log.i("PermissionManager", "checkBluetoothPermissions(), all on", new Object[0]);
        return true;
    }

    public static boolean b() {
        return !R3.a() && f(f5602f).isEmpty();
    }

    public static boolean c() {
        String str;
        ArrayList arrayList = b;
        ArrayList arrayListF = f(arrayList);
        int size = arrayListF.size();
        if (size == arrayList.size()) {
            Log.i("PermissionManager", "checkCameraLocationPermissions(), all off", new Object[0]);
            return false;
        }
        if (size == 0) {
            str = "checkCameraLocationPermissions(), all on";
        } else {
            str = "checkCameraLocationPermissions(), " + Arrays.toString(arrayListF.toArray());
        }
        Log.i("PermissionManager", str, new Object[0]);
        return true;
    }

    public static boolean d() {
        if (!f(d).isEmpty()) {
            return false;
        }
        Log.i("PermissionManager", "checkStoragePermissions on", new Object[0]);
        return true;
    }

    public static ArrayList e(ArrayList arrayList) {
        String str;
        Resources resources;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            str = (String) it.next();
            arrayList2.add(str);
            resources = Global.getApplication().getResources();
            str.getClass();
            switch (str) {
                case "android.permission.ACCESS_FINE_LOCATION":
                case "android.permission.ACCESS_COARSE_LOCATION":
                    ArrayList arrayList3 = b;
                    if (arrayList3.isEmpty() || !str.equals(arrayList3.get(arrayList3.size() - 1))) {
                        break;
                    } else {
                        arrayList2.add(resources.getString(u9.d.location_permission_des));
                        if (!p()) {
                            arrayList2.add("");
                        } else {
                            arrayList2.add(" ");
                        }
                        break;
                    }
                    break;
                case "android.permission.BLUETOOTH_CONNECT":
                    ArrayList arrayList4 = f5601c;
                    if (arrayList4.isEmpty() || !str.equals(arrayList4.get(arrayList4.size() - 1))) {
                        break;
                    } else {
                        arrayList2.add(resources.getString(u9.d.bluetooth_headset_permission_des));
                        if (!p()) {
                            arrayList2.add("");
                        } else {
                            arrayList2.add(" ");
                        }
                        break;
                    }
                    break;
                case "android.permission.READ_EXTERNAL_STORAGE":
                case "android.permission.WRITE_EXTERNAL_STORAGE":
                    ArrayList arrayList5 = d;
                    if (arrayList5.isEmpty() || !str.equals(arrayList5.get(arrayList5.size() - 1))) {
                        break;
                    } else {
                        arrayList2.add(resources.getString(u9.d.camera_newcta_storage_message_1));
                        if (!p()) {
                            arrayList2.add("");
                        } else {
                            arrayList2.add(" ");
                        }
                        break;
                    }
                    break;
                case "android.permission.READ_MEDIA_IMAGES":
                case "android.permission.READ_MEDIA_VIDEO":
                    ArrayList arrayList6 = e;
                    if (arrayList6.isEmpty() || !str.equals(arrayList6.get(arrayList6.size() - 1))) {
                        break;
                    } else {
                        arrayList2.add(resources.getString(u9.d.camera_newcta_storage_message_vdieo_image));
                        if (!p()) {
                            arrayList2.add("");
                        } else {
                            arrayList2.add(" ");
                        }
                        break;
                    }
                    break;
                case "android.permission.CAMERA":
                    arrayList2.add(resources.getString(u9.d.lunch_camera_permission_des));
                    break;
                case "android.permission.READ_MEDIA_AUDIO":
                    arrayList2.add(resources.getString(u9.d.camera_newcta_storage_message_audio));
                    break;
                case "android.permission.RECORD_AUDIO":
                    arrayList2.add(resources.getString(u9.d.lunch_audio_permission_des));
                    break;
            }
        }
        return arrayList2;
    }

    public static ArrayList f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (ContextCompat.checkSelfPermission(Global.getApplication(), str) != 0) {
                    Log.i("PermissionManager", N2.g("getNeedCheckPermissionList() permission =", str), new Object[0]);
                    arrayList2.add(str);
                }
            }
        }
        Log.i("PermissionManager", C0594m2.i(arrayList2, new StringBuilder("getNeedCheckPermissionList() listSize =")), new Object[0]);
        return arrayList2;
    }

    @JacocoForceIgnore
    public static int g(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("permissionName", str);
            Bundle bundleCall = Global.getApplication().getContentResolver().call(Uri.parse("content://com.lbe.security.miui.autostartmgr"), "getPermissionState", (String) null, bundle);
            if (bundleCall != null) {
                return bundleCall.getInt("flag");
            }
            return 1;
        } catch (Exception e2) {
            Log.e("PermissionManager", W.d(e2, "getPermissionStatus fail cause "), new Object[0]);
            return 1;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public static boolean h(String[] strArr, int[] iArr) {
        HashMap map = new HashMap();
        map.put("android.permission.BLUETOOTH_CONNECT", 0);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            map.put(strArr[i10], Integer.valueOf(iArr[i10]));
        }
        return ((Integer) map.get("android.permission.BLUETOOTH_CONNECT")).intValue() == 0;
    }

    public static boolean i(String[] strArr, int[] iArr) {
        HashMap map = new HashMap();
        map.put("android.permission.ACCESS_COARSE_LOCATION", 0);
        map.put("android.permission.ACCESS_FINE_LOCATION", 0);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            map.put(strArr[i10], Integer.valueOf(iArr[i10]));
        }
        return ((Integer) map.get("android.permission.ACCESS_COARSE_LOCATION")).intValue() == 0 || ((Integer) map.get("android.permission.ACCESS_FINE_LOCATION")).intValue() == 0;
    }

    @JacocoForceIgnore
    public static boolean j(String[] strArr) {
        if (strArr != null && strArr.length >= 1) {
            for (String str : strArr) {
                if (f5600a.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    @JacocoForceIgnore
    public static boolean k() {
        try {
            return Global.getApplication().getPackageManager().getApplicationInfo("com.lbe.security.miui", 128).metaData.getBoolean("miui.supportGetPermissionState", false);
        } catch (Exception unused) {
            Log.d("PermissionManager", "isSupportPermissionStatus false", new Object[0]);
            return false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: N3.a */
    /* JADX WARN: Multi-variable type inference failed */
    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public static void l(a aVar, c cVar) {
        ArrayList arrayListF = f(f5601c);
        if (arrayListF.isEmpty()) {
            Log.i("PermissionManager", "requestCameraLocationPermissions(), all on", new Object[0]);
            return;
        }
        if (k()) {
            for (int i10 = 0; i10 < arrayListF.size(); i10++) {
                if (g((String) arrayListF.get(i10)) == -1) {
                    if (cVar != null) {
                        cVar.T("pref_earphone_key");
                        return;
                    }
                    return;
                }
            }
        }
        Log.i("PermissionManager", "requestBluetoothPermissionsByFragment(), user check", new Object[0]);
        ArrayList arrayListE = e(arrayListF);
        ((Activity) aVar).requestPermissions((String[]) arrayListE.toArray(new String[arrayListE.size()]), 103);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: N3.a */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean m(a aVar, c cVar) {
        ArrayList arrayList = b;
        ArrayList arrayListF = f(arrayList);
        if (arrayListF.isEmpty()) {
            Log.i("PermissionManager", "requestCameraLocationPermissions(), all on", new Object[0]);
            return true;
        }
        if (k()) {
            for (int i10 = 0; i10 < arrayListF.size(); i10++) {
                if (g((String) arrayListF.get(i10)) == -1) {
                    if (arrayList.size() != arrayListF.size()) {
                        Log.d("PermissionManager", "requestCameraLocationPermissions(), partial on, check list: " + arrayListF, new Object[0]);
                        return true;
                    }
                    if (cVar != null) {
                        cVar.T("pref_camera_recordlocation_key");
                    } else {
                        Log.w("PermissionManager", "requestCameraLocationPermissions(), all denied, but listener is null.", new Object[0]);
                    }
                }
            }
            Log.i("PermissionManager", "requestCameraLocationPermissions(), user check", new Object[0]);
            ArrayList arrayListE = e(arrayListF);
            ((Activity) aVar).requestPermissions((String[]) arrayListE.toArray(new String[arrayListE.size()]), 101);
        } else {
            Log.i("PermissionManager", "requestCameraLocationPermissions(), user check", new Object[0]);
            ArrayList arrayListE2 = e(arrayListF);
            ((Activity) aVar).requestPermissions((String[]) arrayListE2.toArray(new String[arrayListE2.size()]), 101);
        }
        return false;
    }

    public static void n(Activity activity, int i10) {
        ArrayList arrayListF;
        switch (i10) {
            case 101:
                arrayListF = f(b);
                break;
            case 102:
                arrayListF = f(f5602f);
                break;
            case 103:
                arrayListF = f(f5601c);
                break;
            default:
                arrayListF = null;
                break;
        }
        if (arrayListF != null) {
            ArrayList arrayListE = e(arrayListF);
            if (!arrayListE.isEmpty()) {
                Log.i("PermissionManager", "requestCameraPermissions(), user check", new Object[0]);
                activity.requestPermissions((String[]) arrayListE.toArray(new String[arrayListE.size()]), i10);
                return;
            }
        }
        Log.i("PermissionManager", "requestCameraPermissions(), all on", new Object[0]);
    }

    @JacocoForceIgnore
    public static boolean o(FragmentActivity fragmentActivity, int i10) {
        ArrayList arrayList;
        switch (i10) {
            case 101:
                arrayList = b;
                break;
            case 102:
                arrayList = f5602f;
                break;
            case 103:
                arrayList = f5601c;
                break;
            default:
                arrayList = null;
                break;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(fragmentActivity, (String) arrayList.get(i11))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean p() {
        try {
            Bundle bundle = Global.getApplication().getPackageManager().getPackageInfo("com.lbe.security.miui", 128).applicationInfo.metaData;
            if (bundle != null) {
                return bundle.getBoolean("miui.supportPermDescSpace", false);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("PermissionManager", "supportPermDescSpace: " + e2.getMessage(), new Object[0]);
        }
        return false;
    }
}
