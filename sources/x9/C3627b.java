package x9;

import P5.Z0;
import We.h;
import Xb.k;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.os.Handler;
import java.util.ArrayList;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: x9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3627b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraDevice f30011a;
    public boolean b;

    public C3627b(CameraDevice cameraDevice) {
        l.f(cameraDevice, "cameraDevice");
        this.f30011a = cameraDevice;
    }

    public final CaptureRequest.Builder a(EnumC3628c enumC3628c, final Z0 sessionConfig) throws CameraAccessException {
        l.f(sessionConfig, "sessionConfig");
        CameraDevice cameraDevice = this.f30011a;
        int iOrdinal = enumC3628c.ordinal();
        int i10 = 1;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                i10 = 3;
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        throw new h();
                    }
                    i10 = 4;
                }
            } else {
                i10 = 2;
            }
        }
        final CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i10);
        l.e(builderCreateCaptureRequest, "createCaptureRequest(...)");
        synchronized (sessionConfig) {
            sessionConfig.b.forEach(new BiConsumer() { // from class: P5.Y0
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    sessionConfig.getClass();
                    boolean z4 = obj instanceof d6.J;
                    boolean z7 = Z0.f6947c;
                    CaptureRequest.Builder builder = builderCreateCaptureRequest;
                    if (z4) {
                        d6.K.c(builder, (d6.J) obj, obj2, z7);
                        return;
                    }
                    if (obj instanceof CaptureRequest.Key) {
                        d6.K.b(builder, (CaptureRequest.Key) obj, obj2, z7);
                        return;
                    }
                    if (obj instanceof String) {
                        String str = (String) obj;
                        str.getClass();
                        if (str.equals("android.control.extendedSceneMode") && Build.VERSION.SDK_INT >= 30) {
                            CaptureRequest.Key key = CaptureRequest.CONTROL_EXTENDED_SCENE_MODE;
                            Integer num = (Integer) obj2;
                            num.intValue();
                            d6.K.b(builder, key, num, z7);
                        }
                    }
                }
            });
        }
        return builderCreateCaptureRequest;
    }

    public final void b(int i10, ArrayList outputs, CaptureRequest sessionParams, CameraCaptureSession.StateCallback stateCallback, Handler handler, InputConfiguration inputConfiguration) throws CameraAccessException {
        l.f(outputs, "outputs");
        l.f(sessionParams, "sessionParams");
        l.f(stateCallback, "stateCallback");
        l.f(handler, "handler");
        SessionConfiguration sessionConfiguration = new SessionConfiguration(i10, outputs, new k(0, handler), stateCallback);
        if (inputConfiguration != null) {
            sessionConfiguration.setInputConfiguration(inputConfiguration);
        }
        sessionConfiguration.setSessionParameters(sessionParams);
        this.f30011a.createCaptureSession(sessionConfiguration);
    }

    public final String c() {
        String id2 = this.f30011a.getId();
        l.e(id2, "getId(...)");
        return id2;
    }

    public final void d(EnumC3626a enumC3626a) throws CameraAccessException {
        int i10;
        if (Build.VERSION.SDK_INT >= 30) {
            int iOrdinal = enumC3626a.ordinal();
            if (iOrdinal != 0) {
                i10 = 1;
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new h();
                    }
                    i10 = 3;
                }
            } else {
                i10 = 0;
            }
            this.f30011a.setCameraAudioRestriction(i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        boolean z4 = obj instanceof C3627b;
        CameraDevice cameraDevice = this.f30011a;
        if (z4) {
            return l.a(cameraDevice, ((C3627b) obj).f30011a);
        }
        if (obj instanceof CameraDevice) {
            return l.a(cameraDevice, obj);
        }
        return false;
    }

    public final int hashCode() {
        return this.f30011a.hashCode();
    }
}
