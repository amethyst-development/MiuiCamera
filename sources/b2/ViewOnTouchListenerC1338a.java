package b2;

import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.search.SearchView;

/* JADX INFO: renamed from: b2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnTouchListenerC1338a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11335a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.google.android.material.search.SearchView.setUpRootView():void] */
    public /* synthetic */ ViewOnTouchListenerC1338a(int i10) {
        this.f11335a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.search.SearchView.i(android.view.MotionEvent, android.view.View):boolean */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f11335a) {
            case 0:
                return false;
            default:
                return SearchView.lambda$setUpRootView$0(view, motionEvent);
        }
    }
}
