package R;

import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.android.camera.base.activity.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.base.activity.BaseActivity", f = "BaseActivity.kt", l = {196, 196}, m = "checkStorageStateInternal")
public final class d extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8108a;
    public final /* synthetic */ BaseActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8109c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BaseActivity baseActivity, AbstractC1446c abstractC1446c) {
        super(abstractC1446c);
        this.b = baseActivity;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.f8108a = obj;
        this.f8109c |= Integer.MIN_VALUE;
        return BaseActivity.Ji(this.b, this);
    }
}
