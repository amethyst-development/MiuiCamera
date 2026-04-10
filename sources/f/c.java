package f;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import androidx.annotation.RequiresApi;
import com.hannto.avocado.lib.ConnectUsbDeviceCallback;

/* JADX INFO: loaded from: classes.dex */
public final class c extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UsbDevice f21739a;
    public final /* synthetic */ ConnectUsbDeviceCallback b;

    public c(UsbDevice usbDevice, ConnectUsbDeviceCallback connectUsbDeviceCallback) {
        this.f21739a = usbDevice;
        this.b = connectUsbDeviceCallback;
    }

    @Override // android.content.BroadcastReceiver
    @RequiresApi(api = 21)
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("com.android.usb.USB_PERMISSION".equals(action)) {
            synchronized (this) {
                d.f21740g.a(this.f21739a, this.b);
            }
        } else if (!"android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(action) && "android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
            this.b.onConnect(false, "the usbDevice disconnect");
            UsbDeviceConnection usbDeviceConnection = d.f21740g.f21742c;
            if (usbDeviceConnection != null) {
                usbDeviceConnection.close();
            }
        }
    }
}
