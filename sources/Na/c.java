package Na;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.android.camera.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5736a = new ArrayList();
    public final Object b = new Object();

    public static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f5737a;
        public Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5738c;

        public a(Looper looper, Object obj) {
            super(looper);
            this.f5737a = obj;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            this.b = message.obj;
            synchronized (this.f5737a) {
                this.f5737a.notifyAll();
            }
        }
    }

    public final void a(Message message) {
        HandlerThread handlerThread = new HandlerThread("ResponseReceiverThread");
        Object obj = new Object();
        handlerThread.start();
        a aVar = new a(handlerThread.getLooper(), obj);
        synchronized (this.b) {
            this.f5736a.add(aVar);
        }
        message.obj = aVar;
        message.sendToTarget();
        synchronized (obj) {
            Object obj2 = null;
            while (obj2 == null) {
                if (aVar.f5738c) {
                    break;
                }
                try {
                    obj.wait(10L);
                    obj2 = aVar.b;
                } catch (InterruptedException e) {
                    Log.e("HandlerHelper", "Interrupted: " + e, new Object[0]);
                }
            }
        }
        handlerThread.quit();
        synchronized (this.b) {
            this.f5736a.remove(aVar);
        }
    }
}
