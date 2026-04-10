package androidx.core.content;

import androidx.core.util.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11030a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.core.content.IntentSanitizer.Builder.allowAction(java.lang.String):androidx.core.content.IntentSanitizer$Builder, androidx.core.content.IntentSanitizer.Builder.allowCategory(java.lang.String):androidx.core.content.IntentSanitizer$Builder, androidx.core.content.IntentSanitizer.Builder.allowPackage(java.lang.String):androidx.core.content.IntentSanitizer$Builder, androidx.core.content.IntentSanitizer.Builder.allowType(java.lang.String):androidx.core.content.IntentSanitizer$Builder] */
    public /* synthetic */ d(String str) {
        this.f11030a = str;
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        return this.f11030a.equals((String) obj);
    }
}
