package ui;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.FolmeObject;
import miuix.animation.IFolme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import ui.C3436d;
import ui.C3436d.e;

/* JADX INFO: renamed from: ui.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewTreeObserverOnPreDrawListenerC3437e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28878a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3436d f28879c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public ViewTreeObserverOnPreDrawListenerC3437e(C3436d c3436d, int i10, int i11) {
        this.f28879c = c3436d;
        this.f28878a = i10;
        this.b = i11;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C3436d c3436d = this.f28879c;
        c3436d.e.getViewTreeObserver().removeOnPreDrawListener(this);
        View view = c3436d.e;
        if (!view.isAttachedToWindow() || view.getWidth() == 0 || view.getHeight() == 0) {
            return true;
        }
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int bottom = view.getBottom();
        C3436d.e eVar = c3436d.f28858i;
        AnimConfig animConfig = c3436d.b;
        if (eVar != null) {
            animConfig.removeListeners(eVar);
        }
        C3436d.e eVar2 = c3436d.new e(new Rect(left, top, right, bottom), this.f28878a, this.b);
        c3436d.f28858i = eVar2;
        animConfig.addListeners(eVar2);
        C3436d.c cVar = C3436d.f28852p;
        animConfig.setSpecial(cVar, FolmeEase.sinOut(300L), new float[0]);
        IFolme iFolmeUse = Folme.use(view);
        ViewProperty viewProperty = ViewProperty.ALPHA;
        iFolmeUse.resetTo(viewProperty, Float.valueOf(0.0f)).to(viewProperty, Float.valueOf(1.0f), c3436d.f28853a);
        AnimState animState = new AnimState();
        C3436d.a aVar = C3436d.f28851o;
        AnimState animStateAdd = animState.add(aVar, 0.0d).add(cVar, 0.0d);
        AnimState animStateAdd2 = new AnimState(TtmlNode.END).add(aVar, 1.0d).add(cVar, c3436d.f28859j);
        Folme.use((FolmeObject) c3436d);
        c3436d.f28854c.resetTo(animStateAdd).to(animStateAdd2, animConfig);
        return false;
    }
}
