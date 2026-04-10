package O5;

import com.android.camera.log.Log;
import com.android.camera.ui.U;
import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import ui.C3436d;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5976a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5977c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f5976a = i10;
        this.f5977c = obj;
        this.b = obj2;
    }

    @Override // miuix.animation.listener.TransitionListener
    public void onComplete(Object obj) {
        switch (this.f5976a) {
            case 1:
                ((U) this.b).run();
                ((C3436d) this.f5977c).b.removeListeners(this);
                break;
            default:
                super.onComplete(obj);
                break;
        }
    }

    @Override // miuix.animation.listener.TransitionListener
    public void onUpdate(Object obj, Collection collection) {
        switch (this.f5976a) {
            case 0:
                int intValue = UpdateInfo.findByName(collection, "TARGET_X_TAG").getIntValue();
                c cVar = (c) this.f5977c;
                cVar.f5981a = intValue;
                cVar.f5986i.setTranslationX(cVar.f5981a);
                if (((Boolean) this.b).booleanValue() && UpdateInfo.findByName(collection, "TARGET_X_TAG").isCompleted) {
                    Log.d("RegionHelper", "hidden zoom map view", new Object[0]);
                    cVar.f5986i.setVisibility(4);
                    cVar.f5981a = 0;
                    cVar.f5986i.setTranslationX(0.0f);
                    break;
                }
                break;
            default:
                super.onUpdate(obj, collection);
                break;
        }
    }
}
