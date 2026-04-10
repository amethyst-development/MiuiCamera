package androidx.window.embedding;

import Cg.m;
import Cg.p;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.idm.api.IDMServer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u001f\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/window/embedding/MatcherUtils;", "", "()V", "sDebugMatchers", "", "sMatchersTag", "", "areActivityOrIntentComponentsMatching", IDMServer.PERSIST_TYPE_ACTIVITY, "Landroid/app/Activity;", "ruleComponent", "Landroid/content/ComponentName;", "areActivityOrIntentComponentsMatching$window_release", "areComponentsMatching", "activityComponent", "areComponentsMatching$window_release", "wildcardMatch", "name", "pattern", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MatcherUtils {
    public static final MatcherUtils INSTANCE = new MatcherUtils();
    public static final boolean sDebugMatchers = false;
    public static final String sMatchersTag = "SplitRuleResolution";

    private MatcherUtils() {
    }

    private final boolean wildcardMatch(String name, String pattern) {
        if (!p.Q(pattern, CloudFilterItem.FILTER_TYPE_ALL, false)) {
            return false;
        }
        if (pattern.equals(CloudFilterItem.FILTER_TYPE_ALL)) {
            return true;
        }
        if (p.W(pattern, CloudFilterItem.FILTER_TYPE_ALL, 0, false, 6) != p.Z(6, pattern, CloudFilterItem.FILTER_TYPE_ALL) || !m.H(pattern, CloudFilterItem.FILTER_TYPE_ALL, false)) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end");
        }
        String strSubstring = pattern.substring(0, pattern.length() - 1);
        l.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return m.P(name, strSubstring, false);
    }

    public final boolean areActivityOrIntentComponentsMatching$window_release(Activity activity, ComponentName ruleComponent) {
        ComponentName component;
        l.f(activity, "activity");
        l.f(ruleComponent, "ruleComponent");
        if (areComponentsMatching$window_release(activity.getComponentName(), ruleComponent)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent == null || (component = intent.getComponent()) == null) {
            return false;
        }
        return INSTANCE.areComponentsMatching$window_release(component, ruleComponent);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean areComponentsMatching$window_release(ComponentName activityComponent, ComponentName ruleComponent) {
        boolean z4;
        boolean z7;
        l.f(ruleComponent, "ruleComponent");
        if (activityComponent == null) {
            return l.a(ruleComponent.getPackageName(), CloudFilterItem.FILTER_TYPE_ALL) && l.a(ruleComponent.getClassName(), CloudFilterItem.FILTER_TYPE_ALL);
        }
        String string = activityComponent.toString();
        l.e(string, "activityComponent.toString()");
        if (p.Q(string, CloudFilterItem.FILTER_TYPE_ALL, false)) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.");
        }
        if (!l.a(activityComponent.getPackageName(), ruleComponent.getPackageName())) {
            String packageName = activityComponent.getPackageName();
            l.e(packageName, "activityComponent.packageName");
            String packageName2 = ruleComponent.getPackageName();
            l.e(packageName2, "ruleComponent.packageName");
            z4 = wildcardMatch(packageName, packageName2);
        }
        if (!l.a(activityComponent.getClassName(), ruleComponent.getClassName())) {
            String className = activityComponent.getClassName();
            l.e(className, "activityComponent.className");
            String className2 = ruleComponent.getClassName();
            l.e(className2, "ruleComponent.className");
            z7 = wildcardMatch(className, className2);
        }
        return z4 && z7;
    }
}
