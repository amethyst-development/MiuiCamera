package Nc;

import android.content.DialogInterface;
import com.android.camera.log.LogU;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5789a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u(Object obj, int i10) {
        this.f5789a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f5789a) {
            case 0:
                LogU.i("VPWorkspaceAdapter", "onClick PositiveButton");
                ((PublishSubject) this.b).onNext(1);
                break;
            default:
                UpdateDialogFragment updateDialogFragment = (UpdateDialogFragment) this.b;
                updateDialogFragment.Ma();
                Iterator<UpdateDialogFragment.a> it = updateDialogFragment.b.iterator();
                kotlin.jvm.internal.l.e(it, "iterator(...)");
                while (it.hasNext()) {
                    UpdateDialogFragment.a next = it.next();
                    kotlin.jvm.internal.l.e(next, "next(...)");
                    next.a(8);
                }
                Ti.b.l();
                break;
        }
    }
}
