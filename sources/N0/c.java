package N0;

import V3.InterfaceC1072h;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes.dex */
public final class c extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f5583a;
    public final g b;

    public interface a {
        boolean n(MotionEvent motionEvent);
    }

    public c(Context context) {
        super(context);
        g gVar = new g(this);
        this.b = gVar;
        ViewCompat.setAccessibilityDelegate(this, gVar);
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        g gVar = this.b;
        if (gVar == null || !gVar.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    @JacocoForceIgnore
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC1072h interfaceC1072hA;
        a aVar = this.f5583a;
        if (aVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        boolean zN = aVar.n(motionEvent);
        if (zN && (interfaceC1072hA = InterfaceC1072h.a()) != null) {
            interfaceC1072hA.s1();
        }
        return zN;
    }

    public void setListener(a aVar) {
        this.f5583a = aVar;
        g gVar = this.b;
        if (gVar != null) {
            gVar.d = aVar;
        }
    }
}
