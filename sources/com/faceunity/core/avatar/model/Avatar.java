package com.faceunity.core.avatar.model;

import We.s;
import Xe.u;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.avatar.Animation;
import com.faceunity.core.avatar.avatar.AnimationGraph;
import com.faceunity.core.avatar.avatar.BlendShape;
import com.faceunity.core.avatar.avatar.Color;
import com.faceunity.core.avatar.avatar.Deformation;
import com.faceunity.core.avatar.avatar.DynamicBone;
import com.faceunity.core.avatar.avatar.EyeFocusToCamera;
import com.faceunity.core.avatar.avatar.FacePup;
import com.faceunity.core.avatar.avatar.ProcessorConfig;
import com.faceunity.core.avatar.avatar.TransForm;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import com.faceunity.core.avatar.entity.FUAAvatarData;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUAvatarComponentModifyResult;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.enumeration.FUInstanceBundleOPEnum;
import com.faceunity.core.listener.OnAvatarModifyListener;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.wrapper.faceunity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 s2\u00020\u0001:\u0001sB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\rJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\rJ!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001aJ'\u0010\u001e\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001f\u0010 J+\u0010#\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b#\u0010$J-\u0010#\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b#\u0010&J5\u0010#\u001a\u00020\u00182\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b#\u0010)J5\u0010+\u001a\u00020\u00182\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b+\u0010)J'\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010-\u001a\u00020,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0007¢\u0006\u0004\b0\u00101J5\u00100\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u00103\u001a\u0002022\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b0\u00104J\u0019\u00106\u001a\u0004\u0018\u00010\u00022\u0006\u00105\u001a\u00020\u0002H\u0007¢\u0006\u0004\b6\u00107J\u001d\u0010<\u001a\u00020\u00182\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001808H\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010@\u001a\u00020=H\u0000¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020\u0000H\u0007¢\u0006\u0004\bA\u0010BJ\u000f\u0010F\u001a\u00020CH\u0001¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00182\u0006\u0010G\u001a\u00020\u0002H\u0002¢\u0006\u0004\bH\u0010\u0005J_\u0010M\u001a\u00020\u00182\"\u0010K\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070Ij\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007`J2\"\u0010L\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070Ij\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007`J2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bM\u0010NR*\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010\nR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020U8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020X8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\\\u001a\u00020[8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020d8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010h\u001a\u00020g8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020j8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020m8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010q\u001a\u00020p8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006t"}, d2 = {"Lcom/faceunity/core/avatar/model/Avatar;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "", "avatarJson", "<init>", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lcom/faceunity/core/entity/FUBundleData;", "Lkotlin/collections/ArrayList;", "getComponents", "()Ljava/util/ArrayList;", "componentName", "getComponent", "(Ljava/lang/String;)Lcom/faceunity/core/entity/FUBundleData;", "componentPath", "getComponentByPath", "slot", "getComponentByPathAndSlot", "(Ljava/lang/String;Ljava/lang/String;)Lcom/faceunity/core/entity/FUBundleData;", "componentFileId", "getComponentByFileId", "component", "", "needBackgroundThread", "LWe/s;", "addComponent", "(Lcom/faceunity/core/entity/FUBundleData;Z)V", "", "components", "(Ljava/util/List;Z)V", "removeComponent", "removeAllComponents", "(Z)V", "oldComponentName", "newComponent", "replaceComponent", "(Ljava/lang/String;Lcom/faceunity/core/entity/FUBundleData;Z)V", "oldComponent", "(Lcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/entity/FUBundleData;Z)V", "oldComponents", "newComponents", "(Ljava/util/List;Ljava/util/List;Z)V", "oldComponentNames", "replaceComponentByName", "Lcom/faceunity/core/enumeration/FUInstanceBundleOPEnum;", "operation", "componentFileIds", "Lcom/faceunity/core/entity/FUAvatarComponentModifyResult;", "getComponentModifyResult", "(Lcom/faceunity/core/enumeration/FUInstanceBundleOPEnum;Ljava/util/List;)Lcom/faceunity/core/entity/FUAvatarComponentModifyResult;", "Lcom/faceunity/core/listener/OnAvatarModifyListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Lcom/faceunity/core/enumeration/FUInstanceBundleOPEnum;Ljava/util/List;Lcom/faceunity/core/listener/OnAvatarModifyListener;Z)V", "name", "getAvatarJson", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function0;", "unit", "reentrantLock$lib_core_release", "(Llf/a;)V", "reentrantLock", "Lcom/faceunity/core/avatar/entity/FUAAvatarData;", "buildFUAAvatarData$lib_core_release", "()Lcom/faceunity/core/avatar/entity/FUAAvatarData;", "buildFUAAvatarData", "clone", "()Lcom/faceunity/core/avatar/model/Avatar;", "", "getComponentInvisibleList$lib_core_release", "()[I", "getComponentInvisibleList", "json", "initAvatarFromJson", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "oldComponentsMap", "newComponentsMap", "doReplaceAvatarBundle", "(Ljava/util/HashMap;Ljava/util/HashMap;Z)V", "mComponents", "Ljava/util/ArrayList;", "getMComponents$lib_core_release", "Ljava/util/concurrent/locks/ReentrantLock;", "mComponentsLock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lcom/faceunity/core/avatar/avatar/AnimationGraph;", "animationGraph", "Lcom/faceunity/core/avatar/avatar/AnimationGraph;", "Lcom/faceunity/core/avatar/avatar/Animation;", "animation", "Lcom/faceunity/core/avatar/avatar/Animation;", "Lcom/faceunity/core/avatar/avatar/TransForm;", "transForm", "Lcom/faceunity/core/avatar/avatar/TransForm;", "Lcom/faceunity/core/avatar/avatar/BlendShape;", "blendShape", "Lcom/faceunity/core/avatar/avatar/BlendShape;", "Lcom/faceunity/core/avatar/avatar/Color;", "color", "Lcom/faceunity/core/avatar/avatar/Color;", "Lcom/faceunity/core/avatar/avatar/Deformation;", "deformation", "Lcom/faceunity/core/avatar/avatar/Deformation;", "Lcom/faceunity/core/avatar/avatar/DynamicBone;", "dynamicBone", "Lcom/faceunity/core/avatar/avatar/DynamicBone;", "Lcom/faceunity/core/avatar/avatar/EyeFocusToCamera;", "eyeFocusToCamera", "Lcom/faceunity/core/avatar/avatar/EyeFocusToCamera;", "Lcom/faceunity/core/avatar/avatar/FacePup;", "facePup", "Lcom/faceunity/core/avatar/avatar/FacePup;", "Lcom/faceunity/core/avatar/avatar/ProcessorConfig;", "processorConfig", "Lcom/faceunity/core/avatar/avatar/ProcessorConfig;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class Avatar extends BaseAvatarAttribute {
    public static final String TAG = "KIT_Avatar";
    public final Animation animation;
    public final AnimationGraph animationGraph;
    public final BlendShape blendShape;
    public final Color color;
    public final Deformation deformation;
    public final DynamicBone dynamicBone;
    public final EyeFocusToCamera eyeFocusToCamera;
    public final FacePup facePup;
    private final ArrayList<FUBundleData> mComponents;
    private final ReentrantLock mComponentsLock;
    public final ProcessorConfig processorConfig;
    public final TransForm transForm;

    /* JADX INFO: renamed from: com.faceunity.core.avatar.model.Avatar$doReplaceAvatarBundle$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ ArrayList $addBundles;
        final /* synthetic */ HashMap $newComponentsMap;
        final /* synthetic */ HashMap $oldComponentsMap;
        final /* synthetic */ ArrayList $removeBundles;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HashMap map, ArrayList arrayList, HashMap map2, ArrayList arrayList2) {
            super(0);
            this.$oldComponentsMap = map;
            this.$removeBundles = arrayList;
            this.$newComponentsMap = map2;
            this.$addBundles = arrayList2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Iterator it = this.$oldComponentsMap.entrySet().iterator();
            while (it.hasNext()) {
                FUBundleData componentByPath = Avatar.this.getComponentByPath(((FUBundleData) ((Map.Entry) it.next()).getValue()).getPath());
                if (componentByPath != null) {
                    Avatar.this.getMComponents$lib_core_release().remove(componentByPath);
                    this.$removeBundles.add(componentByPath);
                }
            }
            Iterator it2 = this.$newComponentsMap.entrySet().iterator();
            while (it2.hasNext()) {
                FUBundleData fUBundleData = (FUBundleData) ((Map.Entry) it2.next()).getValue();
                if (Avatar.this.getComponentByPath(fUBundleData.getPath()) == null) {
                    Avatar.this.getMComponents$lib_core_release().add(fUBundleData);
                    this.$addBundles.add(fUBundleData);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public Avatar() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void addComponent$default(Avatar avatar, FUBundleData fUBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        avatar.addComponent(fUBundleData, z4);
    }

    private final void doReplaceAvatarBundle(HashMap<String, FUBundleData> oldComponentsMap, HashMap<String, FUBundleData> newComponentsMap, boolean needBackgroundThread) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        reentrantLock$lib_core_release(new AnonymousClass1(oldComponentsMap, arrayList, newComponentsMap, arrayList2));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().replaceAvatarBundleData(getMAvatarId(), arrayList, arrayList2, getComponentInvisibleList$lib_core_release(), needBackgroundThread);
        }
    }

    public static /* synthetic */ void getComponentModifyResult$default(Avatar avatar, FUInstanceBundleOPEnum fUInstanceBundleOPEnum, List list, OnAvatarModifyListener onAvatarModifyListener, boolean z4, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z4 = true;
        }
        avatar.getComponentModifyResult(fUInstanceBundleOPEnum, list, onAvatarModifyListener, z4);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.avatar.Color.setColor$default(com.faceunity.core.avatar.avatar.Color, java.lang.String, com.faceunity.core.entity.FUColorRGBData, boolean, int, java.lang.Object):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.avatar.Deformation.setDeformation$default(com.faceunity.core.avatar.avatar.Deformation, java.lang.String, float, boolean, int, java.lang.Object):void */
    private final void initAvatarFromJson(String json) {
        float[] fArr;
        int[][] iArr;
        faceunity.AvatarSetting avatarSettingDecodeAvatarFormJson = getMFUAvatarController$lib_core_release().decodeAvatarFormJson(json);
        if (avatarSettingDecodeAvatarFormJson != null) {
            reentrantLock$lib_core_release(new Avatar$initAvatarFromJson$$inlined$apply$lambda$1(avatarSettingDecodeAvatarFormJson, this));
            String[] strArr = avatarSettingDecodeAvatarFormJson.mColorListName;
            int i10 = 0;
            if (strArr != null && (iArr = avatarSettingDecodeAvatarFormJson.mColorList) != null) {
                int length = strArr.length;
                int i11 = 0;
                int i12 = 0;
                while (i11 < length) {
                    String name = strArr[i11];
                    int i13 = i12 + 1;
                    if (iArr.length > i12) {
                        int[] iArr2 = iArr[i12];
                        l.e(iArr2, "colors[index]");
                        FUColorRGBData fUColorRGBData = new FUColorRGBData(iArr2);
                        Color color = this.color;
                        l.e(name, "name");
                        Color.setColor$default(color, name, fUColorRGBData, false, 4, null);
                    }
                    i11++;
                    i12 = i13;
                }
            }
            String[] strArr2 = avatarSettingDecodeAvatarFormJson.mBoneControllerName;
            if (strArr2 == null || (fArr = avatarSettingDecodeAvatarFormJson.mBoneControllerValue) == null) {
                return;
            }
            int length2 = strArr2.length;
            int i14 = 0;
            while (i10 < length2) {
                String name2 = strArr2[i10];
                int i15 = i14 + 1;
                if (fArr.length > i14) {
                    Deformation deformation = this.deformation;
                    l.e(name2, "name");
                    Deformation.setDeformation$default(deformation, name2, fArr[i14], false, 4, null);
                }
                i10++;
                i14 = i15;
            }
        }
    }

    public static /* synthetic */ void removeAllComponents$default(Avatar avatar, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        avatar.removeAllComponents(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void removeComponent$default(Avatar avatar, FUBundleData fUBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        avatar.removeComponent(fUBundleData, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void replaceComponent$default(Avatar avatar, String str, FUBundleData fUBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        avatar.replaceComponent(str, fUBundleData, z4);
    }

    public static /* synthetic */ void replaceComponentByName$default(Avatar avatar, List list, List list2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        avatar.replaceComponentByName(list, list2, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addComponent(FUBundleData fUBundleData) {
        addComponent$default(this, fUBundleData, false, 2, (Object) null);
    }

    public final FUAAvatarData buildFUAAvatarData$lib_core_release() {
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap = new LinkedHashMap<>();
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap2 = new LinkedHashMap<>();
        ArrayList arrayList = new ArrayList();
        ArrayList<FUAnimationBundleData> arrayList2 = new ArrayList<>();
        ArrayList<FUAnimationBundleData> arrayList3 = new ArrayList<>();
        reentrantLock$lib_core_release(new Avatar$buildFUAAvatarData$1(this, arrayList));
        linkedHashMap.put("setInstanceBodyInvisibleList", new Avatar$buildFUAAvatarData$2(this, getComponentInvisibleList$lib_core_release()));
        this.transForm.loadParams$lib_core_release(linkedHashMap);
        this.animationGraph.loadParams$lib_core_release(linkedHashMap, linkedHashMap2);
        this.animation.loadParams$lib_core_release(arrayList2, arrayList3, linkedHashMap);
        this.blendShape.loadParams$lib_core_release(linkedHashMap);
        this.dynamicBone.loadParams$lib_core_release(linkedHashMap);
        this.eyeFocusToCamera.loadParams$lib_core_release(linkedHashMap);
        this.color.loadParams$lib_core_release(linkedHashMap);
        this.facePup.loadParams$lib_core_release(linkedHashMap);
        this.deformation.loadParams$lib_core_release(linkedHashMap);
        this.processorConfig.loadParams$lib_core_release(linkedHashMap);
        setHasLoaded$lib_core_release(true);
        return new FUAAvatarData(getMAvatarId(), arrayList, arrayList2, linkedHashMap, linkedHashMap2, arrayList3);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Avatar clone() {
        ArrayList<FUBundleData> components = getComponents();
        Avatar avatar = new Avatar(null, 1, 0 == true ? 1 : 0);
        addComponent$default(avatar, (List) components, false, 2, (Object) null);
        avatar.transForm.clone$lib_core_release(this.transForm);
        avatar.animationGraph.clone$lib_core_release(this.animationGraph);
        avatar.animation.clone$lib_core_release(this.animation);
        avatar.blendShape.clone$lib_core_release(this.blendShape);
        avatar.dynamicBone.clone$lib_core_release(this.dynamicBone);
        avatar.eyeFocusToCamera.clone$lib_core_release(this.eyeFocusToCamera);
        avatar.color.clone$lib_core_release(this.color);
        avatar.facePup.clone$lib_core_release(this.facePup);
        avatar.deformation.clone$lib_core_release(this.deformation);
        avatar.processorConfig.clone$lib_core_release(this.processorConfig);
        return avatar;
    }

    @Nullable
    public final String getAvatarJson(String name) {
        l.f(name, "name");
        return getMFUAvatarController$lib_core_release().getInstanceJson(getMAvatarId(), name);
    }

    @Nullable
    public final FUBundleData getComponent(String componentName) {
        Object next;
        l.f(componentName, "componentName");
        this.mComponentsLock.lock();
        try {
            Iterator<T> it = this.mComponents.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (l.a(((FUBundleData) next).getName(), componentName)) {
                    break;
                }
            }
            FUBundleData fUBundleData = (FUBundleData) next;
            this.mComponentsLock.unlock();
            return fUBundleData;
        } catch (Throwable th2) {
            this.mComponentsLock.unlock();
            throw th2;
        }
    }

    @Nullable
    public final FUBundleData getComponentByFileId(String componentFileId) {
        Object next;
        l.f(componentFileId, "componentFileId");
        this.mComponentsLock.lock();
        try {
            Iterator<T> it = this.mComponents.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (l.a(((FUBundleData) next).getFileId(), componentFileId)) {
                    break;
                }
            }
            FUBundleData fUBundleData = (FUBundleData) next;
            this.mComponentsLock.unlock();
            return fUBundleData;
        } catch (Throwable th2) {
            this.mComponentsLock.unlock();
            throw th2;
        }
    }

    @Nullable
    public final FUBundleData getComponentByPath(String componentPath) {
        Object next;
        l.f(componentPath, "componentPath");
        this.mComponentsLock.lock();
        try {
            Iterator<T> it = this.mComponents.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (l.a(((FUBundleData) next).getPath(), componentPath)) {
                    break;
                }
            }
            FUBundleData fUBundleData = (FUBundleData) next;
            this.mComponentsLock.unlock();
            return fUBundleData;
        } catch (Throwable th2) {
            this.mComponentsLock.unlock();
            throw th2;
        }
    }

    @Nullable
    public final FUBundleData getComponentByPathAndSlot(String componentPath, String slot) {
        Object next;
        l.f(componentPath, "componentPath");
        this.mComponentsLock.lock();
        try {
            Iterator<T> it = this.mComponents.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                FUBundleData fUBundleData = (FUBundleData) next;
                if (l.a(fUBundleData.getPath(), componentPath) && l.a(fUBundleData.getSlot(), slot)) {
                    break;
                }
            }
            FUBundleData fUBundleData2 = (FUBundleData) next;
            this.mComponentsLock.unlock();
            return fUBundleData2;
        } catch (Throwable th2) {
            this.mComponentsLock.unlock();
            throw th2;
        }
    }

    public final int[] getComponentInvisibleList$lib_core_release() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        reentrantLock$lib_core_release(new Avatar$getComponentInvisibleList$1(this, linkedHashSet));
        return u.r0(linkedHashSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Nullable
    public final FUAvatarComponentModifyResult getComponentModifyResult(FUInstanceBundleOPEnum operation, List<String> componentFileIds) {
        l.f(operation, "operation");
        l.f(componentFileIds, "componentFileIds");
        return getMFUAvatarController$lib_core_release().getInstanceModifyTestResult(getMAvatarId(), operation, componentFileIds);
    }

    public final ArrayList<FUBundleData> getComponents() {
        this.mComponentsLock.lock();
        try {
            return new ArrayList<>(this.mComponents);
        } finally {
            this.mComponentsLock.unlock();
        }
    }

    public final ArrayList<FUBundleData> getMComponents$lib_core_release() {
        return this.mComponents;
    }

    public final void reentrantLock$lib_core_release(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        this.mComponentsLock.lock();
        try {
            unit.invoke();
        } finally {
            this.mComponentsLock.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeAllComponents() {
        removeAllComponents$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeComponent(FUBundleData fUBundleData) {
        removeComponent$default(this, fUBundleData, false, 2, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void replaceComponent(FUBundleData fUBundleData, FUBundleData fUBundleData2) {
        replaceComponent$default(this, fUBundleData, fUBundleData2, false, 4, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void replaceComponentByName(List<String> list, List<? extends FUBundleData> list2) {
        replaceComponentByName$default(this, list, list2, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Avatar(String str) {
        this.mComponents = new ArrayList<>();
        this.mComponentsLock = new ReentrantLock(true);
        AnimationGraph animationGraph = new AnimationGraph();
        this.animationGraph = animationGraph;
        Animation animation = new Animation();
        this.animation = animation;
        TransForm transForm = new TransForm();
        this.transForm = transForm;
        BlendShape blendShape = new BlendShape();
        this.blendShape = blendShape;
        Color color = new Color(this);
        this.color = color;
        Deformation deformation = new Deformation();
        this.deformation = deformation;
        DynamicBone dynamicBone = new DynamicBone();
        this.dynamicBone = dynamicBone;
        EyeFocusToCamera eyeFocusToCamera = new EyeFocusToCamera();
        this.eyeFocusToCamera = eyeFocusToCamera;
        FacePup facePup = new FacePup();
        this.facePup = facePup;
        ProcessorConfig processorConfig = new ProcessorConfig();
        this.processorConfig = processorConfig;
        setMAvatarId$lib_core_release(System.nanoTime());
        animationGraph.setMAvatarId$lib_core_release(getMAvatarId());
        animation.setMAvatarId$lib_core_release(getMAvatarId());
        animation.setMAnimationGraph$lib_core_release(animationGraph);
        transForm.setMAvatarId$lib_core_release(getMAvatarId());
        blendShape.setMAvatarId$lib_core_release(getMAvatarId());
        color.setMAvatarId$lib_core_release(getMAvatarId());
        deformation.setMAvatarId$lib_core_release(getMAvatarId());
        dynamicBone.setMAvatarId$lib_core_release(getMAvatarId());
        eyeFocusToCamera.setMAvatarId$lib_core_release(getMAvatarId());
        facePup.setMAvatarId$lib_core_release(getMAvatarId());
        processorConfig.setMAvatarId$lib_core_release(getMAvatarId());
        if (str != null) {
            initAvatarFromJson(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void addComponent$default(Avatar avatar, List list, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        avatar.addComponent((List<? extends FUBundleData>) list, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void removeComponent$default(Avatar avatar, List list, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        avatar.removeComponent((List<? extends FUBundleData>) list, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void replaceComponent$default(Avatar avatar, FUBundleData fUBundleData, FUBundleData fUBundleData2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        avatar.replaceComponent(fUBundleData, fUBundleData2, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void addComponent(List<? extends FUBundleData> list) {
        addComponent$default(this, (List) list, false, 2, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void getComponentModifyResult(FUInstanceBundleOPEnum operation, List<String> componentFileIds, OnAvatarModifyListener listener, boolean needBackgroundThread) {
        l.f(operation, "operation");
        l.f(componentFileIds, "componentFileIds");
        l.f(listener, "listener");
        getMFUAvatarController$lib_core_release().getInstanceModifyTestResult(getMAvatarId(), operation, componentFileIds, listener, needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void removeAllComponents(boolean needBackgroundThread) {
        replaceComponent(getComponents(), new ArrayList(), needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void removeComponent(List<? extends FUBundleData> list) {
        removeComponent$default(this, (List) list, false, 2, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void replaceComponent(String str, FUBundleData fUBundleData) {
        replaceComponent$default(this, str, fUBundleData, false, 4, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void replaceComponentByName(List<String> oldComponentNames, List<? extends FUBundleData> newComponents, boolean needBackgroundThread) {
        l.f(oldComponentNames, "oldComponentNames");
        l.f(newComponents, "newComponents");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = oldComponentNames.iterator();
        while (it.hasNext()) {
            FUBundleData component = getComponent((String) it.next());
            if (component != null) {
                arrayList.add(component);
            }
        }
        replaceComponent(arrayList, newComponents, needBackgroundThread);
    }

    public static /* synthetic */ void replaceComponent$default(Avatar avatar, List list, List list2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        avatar.replaceComponent((List<? extends FUBundleData>) list, (List<? extends FUBundleData>) list2, z4);
    }

    public final void addComponent(FUBundleData component, boolean needBackgroundThread) {
        l.f(component, "component");
        replaceComponent((FUBundleData) null, component, needBackgroundThread);
    }

    public final void removeComponent(FUBundleData component, boolean needBackgroundThread) {
        l.f(component, "component");
        replaceComponent(component, (FUBundleData) null, needBackgroundThread);
    }

    public final void replaceComponent(List<? extends FUBundleData> list, List<? extends FUBundleData> list2) {
        replaceComponent$default(this, (List) list, (List) list2, false, 4, (Object) null);
    }

    public final void addComponent(List<? extends FUBundleData> components, boolean needBackgroundThread) {
        l.f(components, "components");
        replaceComponent(new ArrayList(), components, needBackgroundThread);
    }

    public final void removeComponent(List<? extends FUBundleData> components, boolean needBackgroundThread) {
        l.f(components, "components");
        replaceComponent(components, new ArrayList(), needBackgroundThread);
    }

    public final void replaceComponent(String oldComponentName, FUBundleData newComponent, boolean needBackgroundThread) {
        l.f(oldComponentName, "oldComponentName");
        replaceComponent(getComponent(oldComponentName), newComponent, needBackgroundThread);
    }

    public final void replaceComponent(FUBundleData oldComponent, FUBundleData newComponent, boolean needBackgroundThread) {
        if (l.a(oldComponent, newComponent)) {
            StringBuilder sb2 = new StringBuilder("replaceComponent failed  oldComponent == newComponent   oldComponent:");
            sb2.append(oldComponent != null ? oldComponent.getPath() : null);
            FULogger.w(TAG, sb2.toString());
        } else {
            if (oldComponent != null && newComponent != null && oldComponent.isEqual(newComponent)) {
                FULogger.w(TAG, "replaceComponent failed  oldComponent isEqual newComponent   newComponent:" + newComponent.getPath());
                return;
            }
            HashMap<String, FUBundleData> map = new HashMap<>();
            HashMap<String, FUBundleData> map2 = new HashMap<>();
            if (oldComponent != null) {
                map.put(oldComponent.getDataMark(), oldComponent);
            }
            if (newComponent != null) {
                map2.put(newComponent.getDataMark(), newComponent);
            }
            doReplaceAvatarBundle(map, map2, needBackgroundThread);
        }
    }

    public final void replaceComponent(List<? extends FUBundleData> oldComponents, List<? extends FUBundleData> newComponents, boolean needBackgroundThread) {
        l.f(oldComponents, "oldComponents");
        l.f(newComponents, "newComponents");
        if (oldComponents.isEmpty() && newComponents.isEmpty()) {
            FULogger.w(TAG, "replaceComponent failed  oldComponents and newComponents size==0");
            return;
        }
        HashMap<String, FUBundleData> map = new HashMap<>();
        HashMap<String, FUBundleData> map2 = new HashMap<>();
        List<? extends FUBundleData> list = oldComponents;
        for (FUBundleData fUBundleData : list) {
            map.put(fUBundleData.getDataMark(), fUBundleData);
        }
        List<? extends FUBundleData> list2 = newComponents;
        for (FUBundleData fUBundleData2 : list2) {
            map2.put(fUBundleData2.getDataMark(), fUBundleData2);
        }
        for (FUBundleData fUBundleData3 : list2) {
            if (map.containsKey(fUBundleData3.getDataMark())) {
                map.remove(fUBundleData3.getDataMark());
            }
        }
        for (FUBundleData fUBundleData4 : list) {
            if (map2.containsKey(fUBundleData4.getDataMark())) {
                map2.remove(fUBundleData4.getDataMark());
            }
        }
        doReplaceAvatarBundle(map, map2, needBackgroundThread);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r2v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r1v0 java.lang.String))
     A[MD:(java.lang.String):void (m)] (LINE:28) call: com.faceunity.core.avatar.model.Avatar.<init>(java.lang.String):void type: THIS */
    public /* synthetic */ Avatar(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }
}
