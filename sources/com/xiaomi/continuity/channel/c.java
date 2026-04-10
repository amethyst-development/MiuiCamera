package com.xiaomi.continuity.channel;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.xiaomi.continuity.ServiceName;
import com.xiaomi.continuity.netbus.PayloadInfo;
import java.util.Collection;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public interface c extends IInterface {

    public static abstract class a extends Binder implements c {
        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1598968902) {
                parcel2.writeString("com.xiaomi.continuity.channel.IChannelInnerListener");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    ((com.xiaomi.continuity.channel.a) this).f18620a.onChannelConfirm(parcel.readString(), parcel.readInt() != 0 ? ServiceName.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), new ConfirmInfoV2(parcel.readInt() != 0 ? ConfirmInfo.CREATOR.createFromParcel(parcel) : null));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    String string = parcel.readString();
                    ServiceName serviceNameCreateFromParcel = parcel.readInt() != 0 ? ServiceName.CREATOR.createFromParcel(parcel) : null;
                    ChannelInfo channelInfoCreateFromParcel = parcel.readInt() != 0 ? ChannelInfo.CREATOR.createFromParcel(parcel) : null;
                    ((com.xiaomi.continuity.channel.a) this).f18620a.onChannelCreated(string, serviceNameCreateFromParcel, channelInfoCreateFromParcel);
                    channelInfoCreateFromParcel.WipeTransKey();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    onChannelCreateFailed(parcel.readString(), parcel.readInt() != 0 ? ServiceName.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    onChannelRelease(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    ((com.xiaomi.continuity.channel.a) this).f18620a.onReceived(parcel.readInt(), parcel.createByteArray(), new PayloadInfo(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    ((com.xiaomi.continuity.channel.a) this).f18620a.onServerRegisterStatus(parcel.readInt() != 0 ? ServiceName.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    ((com.xiaomi.continuity.channel.a) this).f18620a.onRequestSocketPort(parcel.readString(), parcel.readInt() != 0 ? ServiceName.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    Set<String> set = ((com.xiaomi.continuity.channel.a) this).b;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("version", (Object) null);
                        jSONObject.put("features", new JSONArray((Collection) set));
                        break;
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    String string2 = jSONObject.toString();
                    parcel2.writeNoException();
                    parcel2.writeString(string2);
                    return true;
                case 9:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    ((com.xiaomi.continuity.channel.a) this).f18620a.onChannelConfirm(parcel.readString(), parcel.readInt() != 0 ? ServiceName.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt() != 0 ? ConfirmInfoV2.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    ((com.xiaomi.continuity.channel.a) this).f18620a.onChannelFeatureChanged(parcel.readString(), parcel.readInt(), parcel.readInt() != 0 ? ChannelFeatureInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.xiaomi.continuity.channel.IChannelInnerListener");
                    ((com.xiaomi.continuity.channel.a) this).f18620a.onReceived(parcel.readInt(), parcel.createByteArray(), parcel.readInt() != 0 ? PayloadInfo.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }
    }

    void onChannelCreateFailed(String str, ServiceName serviceName, int i10, int i11);

    void onChannelRelease(int i10, int i11);
}
