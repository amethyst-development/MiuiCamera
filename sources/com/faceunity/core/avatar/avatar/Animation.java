package com.faceunity.core.avatar.avatar;

import We.s;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUEmotionBundleData;
import com.faceunity.toolbox.utils.FUDecimalUtils;
import com.faceunity.toolbox.utils.FULogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 m2\u00020\u0001:\u0001mB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\fH\u0007¢\u0006\u0004\b\n\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u0017J'\u0010\u001b\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010 \u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b \u0010!J5\u0010 \u001a\u00020\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b \u0010$J!\u0010%\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b%\u0010\u0017J!\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b%\u0010'J\u0019\u0010(\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b(\u0010\u001dJ\u0019\u0010)\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b)\u0010\u001dJ\u0019\u0010*\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b*\u0010\u001dJ\u0019\u0010+\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b+\u0010\u001dJ\u0015\u0010-\u001a\u00020,2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020/2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b0\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\u00152\u0006\u00105\u001a\u0002022\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b6\u00107Jo\u0010A\u001a\u00020\u00152\u0016\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0016\u00109\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062.\u0010>\u001a*\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150<0:j\u0014\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150<`=H\u0000¢\u0006\u0004\b?\u0010@J\u0017\u0010D\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\bB\u0010CJ\u001d\u0010H\u001a\u00020\u00152\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00150<H\u0000¢\u0006\u0004\bF\u0010GJ_\u0010M\u001a\u00020\u00152\"\u0010K\u001a\u001e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00050Ij\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u0005`J2\"\u0010L\u001a\u001e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00050Ij\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u0005`J2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\bP\u0010\u0017R\"\u0010R\u001a\u00020Q8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR*\u0010X\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010\bR$\u0010[\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010\u000f\"\u0004\b^\u0010_R$\u0010`\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010\u0012\"\u0004\bc\u0010dR\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010h\u001a\u0004\u0018\u0001028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u00104\"\u0004\bk\u0010l¨\u0006n"}, d2 = {"Lcom/faceunity/core/avatar/avatar/Animation;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "Ljava/util/ArrayList;", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "Lkotlin/collections/ArrayList;", "getAnimations", "()Ljava/util/ArrayList;", "animation", "containsAnimation", "(Lcom/faceunity/core/entity/FUAnimationBundleData;)Lcom/faceunity/core/entity/FUAnimationBundleData;", "Lcom/faceunity/core/entity/FUEmotionBundleData;", "(Lcom/faceunity/core/entity/FUEmotionBundleData;)Lcom/faceunity/core/entity/FUEmotionBundleData;", "getCurrentAnimation", "()Lcom/faceunity/core/entity/FUAnimationBundleData;", "getCurrentDefaultNodeAnimation", "getCurrentEmotion", "()Lcom/faceunity/core/entity/FUEmotionBundleData;", "", "needBackgroundThread", "LWe/s;", "addAnimation", "(Lcom/faceunity/core/entity/FUAnimationBundleData;Z)V", "", "animations", "(Ljava/util/List;Z)V", "removeAnimation", "removeAllAnimations", "(Z)V", "oldAnimation", "newAnimation", "replaceAnimation", "(Lcom/faceunity/core/entity/FUAnimationBundleData;Lcom/faceunity/core/entity/FUAnimationBundleData;Z)V", "oldAnimations", "newAnimations", "(Ljava/util/List;Ljava/util/List;Z)V", "playAnimation", "emotion", "(Lcom/faceunity/core/entity/FUEmotionBundleData;Z)V", "startCurrentAnimation", "pauseCurrentAnimation", "stopCurrentAnimation", "resetCurrentAnimation", "", "getAnimationFrameNumber", "(Lcom/faceunity/core/entity/FUAnimationBundleData;)I", "", "getAnimationFps", "(Lcom/faceunity/core/entity/FUAnimationBundleData;)F", "", "getUVAnimArray", "()[I", "animArray", "setUVAnimArray", "([IZ)V", "bundles", "currentAnimationData", "Ljava/util/LinkedHashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/LinkedHashMap;)V", "loadParams", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/Animation;)V", "clone", "unit", "reentrantLock$lib_core_release", "(Llf/a;)V", "reentrantLock", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "oldAnimationsMap", "newAnimationsMap", "doReplaceAvatarAnimation", "(Ljava/util/HashMap;Ljava/util/HashMap;Z)V", "data", "doPlayAvatarAnimation", "Lcom/faceunity/core/avatar/avatar/AnimationGraph;", "mAnimationGraph", "Lcom/faceunity/core/avatar/avatar/AnimationGraph;", "getMAnimationGraph$lib_core_release", "()Lcom/faceunity/core/avatar/avatar/AnimationGraph;", "setMAnimationGraph$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/AnimationGraph;)V", "mAnimations", "Ljava/util/ArrayList;", "getMAnimations$lib_core_release", "mCurrentAnimation", "Lcom/faceunity/core/entity/FUAnimationBundleData;", "getMCurrentAnimation$lib_core_release", "setMCurrentAnimation$lib_core_release", "(Lcom/faceunity/core/entity/FUAnimationBundleData;)V", "mCurrentEmotion", "Lcom/faceunity/core/entity/FUEmotionBundleData;", "getMCurrentEmotion$lib_core_release", "setMCurrentEmotion$lib_core_release", "(Lcom/faceunity/core/entity/FUEmotionBundleData;)V", "Ljava/util/concurrent/locks/ReentrantLock;", "mAnimationLock", "Ljava/util/concurrent/locks/ReentrantLock;", "mUVAnimArray", "[I", "getMUVAnimArray$lib_core_release", "setMUVAnimArray$lib_core_release", "([I)V", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class Animation extends BaseAvatarAttribute {
    public static final String TAG = "KIT_AvatarAnimation";
    public AnimationGraph mAnimationGraph;
    private volatile FUAnimationBundleData mCurrentAnimation;
    private volatile FUEmotionBundleData mCurrentEmotion;
    private int[] mUVAnimArray;
    private final ArrayList<FUAnimationBundleData> mAnimations = new ArrayList<>();
    private final ReentrantLock mAnimationLock = new ReentrantLock(true);

    /* JADX INFO: renamed from: com.faceunity.core.avatar.avatar.Animation$doReplaceAvatarAnimation$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ ArrayList $addAnimations;
        final /* synthetic */ HashMap $newAnimationsMap;
        final /* synthetic */ HashMap $oldAnimationsMap;
        final /* synthetic */ ArrayList $removeAnimations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HashMap map, ArrayList arrayList, HashMap map2, ArrayList arrayList2) {
            super(0);
            this.$oldAnimationsMap = map;
            this.$removeAnimations = arrayList;
            this.$newAnimationsMap = map2;
            this.$addAnimations = arrayList2;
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
            Iterator it = this.$oldAnimationsMap.entrySet().iterator();
            while (it.hasNext()) {
                FUAnimationBundleData fUAnimationBundleDataContainsAnimation = Animation.this.containsAnimation((FUAnimationBundleData) ((Map.Entry) it.next()).getValue());
                if (fUAnimationBundleDataContainsAnimation != null) {
                    Animation.this.getMAnimations$lib_core_release().remove(fUAnimationBundleDataContainsAnimation);
                    this.$removeAnimations.add(fUAnimationBundleDataContainsAnimation);
                    if (l.a(Animation.this.getMCurrentAnimation$lib_core_release(), fUAnimationBundleDataContainsAnimation)) {
                        Animation.this.setMCurrentAnimation$lib_core_release(null);
                    }
                    if (l.a(Animation.this.getMCurrentEmotion$lib_core_release(), fUAnimationBundleDataContainsAnimation)) {
                        Animation.this.setMCurrentEmotion$lib_core_release(null);
                    }
                }
            }
            Iterator it2 = this.$newAnimationsMap.entrySet().iterator();
            while (it2.hasNext()) {
                FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) ((Map.Entry) it2.next()).getValue();
                if (Animation.this.containsAnimation(fUAnimationBundleData) == null) {
                    Animation.this.getMAnimations$lib_core_release().add(fUAnimationBundleData);
                    this.$addAnimations.add(fUAnimationBundleData);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.avatar.Animation$playAnimation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C16481 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ FUAnimationBundleData $animation;
        final /* synthetic */ FUAnimationBundleData $cacheAnimation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16481(FUAnimationBundleData fUAnimationBundleData, FUAnimationBundleData fUAnimationBundleData2) {
            super(0);
            this.$cacheAnimation = fUAnimationBundleData;
            this.$animation = fUAnimationBundleData2;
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
            Animation animation = Animation.this;
            FUAnimationBundleData fUAnimationBundleData = this.$cacheAnimation;
            if (fUAnimationBundleData == null) {
                animation.getMAnimations$lib_core_release().add(this.$animation);
                fUAnimationBundleData = this.$animation;
            }
            animation.setMCurrentAnimation$lib_core_release(fUAnimationBundleData);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.avatar.Animation$playAnimation$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass2 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ FUEmotionBundleData $cacheEmotion;
        final /* synthetic */ FUEmotionBundleData $emotion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FUEmotionBundleData fUEmotionBundleData, FUEmotionBundleData fUEmotionBundleData2) {
            super(0);
            this.$cacheEmotion = fUEmotionBundleData;
            this.$emotion = fUEmotionBundleData2;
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
            Animation animation = Animation.this;
            FUEmotionBundleData fUEmotionBundleData = this.$cacheEmotion;
            if (fUEmotionBundleData == null) {
                animation.getMAnimations$lib_core_release().add(this.$emotion);
                fUEmotionBundleData = this.$emotion;
            }
            animation.setMCurrentEmotion$lib_core_release(fUEmotionBundleData);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void addAnimation$default(Animation animation, FUAnimationBundleData fUAnimationBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        animation.addAnimation(fUAnimationBundleData, z4);
    }

    private final void doPlayAvatarAnimation(FUAnimationBundleData data, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().playAvatarAnimation(getMAvatarId(), data, needBackgroundThread);
        }
    }

    private final void doReplaceAvatarAnimation(HashMap<String, FUAnimationBundleData> oldAnimationsMap, HashMap<String, FUAnimationBundleData> newAnimationsMap, boolean needBackgroundThread) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        reentrantLock$lib_core_release(new AnonymousClass1(oldAnimationsMap, arrayList, newAnimationsMap, arrayList2));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().replaceAvatarAnimationData(getMAvatarId(), arrayList, arrayList2, needBackgroundThread);
        }
    }

    public static /* synthetic */ void pauseCurrentAnimation$default(Animation animation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        animation.pauseCurrentAnimation(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void playAnimation$default(Animation animation, FUAnimationBundleData fUAnimationBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        animation.playAnimation(fUAnimationBundleData, z4);
    }

    public static /* synthetic */ void removeAllAnimations$default(Animation animation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        animation.removeAllAnimations(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void removeAnimation$default(Animation animation, FUAnimationBundleData fUAnimationBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        animation.removeAnimation(fUAnimationBundleData, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void replaceAnimation$default(Animation animation, FUAnimationBundleData fUAnimationBundleData, FUAnimationBundleData fUAnimationBundleData2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        animation.replaceAnimation(fUAnimationBundleData, fUAnimationBundleData2, z4);
    }

    public static /* synthetic */ void resetCurrentAnimation$default(Animation animation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        animation.resetCurrentAnimation(z4);
    }

    public static /* synthetic */ void setUVAnimArray$default(Animation animation, int[] iArr, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        animation.setUVAnimArray(iArr, z4);
    }

    public static /* synthetic */ void startCurrentAnimation$default(Animation animation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        animation.startCurrentAnimation(z4);
    }

    public static /* synthetic */ void stopCurrentAnimation$default(Animation animation, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        animation.stopCurrentAnimation(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addAnimation(FUAnimationBundleData fUAnimationBundleData) {
        addAnimation$default(this, fUAnimationBundleData, false, 2, (Object) null);
    }

    public final void clone$lib_core_release(Animation animation) {
        l.f(animation, "animation");
        reentrantLock$lib_core_release(new Animation$clone$1(this, animation));
        this.mCurrentAnimation = animation.mCurrentAnimation;
        this.mCurrentEmotion = animation.mCurrentEmotion;
        int[] iArr = animation.mUVAnimArray;
        if (iArr != null) {
            this.mUVAnimArray = FUDecimalUtils.copyArray(iArr);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final FUAnimationBundleData containsAnimation(FUAnimationBundleData animation) {
        Object next;
        l.f(animation, "animation");
        this.mAnimationLock.lock();
        try {
            Iterator<T> it = this.mAnimations.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) next;
                if (l.a(fUAnimationBundleData, animation) || fUAnimationBundleData.isEqual(animation)) {
                    break;
                }
            }
            FUAnimationBundleData fUAnimationBundleData2 = (FUAnimationBundleData) next;
            this.mAnimationLock.unlock();
            return fUAnimationBundleData2;
        } catch (Throwable th2) {
            this.mAnimationLock.unlock();
            throw th2;
        }
    }

    public final float getAnimationFps(FUAnimationBundleData animation) {
        l.f(animation, "animation");
        return getMFUAvatarController$lib_core_release().getInstanceAnimationFps(animation);
    }

    public final int getAnimationFrameNumber(FUAnimationBundleData animation) {
        l.f(animation, "animation");
        return getMFUAvatarController$lib_core_release().getInstanceAnimationFrameNumber(animation);
    }

    public final ArrayList<FUAnimationBundleData> getAnimations() {
        this.mAnimationLock.lock();
        try {
            return new ArrayList<>(this.mAnimations);
        } finally {
            this.mAnimationLock.unlock();
        }
    }

    /* JADX INFO: renamed from: getCurrentAnimation, reason: from getter */
    public final FUAnimationBundleData getMCurrentAnimation() {
        return this.mCurrentAnimation;
    }

    public final FUAnimationBundleData getCurrentDefaultNodeAnimation() {
        return this.mCurrentAnimation;
    }

    /* JADX INFO: renamed from: getCurrentEmotion, reason: from getter */
    public final FUEmotionBundleData getMCurrentEmotion() {
        return this.mCurrentEmotion;
    }

    public final AnimationGraph getMAnimationGraph$lib_core_release() {
        AnimationGraph animationGraph = this.mAnimationGraph;
        if (animationGraph != null) {
            return animationGraph;
        }
        l.n("mAnimationGraph");
        throw null;
    }

    public final ArrayList<FUAnimationBundleData> getMAnimations$lib_core_release() {
        return this.mAnimations;
    }

    public final FUAnimationBundleData getMCurrentAnimation$lib_core_release() {
        return this.mCurrentAnimation;
    }

    public final FUEmotionBundleData getMCurrentEmotion$lib_core_release() {
        return this.mCurrentEmotion;
    }

    /* JADX INFO: renamed from: getMUVAnimArray$lib_core_release, reason: from getter */
    public final int[] getMUVAnimArray() {
        return this.mUVAnimArray;
    }

    public final int[] getUVAnimArray() {
        return this.mUVAnimArray;
    }

    public final void loadParams$lib_core_release(ArrayList<FUAnimationBundleData> bundles, ArrayList<FUAnimationBundleData> currentAnimationData, LinkedHashMap<String, InterfaceC2906a<s>> params) {
        FUAnimationBundleData fUAnimationBundleData;
        l.f(bundles, "bundles");
        l.f(currentAnimationData, "currentAnimationData");
        l.f(params, "params");
        reentrantLock$lib_core_release(new Animation$loadParams$1(this, bundles));
        AnimationGraph animationGraph = this.mAnimationGraph;
        if (animationGraph == null) {
            l.n("mAnimationGraph");
            throw null;
        }
        if (animationGraph.getMCurrentLogicIndex() == 0 && (fUAnimationBundleData = this.mCurrentAnimation) != null) {
            currentAnimationData.add(fUAnimationBundleData);
        }
        FUEmotionBundleData fUEmotionBundleData = this.mCurrentEmotion;
        if (fUEmotionBundleData != null) {
            currentAnimationData.add(fUEmotionBundleData);
        }
        int[] iArr = this.mUVAnimArray;
        if (iArr != null) {
            params.put(getMAvatarId() + "_setInstanceUVAnimArray", new Animation$loadParams$$inlined$let$lambda$1(iArr, this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void pauseCurrentAnimation() {
        pauseCurrentAnimation$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void playAnimation(FUAnimationBundleData fUAnimationBundleData) {
        playAnimation$default(this, fUAnimationBundleData, false, 2, (Object) null);
    }

    public final void reentrantLock$lib_core_release(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        this.mAnimationLock.lock();
        try {
            unit.invoke();
        } finally {
            this.mAnimationLock.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeAllAnimations() {
        removeAllAnimations$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeAnimation(FUAnimationBundleData fUAnimationBundleData) {
        removeAnimation$default(this, fUAnimationBundleData, false, 2, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void replaceAnimation(FUAnimationBundleData fUAnimationBundleData, FUAnimationBundleData fUAnimationBundleData2) {
        replaceAnimation$default(this, fUAnimationBundleData, fUAnimationBundleData2, false, 4, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void resetCurrentAnimation() {
        resetCurrentAnimation$default(this, false, 1, null);
    }

    public final void setMAnimationGraph$lib_core_release(AnimationGraph animationGraph) {
        l.f(animationGraph, "<set-?>");
        this.mAnimationGraph = animationGraph;
    }

    public final void setMCurrentAnimation$lib_core_release(FUAnimationBundleData fUAnimationBundleData) {
        this.mCurrentAnimation = fUAnimationBundleData;
    }

    public final void setMCurrentEmotion$lib_core_release(FUEmotionBundleData fUEmotionBundleData) {
        this.mCurrentEmotion = fUEmotionBundleData;
    }

    public final void setMUVAnimArray$lib_core_release(int[] iArr) {
        this.mUVAnimArray = iArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setUVAnimArray(int[] iArr) {
        setUVAnimArray$default(this, iArr, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void startCurrentAnimation() {
        startCurrentAnimation$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void stopCurrentAnimation() {
        stopCurrentAnimation$default(this, false, 1, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void addAnimation$default(Animation animation, List list, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        animation.addAnimation((List<? extends FUAnimationBundleData>) list, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void playAnimation$default(Animation animation, FUEmotionBundleData fUEmotionBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        animation.playAnimation(fUEmotionBundleData, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void removeAnimation$default(Animation animation, List list, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        animation.removeAnimation((List<? extends FUAnimationBundleData>) list, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void replaceAnimation$default(Animation animation, List list, List list2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        animation.replaceAnimation((List<? extends FUAnimationBundleData>) list, (List<? extends FUAnimationBundleData>) list2, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void addAnimation(List<? extends FUAnimationBundleData> list) {
        addAnimation$default(this, (List) list, false, 2, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void pauseCurrentAnimation(boolean needBackgroundThread) {
        getMFUAvatarController$lib_core_release().pauseInstanceAnimation(getMAvatarId(), needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void playAnimation(FUEmotionBundleData fUEmotionBundleData) {
        playAnimation$default(this, fUEmotionBundleData, false, 2, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void removeAllAnimations(boolean needBackgroundThread) {
        replaceAnimation(getAnimations(), new ArrayList(), needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void removeAnimation(List<? extends FUAnimationBundleData> list) {
        removeAnimation$default(this, (List) list, false, 2, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void replaceAnimation(List<? extends FUAnimationBundleData> list, List<? extends FUAnimationBundleData> list2) {
        replaceAnimation$default(this, (List) list, (List) list2, false, 4, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void resetCurrentAnimation(boolean needBackgroundThread) {
        getMFUAvatarController$lib_core_release().resetInstanceAnimation(getMAvatarId(), needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setUVAnimArray(int[] animArray, boolean needBackgroundThread) {
        l.f(animArray, "animArray");
        this.mUVAnimArray = animArray;
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceUVAnimArray(getMAvatarId(), animArray, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void startCurrentAnimation(boolean needBackgroundThread) {
        getMFUAvatarController$lib_core_release().startInstanceAnimation(getMAvatarId(), needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void stopCurrentAnimation(boolean needBackgroundThread) {
        getMFUAvatarController$lib_core_release().stopInstanceAnimation(getMAvatarId(), needBackgroundThread);
    }

    public final void addAnimation(FUAnimationBundleData animation, boolean needBackgroundThread) {
        l.f(animation, "animation");
        replaceAnimation((FUAnimationBundleData) null, animation, needBackgroundThread);
    }

    public final void playAnimation(FUAnimationBundleData animation, boolean needBackgroundThread) {
        l.f(animation, "animation");
        if (!animation.isDefaultNode()) {
            FULogger.w(TAG, "playAnimation failed  animation is not DefaultNode   animation:" + animation.getPath());
            return;
        }
        if (!getHasLoaded()) {
            AnimationGraph animationGraph = this.mAnimationGraph;
            if (animationGraph != null) {
                animationGraph.setAnimationGraphParam("BaseBlendNodeActiveIndex", 0, needBackgroundThread);
                reentrantLock$lib_core_release(new C16481(containsAnimation(animation), animation));
                return;
            } else {
                l.n("mAnimationGraph");
                throw null;
            }
        }
        FUAnimationBundleData fUAnimationBundleDataContainsAnimation = containsAnimation(animation);
        if (fUAnimationBundleDataContainsAnimation == null) {
            this.mCurrentAnimation = animation;
            HashMap<String, FUAnimationBundleData> map = new HashMap<>();
            map.put(animation.getDataMark(), animation);
            doReplaceAvatarAnimation(new HashMap<>(), map, needBackgroundThread);
            doPlayAvatarAnimation(animation, needBackgroundThread);
            return;
        }
        this.mCurrentAnimation = fUAnimationBundleDataContainsAnimation;
        doPlayAvatarAnimation(fUAnimationBundleDataContainsAnimation, needBackgroundThread);
    }

    public final void removeAnimation(FUAnimationBundleData animation, boolean needBackgroundThread) {
        l.f(animation, "animation");
        replaceAnimation(animation, (FUAnimationBundleData) null, needBackgroundThread);
    }

    public final void replaceAnimation(FUAnimationBundleData oldAnimation, FUAnimationBundleData newAnimation, boolean needBackgroundThread) {
        if (l.a(oldAnimation, newAnimation)) {
            StringBuilder sb2 = new StringBuilder("replaceAnimation failed  oldAnimation == newAnimation   animation:");
            sb2.append(newAnimation != null ? newAnimation.getPath() : null);
            FULogger.w(TAG, sb2.toString());
        } else {
            if (oldAnimation != null && newAnimation != null && oldAnimation.isEqual(newAnimation)) {
                FULogger.w(TAG, "replaceAnimation failed  oldAnimation.isEqual(newAnimation)   animation:" + newAnimation.getPath());
                return;
            }
            HashMap<String, FUAnimationBundleData> map = new HashMap<>();
            HashMap<String, FUAnimationBundleData> map2 = new HashMap<>();
            if (oldAnimation != null) {
                map2.put(oldAnimation.getDataMark(), oldAnimation);
            }
            if (newAnimation != null) {
                map.put(newAnimation.getDataMark(), newAnimation);
            }
            doReplaceAvatarAnimation(map2, map, needBackgroundThread);
        }
    }

    public final void addAnimation(List<? extends FUAnimationBundleData> animations, boolean needBackgroundThread) {
        l.f(animations, "animations");
        replaceAnimation(new ArrayList(), animations, needBackgroundThread);
    }

    public final void removeAnimation(List<? extends FUAnimationBundleData> animations, boolean needBackgroundThread) {
        l.f(animations, "animations");
        replaceAnimation(animations, new ArrayList(), needBackgroundThread);
    }

    public final FUEmotionBundleData containsAnimation(FUEmotionBundleData animation) {
        l.f(animation, "animation");
        this.mAnimationLock.lock();
        try {
            for (FUAnimationBundleData fUAnimationBundleData : this.mAnimations) {
                if (!(fUAnimationBundleData instanceof FUEmotionBundleData) || (!l.a(fUAnimationBundleData, animation) && !((FUEmotionBundleData) fUAnimationBundleData).isEqual(animation))) {
                }
                FUEmotionBundleData fUEmotionBundleData = (FUEmotionBundleData) fUAnimationBundleData;
                this.mAnimationLock.unlock();
                return fUEmotionBundleData;
            }
            this.mAnimationLock.unlock();
            return null;
        } catch (Throwable th2) {
            this.mAnimationLock.unlock();
            throw th2;
        }
    }

    public final void replaceAnimation(List<? extends FUAnimationBundleData> oldAnimations, List<? extends FUAnimationBundleData> newAnimations, boolean needBackgroundThread) {
        l.f(oldAnimations, "oldAnimations");
        l.f(newAnimations, "newAnimations");
        if (oldAnimations.isEmpty() && newAnimations.isEmpty()) {
            FULogger.w(TAG, "replaceAnimation failed  oldAnimations and newAnimations size==0");
            return;
        }
        HashMap<String, FUAnimationBundleData> map = new HashMap<>();
        HashMap<String, FUAnimationBundleData> map2 = new HashMap<>();
        List<? extends FUAnimationBundleData> list = oldAnimations;
        for (FUAnimationBundleData fUAnimationBundleData : list) {
            map.put(fUAnimationBundleData.getDataMark(), fUAnimationBundleData);
        }
        List<? extends FUAnimationBundleData> list2 = newAnimations;
        for (FUAnimationBundleData fUAnimationBundleData2 : list2) {
            map2.put(fUAnimationBundleData2.getDataMark(), fUAnimationBundleData2);
        }
        for (FUAnimationBundleData fUAnimationBundleData3 : list2) {
            if (map.containsKey(fUAnimationBundleData3.getDataMark())) {
                map.remove(fUAnimationBundleData3.getDataMark());
            }
        }
        for (FUAnimationBundleData fUAnimationBundleData4 : list) {
            if (map2.containsKey(fUAnimationBundleData4.getDataMark())) {
                map2.remove(fUAnimationBundleData4.getDataMark());
            }
        }
        doReplaceAvatarAnimation(map, map2, needBackgroundThread);
    }

    public final void playAnimation(FUEmotionBundleData emotion, boolean needBackgroundThread) {
        l.f(emotion, "emotion");
        if (!getHasLoaded()) {
            reentrantLock$lib_core_release(new AnonymousClass2(containsAnimation(emotion), emotion));
            return;
        }
        FUEmotionBundleData fUEmotionBundleDataContainsAnimation = containsAnimation(emotion);
        if (fUEmotionBundleDataContainsAnimation == null) {
            this.mCurrentEmotion = emotion;
            HashMap<String, FUAnimationBundleData> map = new HashMap<>();
            map.put(emotion.getDataMark(), emotion);
            doReplaceAvatarAnimation(new HashMap<>(), map, needBackgroundThread);
            doPlayAvatarAnimation(emotion, needBackgroundThread);
            return;
        }
        this.mCurrentEmotion = fUEmotionBundleDataContainsAnimation;
        doPlayAvatarAnimation(fUEmotionBundleDataContainsAnimation, needBackgroundThread);
    }
}
