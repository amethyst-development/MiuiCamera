package miuix.flexible.template;

import A.Q;
import com.xiaomi.onetrack.api.al;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, Class<? extends b>> f25662a;

    static {
        HashMap<String, Class<? extends b>> map = new HashMap<>();
        f25662a = map;
        map.put("mark", SimpleMarkTemplate.class);
        map.put(al.f19808o, MessageTemplate.class);
        map.put("standard", StandardTemplate.class);
        map.put("standard_button", StandardButtonTemplate.class);
        map.put("notification", NotificationTemplate.class);
        map.put("head_button", HeadButtonTemplate.class);
        map.put("infoOperation", InfoOperationMarkTemplate.class);
        map.put("summary", SummaryMarkTemplate.class);
        map.put("simpleItem", SimpleItemMarkTemplate.class);
        map.put("settingInfo", SettingInfoMarkTemplate.class);
        map.put("ternary", TernaryLayoutTemplate.class);
    }

    public static void a(Class cls, String str) {
        HashMap<String, Class<? extends b>> map = f25662a;
        if (map.containsKey(str)) {
            throw new IllegalArgumentException(Q.e("Template name '", str, "' has been registered! Please do not register repeatedly."));
        }
        map.put(str, cls);
    }
}
