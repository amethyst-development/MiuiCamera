package miuix.recyclerview.widget;

import miuix.animation.property.IntValueProperty;

/* JADX INFO: loaded from: classes6.dex */
public class HorizontalSnapHelper extends SpringSnapHelper {

    public class a extends IntValueProperty {
        public a() {
            super("scrollX", 0.2f);
        }

        @Override // miuix.animation.property.IntValueProperty, miuix.animation.property.IIntValueProperty
        public final int getIntValue(Object obj) {
            return HorizontalSnapHelper.this.f26453a;
        }

        @Override // miuix.animation.property.IntValueProperty, miuix.animation.property.IIntValueProperty
        public final void setIntValue(Object obj, int i10) {
            HorizontalSnapHelper horizontalSnapHelper = HorizontalSnapHelper.this;
            horizontalSnapHelper.getClass();
            horizontalSnapHelper.f26453a = i10;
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
        throw null;
    }
}
