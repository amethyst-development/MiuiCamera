package com.faceunity.toolbox.async;

import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/faceunity/toolbox/async/FUAsyncTask;", "Params", "Result", "", "params", "<init>", "(Ljava/lang/Object;)V", "doInBackground", "(Ljava/lang/Object;)Ljava/lang/Object;", al.f19774N, "LWe/s;", "onPostExecute", "Ljava/lang/Object;", "getParams", "()Ljava/lang/Object;", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public abstract class FUAsyncTask<Params, Result> {
    private final Params params;

    public FUAsyncTask(Params params) {
        this.params = params;
    }

    public abstract Result doInBackground(Params params);

    public final Params getParams() {
        return this.params;
    }

    public void onPostExecute(Result result) {
    }
}
