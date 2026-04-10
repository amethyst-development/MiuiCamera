package aa;

import O1.h;
import android.view.MotionEvent;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.google.android.material.color.utilities.DynamicColor;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.google.android.material.color.utilities.TonalPalette;
import java.util.function.Function;
import r2.g;

/* JADX INFO: renamed from: aa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1170a implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10824a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1170a(Object obj, int i10) {
        this.f10824a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.top.FragmentTopMenu.Td(com.android.camera.fragment.top.FragmentTopMenu, r2.g$c):r2.h */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10824a) {
            case 0:
                return (Boolean) ((h) this.b).invoke(obj);
            case 1:
                return ((g.c) obj).updateResource(((FragmentTopMenu) this.b).mCurrentMode);
            case 2:
                return DynamicColor.lambda$fromArgb$0((TonalPalette) this.b, (DynamicScheme) obj);
            case 3:
                return ((MaterialDynamicColors) this.b).lambda$onPrimaryFixedVariant$115((DynamicScheme) obj);
            case 4:
                ((a4.b) obj).D6((MotionEvent) this.b);
                return Boolean.TRUE;
            default:
                return (Boolean) ((h) this.b).invoke(obj);
        }
    }
}
