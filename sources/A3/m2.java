package A3;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.TextView;
import androidx.core.util.Supplier;
import com.android.camera.R;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.flexible.template.TernaryLayoutTemplate;
import r2.C3211a;
import r2.g;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m2 implements Predicate, ObservableOnSubscribe, Supplier, c8.e, FlowableOnSubscribe, miuix.appcompat.internal.app.widget.e, Oh.a, g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f773a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.core.view.ViewConfigurationCompat.getScaledMaximumFlingVelocity(android.content.Context, android.view.ViewConfiguration, int, int, int):int, com.android.camera2.compat.theme.custom.mm.manually.WorkSpaceDetailManager.WorkSpaceDetailAdapter.bindAddOrDetailItemLayout(com.android.camera.fragment.CommonRecyclerViewHolder, com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceItem$SpaceDataItem, boolean):void, miuix.appcompat.internal.app.widget.ActionBarImpl.g(android.view.View):void, miuix.flexible.template.TernaryLayoutTemplate.createLevelSupplier():Oh.a] */
    public /* synthetic */ m2(Object obj) {
        this.f773a = obj;
    }

    public void a(int i10, int i11) {
        ActionBarImpl actionBarImpl = (ActionBarImpl) this.f773a;
        actionBarImpl.f24866S = i10;
        actionBarImpl.f24867T = i11;
        float translationY = (actionBarImpl.f24872f.getTranslationY() + actionBarImpl.f24872f.getHeight()) / actionBarImpl.f24872f.getHeight();
        float f10 = actionBarImpl.f24868U;
        if (f10 != 0.0f) {
            translationY = (f10 - actionBarImpl.f24872f.getTranslationY()) / actionBarImpl.f24868U;
        }
        if (actionBarImpl.f24872f.getHeight() == 0) {
            translationY = 1.0f;
        }
        actionBarImpl.f24864Q = (int) (actionBarImpl.f24866S * translationY);
        actionBarImpl.f24865R = (int) (actionBarImpl.f24867T * translationY);
    }

    @Override // c8.e
    public void b(String str) {
        ((TextView) this.f773a).setText(str);
    }

    @Override // androidx.core.util.Supplier
    public Object get() {
        return Integer.valueOf(((ViewConfiguration) this.f773a).getScaledMaximumFlingVelocity());
    }

    @Override // Oh.a
    public int getLevel() {
        return ((TernaryLayoutTemplate) this.f773a).lambda$createLevelSupplier$1();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        ((L0.Z) this.f773a).f4553c = observableEmitter;
    }

    @Override // io.reactivex.functions.Predicate
    public boolean test(Object obj) {
        String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(Integer.valueOf(((com.android.camera.data.data.d) obj).f12804p).intValue());
        return (TextUtils.isEmpty(featureNameByLocalMode) || ((ArrayList) this.f773a).contains(featureNameByLocalMode)) ? false : true;
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        d0.g gVar = (d0.g) this.f773a;
        int selectedTopMenuDrawable = gVar.getSelectedTopMenuDrawable(i10);
        String valueDisplayStringNotFromResource = gVar.getValueDisplayStringNotFromResource(i10);
        C3211a c3211a = new C3211a();
        c3211a.f27802a = selectedTopMenuDrawable;
        c3211a.b = 0;
        c3211a.f27803c = R.string.fdc;
        c3211a.f27804f = null;
        c3211a.f27805g = false;
        c3211a.f27806h = true;
        c3211a.f27807i = null;
        c3211a.d = -1;
        c3211a.e = valueDisplayStringNotFromResource;
        c3211a.f27808j = false;
        c3211a.f27809k = true;
        return c3211a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter flowableEmitter) {
        ((FragmentCosmeticMirror) this.f773a).e = flowableEmitter;
    }
}
