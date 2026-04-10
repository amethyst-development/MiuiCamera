package com.android.camera2.compat.theme.custom.mm.manually;

import A.C0589l2;
import A.C0591m;
import A.P;
import A.T0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1094s0;
import android.app.Activity;
import android.content.DialogInterface;
import android.util.Range;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import b0.C1293d0;
import b0.C1329w;
import b0.C1336z0;
import b0.T;
import b0.U0;
import b0.V;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import io.reactivex.Completable;
import java.io.File;
import java.util.List;
import miuix.appcompat.app.AlertDialog;
import miuix.recyclerview.widget.RecyclerView;
import o3.x;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentManualWorkspace extends BaseWorkspaceFragment<ManualWorkspaceItem, ManualWorkspace> {
    private boolean mChangingWorkspace;
    protected int mCurrentState = -1;

    /* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$camera$constant$ShotState;

        static {
            int[] iArr = new int[X.h.values().length];
            $SwitchMap$com$android$camera$constant$ShotState = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$camera$constant$ShotState[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void changeModeWithoutConfigureData(int i10, boolean z4) {
        if (isAdded()) {
            ((Camera) getContext()).ac(StartControl.create(i10).setViewConfigType(2).setResetType(z4 ? 2 : 64).setNeedBlurAnimation(true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$getFirstUseDialog$0(int i10, View view, int i11, DialogInterface dialogInterface, int i12) {
        if (isAdded()) {
            AlertDialog alertDialog = this.mDialog;
            if (alertDialog != null && alertDialog.g()) {
                P.i("pref_camera_first_manual_overwrite_check", false);
            }
            loadUserItem(i10, view, i11);
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: RETURN  */
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getFirstUseDialog$1(DialogInterface dialogInterface, int i10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$notifyLayoutChange$7(InterfaceC1065d0 interfaceC1065d0) {
        o3.o oVarD = C0589l2.d(6, 65529, 6);
        oVarD.f27103c = new x();
        interfaceC1065d0.Bd(oVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onClick$2(T t10, InterfaceC1094s0 interfaceC1094s0) {
        interfaceC1094s0.o3(t10.findIndexOfValue(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onClick$3(T t10, String str, InterfaceC1094s0 interfaceC1094s0) {
        interfaceC1094s0.o3(t10.findIndexOfValue(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onViewCreatedAndJumpOut$4(InterfaceC1065d0 interfaceC1065d0) {
        o3.o oVarD = C0589l2.d(6, 65529, 6);
        oVarD.f27103c = new x();
        interfaceC1065d0.Bd(oVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreatedAndJumpOut$5(T t10) {
        if (!C3290b.U() || t10.getComponentValue(this.mCurrentMode).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            return;
        }
        InterfaceC1065d0.impl().ifPresent(new P.a(28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onViewCreatedAndVisibleToUser$6(InterfaceC1065d0 interfaceC1065d0) {
        o3.o oVarD = C0589l2.d(6, 65529, 5);
        oVarD.f27103c = new x();
        interfaceC1065d0.Bd(oVarD);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment
    public void addExtraExclusionRequest(InterfaceC1065d0 interfaceC1065d0, o3.o oVar, boolean z4) {
        super.addExtraExclusionRequest(interfaceC1065d0, oVar, z4);
        if (z4) {
            return;
        }
        hideDetailDialog();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public BaseWorkspaceAdapter<ManualWorkspaceItem> createAdapter(Activity activity, int i10, List<ManualWorkspaceItem> list, View.OnClickListener onClickListener) {
        return MiThemeCompat.getImpl().getOperationManual().getManualWorkSpaceAdapter(activity, i10, ((ManualWorkspace) this.mStyleWorkspace).getList(), this);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public AlertDialog.a getFirstUseDialog(final int i10, final View view, final int i11) {
        if (!Z.a.i().f21934D || !Z.a.f().g("pref_camera_first_manual_overwrite_check", true) || ((ManualWorkspace) this.mStyleWorkspace).getActiveItem() != null) {
            return null;
        }
        AlertDialog.a aVar = new AlertDialog.a(getActivity());
        aVar.d(true);
        aVar.n(R.string.gy7);
        aVar.e(getString(R.string.gae), false);
        aVar.B(R.string.gy8, new DialogInterface.OnClickListener() { // from class: com.android.camera2.compat.theme.custom.mm.manually.r
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i12) {
                this.f17310a.lambda$getFirstUseDialog$0(i10, view, i11, dialogInterface, i12);
            }
        });
        aVar.s(R.string.gab, new s());
        return aVar;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 203;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public Class<ManualWorkspace> getGenericsClass() {
        return ManualWorkspace.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getImportFileContent(String str) {
        String strG = Xb.t.g(new File(str));
        return strG.startsWith(PictureStyleWorkspace.PREFIX_FOLDER_NAME) ? strG.replace(PictureStyleWorkspace.PREFIX_FOLDER_NAME, ((ManualWorkspace) this.mStyleWorkspace).getFolderName()) : strG;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public int getImportStringRes() {
        return R.string.gy5;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentManualWorkspace";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getOfficialLoadKey() {
        return "pref_camera_first_manual_official_loaded_3_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getPrefixCreateName() {
        return "U";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public int getShareStringRes() {
        return R.string.gy6;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getTargetOfficialIndex() {
        String str = Z.a.i().f21942i;
        Z.a.i().f21942i = null;
        return str;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String[] getTargetOfficialParameters() {
        String[] strArr = Z.a.i().f21949p;
        Z.a.i().f21949p = null;
        return strArr;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public int getWorkSpaceType() {
        return 2;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public Class<ManualWorkspace> getWorkspaceClass() {
        return ManualWorkspace.class;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getWorkspaceTotalCountKey() {
        return "pref_camera_manual_workspace_sum_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public String getWorkspaceUsedKey() {
        return "pref_camera_manual_workspace_used_key";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.mRootView = view;
    }

    public boolean isChangingWorkspace() {
        return this.mChangingWorkspace;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public boolean needSlideMask() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (C3290b.U()) {
            return;
        }
        InterfaceC1065d0.impl().ifPresent(new Wc.a(22));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (!isEnableClick() || this.mChangingWorkspace || Z3.a.b()) {
            return;
        }
        if (view.getId() != R.id.bt_ugc_action_arrow) {
            super.onClick(view);
            return;
        }
        boolean zIsVerType = isVerType();
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zIsVerType) {
            T t10 = (T) Z.a.a().v(T.class);
            t10.setComponentValue(this.mCurrentMode, SessionDescription.SUPPORTED_SDP_VERSION);
            InterfaceC1094s0.impl().ifPresent(new C0591m(t10, 18));
            return;
        }
        T t11 = (T) Z.a.a().v(T.class);
        if (view.getTag() == null || !((Boolean) view.getTag()).booleanValue() ? !this.mIsRTL : this.mIsRTL) {
            str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        }
        t11.setComponentValue(this.mCurrentMode, str);
        InterfaceC1094s0.impl().ifPresent(new A3.r(3, t11, str));
        if (str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            G4.a.c(167, "attr_custom_parameter", "none");
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1061b0
    public void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        if (z4) {
            return;
        }
        hideDetailDialog();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public void onDataChanged() {
        this.mChangingWorkspace = true;
        C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
        if (c1329w.getPersistValue(this.mCurrentMode).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            c1329w.k(this.mCurrentMode, false);
        }
        V v2 = (V) Z.a.a().v(V.class);
        if (!v2.getComponentValue(this.mCurrentMode).equals("JPEG")) {
            v2.setComponentValue(this.mCurrentMode, "JPEG");
        }
        changeModeWithoutConfigureData(this.mCurrentMode, false);
        this.mChangingWorkspace = false;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public void onShot(X.h hVar) {
        super.onShot(hVar);
        int iOrdinal = hVar.ordinal();
        if (iOrdinal == 0) {
            hideDetailDialog();
            O.b.e(this.mRootView);
        } else {
            if (iOrdinal != 4) {
                return;
            }
            O.a.d(this.mRootView);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndJumpOut() {
        super.onViewCreatedAndJumpOut();
        Z.a.a().t(T.class).ifPresent(new T0(this, 13));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, com.android.camera.fragment.BaseViewPagerFragment
    public void onViewCreatedAndVisibleToUser(boolean z4) {
        super.onViewCreatedAndVisibleToUser(z4);
        if (C3290b.U()) {
            InterfaceC1065d0.impl().ifPresent(new Vc.a(28));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) == 256) {
            return;
        }
        onBackEvent(4);
        initViewBackground();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, i2.InterfaceC2750f
    public /* bridge */ /* synthetic */ void showOrHideExtra(com.android.camera.data.data.c cVar, @StringRes int i10, boolean z4) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public boolean supportItemMenuDetail() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public void tractStat(String str, String str2) {
        G4.a.c(167, str, ((ManualWorkspace) this.mStyleWorkspace).getFolderName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createWorkspace()Lcom/android/camera2/compat/theme/custom/mm/manually/BaseUserWorkspace; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public ManualWorkspace createWorkspace() {
        return new ManualWorkspace();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: initAddOrRenameRecyclerView(Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem;)Landroid/view/View; */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    public View initAddOrRenameRecyclerView(ManualWorkspaceItem manualWorkspaceItem) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.ees, (ViewGroup) null);
        WorkSpaceDetailManager.fillDetail(this.mCurrentMode, manualWorkspaceItem, (RecyclerView) viewInflate.findViewById(R.id.manual_dialog_recyclerview), true);
        return viewInflate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: onPrepareDataChange(Lcom/android/camera2/compat/theme/custom/mm/manually/BaseWorkspaceItem;)V */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f8  */
    @Override // com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPrepareDataChange(ManualWorkspaceItem manualWorkspaceItem) {
        int iJ;
        String key = com.android.camera.data.data.h.l(this.mCurrentMode).getKey(this.mCurrentMode);
        String valueFromParameters = manualWorkspaceItem.getValueFromParameters(key);
        if (valueFromParameters == null) {
            return;
        }
        C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
        String valueFromParameters2 = manualWorkspaceItem.getValueFromParameters(c1293d0.getKey(this.mCurrentMode));
        String str = BaseWorkspaceItem.SPEDIFIED_VALUE_BYPASS;
        if (valueFromParameters2 != null && !valueFromParameters2.equals(c1293d0.getComponentValue(this.mCurrentMode)) && !valueFromParameters2.equals(BaseWorkspaceItem.SPEDIFIED_VALUE_BYPASS)) {
            c1293d0.setComponentValue(this.mCurrentMode, valueFromParameters2);
        }
        String str2 = manualWorkspaceItem.mDataItems.get(((C1336z0) Z.a.a().v(C1336z0.class)).getKey(this.mCurrentMode));
        if (str2 == null) {
            str2 = "wide";
        }
        switch (str2) {
            case "tele":
                iJ = F3.f.T().j();
                break;
            case "wide":
                iJ = F3.f.T().x();
                break;
            case "ultra":
                iJ = F3.f.T().A();
                break;
            case "Standalone":
                iJ = F3.f.T().s();
                break;
            default:
                iJ = -1;
                break;
        }
        Range<Float> rangeN = L5.b.f4757a;
        if (iJ != -1) {
            rangeN = M5.g.n(iJ, this.mCurrentMode);
        }
        float f10 = Float.parseFloat(valueFromParameters);
        float fFloatValue = ((Float) rangeN.clamp(Float.valueOf(f10))).floatValue();
        if (fFloatValue != f10) {
            manualWorkspaceItem.saveValuesToFileWithNewValue(this.mCurrentMode, key, String.valueOf(fFloatValue));
        }
        if (f10 > ((Float) rangeN.getLower()).floatValue()) {
            str = com.android.camera.data.data.c.VALUE_OFF;
        } else {
            C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
            if (!c1329w.isEmpty() && manualWorkspaceItem.getValueFromParameters(c1329w.getKey(this.mCurrentMode)).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            }
        }
        if (!str.equals(valueFromParameters2)) {
            int i10 = this.mCurrentMode;
            manualWorkspaceItem.saveValuesToFileWithNewValue(i10, c1293d0.getKey(i10), str);
        }
        String key2 = ((U0) Z.a.a().v(U0.class)).getKey(this.mCurrentMode);
        if ("manual".equals(manualWorkspaceItem.getValueFromParametersMatchStart(key2))) {
            manualWorkspaceItem.saveValuesToFileWithNewValue(this.mCurrentMode, manualWorkspaceItem.getKeyFromParametersMatchStart(key2), String.valueOf(1));
        }
    }
}
