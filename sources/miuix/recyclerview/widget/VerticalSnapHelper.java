package miuix.recyclerview.widget;

import miuix.animation.property.IntValueProperty;

/* JADX INFO: loaded from: classes6.dex */
public class VerticalSnapHelper extends SpringSnapHelper {

    public class a extends IntValueProperty {
        public a() {
            super("scrollY", 0.2f);
        }

        @Override // miuix.animation.property.IntValueProperty, miuix.animation.property.IIntValueProperty
        public final int getIntValue(Object obj) {
            return VerticalSnapHelper.this.f26453a;
        }

        @Override // miuix.animation.property.IntValueProperty, miuix.animation.property.IIntValueProperty
        public final void setIntValue(Object obj, int i10) {
            VerticalSnapHelper verticalSnapHelper = VerticalSnapHelper.this;
            verticalSnapHelper.getClass();
            verticalSnapHelper.f26453a = i10;
            throw null;
        }
    }

    @Override // miuix.recyclerview.widget.SpringSnapHelper
    public final void a() {
        super.a();
        new a();
    }

    @Override // miuix.recyclerview.widget.SpringSnapHelper
    public final void b() {
        if (this.b != Integer.MAX_VALUE) {
            throw null;
        }
        throw null;
    }
}
