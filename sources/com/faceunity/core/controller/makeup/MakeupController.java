package com.faceunity.core.controller.makeup;

import We.s;
import Xe.u;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.support.FURenderBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJU\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0017\u0010\u0003¨\u0006\u0019"}, d2 = {"Lcom/faceunity/core/controller/makeup/MakeupController;", "Lcom/faceunity/core/controller/BaseSingleController;", "<init>", "()V", "", "controlHandle", "Lcom/faceunity/core/entity/FUBundleData;", "oldCombinedBundle", "newCombinedBundle", "LWe/s;", "updateCombinedBundle", "(ILcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/entity/FUBundleData;)V", "", "modelId", "Ljava/util/LinkedHashMap;", "", "", "params", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "childBundle", "updateCombinedConfig", "(JLcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/entity/FUBundleData;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;)V", "updateFlipMode$lib_core_release", "updateFlipMode", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class MakeupController extends BaseSingleController {

    /* JADX INFO: renamed from: com.faceunity.core.controller.makeup.MakeupController$updateCombinedConfig$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "controlHandle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements l<Integer, s> {
        final /* synthetic */ ArrayList $childBundle;
        final /* synthetic */ FUBundleData $newCombinedBundle;
        final /* synthetic */ FUBundleData $oldCombinedBundle;
        final /* synthetic */ LinkedHashMap $params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FUBundleData fUBundleData, FUBundleData fUBundleData2, ArrayList arrayList, LinkedHashMap linkedHashMap) {
            super(1);
            this.$oldCombinedBundle = fUBundleData;
            this.$newCombinedBundle = fUBundleData2;
            this.$childBundle = arrayList;
            this.$params = linkedHashMap;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public /* bridge */ /* synthetic */ s invoke(Integer num) {
            invoke(num.intValue());
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public final void invoke(int i10) {
            MakeupController.this.updateCombinedBundle(i10, this.$oldCombinedBundle, this.$newCombinedBundle);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.$childBundle.iterator();
            while (it.hasNext()) {
                int bundleHandle = MakeupController.this.getBundleHandle(((FUBundleData) it.next()).getPath());
                if (bundleHandle > 0) {
                    arrayList.add(Integer.valueOf(bundleHandle));
                }
            }
            if (!arrayList.isEmpty()) {
                MakeupController.this.unbindControllerItem(i10, u.r0(arrayList));
            }
            if (!arrayList.isEmpty()) {
                MakeupController.this.unbindControllerItem(i10, u.r0(arrayList));
            }
            for (Map.Entry entry : this.$params.entrySet()) {
                MakeupController.this.itemSetParam(i10, (String) entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCombinedBundle(int controlHandle, FUBundleData oldCombinedBundle, FUBundleData newCombinedBundle) {
        int bundleHandle;
        int bundleHandle2;
        if (kotlin.jvm.internal.l.a(oldCombinedBundle, newCombinedBundle)) {
            return;
        }
        if (oldCombinedBundle == null || newCombinedBundle == null || !oldCombinedBundle.isEqual(newCombinedBundle)) {
            if (newCombinedBundle != null) {
                createBundle(newCombinedBundle.getPath());
            }
            if (oldCombinedBundle != null && (bundleHandle2 = getBundleHandle(oldCombinedBundle.getPath())) > 0) {
                unbindControllerItem(controlHandle, bundleHandle2);
                destroyBundle(bundleHandle2);
            }
            if (newCombinedBundle == null || (bundleHandle = getBundleHandle(newCombinedBundle.getPath())) <= 0) {
                return;
            }
            bindControllerItem(controlHandle, bundleHandle);
        }
    }

    public final void updateCombinedConfig(long modelId, FUBundleData oldCombinedBundle, FUBundleData newCombinedBundle, LinkedHashMap<String, Object> params, ArrayList<FUBundleData> childBundle) {
        kotlin.jvm.internal.l.f(params, "params");
        kotlin.jvm.internal.l.f(childBundle, "childBundle");
        doControllerActionBackground(modelId, new AnonymousClass1(oldCombinedBundle, newCombinedBundle, childBundle, params));
    }

    public final void updateFlipMode$lib_core_release() {
        Iterator<Map.Entry<Long, Integer>> it = getMModelIdMap().entrySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().getValue().intValue();
            FURenderBridge.Companion companion = FURenderBridge.INSTANCE;
            itemSetParam(iIntValue, "is_flip_points", Double.valueOf((companion.getInstance$lib_core_release().getMExternalInputType() == FUExternalInputEnum.EXTERNAL_INPUT_TYPE_IMAGE || companion.getInstance$lib_core_release().getMExternalInputType() == FUExternalInputEnum.EXTERNAL_INPUT_TYPE_VIDEO || companion.getInstance$lib_core_release().getMCameraFacing() == FUCameraFacingEnum.CAMERA_BACK) ? 1.0d : 0.0d));
        }
    }
}
