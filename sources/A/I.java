package A;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.room.QueryInterceptorDatabase;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.android.camera.ui.CardImageView;
import com.xiaomi.camera.common.LifecycleAsyncTask;
import com.xiaomi.camera.mivi.qcom.ICameraImageReceiver;
import com.xiaomi.camera.mivi.qcom.bean.RequestData;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.net.Socket;
import ob.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48c;
    public final /* synthetic */ Object d;

    public /* synthetic */ I(int i10, Object obj, Object obj2, Object obj3) {
        this.f47a = i10;
        this.b = obj;
        this.f48c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47a) {
            case 0:
                ActivityBase activityBase = (ActivityBase) this.b;
                CardImageView cardImageView = activityBase.f11996o0;
                Rect rect = (Rect) this.f48c;
                cardImageView.setMaxWidth(rect.width());
                activityBase.f11996o0.setMaxHeight(rect.height());
                activityBase.f11996o0.setImageBitmap((Bitmap) this.d);
                activityBase.f11996o0.setAlpha(1.0f);
                activityBase.f11996o0.setVisibility(0);
                return;
            case 1:
                LifecycleAsyncTask lifecycleAsyncTask = (LifecycleAsyncTask) this.b;
                String str = (String) this.f48c;
                Object[] objArr = (Object[]) this.d;
                lifecycleAsyncTask.f18345a = LifecycleAsyncTask.a.f18349c;
                Log.v("LifecycleAsyncTask", "[WTP]AsyncTask: E. ".concat(str));
                try {
                    try {
                        lifecycleAsyncTask.c();
                        Object objE = lifecycleAsyncTask.e(objArr);
                        if (lifecycleAsyncTask.b != null && lifecycleAsyncTask.f18346c != null) {
                            Thread.currentThread().setName(lifecycleAsyncTask.f18346c);
                        }
                        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0633u2(2, lifecycleAsyncTask, objE));
                        Log.v("LifecycleAsyncTask", "[WTP]AsyncTask: X. ".concat(str));
                        return;
                    } catch (Exception e) {
                        Log.e("LifecycleAsyncTask", "execute -> An exception was happened when this task was running", new Object[0]);
                        throw e;
                    }
                } catch (Throwable th2) {
                    if (lifecycleAsyncTask.b != null && lifecycleAsyncTask.f18346c != null) {
                        Thread.currentThread().setName(lifecycleAsyncTask.f18346c);
                    }
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new E1(lifecycleAsyncTask, 4));
                    throw th2;
                }
            case 2:
                QueryInterceptorDatabase.query$lambda$7((QueryInterceptorDatabase) this.b, (String) this.f48c, (Object[]) this.d);
                return;
            case 3:
                ((ICameraImageReceiver) this.b).lambda$request$1((RequestData) this.f48c, (String) this.d);
                return;
            default:
                r.a aVar = (r.a) this.b;
                String str2 = (String) this.f48c;
                String str3 = (String) this.d;
                synchronized (aVar.f27206a) {
                    try {
                        if ("v1".equals(str2)) {
                            String str4 = ob.r.d;
                            String strConcat = "Receive v1: ".concat(str3);
                            boolean z4 = ob.t.f27213a;
                            android.util.Log.println(3, str4, strConcat);
                            Socket socket = aVar.f27207c;
                            if (socket != null) {
                                ob.r.this.b.c(socket.getInetAddress().getHostAddress(), str3);
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
        }
    }
}
