package miuix.appcompat.app;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.market.sdk.utils.Constants$Properties;
import java.io.IOException;
import miuix.core.util.SystemProperties;
import miuix.smooth.SmoothContainerDrawable2;
import oh.C3113a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
public class AdaptRoundButtonDrawable extends SmoothContainerDrawable2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f24455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f24456j;

    @Override // miuix.smooth.SmoothContainerDrawable2, android.graphics.drawable.Drawable
    public final void inflate(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int[] iArr = C3113a.m.AdaptRoundButtonDrawable;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        float f10 = resources.getDisplayMetrics().density;
        this.f24455i = typedArrayObtainAttributes.getDimension(C3113a.m.AdaptRoundButtonDrawable_buttonRadius, 16.0f * f10);
        this.f24456j = typedArrayObtainAttributes.getDimension(C3113a.m.AdaptRoundButtonDrawable_buttonCapsuleRadius, f10 * 36.0f);
        typedArrayObtainAttributes.recycle();
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        if (Ec.a.f2221a == -1) {
            Ec.a.f2221a = SystemProperties.getInt(Constants$Properties.RO_MIUI_UI_VERSION_CODE, 0);
        }
        if (Ec.a.f2221a >= 15) {
            d(this.f24455i);
        } else {
            d(this.f24456j);
        }
    }
}
