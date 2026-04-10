package Ka;

import com.android.camera.log.Log;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f4273a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Ka.b.l(int, Ka.o, P9.o, int, boolean, java.lang.String):boolean] */
    public /* synthetic */ a(b bVar) {
        this.f4273a = bVar;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i10) {
        b bVar = this.f4273a;
        bVar.getClass();
        Log.d("CircularMediaRecorder", "timeoutCallBack E", new Object[0]);
        Na.a aVar = bVar.d;
        if (aVar != null) {
            aVar.a();
        }
        Log.d("CircularMediaRecorder", "timeoutCallBack X", new Object[0]);
        return Integer.valueOf(i10);
    }
}
