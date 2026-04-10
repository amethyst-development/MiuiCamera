package S0;

import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.mtk.MIVICaptureManagerMtkImpl;
import com.xiaomi.utils.OpenGl3dUtils;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8335a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8336c;
    public final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ a(int i10, Object obj, Object obj2, Object obj3) {
        this.f8335a = i10;
        this.b = obj;
        this.f8336c = obj2;
        this.d = obj3;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        Object obj = this.b;
        Object obj2 = this.f8336c;
        Object obj3 = this.d;
        switch (this.f8335a) {
            case 0:
                try {
                    FileInputStream fileInputStream = new FileInputStream(OpenGl3dUtils.b(Global.getApplication(), Integer.valueOf(Integer.parseInt((String) obj) & 4095)));
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i10 = fileInputStream.read(bArr);
                                if (i10 == -1) {
                                    byteArrayOutputStream.flush();
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    boolean z4 = C3593b.f29847h;
                                    String str = (String) obj2;
                                    String str2 = (String) obj3;
                                    if (C3593b.C0436b.f29857a.e.m2()) {
                                        zA = Ec.a.a(str, str2, byteArray);
                                        if (zA) {
                                            Log.d("CloudFilterUtils", "Write Lut to persist dir with HIDL", new Object[0]);
                                        } else {
                                            Log.e("CloudFilterUtils", "Failed to write Lut to persist dir with HIDL", new Object[0]);
                                        }
                                    } else {
                                        zA = false;
                                    }
                                    if (!zA) {
                                        if (Ra.a.c(str, str2, byteArray)) {
                                            Log.d("CloudFilterUtils", "Write Lut to persist dir", new Object[0]);
                                        } else {
                                            Log.e("CloudFilterUtils", "Failed to write Lut to persist dir", new Object[0]);
                                        }
                                    }
                                    byteArrayOutputStream.close();
                                    fileInputStream.close();
                                    return;
                                }
                                byteArrayOutputStream.write(bArr, 0, i10);
                            }
                        } finally {
                            try {
                                break;
                            } catch (Throwable th2) {
                            }
                        }
                    } finally {
                        try {
                            break;
                        } catch (Throwable th3) {
                        }
                    }
                } catch (IOException e) {
                    Log.w("CloudFilterUtils", e);
                    return;
                }
                break;
            case 1:
                ((MediaSourceEventListener.EventDispatcher) obj).lambda$downstreamFormatChanged$5((MediaSourceEventListener) obj2, (MediaLoadData) obj3);
                return;
            default:
                ((MIVICaptureManagerMtkImpl) obj2).lambda$notifyFinish$3((String) obj, (P9.o) obj3);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ a(MIVICaptureManagerMtkImpl mIVICaptureManagerMtkImpl, String str, P9.o oVar) {
        this.f8335a = 2;
        this.f8336c = mIVICaptureManagerMtkImpl;
        this.b = str;
        this.d = oVar;
    }
}
