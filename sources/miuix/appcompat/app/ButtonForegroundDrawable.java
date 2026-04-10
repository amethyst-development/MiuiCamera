package miuix.appcompat.app;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.market.sdk.utils.Constants$Properties;
import java.io.IOException;
import miuix.appcompat.app.AlphaBlendingDrawable;
import miuix.core.util.SystemProperties;
import oh.C3113a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes6.dex */
public class ButtonForegroundDrawable extends AlphaBlendingDrawable {
    @Override // miuix.appcompat.app.AlphaBlendingDrawable, android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, C3113a.m.AdaptRoundButtonDrawable, 0, 0) : resources.obtainAttributes(attributeSet, C3113a.m.AdaptRoundButtonDrawable);
        float f10 = resources.getDisplayMetrics().density;
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.AdaptRoundButtonDrawable_buttonRadius, (int) (16.0f * f10));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.AdaptRoundButtonDrawable_buttonCapsuleRadius, (int) (f10 * 36.0f));
        typedArrayObtainStyledAttributes.recycle();
        if (Ec.a.f2221a == -1) {
            Ec.a.f2221a = SystemProperties.getInt(Constants$Properties.RO_MIUI_UI_VERSION_CODE, 0);
        }
        int i10 = Ec.a.f2221a;
        AlphaBlendingDrawable.a aVar = this.b;
        if (i10 >= 15) {
            if (this.e == dimensionPixelSize) {
                return;
            }
            this.e = dimensionPixelSize;
            aVar.d = dimensionPixelSize;
            invalidateSelf();
            return;
        }
        if (this.e == dimensionPixelSize2) {
            return;
        }
        this.e = dimensionPixelSize2;
        aVar.d = dimensionPixelSize2;
        invalidateSelf();
    }
}
