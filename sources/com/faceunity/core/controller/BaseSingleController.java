package com.faceunity.core.controller;

import Ag.a;
import We.f;
import We.s;
import Xe.u;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.faceunity.core.FURenderConstants;
import com.faceunity.core.bundle.FUBundleManager;
import com.faceunity.core.controller.base.ModelDataConverter;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.entity.FUModelCompareData;
import com.faceunity.core.entity.FUTextureImageData;
import com.faceunity.core.listener.OnExecuteListener;
import com.faceunity.core.schedule.FUThreadSchedule;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.file.FUFileUtils;
import com.faceunity.toolbox.media.FUMediaUtils;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.onetrack.api.al;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 w2\u00020\u0001:\u0001wB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u001a\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0013H\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b \u0010\"J'\u0010$\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b$\u0010%J7\u0010*\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0013H\u0004¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0011H\u0004¢\u0006\u0004\b,\u0010-J\u001d\u00100\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J%\u00104\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0001¢\u0006\u0004\b4\u00105J9\u00104\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\"\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000106j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001`7¢\u0006\u0004\b4\u00109J'\u0010:\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0001H\u0004¢\u0006\u0004\b:\u0010;J+\u0010>\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070<H\u0004¢\u0006\u0004\b>\u0010?J+\u0010@\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070<H\u0004¢\u0006\u0004\b@\u0010?J+\u0010A\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070<H\u0004¢\u0006\u0004\bA\u0010?J\u000f\u0010C\u001a\u00020\u0007H\u0010¢\u0006\u0004\bB\u0010\u0003J#\u0010H\u001a\u00020\u00072\u0006\u0010E\u001a\u00020D2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bL\u0010KJ\u0017\u0010M\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bM\u0010KJ\u0017\u0010N\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bN\u0010KJ\u0017\u0010O\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bO\u0010KJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bP\u0010KJ\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bQ\u0010KJ\u0017\u0010R\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bR\u0010KJ\u0017\u0010S\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bS\u0010KJ\u0017\u0010T\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bT\u0010KJ\u0017\u0010U\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\bU\u0010!J\u0017\u0010V\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\bV\u0010!J\u0017\u0010W\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\bW\u0010!J\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u0019\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010[\u001a\u0004\u0018\u00010X2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b[\u0010ZJ\u001d\u0010]\u001a\u00020\u00072\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070\\H\u0002¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020\u00072\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00070\\H\u0002¢\u0006\u0004\b_\u0010^R\u001b\u0010e\u001a\u00020`8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010j\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010b\u001a\u0004\bh\u0010iR\u001b\u0010o\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010b\u001a\u0004\bm\u0010nR&\u0010q\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130p8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR0\u0010u\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020X06j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020X`78\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006x"}, d2 = {"Lcom/faceunity/core/controller/BaseSingleController;", "", "<init>", "()V", "Lcom/faceunity/core/entity/FUFeaturesData;", "oldData", "newData", "LWe/s;", "replaceModel", "(Lcom/faceunity/core/entity/FUFeaturesData;Lcom/faceunity/core/entity/FUFeaturesData;)V", "", "modelId", "Lcom/faceunity/core/entity/FUBundleData;", "oldBundle", "newBundle", "replaceChildBundleData", "(JLcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/entity/FUBundleData;)V", "", al.f19770I, "", "getBundleHandle", "(Ljava/lang/String;)I", "createBundle", "controlHandle", "", "items", "unbindControllerItem", "(I[I)V", "item", "(II)V", "bindControllerItem", "handle", "destroyBundle", "(I)V", "(Ljava/lang/String;)V", "name", "updateItemTex", "(JLjava/lang/String;Ljava/lang/String;)V", "", "bytes", "width", "height", "createItemTex", "(ILjava/lang/String;[BII)V", "deleteItemTex", "(ILjava/lang/String;)V", "", "enable", "setBundleEnable", "(JZ)V", "key", "value", "setItemParam", "(JLjava/lang/String;Ljava/lang/Object;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "params", "(JLjava/util/LinkedHashMap;)V", "itemSetParam", "(ILjava/lang/String;Ljava/lang/Object;)V", "Lkotlin/Function1;", "unit", "doControllerActionBackground", "(JLlf/l;)V", "doControllerActionGL", "doControllerActionBackgroundGL", "release$lib_core_release", "release", "Lcom/faceunity/core/entity/FUModelCompareData;", "compareData", "Lcom/faceunity/core/listener/OnExecuteListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "applyCompData", "(Lcom/faceunity/core/entity/FUModelCompareData;Lcom/faceunity/core/listener/OnExecuteListener;)V", "applyCreateBundle", "(Lcom/faceunity/core/entity/FUModelCompareData;)V", "applyCreateTex", "applyRemoveChildBundle", "applyRemoveControllerBundle", "applyAddControllerBundle", "applyAddChildBundle", "applyParams", "applyAddTex", "applyControllerBundleEnable", "applyDestroyBundle", "bindControllerBundle", "unbindControllerBundle", "unbindAndDestroyControllerBundle", "Lcom/faceunity/core/entity/FUTextureImageData;", "createTextureImage", "(Ljava/lang/String;)Lcom/faceunity/core/entity/FUTextureImageData;", "loadTextureImageFromLocal", "Lkotlin/Function0;", "doBackgroundAction", "(Llf/a;)V", "doGLThreadAction", "Lcom/faceunity/core/schedule/FUThreadSchedule;", "mThreadSchedule$delegate", "LWe/f;", "getMThreadSchedule", "()Lcom/faceunity/core/schedule/FUThreadSchedule;", "mThreadSchedule", "Lcom/faceunity/core/bundle/FUBundleManager;", "mBundleManager$delegate", "getMBundleManager", "()Lcom/faceunity/core/bundle/FUBundleManager;", "mBundleManager", "Lcom/faceunity/core/controller/base/ModelDataConverter;", "mModelDataConverter$delegate", "getMModelDataConverter", "()Lcom/faceunity/core/controller/base/ModelDataConverter;", "mModelDataConverter", "Ljava/util/concurrent/ConcurrentHashMap;", "mModelIdMap", "Ljava/util/concurrent/ConcurrentHashMap;", "getMModelIdMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "mFUTextureImageDataMap", "Ljava/util/LinkedHashMap;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public class BaseSingleController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String TAG;

    /* JADX INFO: renamed from: mThreadSchedule$delegate, reason: from kotlin metadata */
    private final f mThreadSchedule = a.w(BaseSingleController$mThreadSchedule$2.INSTANCE);

    /* JADX INFO: renamed from: mBundleManager$delegate, reason: from kotlin metadata */
    private final f mBundleManager = a.w(BaseSingleController$mBundleManager$2.INSTANCE);

    /* JADX INFO: renamed from: mModelDataConverter$delegate, reason: from kotlin metadata */
    private final f mModelDataConverter = a.w(BaseSingleController$mModelDataConverter$2.INSTANCE);
    private final ConcurrentHashMap<Long, Integer> mModelIdMap = new ConcurrentHashMap<>(16);
    private final LinkedHashMap<String, FUTextureImageData> mFUTextureImageDataMap = new LinkedHashMap<>(16);

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\u00020\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/faceunity/core/controller/BaseSingleController$Companion;", "", "()V", "TAG", "", "getTAG$annotations", "getTAG", "()Ljava/lang/String;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public static /* synthetic */ void getTAG$annotations() {
        }

        public final String getTAG() {
            return BaseSingleController.TAG;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.controller.BaseSingleController.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$applyCompData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ FUModelCompareData $compareData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FUModelCompareData fUModelCompareData) {
            super(0);
            this.$compareData = fUModelCompareData;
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
            BaseSingleController.this.applyAddTex(this.$compareData);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$doControllerActionBackground$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18591 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $modelId;
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18591(long j10, l lVar) {
            super(0);
            this.$modelId = j10;
            this.$unit = lVar;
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
            Integer num;
            if (BaseSingleController.this.getMModelIdMap().contains(Long.valueOf(this.$modelId)) && (num = BaseSingleController.this.getMModelIdMap().get(Long.valueOf(this.$modelId))) != null) {
                this.$unit.invoke(num);
                return;
            }
            FULogger.w(BaseSingleController.INSTANCE.getTAG(), "doControllerActionGL failed  modelId=" + this.$modelId);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$doControllerActionBackgroundGL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18601 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $modelId;
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18601(long j10, l lVar) {
            super(0);
            this.$modelId = j10;
            this.$unit = lVar;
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
            BaseSingleController.this.doControllerActionGL(this.$modelId, this.$unit);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$doControllerActionGL$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18611 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $modelId;
        final /* synthetic */ l $unit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18611(long j10, l lVar) {
            super(0);
            this.$modelId = j10;
            this.$unit = lVar;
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
            Integer num = BaseSingleController.this.getMModelIdMap().get(Long.valueOf(this.$modelId));
            if (num != null) {
                this.$unit.invoke(num);
                return;
            }
            FULogger.w(BaseSingleController.INSTANCE.getTAG(), "doControllerActionGL failed  modelId=" + this.$modelId);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$replaceChildBundleData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "controlHandle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18621 extends Lambda implements l<Integer, s> {
        final /* synthetic */ FUBundleData $newBundle;
        final /* synthetic */ FUBundleData $oldBundle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18621(FUBundleData fUBundleData, FUBundleData fUBundleData2) {
            super(1);
            this.$newBundle = fUBundleData;
            this.$oldBundle = fUBundleData2;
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
            int bundleHandle;
            int bundleHandle2;
            FUBundleData fUBundleData = this.$newBundle;
            if (fUBundleData != null) {
                BaseSingleController.this.createBundle(fUBundleData.getPath());
            }
            FUBundleData fUBundleData2 = this.$oldBundle;
            if (fUBundleData2 != null && (bundleHandle2 = BaseSingleController.this.getBundleHandle(fUBundleData2.getPath())) > 0) {
                BaseSingleController.this.unbindControllerItem(i10, bundleHandle2);
            }
            FUBundleData fUBundleData3 = this.$newBundle;
            if (fUBundleData3 == null || (bundleHandle = BaseSingleController.this.getBundleHandle(fUBundleData3.getPath())) <= 0) {
                return;
            }
            BaseSingleController.this.bindControllerItem(i10, bundleHandle);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$replaceModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18631 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ FUFeaturesData $newData;
        final /* synthetic */ FUFeaturesData $oldData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18631(FUFeaturesData fUFeaturesData, FUFeaturesData fUFeaturesData2) {
            super(0);
            this.$oldData = fUFeaturesData;
            this.$newData = fUFeaturesData2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() throws InterruptedException {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws InterruptedException {
            FUModelCompareData fUModelCompareData = new FUModelCompareData();
            FUFeaturesData fUFeaturesData = this.$oldData;
            if (fUFeaturesData == null && this.$newData != null) {
                BaseSingleController.this.getMModelDataConverter().converterAddModel(this.$newData, fUModelCompareData);
            } else if (fUFeaturesData != null && this.$newData == null) {
                BaseSingleController.this.getMModelDataConverter().converterRemoveModel(this.$oldData, fUModelCompareData);
            } else if (fUFeaturesData != null && this.$newData != null) {
                BaseSingleController.this.getMModelDataConverter().converterReplaceModel(this.$oldData, this.$newData, fUModelCompareData);
            }
            BaseSingleController.applyCompData$default(BaseSingleController.this, fUModelCompareData, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$setBundleEnable$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18641 extends Lambda implements l<Integer, s> {
        final /* synthetic */ boolean $enable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18641(boolean z4) {
            super(1);
            this.$enable = z4;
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
            if (this.$enable) {
                BaseSingleController.this.bindControllerBundle(i10);
            } else {
                BaseSingleController.this.unbindControllerBundle(i10);
            }
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$setItemParam$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18651 extends Lambda implements l<Integer, s> {
        final /* synthetic */ String $key;
        final /* synthetic */ Object $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18651(String str, Object obj) {
            super(1);
            this.$key = str;
            this.$value = obj;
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
            BaseSingleController.this.itemSetParam(i10, this.$key, this.$value);
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$setItemParam$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "handle", "LWe/s;", "invoke", "(I)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass2 extends Lambda implements l<Integer, s> {
        final /* synthetic */ LinkedHashMap $params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LinkedHashMap linkedHashMap) {
            super(1);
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
            for (Map.Entry entry : this.$params.entrySet()) {
                BaseSingleController.this.itemSetParam(i10, (String) entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$updateItemTex$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18661 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ long $modelId;
        final /* synthetic */ String $name;
        final /* synthetic */ String $path;

        /* JADX INFO: renamed from: com.faceunity.core.controller.BaseSingleController$updateItemTex$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
        public static final class C02261 extends Lambda implements InterfaceC2906a<s> {
            public C02261() {
                super(0);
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
                Integer num;
                if (!BaseSingleController.this.getMModelIdMap().contains(Long.valueOf(C18661.this.$modelId)) || (num = BaseSingleController.this.getMModelIdMap().get(Long.valueOf(C18661.this.$modelId))) == null || num.intValue() <= 0) {
                    return;
                }
                if (!FUVerifyUtils.isNotBlank(C18661.this.$path)) {
                    BaseSingleController.this.deleteItemTex(num.intValue(), C18661.this.$name);
                    return;
                }
                FUTextureImageData fUTextureImageData = (FUTextureImageData) BaseSingleController.this.mFUTextureImageDataMap.get(C18661.this.$path);
                if (fUTextureImageData != null) {
                    BaseSingleController.this.deleteItemTex(num.intValue(), C18661.this.$name);
                    BaseSingleController.this.createItemTex(num.intValue(), C18661.this.$name, fUTextureImageData.getBytes(), fUTextureImageData.getWidth(), fUTextureImageData.getHeight());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18661(String str, long j10, String str2) {
            super(0);
            this.$path = str;
            this.$modelId = j10;
            this.$name = str2;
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
            if (FUVerifyUtils.isNotBlank(this.$path)) {
                BaseSingleController baseSingleController = BaseSingleController.this;
                String str = this.$path;
                kotlin.jvm.internal.l.c(str);
                baseSingleController.createTextureImage(str);
            }
            BaseSingleController.this.doGLThreadAction(new C02261());
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = "KIT_".concat(companion.getClass().getSimpleName());
    }

    private final void applyAddChildBundle(FUModelCompareData compareData) {
        for (Map.Entry<Long, HashMap<String, FUBundleData>> entry : compareData.getBindChildBundleMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            HashMap<String, FUBundleData> value = entry.getValue();
            Integer num = this.mModelIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, FUBundleData>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    int bundleHandle = getBundleHandle(it.next().getKey());
                    if (bundleHandle > 0) {
                        arrayList.add(Integer.valueOf(bundleHandle));
                    }
                }
                if (!arrayList.isEmpty()) {
                    bindControllerItem(num.intValue(), u.r0(arrayList));
                }
            }
        }
    }

    private final void applyAddControllerBundle(FUModelCompareData compareData) {
        for (Map.Entry<Long, FUBundleData> entry : compareData.getBindControllerBundleMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            int bundleHandle = getBundleHandle(entry.getValue().getPath());
            if (bundleHandle > 0) {
                this.mModelIdMap.put(Long.valueOf(jLongValue), Integer.valueOf(bundleHandle));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyAddTex(FUModelCompareData compareData) {
        for (Map.Entry<Long, HashMap<String, String>> entry : compareData.getBindTexMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            HashMap<String, String> value = entry.getValue();
            Integer num = this.mModelIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                for (Map.Entry<String, String> entry2 : value.entrySet()) {
                    String key = entry2.getKey();
                    FUTextureImageData fUTextureImageData = this.mFUTextureImageDataMap.get(entry2.getValue());
                    if (fUTextureImageData != null) {
                        deleteItemTex(num.intValue(), key);
                        createItemTex(num.intValue(), key, fUTextureImageData.getBytes(), fUTextureImageData.getWidth(), fUTextureImageData.getHeight());
                    }
                }
            }
        }
    }

    private final void applyCompData(FUModelCompareData compareData, OnExecuteListener listener) throws InterruptedException {
        applyCreateBundle(compareData);
        applyCreateTex(compareData);
        applyRemoveChildBundle(compareData);
        applyRemoveControllerBundle(compareData);
        applyAddControllerBundle(compareData);
        applyAddChildBundle(compareData);
        applyParams(compareData);
        doGLThreadAction(new AnonymousClass1(compareData));
        applyControllerBundleEnable(compareData);
        applyDestroyBundle(compareData);
        if (listener != null) {
            listener.onCompleted();
        }
    }

    public static /* synthetic */ void applyCompData$default(BaseSingleController baseSingleController, FUModelCompareData fUModelCompareData, OnExecuteListener onExecuteListener, int i10, Object obj) throws InterruptedException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applyCompData");
        }
        if ((i10 & 2) != 0) {
            onExecuteListener = null;
        }
        baseSingleController.applyCompData(fUModelCompareData, onExecuteListener);
    }

    private final void applyControllerBundleEnable(FUModelCompareData compareData) {
        for (Map.Entry<Long, Boolean> entry : compareData.getEnableControllerBundleMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            boolean zBooleanValue = entry.getValue().booleanValue();
            Integer num = this.mModelIdMap.get(Long.valueOf(jLongValue));
            if (num != null && num.intValue() > 0 && zBooleanValue) {
                bindControllerBundle(num.intValue());
            }
        }
    }

    private final void applyCreateBundle(FUModelCompareData compareData) throws InterruptedException {
        HashSet hashSet = new HashSet();
        Iterator<Map.Entry<Long, FUBundleData>> it = compareData.getBindControllerBundleMap().entrySet().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getValue().getPath());
        }
        Iterator<T> it2 = compareData.getChildBundleCreateList().iterator();
        while (it2.hasNext()) {
            hashSet.add((String) it2.next());
        }
        CountDownLatch countDownLatch = new CountDownLatch(hashSet.size());
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            getMThreadSchedule().queueThreadPoolEvent(new BaseSingleController$applyCreateBundle$$inlined$forEach$lambda$1((String) it3.next(), this, countDownLatch));
        }
        countDownLatch.await();
    }

    private final void applyCreateTex(FUModelCompareData compareData) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(compareData.getChildTexAddList().size());
        Iterator<T> it = compareData.getChildTexAddList().iterator();
        while (it.hasNext()) {
            getMThreadSchedule().queueThreadPoolEvent(new BaseSingleController$applyCreateTex$$inlined$forEach$lambda$1((String) it.next(), this, countDownLatch));
        }
        countDownLatch.await();
    }

    private final void applyDestroyBundle(FUModelCompareData compareData) {
        Iterator<T> it = compareData.getChildBundleDestroyList().iterator();
        while (it.hasNext()) {
            destroyBundle((String) it.next());
        }
    }

    private final void applyParams(FUModelCompareData compareData) {
        for (Map.Entry<Long, LinkedHashMap<String, Object>> entry : compareData.getParamsMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            LinkedHashMap<String, Object> value = entry.getValue();
            Integer num = this.mModelIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                for (Map.Entry<String, Object> entry2 : value.entrySet()) {
                    String key = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (H.e(0, value2)) {
                        ((InterfaceC2906a) value2).invoke();
                    } else {
                        itemSetParam(num.intValue(), key, value2);
                    }
                }
            }
        }
    }

    private final void applyRemoveChildBundle(FUModelCompareData compareData) {
        for (Map.Entry<Long, HashMap<String, FUBundleData>> entry : compareData.getUnbindChildBundleMap().entrySet()) {
            long jLongValue = entry.getKey().longValue();
            HashMap<String, FUBundleData> value = entry.getValue();
            Integer num = this.mModelIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, FUBundleData>> it = value.entrySet().iterator();
                while (it.hasNext()) {
                    int bundleHandle = getBundleHandle(it.next().getKey());
                    if (bundleHandle > 0) {
                        arrayList.add(Integer.valueOf(bundleHandle));
                    }
                }
                if (!arrayList.isEmpty()) {
                    unbindControllerItem(num.intValue(), u.r0(arrayList));
                }
            }
        }
    }

    private final void applyRemoveControllerBundle(FUModelCompareData compareData) {
        Iterator<Map.Entry<Long, FUBundleData>> it = compareData.getUnbindControllerBundleMap().entrySet().iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().getKey().longValue();
            Integer num = this.mModelIdMap.get(Long.valueOf(jLongValue));
            if (num != null) {
                unbindAndDestroyControllerBundle(num.intValue());
                this.mModelIdMap.remove(Long.valueOf(jLongValue));
            }
        }
        for (Map.Entry<Long, Long> entry : compareData.getReplaceControllerBundleMap().entrySet()) {
            long jLongValue2 = entry.getKey().longValue();
            long jLongValue3 = entry.getValue().longValue();
            Integer num2 = this.mModelIdMap.get(Long.valueOf(jLongValue2));
            if (num2 != null) {
                this.mModelIdMap.put(Long.valueOf(jLongValue3), num2);
                this.mModelIdMap.remove(Long.valueOf(jLongValue2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindControllerBundle(int handle) {
        getMBundleManager().bindControllerBundle(handle, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bindControllerItem(int controlHandle, int[] items) {
        getMBundleManager().bindControllerItem(controlHandle, items);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FUTextureImageData createTextureImage(String path) {
        FUTextureImageData fUTextureImageDataLoadTextureImageFromLocal = this.mFUTextureImageDataMap.get(path);
        if (fUTextureImageDataLoadTextureImageFromLocal == null && (fUTextureImageDataLoadTextureImageFromLocal = loadTextureImageFromLocal(path)) != null) {
            this.mFUTextureImageDataMap.put(path, fUTextureImageDataLoadTextureImageFromLocal);
        }
        return fUTextureImageDataLoadTextureImageFromLocal;
    }

    private final void doBackgroundAction(InterfaceC2906a<s> unit) {
        getMThreadSchedule().queueBackgroundEvent(unit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doGLThreadAction(InterfaceC2906a<s> unit) {
        getMThreadSchedule().queueGLEvent(unit);
    }

    private final FUBundleManager getMBundleManager() {
        return (FUBundleManager) this.mBundleManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModelDataConverter getMModelDataConverter() {
        return (ModelDataConverter) this.mModelDataConverter.getValue();
    }

    private final FUTextureImageData loadTextureImageFromLocal(String path) throws IOException {
        InputStream inputStreamByPath = FUFileUtils.readInputStreamByPath(FURenderConstants.getApplication(), path);
        try {
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            inputStreamByPath.close();
        }
        Bitmap bitmapDecodeStream = inputStreamByPath != null ? BitmapFactory.decodeStream(inputStreamByPath) : null;
        if (bitmapDecodeStream != null) {
            int width = bitmapDecodeStream.getWidth();
            int height = bitmapDecodeStream.getHeight();
            byte[] rgbaByteFromBitmap = FUMediaUtils.readRgbaByteFromBitmap(bitmapDecodeStream);
            if (rgbaByteFromBitmap != null) {
                return new FUTextureImageData(width, height, rgbaByteFromBitmap);
            }
        }
        FULogger.e(TAG, "loadTextureImageFromLocal failed path:" + path);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unbindAndDestroyControllerBundle(int handle) {
        getMBundleManager().unbindAndDestroyControllerBundle(handle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unbindControllerBundle(int handle) {
        getMBundleManager().unbindControllerBundle(handle);
    }

    public final int createBundle(String path) {
        kotlin.jvm.internal.l.f(path, "path");
        return getMBundleManager().loadBundle(new FUBundleData(path, null, null, null, 14, null));
    }

    public final void createItemTex(int handle, String name, byte[] bytes, int width, int height) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(bytes, "bytes");
        FUSDKController.INSTANCE.createTexForItem$lib_core_release(handle, name, bytes, width, height);
    }

    public final void deleteItemTex(int handle, String name) {
        kotlin.jvm.internal.l.f(name, "name");
        FUSDKController.INSTANCE.deleteTexForItem$lib_core_release(handle, name);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void destroyBundle(int handle) {
        getMBundleManager().destroyBundle(handle);
    }

    public final void doControllerActionBackground(long modelId, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        doBackgroundAction(new C18591(modelId, unit));
    }

    public final void doControllerActionBackgroundGL(long modelId, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        doBackgroundAction(new C18601(modelId, unit));
    }

    public final void doControllerActionGL(long modelId, l<? super Integer, s> unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        doGLThreadAction(new C18611(modelId, unit));
    }

    public final int getBundleHandle(String path) {
        kotlin.jvm.internal.l.f(path, "path");
        return getMBundleManager().getBundleHandle(path);
    }

    public final ConcurrentHashMap<Long, Integer> getMModelIdMap() {
        return this.mModelIdMap;
    }

    public final FUThreadSchedule getMThreadSchedule() {
        return (FUThreadSchedule) this.mThreadSchedule.getValue();
    }

    public final void itemSetParam(int handle, String key, Object value) {
        kotlin.jvm.internal.l.f(key, "key");
        kotlin.jvm.internal.l.f(value, "value");
        if (handle <= 0) {
            FULogger.e(TAG, "setItemParam failed handle:" + handle + "  ");
            return;
        }
        if (value instanceof Double) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, ((Number) value).doubleValue());
            return;
        }
        if (value instanceof String) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, (String) value);
            return;
        }
        if (value instanceof double[]) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, (double[]) value);
        } else if (value instanceof Integer) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, ((Number) value).intValue());
        } else if (value instanceof Float) {
            FUSDKController.INSTANCE.itemSetParam(handle, key, ((Number) value).floatValue());
        }
    }

    public void release$lib_core_release() throws InterruptedException {
        if (getMThreadSchedule().isBackgroundThreadStart()) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            doBackgroundAction(new BaseSingleController$release$1(this, countDownLatch));
            countDownLatch.await();
            getMThreadSchedule().releaseThread();
        }
    }

    public final void replaceChildBundleData(long modelId, FUBundleData oldBundle, FUBundleData newBundle) {
        doControllerActionBackground(modelId, new C18621(newBundle, oldBundle));
    }

    public final void replaceModel(FUFeaturesData oldData, FUFeaturesData newData) {
        doBackgroundAction(new C18631(oldData, newData));
    }

    public final void setBundleEnable(long modelId, boolean enable) {
        FULogger.i(TAG, "setBundleEnable  modelId:" + modelId + "  enable:" + enable + "  ");
        doControllerActionBackground(modelId, new C18641(enable));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setItemParam(long modelId, String key, Object value) {
        kotlin.jvm.internal.l.f(key, "key");
        kotlin.jvm.internal.l.f(value, "value");
        FULogger.i(TAG, "setItemParam  modelId:" + modelId + "  key:" + key + "  value:" + value);
        doControllerActionBackground(modelId, new C18651(key, value));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void unbindControllerItem(int controlHandle, int[] items) {
        kotlin.jvm.internal.l.f(items, "items");
        getMBundleManager().unbindControllerItem(controlHandle, items);
    }

    public final void updateItemTex(long modelId, String name, String path) {
        kotlin.jvm.internal.l.f(name, "name");
        doBackgroundAction(new C18661(path, modelId, name));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void bindControllerItem(int controlHandle, int item) {
        getMBundleManager().bindControllerItem(controlHandle, item);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void destroyBundle(String path) {
        kotlin.jvm.internal.l.f(path, "path");
        getMBundleManager().destroyBundle(path);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void unbindControllerItem(int controlHandle, int item) {
        getMBundleManager().unbindControllerItem(controlHandle, item);
    }

    public final void setItemParam(long modelId, LinkedHashMap<String, Object> params) {
        kotlin.jvm.internal.l.f(params, "params");
        FULogger.i(TAG, "setItemParam  params:" + params.size());
        doControllerActionBackground(modelId, new AnonymousClass2(params));
    }
}
