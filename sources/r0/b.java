package r0;

import com.android.camera.description.DescriptionActivity;
import com.android.camera.log.Log;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActionBar f27798a;
    public final /* synthetic */ DescriptionActivity b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public b(DescriptionActivity descriptionActivity, ActionBar actionBar) {
        this.b = descriptionActivity;
        this.f27798a = actionBar;
    }

    @Override // miuix.appcompat.app.e
    public final void a(int i10) {
        boolean z4 = i10 == 1;
        DescriptionActivity descriptionActivity = this.b;
        descriptionActivity.f12853g = z4;
        descriptionActivity.Li(this.f27798a, descriptionActivity.f12852f, false);
        Log.d("DescriptionActivity", "onExpandStateChanged newState = " + i10, new Object[0]);
    }
}
