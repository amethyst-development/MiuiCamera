package com.hannto.avocado.lib;

import A.C0644w3;
import A.N2;
import Ch.j;
import I.b;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import com.google.gson.Gson;
import com.hannto.avocado.lib.wlan.PrintJobBean;
import com.hannto.avocado.lib.wlan.PrintJobEvent;
import com.hannto.laser.HanntoError;
import com.xiaomi.onetrack.api.al;
import f.C2287b;
import f.c;
import f.d;
import f.f;
import f.g;
import f.h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import l7.C2894a;
import org.apache.poi.openxml4j.opc.ContentTypes;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AvocadoManager {
    public static final int AVOCADO_PRODUCT_ID_INT_N8 = 16402;
    public static final int AVOCADO_PRODUCT_ID_INT_O8 = 12307;
    public static final int AVOCADO_VENDOR_ID_INT = 12332;
    public static final String DEVICE_MODEL_N8 = "Xiaomi 2405CPX3DC";
    public static final String DEVICE_MODEL_O8 = "Xiaomi 2505APX7BC";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AvocadoManager f18049c = new AvocadoManager();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f18050a = new Handler(Looper.getMainLooper());
    public int b = 0;

    public class a implements RequestListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SendFileListener f18051a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: com.hannto.avocado.lib.AvocadoManager$a$a, reason: collision with other inner class name */
        public class RunnableC0259a implements Runnable {
            public RunnableC0259a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                AvocadoManager avocadoManager = AvocadoManager.this;
                AvocadoManager.a(avocadoManager, aVar.b, avocadoManager.b, aVar.f18051a);
            }
        }

        public a(SendFileListener sendFileListener, String str) {
            this.f18051a = sendFileListener;
            this.b = str;
        }

        @Override // com.hannto.avocado.lib.RequestListener
        public final void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
            AvocadoManager avocadoManager = AvocadoManager.this;
            this.f18051a.onCreated(z4, jSONObject, hanntoError);
            if (z4) {
                try {
                    avocadoManager.b = jSONObject.getJSONObject(al.f19774N).getInt("job_id");
                    avocadoManager.f18050a.postDelayed(new RunnableC0259a(), 50L);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void a(AvocadoManager avocadoManager, String str, int i10, SendFileListener sendFileListener) {
        avocadoManager.getClass();
        b bVar = new b(sendFileListener);
        g.a().getClass();
        Pe.a aVar = new Pe.a();
        aVar.f7934a = bVar;
        g.f21746a.a(new C2287b(str, i10, bVar, aVar, new f(bVar)));
    }

    public static AvocadoManager getInstance() {
        return f18049c;
    }

    public final void b(boolean z4, String str, int i10, SendFileListener sendFileListener) {
        a aVar = new a(sendFileListener, str);
        N8.b.b(N2.g("path = ", str), new Object[0]);
        PrintJobBean printJobBean = new PrintJobBean();
        printJobBean.setFile_size(h.a(str).length);
        printJobBean.setCopies(i10);
        printJobBean.setChannel(528);
        printJobBean.setFile_type((TextUtils.isEmpty(str) || !(str.endsWith(ContentTypes.EXTENSION_PNG) || str.endsWith("PNG"))) ? 11 : 12);
        if (z4) {
            printJobBean.setJob_type(100);
        } else {
            printJobBean.setJob_type(0);
        }
        PrintJobEvent printJobEvent = new PrintJobEvent();
        printJobEvent.setMethod("print_job");
        printJobEvent.setId(Ag.a.d());
        printJobEvent.setParams(printJobBean);
        String json = new Gson().toJson(printJobEvent);
        N8.b.b(json, new Object[0]);
        j.a(json.getBytes(), printJobEvent.getId(), aVar);
    }

    public void cancelJob(int i10, RequestListener requestListener) {
        ArrayList arrayList = new ArrayList();
        if (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
        }
        PrintJobEvent printJobEvent = new PrintJobEvent();
        printJobEvent.setMethod("cancel_job");
        printJobEvent.setParams(arrayList);
        printJobEvent.setId(Ag.a.d());
        j.a(new Gson().toJson(printJobEvent).getBytes(), printJobEvent.getId(), requestListener);
    }

    @RequiresApi(api = 21)
    public void connectUsbDevice(Context context, int i10, ConnectUsbDeviceCallback connectUsbDeviceCallback) {
        Intent intent;
        int i11;
        if (16402 == i10 || 12307 == i10) {
            d dVar = d.f21740g;
            UsbManager usbManager = (UsbManager) context.getSystemService("usb");
            dVar.f21741a = usbManager;
            HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
            if (deviceList.size() == 0) {
                connectUsbDeviceCallback.onConnect(false, "device not found");
                return;
            }
            for (UsbDevice usbDevice : deviceList.values()) {
                N8.b.b("getProductId==>" + usbDevice.getProductId() + "===getVendorId==>" + usbDevice.getVendorId(), new Object[0]);
                if (usbDevice.getProductId() == i10 && usbDevice.getVendorId() == 12332) {
                    dVar.b = usbDevice;
                    if (dVar.f21741a.hasPermission(usbDevice)) {
                        dVar.a(dVar.b, connectUsbDeviceCallback);
                    } else {
                        UsbDevice usbDevice2 = dVar.b;
                        UsbManager usbManager2 = dVar.f21741a;
                        dVar.f21743f = new c(usbDevice2, connectUsbDeviceCallback);
                        IntentFilter intentFilter = new IntentFilter("com.android.usb.USB_PERMISSION");
                        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
                        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
                        int i12 = Build.VERSION.SDK_INT;
                        if (i12 >= 34) {
                            context.registerReceiver(dVar.f21743f, intentFilter, 2);
                        } else {
                            context.registerReceiver(dVar.f21743f, intentFilter);
                        }
                        if (i12 >= 31) {
                            intent = new Intent("com.android.usb.USB_PERMISSION");
                            i11 = 201326592;
                        } else {
                            intent = new Intent("com.android.usb.USB_PERMISSION");
                            i11 = 1073741824;
                        }
                        usbManager2.requestPermission(usbDevice2, PendingIntent.getBroadcast(context, 0, intent, i11));
                    }
                } else {
                    N8.b.b("connect==>", new Object[0]);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void createJob(String str, int i10, int i11, int i12, String str2, String str3, String str4, SendFileListener sendFileListener) {
        C2894a c2894a = new C2894a(this, sendFileListener, str);
        N8.b.b(N2.g("path = ", str), new Object[0]);
        PrintJobBean printJobBean = new PrintJobBean();
        printJobBean.setFile_size(h.a(str).length);
        printJobBean.setCopies(i10);
        printJobBean.setChannel(i11);
        printJobBean.setAccount(str2);
        printJobBean.setFile_name(str.substring(str.lastIndexOf(File.separator) + 1));
        printJobBean.setSend_time((int) (System.currentTimeMillis() / 1000));
        printJobBean.setOs(str3);
        printJobBean.setPlugin_ver(str4);
        printJobBean.setFile_type((TextUtils.isEmpty(str) || !(str.endsWith(ContentTypes.EXTENSION_PNG) || str.endsWith("PNG"))) ? 11 : 12);
        printJobBean.setJob_type(i12);
        PrintJobEvent printJobEvent = new PrintJobEvent();
        printJobEvent.setMethod("print_job");
        printJobEvent.setId(Ag.a.d());
        printJobEvent.setParams(printJobBean);
        String json = new Gson().toJson(printJobEvent);
        N8.b.b(json, new Object[0]);
        j.a(json.getBytes(), printJobEvent.getId(), c2894a);
    }

    public void getDeviceInfo(RequestListener requestListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("device_info");
        PrintJobEvent printJobEvent = new PrintJobEvent();
        printJobEvent.setMethod("get_prop");
        printJobEvent.setId(Ag.a.d());
        printJobEvent.setParams(arrayList);
        j.a(new Gson().toJson(printJobEvent).getBytes(), printJobEvent.getId(), requestListener);
    }

    public void getDeviceStatus(RequestListener requestListener) {
        Hg.g.b("device_status", requestListener);
    }

    public void getJobInfo(int i10, RequestListener requestListener) {
        N8.b.b(C0644w3.i("getJobInfo() jobId = ", i10), new Object[0]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i10));
        PrintJobEvent printJobEvent = new PrintJobEvent();
        printJobEvent.setMethod("job_info");
        printJobEvent.setId(Ag.a.d());
        printJobEvent.setParams(arrayList);
        String json = new Gson().toJson(printJobEvent);
        N8.b.b(json, new Object[0]);
        j.a(json.getBytes(), printJobEvent.getId(), requestListener);
    }

    public void getJobInfos(ArrayList<Integer> arrayList, RequestListener requestListener) {
        N8.b.b("getJobInfos() jobs = " + arrayList, new Object[0]);
        PrintJobEvent printJobEvent = new PrintJobEvent();
        printJobEvent.setMethod("job_info");
        printJobEvent.setId(Ag.a.d());
        printJobEvent.setParams(arrayList);
        String json = new Gson().toJson(printJobEvent);
        N8.b.b(json, new Object[0]);
        j.a(json.getBytes(), printJobEvent.getId(), requestListener);
    }

    public void getMixedStatus(RequestListener requestListener) {
        Hg.g.b("mixed_status", requestListener);
    }

    public UsbDevice getPrintDevice(Context context, int i10) {
        if (16402 != i10 && 12307 != i10) {
            return null;
        }
        d dVar = d.f21740g;
        UsbManager usbManager = (UsbManager) context.getSystemService("usb");
        dVar.f21741a = usbManager;
        HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
        if (deviceList.size() == 0) {
            throw new NullPointerException("not found Printer Device");
        }
        for (UsbDevice usbDevice : deviceList.values()) {
            N8.b.b("getProductId==>" + usbDevice.getProductId() + "===getVendorId==>" + usbDevice.getVendorId(), new Object[0]);
            if (usbDevice.getProductId() == i10 && usbDevice.getVendorId() == 12332) {
                return usbDevice;
            }
        }
        throw new NullPointerException("not found Printer Device");
    }

    public int getVersionCode() {
        return 14;
    }

    public void resume(RequestListener requestListener) {
        ArrayList arrayList = new ArrayList();
        PrintJobEvent printJobEvent = new PrintJobEvent();
        printJobEvent.setMethod("resume_printer");
        printJobEvent.setParams(arrayList);
        printJobEvent.setId(Ag.a.d());
        j.a(new Gson().toJson(printJobEvent).getBytes(), printJobEvent.getId(), requestListener);
    }

    public void updateFw(String str, SendFileListener sendFileListener) {
        b(true, str, 1, sendFileListener);
    }

    public void createJob(String str, int i10, SendFileListener sendFileListener) {
        b(false, str, i10, sendFileListener);
    }
}
