package com.faceunity.core.controller.prop;

import We.s;
import com.faceunity.core.bundle.FUBundleManager;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.controller.prop.PropQueuePool;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.model.prop.Prop;
import com.faceunity.toolbox.utils.FULogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010#\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010%\u001a\u00020\u0006H\u0000¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010'\u001a\u00020\u0006H\u0000¢\u0006\u0004\b&\u0010\u0003J7\u0010/\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000eH\u0000¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u001dH\u0000¢\u0006\u0004\b0\u00101J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/faceunity/core/controller/prop/PropController;", "Lcom/faceunity/core/controller/prop/BasePropController;", "<init>", "()V", "Lcom/faceunity/core/entity/FUFeaturesData;", "fuFeaturesData", "LWe/s;", "applyAddProp", "(Lcom/faceunity/core/entity/FUFeaturesData;)V", "applyRemoveProp", "oldData", "newData", "applyReplaceProp", "(Lcom/faceunity/core/entity/FUFeaturesData;Lcom/faceunity/core/entity/FUFeaturesData;)V", "", "handle", "data", "setPropParams", "(ILcom/faceunity/core/entity/FUFeaturesData;)V", "Lcom/faceunity/core/model/prop/Prop;", "replaceProp", "(Lcom/faceunity/core/model/prop/Prop;Lcom/faceunity/core/model/prop/Prop;)V", "", "modelId", "", "enable", "setBundleEnable", "(JZ)V", "propId", "", "key", "", "value", "setItemParam$lib_core_release", "(JLjava/lang/String;Ljava/lang/Object;)V", "setItemParam", "updateFlipMode$lib_core_release", "updateFlipMode", "updateRotationMode$lib_core_release", "updateRotationMode", "name", "", "rgba", "width", "height", "createItemTex$lib_core_release", "(JLjava/lang/String;[BII)V", "createItemTex", "deleteItemTex$lib_core_release", "(JLjava/lang/String;)V", "deleteItemTex", "Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;", "queue", "applyThreadQueue", "(Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class PropController extends BasePropController {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PropQueuePool.QueueType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[PropQueuePool.QueueType.ADD.ordinal()] = 1;
            iArr[PropQueuePool.QueueType.REMOVE.ordinal()] = 2;
            iArr[PropQueuePool.QueueType.REPLACE.ordinal()] = 3;
            iArr[PropQueuePool.QueueType.UNIT.ordinal()] = 4;
        }
    }

    private final void applyAddProp(FUFeaturesData fuFeaturesData) {
        FUBundleData bundle = fuFeaturesData.getBundle();
        int iLoadBundle = getMBundleManager().loadBundle(bundle);
        if (iLoadBundle <= 0) {
            FULogger.e(getTAG(), "load Prop bundle failed bundle path:" + bundle.getPath());
            return;
        }
        getMPropIdMap().put(Long.valueOf(fuFeaturesData.getId()), Integer.valueOf(iLoadBundle));
        getMPropTypeMap().put(Long.valueOf(fuFeaturesData.getId()), fuFeaturesData.getParams());
        if (fuFeaturesData.getEnable()) {
            FUBundleManager.bindControllerBundle$default(getMBundleManager(), iLoadBundle, false, 2, null);
        }
        setPropParams(iLoadBundle, fuFeaturesData);
    }

    private final void applyRemoveProp(FUFeaturesData fuFeaturesData) {
        Integer num = getMPropIdMap().get(Long.valueOf(fuFeaturesData.getId()));
        if (num != null) {
            getMBundleManager().unbindAndDestroyControllerBundle(num.intValue());
            getMPropIdMap().remove(Long.valueOf(fuFeaturesData.getId()));
            getMPropTypeMap().remove(Long.valueOf(fuFeaturesData.getId()));
        }
    }

    private final void applyReplaceProp(FUFeaturesData oldData, FUFeaturesData newData) {
        if (l.a(oldData.getBundle().getPath(), newData.getBundle().getPath())) {
            Integer num = getMPropIdMap().get(Long.valueOf(oldData.getId()));
            if (num != null) {
                int iIntValue = num.intValue();
                getMPropIdMap().remove(Long.valueOf(oldData.getId()));
                getMPropTypeMap().remove(Long.valueOf(oldData.getId()));
                getMPropIdMap().put(Long.valueOf(newData.getId()), Integer.valueOf(iIntValue));
                getMPropTypeMap().put(Long.valueOf(newData.getId()), newData.getParams());
                if (newData.getEnable()) {
                    FUBundleManager.bindControllerBundle$default(getMBundleManager(), iIntValue, false, 2, null);
                } else {
                    getMBundleManager().unbindControllerBundle(iIntValue);
                }
                setPropParams(iIntValue, newData);
                return;
            }
            return;
        }
        FUBundleData bundle = newData.getBundle();
        int iLoadBundle = getMBundleManager().loadBundle(bundle);
        Integer num2 = getMPropIdMap().get(Long.valueOf(oldData.getId()));
        if (num2 != null) {
            getMBundleManager().unbindAndDestroyControllerBundle(num2.intValue());
            getMPropIdMap().remove(Long.valueOf(oldData.getId()));
            getMPropTypeMap().remove(Long.valueOf(oldData.getId()));
        }
        if (iLoadBundle <= 0) {
            FULogger.e(getTAG(), "load Prop bundle failed bundle path:" + bundle.getPath());
            return;
        }
        getMPropIdMap().put(Long.valueOf(newData.getId()), Integer.valueOf(iLoadBundle));
        getMPropTypeMap().put(Long.valueOf(newData.getId()), newData.getParams());
        if (newData.getEnable()) {
            FUBundleManager.bindControllerBundle$default(getMBundleManager(), iLoadBundle, false, 2, null);
        }
        setPropParams(iLoadBundle, newData);
    }

    private final void setPropParams(int handle, FUFeaturesData data) {
        LinkedHashMap<String, Object> params = data.getParams();
        if (l.a(params.get(PropParam.PROP_TYPE), 5)) {
            itemSetParam$lib_core_release(handle, "rotation_mode", Double.valueOf(getMFURenderBridge().getMRotationMode()));
            itemSetParam$lib_core_release(handle, PropParam.BG_ALIGN_TYPE, 1);
            return;
        }
        if (!l.a(params.get(PropParam.PROP_TYPE), 10)) {
            for (Map.Entry<String, Object> entry : data.getParams().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!l.a(key, PropParam.PROP_TYPE)) {
                    itemSetParam$lib_core_release(handle, key, value);
                }
            }
            return;
        }
        if (params.containsKey("is_flip_points")) {
            itemSetParam$lib_core_release(handle, "is_flip_points", Double.valueOf((getMFURenderBridge().getMExternalInputType() == FUExternalInputEnum.EXTERNAL_INPUT_TYPE_IMAGE || getMFURenderBridge().getMExternalInputType() == FUExternalInputEnum.EXTERNAL_INPUT_TYPE_VIDEO || getMFURenderBridge().getMCameraFacing() == FUCameraFacingEnum.CAMERA_BACK) ? 1.0d : 0.0d));
        }
        if (params.containsKey("is3DFlipH")) {
            itemSetParam$lib_core_release(handle, "is3DFlipH", Double.valueOf(1.0d));
        }
        if (params.containsKey(PropParam.FORCE_PORTRAIT)) {
            Object obj = params.get(PropParam.FORCE_PORTRAIT);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            itemSetParam$lib_core_release(handle, PropParam.FORCE_PORTRAIT, (Integer) obj);
        }
    }

    @Override // com.faceunity.core.controller.prop.BasePropController
    public void applyThreadQueue(PropQueuePool.QueueItem queue) {
        FUFeaturesData replaceData;
        InterfaceC2906a<s> unit;
        l.f(queue, "queue");
        int i10 = WhenMappings.$EnumSwitchMapping$0[queue.getType().ordinal()];
        if (i10 == 1) {
            FUFeaturesData data = queue.getData();
            if (data != null) {
                applyAddProp(data);
                return;
            }
            return;
        }
        if (i10 == 2) {
            FUFeaturesData data2 = queue.getData();
            if (data2 != null) {
                applyRemoveProp(data2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4 && (unit = queue.getUnit()) != null) {
                unit.invoke();
                return;
            }
            return;
        }
        FUFeaturesData data3 = queue.getData();
        if (data3 == null || (replaceData = queue.getReplaceData()) == null) {
            return;
        }
        applyReplaceProp(data3, replaceData);
    }

    public final void createItemTex$lib_core_release(long propId, String name, byte[] rgba, int width, int height) {
        l.f(name, "name");
        l.f(rgba, "rgba");
        FUFeaturesData fUFeaturesData = null;
        FUFeaturesData fUFeaturesData2 = null;
        doBackgroundAction(new PropQueuePool.QueueItem(PropQueuePool.QueueType.UNIT, fUFeaturesData, fUFeaturesData2, new PropController$createItemTex$unit$1(this, propId, name, rgba, width, height), 6, null));
    }

    public final void deleteItemTex$lib_core_release(long propId, String name) {
        l.f(name, "name");
        FUFeaturesData fUFeaturesData = null;
        FUFeaturesData fUFeaturesData2 = null;
        doBackgroundAction(new PropQueuePool.QueueItem(PropQueuePool.QueueType.UNIT, fUFeaturesData, fUFeaturesData2, new PropController$deleteItemTex$unit$1(this, propId, name), 6, null));
    }

    public final void replaceProp(Prop oldData, Prop newData) {
        PropQueuePool.QueueItem queueItem = null;
        FUFeaturesData fUFeaturesDataBuildFUFeaturesData$lib_core_release = oldData != null ? oldData.buildFUFeaturesData$lib_core_release() : null;
        FUFeaturesData fUFeaturesDataBuildFUFeaturesData$lib_core_release2 = newData != null ? newData.buildFUFeaturesData$lib_core_release() : null;
        if (fUFeaturesDataBuildFUFeaturesData$lib_core_release == null && fUFeaturesDataBuildFUFeaturesData$lib_core_release2 == null) {
            return;
        }
        if (fUFeaturesDataBuildFUFeaturesData$lib_core_release == null && fUFeaturesDataBuildFUFeaturesData$lib_core_release2 != null) {
            queueItem = new PropQueuePool.QueueItem(PropQueuePool.QueueType.ADD, fUFeaturesDataBuildFUFeaturesData$lib_core_release2, null, null, 12, null);
        } else if (fUFeaturesDataBuildFUFeaturesData$lib_core_release != null && fUFeaturesDataBuildFUFeaturesData$lib_core_release2 == null) {
            queueItem = new PropQueuePool.QueueItem(PropQueuePool.QueueType.REMOVE, fUFeaturesDataBuildFUFeaturesData$lib_core_release, null, null, 12, null);
        } else if (fUFeaturesDataBuildFUFeaturesData$lib_core_release != null && fUFeaturesDataBuildFUFeaturesData$lib_core_release2 != null) {
            queueItem = new PropQueuePool.QueueItem(PropQueuePool.QueueType.REPLACE, fUFeaturesDataBuildFUFeaturesData$lib_core_release, fUFeaturesDataBuildFUFeaturesData$lib_core_release2, null, 8, null);
        }
        if (queueItem != null) {
            doBackgroundAction(queueItem);
        }
    }

    public final void setBundleEnable(long modelId, boolean enable) {
        FULogger.i(getTAG(), "setBundleEnable  modelId:" + modelId + "  enable:" + enable + "  ");
        doBackgroundAction(new PropQueuePool.QueueItem(PropQueuePool.QueueType.UNIT, null, null, new PropController$setBundleEnable$unit$1(this, modelId, enable), 6, null));
    }

    public final void setItemParam$lib_core_release(long propId, String key, Object value) {
        l.f(key, "key");
        l.f(value, "value");
        FUFeaturesData fUFeaturesData = null;
        FUFeaturesData fUFeaturesData2 = null;
        doBackgroundAction(new PropQueuePool.QueueItem(PropQueuePool.QueueType.UNIT, fUFeaturesData, fUFeaturesData2, new PropController$setItemParam$unit$1(this, propId, key, value), 6, null));
    }

    public final void updateFlipMode$lib_core_release() {
        for (Map.Entry<Long, Integer> entry : getMPropIdMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            int iIntValue = entry.getValue().intValue();
            LinkedHashMap<String, Object> linkedHashMap = getMPropTypeMap().get(Long.valueOf(jLongValue));
            if (linkedHashMap != null) {
                if (l.a(linkedHashMap.get(PropParam.PROP_TYPE), 5)) {
                    itemSetParam$lib_core_release(iIntValue, "rotation_mode", Double.valueOf(getMFURenderBridge().getMRotationMode()));
                } else if (l.a(linkedHashMap.get(PropParam.PROP_TYPE), 10) && linkedHashMap.containsKey("is_flip_points")) {
                    itemSetParam$lib_core_release(iIntValue, "is_flip_points", Double.valueOf((getMFURenderBridge().getMExternalInputType() == FUExternalInputEnum.EXTERNAL_INPUT_TYPE_IMAGE || getMFURenderBridge().getMExternalInputType() == FUExternalInputEnum.EXTERNAL_INPUT_TYPE_VIDEO || getMFURenderBridge().getMCameraFacing() == FUCameraFacingEnum.CAMERA_BACK) ? 1.0d : 0.0d));
                }
            }
        }
    }

    public final void updateRotationMode$lib_core_release() {
        for (Map.Entry<Long, Integer> entry : getMPropIdMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            int iIntValue = entry.getValue().intValue();
            LinkedHashMap<String, Object> linkedHashMap = getMPropTypeMap().get(Long.valueOf(jLongValue));
            if (linkedHashMap != null && l.a(linkedHashMap.get(PropParam.PROP_TYPE), 5)) {
                itemSetParam$lib_core_release(iIntValue, "rotation_mode", Double.valueOf(getMFURenderBridge().getMRotationMode()));
            }
        }
    }
}
