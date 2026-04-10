package f;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import androidx.annotation.RequiresApi;
import com.hannto.avocado.lib.ConnectUsbDeviceCallback;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f21740g = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UsbManager f21741a;
    public UsbDevice b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public UsbDeviceConnection f21742c;
    public UsbEndpoint d;
    public UsbEndpoint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f21743f;

    @RequiresApi(api = 21)
    public final boolean a(UsbDevice usbDevice, ConnectUsbDeviceCallback connectUsbDeviceCallback) {
        if (usbDevice != null) {
            for (int i10 = 0; i10 < usbDevice.getInterfaceCount(); i10++) {
                UsbInterface usbInterface = usbDevice.getInterface(i10);
                if (usbInterface.getName().equals("HanntoUSB") && usbInterface.getInterfaceClass() == 7 && usbInterface.getInterfaceSubclass() == 1 && usbInterface.getInterfaceProtocol() == 2) {
                    UsbDeviceConnection usbDeviceConnectionOpenDevice = this.f21741a.openDevice(usbDevice);
                    this.f21742c = usbDeviceConnectionOpenDevice;
                    if (usbDeviceConnectionOpenDevice == null) {
                        N8.b.b("mUsbDeviceConnection can’t be null", new Object[0]);
                        connectUsbDeviceCallback.onConnect(false, "UsbDeviceConnection can’t be null");
                        return false;
                    }
                    if (usbDeviceConnectionOpenDevice.claimInterface(usbInterface, true)) {
                        N8.b.b("连接成功", new Object[0]);
                        connectUsbDeviceCallback.onConnect(true, "usb device connected");
                        int endpointCount = usbInterface.getEndpointCount();
                        for (int i11 = 0; i11 < endpointCount; i11++) {
                            UsbEndpoint endpoint = usbInterface.getEndpoint(i11);
                            if (endpoint.getType() == 2) {
                                if (128 == endpoint.getDirection()) {
                                    this.d = endpoint;
                                    N8.b.b("获取到了读数据", new Object[0]);
                                } else {
                                    this.e = endpoint;
                                    N8.b.b("获取到了写数据", new Object[0]);
                                }
                            }
                        }
                        return true;
                    }
                    this.f21742c.close();
                    N8.b.b("连接失败", new Object[0]);
                    connectUsbDeviceCallback.onConnect(false, "usb device connect fail");
                }
            }
        } else {
            N8.b.b("mUsbDevice can’t be null", new Object[0]);
            connectUsbDeviceCallback.onConnect(false, "usb device can’t be null");
        }
        return false;
    }

    public final byte[] b(byte[] bArr) {
        UsbDeviceConnection usbDeviceConnection = this.f21742c;
        if (usbDeviceConnection == null) {
            N8.b.b("mUsbDeviceConnection can't be null", new Object[0]);
            return null;
        }
        UsbEndpoint usbEndpoint = this.e;
        if (usbEndpoint == null) {
            N8.b.b("mUsbEndpoint_out can't be null", new Object[0]);
            return null;
        }
        if (this.d == null) {
            N8.b.b("mUsbEndpoint_in can't be null", new Object[0]);
            return null;
        }
        if (usbDeviceConnection.bulkTransfer(usbEndpoint, bArr, bArr.length, 1000) < 0) {
            N8.b.b("failure to write", new Object[0]);
        } else {
            N8.b.b("success to write", new Object[0]);
        }
        int maxPacketSize = this.d.getMaxPacketSize();
        byte[] bArr2 = new byte[maxPacketSize];
        int iBulkTransfer = this.f21742c.bulkTransfer(this.d, bArr2, maxPacketSize, 1000);
        if (iBulkTransfer < 0) {
            N8.b.b("failure to read", new Object[0]);
            return null;
        }
        byte[] bArr3 = new byte[iBulkTransfer];
        System.arraycopy(bArr2, 0, bArr3, 0, iBulkTransfer);
        N8.b.b("result data=>".concat(new String(bArr3)), new Object[0]);
        return bArr3;
    }
}
