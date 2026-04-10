package org.jcodec.containers.mp4.boxes;

/* JADX INFO: loaded from: classes7.dex */
public class ProductionApertureBox extends ClearApertureBox {
    public static final String PROF = "prof";

    public ProductionApertureBox(b bVar) {
        super(bVar);
    }

    public static ProductionApertureBox createProductionApertureBox(int i10, int i11) {
        ProductionApertureBox productionApertureBox = new ProductionApertureBox(new b(PROF));
        productionApertureBox.width = i10;
        productionApertureBox.height = i11;
        return productionApertureBox;
    }
}
