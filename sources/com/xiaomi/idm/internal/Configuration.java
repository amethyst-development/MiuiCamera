package com.xiaomi.idm.internal;

import com.xiaomi.idm.api.IDMBase;
import com.xiaomi.idm.compat.proto.IPCParam;
import com.xiaomi.idm.util.LogUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0001\u000b¨\u0006\f"}, d2 = {"Lcom/xiaomi/idm/internal/Configuration;", "", "<init>", "()V", "Lcom/xiaomi/idm/api/IDMBase;", "idmBase", "LWe/s;", "enableConfig", "(Lcom/xiaomi/idm/api/IDMBase;)V", "Companion", "SendBlockConfiguration", "Lcom/xiaomi/idm/internal/Configuration$SendBlockConfiguration;", "IDMSdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Configuration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "Configuration";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/xiaomi/idm/internal/Configuration$Companion;", "", "()V", "TAG", "", "fromProto", "Lcom/xiaomi/idm/internal/Configuration;", "proto", "Lcom/xiaomi/idm/compat/proto/IPCParam$Configuration;", "IDMSdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IPCParam.Configuration.Type.values().length];
                iArr[IPCParam.Configuration.Type.SEND_BLOCK.ordinal()] = 1;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.idm.internal.Configuration.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Configuration fromProto(IPCParam.Configuration proto) {
            l.f(proto, "proto");
            IPCParam.Configuration.Type type = proto.getType();
            if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) != 1) {
                LogUtil.e(Configuration.TAG, "Unrecognized type", new Object[0]);
                return null;
            }
            try {
                IPCParam.SendBlockConfiguration from = IPCParam.SendBlockConfiguration.parseFrom(proto.getProtoBytes());
                l.e(from, "try {\n                  …ull\n                    }");
                return new SendBlockConfiguration(from);
            } catch (Exception e) {
                LogUtil.e(Configuration.TAG, String.valueOf(e.getMessage()), new Object[0]);
                return null;
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/xiaomi/idm/internal/Configuration$SendBlockConfiguration;", "Lcom/xiaomi/idm/internal/Configuration;", "Lcom/xiaomi/idm/compat/proto/IPCParam$SendBlockConfiguration;", "sendBlockConfiguration", "<init>", "(Lcom/xiaomi/idm/compat/proto/IPCParam$SendBlockConfiguration;)V", "Lcom/xiaomi/idm/api/IDMBase;", "idmBase", "LWe/s;", "enableConfig", "(Lcom/xiaomi/idm/api/IDMBase;)V", "Lcom/xiaomi/idm/compat/proto/IPCParam$SendBlockConfiguration;", "Companion", "IDMSdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SendBlockConfiguration extends Configuration {
        private static final String TAG = "SendBlockConfiguration";
        private final IPCParam.SendBlockConfiguration sendBlockConfiguration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendBlockConfiguration(IPCParam.SendBlockConfiguration sendBlockConfiguration) {
            super(null);
            l.f(sendBlockConfiguration, "sendBlockConfiguration");
            this.sendBlockConfiguration = sendBlockConfiguration;
        }

        @Override // com.xiaomi.idm.internal.Configuration
        public void enableConfig(IDMBase idmBase) {
            l.f(idmBase, "idmBase");
            IPCParam.SendBlockConfiguration sendBlockConfiguration = this.sendBlockConfiguration;
            String clientId = sendBlockConfiguration.getClientId();
            l.e(clientId, "it.clientId");
            String serviceId = sendBlockConfiguration.getServiceId();
            l.e(serviceId, "it.serviceId");
            Connection connection = idmBase.getConnection(clientId, serviceId);
            if (connection == null) {
                connection = null;
            } else {
                connection.setSendBlockTimeout(sendBlockConfiguration.getTimeout());
                connection.setSendBlockSizePerPacket(sendBlockConfiguration.getSizePerPacket());
                connection.setSendBlockMaxParallelTaskNumber(sendBlockConfiguration.getMaxParallelTask());
            }
            if (connection == null) {
                LogUtil.e(TAG, "enableConfig failed", new Object[0]);
            }
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.xiaomi.idm.internal.Configuration.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ Configuration(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final Configuration fromProto(IPCParam.Configuration configuration) {
        return INSTANCE.fromProto(configuration);
    }

    public abstract void enableConfig(IDMBase idmBase);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private Configuration() {
    }
}
