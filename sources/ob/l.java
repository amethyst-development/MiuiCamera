package ob;

import android.net.ConnectivityManager;
import android.net.Network;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import f0.s0;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(@NonNull Network network) {
        Log.d("SocketController", "onAvailable: ", new Object[0]);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(@NonNull Network network) {
        Log.d("SocketController", "onLost: ", new Object[0]);
        s0.f21930K = true;
    }
}
