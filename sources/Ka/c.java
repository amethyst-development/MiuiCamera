package Ka;

import android.media.MediaFormat;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4289a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f4289a = i10;
        this.b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f4289a) {
            case 0:
                String str = (String) obj;
                Log.d("CircularMediaRecorderV2", "setVideoParams " + str + ":" + obj2, new Object[0]);
                boolean z4 = obj2 instanceof Integer;
                MediaFormat mediaFormat = (MediaFormat) this.b;
                if (z4) {
                    mediaFormat.setInteger(str, ((Integer) obj2).intValue());
                }
                if (obj2 instanceof Long) {
                    mediaFormat.setLong(str, ((Long) obj2).longValue());
                }
                if (obj2 instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) obj2).floatValue());
                }
                if (obj2 instanceof String) {
                    mediaFormat.setString(str, (String) obj2);
                }
                if (obj2 instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) obj2);
                }
                break;
            default:
                ((AtomicInteger) this.b).addAndGet(((Integer) obj).intValue());
                break;
        }
    }
}
