package com.faceunity.core.controller.prop;

import We.s;
import Xe.k;
import Xe.u;
import com.android.camera.data.data.c;
import com.faceunity.core.entity.FUFeaturesData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\bJ\r\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0003R\u001e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R0\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000e0\u001aj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000e`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u000e0!j\b\u0012\u0004\u0012\u00020\u000e`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/faceunity/core/controller/prop/PropQueuePool;", "", "<init>", "()V", "Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;", "item", "LWe/s;", "applyAddUnit", "(Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;)V", "applyAdd", "applyRemove", "applyReplace", "verifyPoolSize", "addItemNode", "", "index", "removeItemNode", "(I)V", "updatePushNode", "pull", "()Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;", "push", "clear", "", "mCurrentDataArray", "[Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mQueueArrayMap", "Ljava/util/HashMap;", "mCurrentPushNode", "I", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mPullNodeList", "Ljava/util/ArrayList;", "Ljava/util/concurrent/locks/ReentrantLock;", "mDataLock", "Ljava/util/concurrent/locks/ReentrantLock;", "QueueItem", "QueueType", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class PropQueuePool {
    private int mCurrentPushNode;
    private QueueItem[] mCurrentDataArray = new QueueItem[32];
    private final HashMap<Long, Integer> mQueueArrayMap = new HashMap<>();
    private final ArrayList<Integer> mPullNodeList = new ArrayList<>();
    private final ReentrantLock mDataLock = new ReentrantLock(true);

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JD\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b#\u0010\u000fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0012¨\u0006&"}, d2 = {"Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;", "", "Lcom/faceunity/core/controller/prop/PropQueuePool$QueueType;", "type", "Lcom/faceunity/core/entity/FUFeaturesData;", "data", "replaceData", "Lkotlin/Function0;", "LWe/s;", "unit", "<init>", "(Lcom/faceunity/core/controller/prop/PropQueuePool$QueueType;Lcom/faceunity/core/entity/FUFeaturesData;Lcom/faceunity/core/entity/FUFeaturesData;Llf/a;)V", "component1", "()Lcom/faceunity/core/controller/prop/PropQueuePool$QueueType;", "component2", "()Lcom/faceunity/core/entity/FUFeaturesData;", "component3", "component4", "()Llf/a;", "copy", "(Lcom/faceunity/core/controller/prop/PropQueuePool$QueueType;Lcom/faceunity/core/entity/FUFeaturesData;Lcom/faceunity/core/entity/FUFeaturesData;Llf/a;)Lcom/faceunity/core/controller/prop/PropQueuePool$QueueItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/faceunity/core/controller/prop/PropQueuePool$QueueType;", "getType", "Lcom/faceunity/core/entity/FUFeaturesData;", "getData", "getReplaceData", "Llf/a;", "getUnit", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final /* data */ class QueueItem {
        private final FUFeaturesData data;
        private final FUFeaturesData replaceData;
        private final QueueType type;
        private final InterfaceC2906a<s> unit;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public QueueItem(QueueType type, FUFeaturesData fUFeaturesData, FUFeaturesData fUFeaturesData2, InterfaceC2906a<s> interfaceC2906a) {
            l.f(type, "type");
            this.type = type;
            this.data = fUFeaturesData;
            this.replaceData = fUFeaturesData2;
            this.unit = interfaceC2906a;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.faceunity.core.controller.prop.PropQueuePool$QueueItem */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QueueItem copy$default(QueueItem queueItem, QueueType queueType, FUFeaturesData fUFeaturesData, FUFeaturesData fUFeaturesData2, InterfaceC2906a interfaceC2906a, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                queueType = queueItem.type;
            }
            if ((i10 & 2) != 0) {
                fUFeaturesData = queueItem.data;
            }
            if ((i10 & 4) != 0) {
                fUFeaturesData2 = queueItem.replaceData;
            }
            if ((i10 & 8) != 0) {
                interfaceC2906a = queueItem.unit;
            }
            return queueItem.copy(queueType, fUFeaturesData, fUFeaturesData2, interfaceC2906a);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QueueType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FUFeaturesData getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final FUFeaturesData getReplaceData() {
            return this.replaceData;
        }

        public final InterfaceC2906a<s> component4() {
            return this.unit;
        }

        public final QueueItem copy(QueueType type, FUFeaturesData data, FUFeaturesData replaceData, InterfaceC2906a<s> unit) {
            l.f(type, "type");
            return new QueueItem(type, data, replaceData, unit);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueueItem)) {
                return false;
            }
            QueueItem queueItem = (QueueItem) other;
            return l.a(this.type, queueItem.type) && l.a(this.data, queueItem.data) && l.a(this.replaceData, queueItem.replaceData) && l.a(this.unit, queueItem.unit);
        }

        public final FUFeaturesData getData() {
            return this.data;
        }

        public final FUFeaturesData getReplaceData() {
            return this.replaceData;
        }

        public final QueueType getType() {
            return this.type;
        }

        public final InterfaceC2906a<s> getUnit() {
            return this.unit;
        }

        public int hashCode() {
            QueueType queueType = this.type;
            int iHashCode = (queueType != null ? queueType.hashCode() : 0) * 31;
            FUFeaturesData fUFeaturesData = this.data;
            int iHashCode2 = (iHashCode + (fUFeaturesData != null ? fUFeaturesData.hashCode() : 0)) * 31;
            FUFeaturesData fUFeaturesData2 = this.replaceData;
            int iHashCode3 = (iHashCode2 + (fUFeaturesData2 != null ? fUFeaturesData2.hashCode() : 0)) * 31;
            InterfaceC2906a<s> interfaceC2906a = this.unit;
            return iHashCode3 + (interfaceC2906a != null ? interfaceC2906a.hashCode() : 0);
        }

        public String toString() {
            return "QueueItem(type=" + this.type + ", data=" + this.data + ", replaceData=" + this.replaceData + ", unit=" + this.unit + ")";
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
          (r2v0 com.faceunity.core.controller.prop.PropQueuePool$QueueType)
          (wrap:com.faceunity.core.entity.FUFeaturesData:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null com.faceunity.core.entity.FUFeaturesData) : (r3v0 com.faceunity.core.entity.FUFeaturesData))
          (wrap:com.faceunity.core.entity.FUFeaturesData:?: TERNARY null = ((wrap:int:0x0006: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null com.faceunity.core.entity.FUFeaturesData) : (r4v0 com.faceunity.core.entity.FUFeaturesData))
          (wrap:lf.a:?: TERNARY null = ((wrap:int:0x000b: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null lf.a) : (r5v0 lf.a))
         A[MD:(com.faceunity.core.controller.prop.PropQueuePool$QueueType, com.faceunity.core.entity.FUFeaturesData, com.faceunity.core.entity.FUFeaturesData, lf.a<We.s>):void (m)] (LINE:2) call: com.faceunity.core.controller.prop.PropQueuePool.QueueItem.<init>(com.faceunity.core.controller.prop.PropQueuePool$QueueType, com.faceunity.core.entity.FUFeaturesData, com.faceunity.core.entity.FUFeaturesData, lf.a):void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ QueueItem(QueueType queueType, FUFeaturesData fUFeaturesData, FUFeaturesData fUFeaturesData2, InterfaceC2906a interfaceC2906a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(queueType, (i10 & 2) != 0 ? null : fUFeaturesData, (i10 & 4) != 0 ? null : fUFeaturesData2, (i10 & 8) != 0 ? null : interfaceC2906a);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/faceunity/core/controller/prop/PropQueuePool$QueueType;", "", "(Ljava/lang/String;I)V", c.VALUE_SELECT_ADD, "REMOVE", "REPLACE", "UNIT", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public enum QueueType {
        ADD,
        REMOVE,
        REPLACE,
        UNIT
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueueType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[QueueType.ADD.ordinal()] = 1;
            iArr[QueueType.REMOVE.ordinal()] = 2;
            iArr[QueueType.REPLACE.ordinal()] = 3;
            iArr[QueueType.UNIT.ordinal()] = 4;
        }
    }

    private final void addItemNode(QueueItem item) {
        updatePushNode();
        QueueItem[] queueItemArr = this.mCurrentDataArray;
        int i10 = this.mCurrentPushNode;
        queueItemArr[i10] = item;
        this.mPullNodeList.add(Integer.valueOf(i10));
    }

    private final void applyAdd(QueueItem item) {
        if (item.getData() == null) {
            return;
        }
        addItemNode(item);
        this.mCurrentDataArray[this.mCurrentPushNode] = item;
    }

    private final void applyAddUnit(QueueItem item) {
        addItemNode(item);
    }

    private final void applyRemove(QueueItem item) {
        if (item.getData() == null) {
            return;
        }
        Integer num = this.mQueueArrayMap.get(Long.valueOf(item.getData().getId()));
        if (num == null) {
            addItemNode(item);
        } else {
            this.mQueueArrayMap.remove(Long.valueOf(item.getData().getId()));
            removeItemNode(num.intValue());
        }
    }

    private final void applyReplace(QueueItem item) {
        if (item.getData() == null || item.getReplaceData() == null) {
            return;
        }
        long id2 = item.getData().getId();
        FUFeaturesData replaceData = item.getReplaceData();
        Integer num = this.mQueueArrayMap.get(Long.valueOf(id2));
        if (num != null) {
            QueueItem queueItem = (QueueItem) k.J(num.intValue(), this.mCurrentDataArray);
            QueueType type = queueItem != null ? queueItem.getType() : null;
            QueueType queueType = QueueType.REPLACE;
            if (type == queueType && queueItem.getData() != null && queueItem.getReplaceData() != null) {
                if (queueItem.getData().getId() == replaceData.getId()) {
                    removeItemNode(num.intValue());
                    this.mQueueArrayMap.remove(Long.valueOf(id2));
                    return;
                }
                QueueItem queueItem2 = new QueueItem(queueType, queueItem.getData(), item.getReplaceData(), null, 8, null);
                removeItemNode(num.intValue());
                this.mQueueArrayMap.remove(Long.valueOf(id2));
                addItemNode(queueItem2);
                this.mQueueArrayMap.put(Long.valueOf(replaceData.getId()), Integer.valueOf(this.mCurrentPushNode));
                return;
            }
            QueueType type2 = queueItem != null ? queueItem.getType() : null;
            QueueType queueType2 = QueueType.ADD;
            if (type2 == queueType2 && queueItem.getData() != null) {
                QueueItem queueItem3 = new QueueItem(queueType2, item.getReplaceData(), null, null, 12, null);
                removeItemNode(num.intValue());
                this.mQueueArrayMap.remove(Long.valueOf(id2));
                addItemNode(queueItem3);
                this.mQueueArrayMap.put(Long.valueOf(replaceData.getId()), Integer.valueOf(this.mCurrentPushNode));
                return;
            }
        }
        addItemNode(item);
        this.mQueueArrayMap.put(Long.valueOf(replaceData.getId()), Integer.valueOf(this.mCurrentPushNode));
    }

    private final void removeItemNode(int index) {
        this.mCurrentDataArray[index] = null;
        this.mPullNodeList.remove(Integer.valueOf(index));
    }

    private final void updatePushNode() {
        while (true) {
            QueueItem[] queueItemArr = this.mCurrentDataArray;
            int i10 = this.mCurrentPushNode;
            if (queueItemArr[i10] == null) {
                return;
            } else {
                this.mCurrentPushNode = i10 == queueItemArr.length + (-1) ? 0 : i10 + 1;
            }
        }
    }

    private final void verifyPoolSize() {
        int size = this.mPullNodeList.size();
        QueueItem[] queueItemArr = this.mCurrentDataArray;
        if (size == queueItemArr.length - 1) {
            QueueItem[] queueItemArr2 = new QueueItem[queueItemArr.length * 2];
            System.arraycopy(queueItemArr, 0, queueItemArr2, 0, queueItemArr.length);
            this.mCurrentDataArray = queueItemArr2;
        }
    }

    public final void clear() {
        ReentrantLock reentrantLock = this.mDataLock;
        reentrantLock.lock();
        try {
            this.mCurrentDataArray = new QueueItem[this.mCurrentDataArray.length];
            this.mQueueArrayMap.clear();
            this.mPullNodeList.clear();
            this.mCurrentPushNode = 0;
            s sVar = s.f9920a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final QueueItem pull() {
        ReentrantLock reentrantLock = this.mDataLock;
        reentrantLock.lock();
        try {
            Integer num = (Integer) u.X(0, this.mPullNodeList);
            if (num == null) {
                reentrantLock.unlock();
                return null;
            }
            int iIntValue = num.intValue();
            QueueItem queueItem = (QueueItem) k.J(iIntValue, this.mCurrentDataArray);
            if (queueItem == null) {
                reentrantLock.unlock();
                return null;
            }
            if (queueItem.getType() == QueueType.ADD && queueItem.getData() != null) {
                this.mQueueArrayMap.remove(Long.valueOf(queueItem.getData().getId()));
            } else if (queueItem.getType() == QueueType.REPLACE && queueItem.getReplaceData() != null) {
                this.mQueueArrayMap.remove(Long.valueOf(queueItem.getReplaceData().getId()));
            }
            this.mCurrentDataArray[iIntValue] = null;
            this.mPullNodeList.remove(0);
            reentrantLock.unlock();
            return queueItem;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void push(QueueItem item) {
        l.f(item, "item");
        ReentrantLock reentrantLock = this.mDataLock;
        reentrantLock.lock();
        try {
            verifyPoolSize();
            int i10 = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
            if (i10 == 1) {
                applyAdd(item);
            } else if (i10 == 2) {
                applyRemove(item);
            } else if (i10 == 3) {
                applyReplace(item);
            } else if (i10 == 4) {
                applyAddUnit(item);
            }
            s sVar = s.f9920a;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
