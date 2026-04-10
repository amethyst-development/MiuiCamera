package com.xiaomi.continuity.channel;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.xiaomi.continuity.ServiceName;
import com.xiaomi.continuity.channel.c;
import java.util.Objects;
import java.util.Set;
import jc.InterfaceC2815b;
import jc.i;

/* JADX INFO: loaded from: classes5.dex */
public class a extends c.a implements InterfaceC2815b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChannelInnerListener f18620a;
    public final Set<String> b;

    public a(ChannelInnerListener channelInnerListener) {
        attachInterface(this, "com.xiaomi.continuity.channel.IChannelInnerListener");
        Objects.requireNonNull(channelInnerListener, "invalid null lListener");
        this.f18620a = channelInnerListener;
        this.b = i.a();
    }

    public void onBinderDied() {
        this.f18620a.onException(TypedValues.PositionType.TYPE_DRAWPATH);
    }

    public void onChannelCreateFailed(String str, ServiceName serviceName, int i10, int i11) {
        this.f18620a.onChannelCreateFailed(str, serviceName, i10, i11);
    }

    public void onChannelRelease(int i10, int i11) {
        this.f18620a.onChannelRelease(i10, i11);
    }
}
