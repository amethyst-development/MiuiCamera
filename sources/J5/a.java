package J5;

import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference<a> f3864c = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vibrator f3865a;
    public VibrationEffect b;

    @JacocoForceIgnore
    public static a a(Context context) {
        while (true) {
            AtomicReference<a> atomicReference = f3864c;
            a aVar = atomicReference.get();
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            aVar2.f3865a = (Vibrator) context.getApplicationContext().getSystemService("vibrator");
            aVar2.b = VibrationEffect.createOneShot(100L, 80);
            while (!atomicReference.compareAndSet(null, aVar2)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            return aVar2;
        }
    }
}
