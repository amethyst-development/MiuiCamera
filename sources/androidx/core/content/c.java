package androidx.core.content;

import android.content.UriMatcher;
import android.net.Uri;
import androidx.core.content.IntentSanitizer;
import androidx.core.util.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11029a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f11029a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.core.content.IntentSanitizer.Builder.g(android.net.Uri, java.lang.String):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.core.content.UriMatcherCompat.a(android.content.UriMatcher, android.net.Uri):boolean */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.core.util.Predicate.c(java.lang.Object, java.lang.Object):boolean */
    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        int i10 = this.f11029a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return IntentSanitizer.Builder.lambda$allowExtraOutput$16((String) obj2, (Uri) obj);
            case 1:
                return UriMatcherCompat.lambda$asPredicate$0((UriMatcher) obj2, (Uri) obj);
            default:
                return obj2.equals(obj);
        }
    }
}
