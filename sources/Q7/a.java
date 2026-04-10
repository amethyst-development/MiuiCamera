package Q7;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.miui.camerainfra.cloudconfig.data.http.bean.CloudConfigBean;
import kotlin.Metadata;
import okhttp3.RequestBody;
import z8.C3763c;
import zj.k;
import zj.o;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LQ7/a;", "", "Lokhttp3/RequestBody;", TtmlNode.TAG_BODY, "Lz8/c;", "Lcom/miui/camerainfra/cloudconfig/data/http/bean/CloudConfigBean;", "a", "(Lokhttp3/RequestBody;)Lz8/c;", "cloud-config-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a {
    @k({"Content-Type:application/json"})
    @o("/cloud/app/getData2")
    C3763c<CloudConfigBean> a(@zj.a RequestBody body);
}
