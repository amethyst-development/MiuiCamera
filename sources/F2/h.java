package F2;

import android.view.MotionEvent;
import android.view.View;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Log.d("WatermarkTopAdapter", "itemView onTouch: " + motionEvent.getAction(), new Object[0]);
        return false;
    }
}
