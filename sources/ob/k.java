package ob;

/* JADX INFO: loaded from: classes4.dex */
public interface k {
    void onChannelClose(boolean z4);

    void onChannelError(n nVar, boolean z4, String str);

    void onClientCancel(String str);

    void onClientConnected(String str);

    void onClientHeartbeat();

    void onClientInvite(String str);

    void onClientLeave(String str);

    void onClientRejectAck(String str);

    void onClientStreamState(boolean z4);

    void onConnected(boolean z4);

    void onExtendMsg(String str, String str2);

    void onFriendReady(String str);

    void onServerAcceptInvite(String str);

    void onServerHeartBeatAck();

    void onServerRejectInvite(String str);

    void onServerTimeOut();

    void onStreamStart(String str, String str2);
}
