package I2;

import android.content.DialogInterface;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.LogU;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3682a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f3682a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Object obj = this.b;
        switch (this.f3682a) {
            case 0:
                int i11 = WmSettingFragment.f15131B0;
                ((AtomicInteger) obj).set(i10);
                break;
            default:
                LogU.i("LiveWorkspaceAdapter", "onClick PositiveButton");
                ((PublishSubject) obj).onNext(1);
                break;
        }
    }
}
