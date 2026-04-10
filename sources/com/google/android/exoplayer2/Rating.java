package com.google.android.exoplayer2;

import A.C0644w3;
import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Rating implements Bundleable {
    public static final Bundleable.Creator<Rating> CREATOR = new A.W(11);
    static final int FIELD_RATING_TYPE = 0;
    static final int RATING_TYPE_HEART = 0;
    static final int RATING_TYPE_PERCENTAGE = 1;
    static final int RATING_TYPE_STAR = 2;
    static final int RATING_TYPE_THUMB = 3;
    static final int RATING_TYPE_UNSET = -1;
    static final float RATING_UNSET = -1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    public static Rating fromBundle(Bundle bundle) {
        int i10 = bundle.getInt(keyForField(0), -1);
        if (i10 == 0) {
            return (Rating) HeartRating.CREATOR.fromBundle(bundle);
        }
        if (i10 == 1) {
            return (Rating) PercentageRating.CREATOR.fromBundle(bundle);
        }
        if (i10 == 2) {
            return (Rating) StarRating.CREATOR.fromBundle(bundle);
        }
        if (i10 == 3) {
            return (Rating) ThumbRating.CREATOR.fromBundle(bundle);
        }
        throw new IllegalArgumentException(C0644w3.i("Unknown RatingType: ", i10));
    }

    private static String keyForField(int i10) {
        return Integer.toString(i10, 36);
    }

    public abstract boolean isRated();
}
