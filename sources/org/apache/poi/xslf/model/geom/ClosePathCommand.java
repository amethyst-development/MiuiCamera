package org.apache.poi.xslf.model.geom;

import java.awt.geom.GeneralPath;

/* JADX INFO: loaded from: classes7.dex */
public class ClosePathCommand implements PathCommand {
    @Override // org.apache.poi.xslf.model.geom.PathCommand
    public void execute(GeneralPath generalPath, Context context) {
        generalPath.closePath();
    }
}
