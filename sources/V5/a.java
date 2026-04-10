package V5;

import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8976a;
    public final /* synthetic */ FragmentFriendHost b;

    public /* synthetic */ a(FragmentFriendHost fragmentFriendHost, int i10) {
        this.f8976a = i10;
        this.b = fragmentFriendHost;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost.ud(com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f8976a;
        FragmentFriendHost fragmentFriendHost = this.b;
        switch (i10) {
            case 0:
                fragmentFriendHost.lambda$tryStopFriendProcess$1();
                break;
            default:
                fragmentFriendHost.lambda$showInviteDialog$13();
                break;
        }
    }
}
