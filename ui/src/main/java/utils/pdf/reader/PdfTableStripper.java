package utils.pdf.reader;

import lombok.NonNull;
import lombok.extern.java.Log;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.PDFTextStripperByArea;
import org.apache.pdfbox.text.TextPosition;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Rectangle2D.Double;
import java.awt.geom.Rectangle2D.Float;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;
import java.util.*;

@Log
@NonNull
public class PdfTableStripper extends PDFTextStripper {
    private AffineTransform flipAT;
    private AffineTransform rotateAT;
    private Set<Rectangle2D> boxes;
    private double dx = 1.0D;
    private double dy = 0.0D;
    private Rectangle2D regionArea;
    private int numberRows = 0;
    private int numberCols = 0;
    private PDFTextStripperByArea regionStripper;


    public void setDx(double dx) {
        this.dx = dx;
    }

    public PdfTableStripper() throws IOException {
        super.setShouldSeparateByBeads(false);
        this.regionStripper = new PDFTextStripperByArea();
        this.regionStripper.setSortByPosition(true);

    }

    public void setRegion(Rectangle2D rect) {
        this.regionArea = rect;
    }

    public int getRows() {
        return this.numberRows;
    }

    public int getColumns() {
        return this.numberCols;
    }

    public String getText(int row, int col) {

        return this.regionStripper.getTextForRegion("el" + col + "x" + row);


    }

    // @Step("Get all text from table row {0}")
    public List<String> getRowText(int row) {

        List<String> rowText = new ArrayList();

        for (int i = 0; i < this.numberCols; ++i) {
            rowText.add(this.regionStripper.getTextForRegion("el" + i + "x" + row));
        }

        return rowText;
    }

    // @Step("Get all text from table column {0}")
    public List<String> getColumnText(int col) {

        List<String> colText = new ArrayList();

        for (int i = 0; i < this.numberRows; ++i) {
            colText.add(this.regionStripper.getTextForRegion("el" + col + "x" + i));
        }

        return colText;
    }

    public void extractTable(PDPage pdPage) throws IOException {

        this.setStartPage(this.getCurrentPageNo());
        this.setEndPage(this.getCurrentPageNo());
        this.boxes = new HashSet();
        this.flipAT = new AffineTransform();
        this.flipAT.translate(0.0D, (double) pdPage.getBBox().getHeight());
        this.flipAT.scale(1.0D, -1.0D);
        this.rotateAT = new AffineTransform();
        int rotation = pdPage.getRotation();
        if (rotation != 0) {
            PDRectangle mediaBox = pdPage.getMediaBox();
            switch (rotation) {
                case 90:
                    this.rotateAT.translate((double) mediaBox.getHeight(), 0.0D);
                    break;
                case 180:
                    this.rotateAT.translate((double) mediaBox.getWidth(), (double) mediaBox.getHeight());
                    break;
                case 270:
                    this.rotateAT.translate(0.0D, (double) mediaBox.getWidth());
            }

            this.rotateAT.rotate(Math.toRadians((double) rotation));
        }

        OutputStreamWriter dummy = new OutputStreamWriter(new ByteArrayOutputStream());

        try {
            super.output = dummy;
            super.processPage(pdPage);
        } catch (Throwable var8) {
            try {
                dummy.close();
            } catch (Throwable var7) {
                var8.addSuppressed(var7);
            }

            throw var8;
        }

        dummy.close();
        Rectangle2D[][] regions = this.calculateTableRegions();

        for (int column = 0; column < this.numberCols; ++column) {
            for (int row = 0; row < this.numberRows; ++row) {
                Rectangle2D region = regions[column][row];
                this.regionStripper.addRegion("el" + column + "x" + row, region);
            }
        }

        this.regionStripper.extractRegions(pdPage);
    }

    private Rectangle2D[][] calculateTableRegions() {
        LinkedList<Interval> columns = new LinkedList();
        LinkedList<Interval> rows = new LinkedList();
        Iterator var3 = this.boxes.iterator();

        Interval column;
        while (var3.hasNext()) {
            Rectangle2D box = (Rectangle2D) var3.next();
            Interval x = new Interval(box.getMinX(), box.getMaxX());
            column = new Interval(box.getMinY(), box.getMaxY());
            Interval.addTo(x, columns);
            Interval.addTo(column, rows);
        }

        this.numberRows = rows.size();
        this.numberCols = columns.size();
        Rectangle2D[][] regions = new Rectangle2D[this.numberCols][this.numberRows];
        int i = 0;

        for (Iterator var12 = columns.iterator(); var12.hasNext(); ++i) {
            column = (Interval) var12.next();
            int j = 0;

            for (Iterator var8 = rows.iterator(); var8.hasNext(); ++j) {
                Interval row = (Interval) var8.next();
                regions[this.numberCols - i - 1][this.numberRows - j - 1] = new Double(column.start, row.start, column.end - column.start, row.end - row.start);
            }
        }

        return regions;
    }

    protected void writeString(String string, List<TextPosition> textPositions) throws IOException {
        Iterator var3 = textPositions.iterator();

        while (var3.hasNext()) {
            TextPosition text = (TextPosition) var3.next();
            AffineTransform at = text.getTextMatrix().createAffineTransform();
            PDFont font = text.getFont();
            BoundingBox bBox = font.getBoundingBox();
            float xAdvance = font.getWidth(text.getCharacterCodes()[0]);
            Float rect = new Float(0.0F, bBox.getLowerLeftY(), xAdvance, bBox.getHeight());
            if (font instanceof PDType3Font) {
                at.concatenate(font.getFontMatrix().createAffineTransform());
            } else {
                at.scale(0.0010000000474974513D, 0.0010000000474974513D);
            }

            Shape transformedShape = at.createTransformedShape(rect);
            transformedShape = this.flipAT.createTransformedShape(transformedShape);
            transformedShape = this.rotateAT.createTransformedShape(transformedShape);
            Rectangle2D bounds = transformedShape.getBounds2D();
            Rectangle2D hitBox = bounds.getBounds2D();
            hitBox.add(bounds.getMinX() - this.dx, bounds.getMinY() - this.dy);
            hitBox.add(bounds.getMaxX() + this.dx, bounds.getMaxY() + this.dy);
            List<Rectangle2D> intersectList = new ArrayList();
            Iterator var14 = this.boxes.iterator();

            Rectangle2D box;
            while (var14.hasNext()) {
                box = (Rectangle2D) var14.next();
                if (box.intersects(hitBox)) {
                    intersectList.add(box);
                }
            }

            var14 = intersectList.iterator();

            while (var14.hasNext()) {
                box = (Rectangle2D) var14.next();
                bounds.add(box);
                this.boxes.remove(box);
            }

            this.boxes.add(bounds);
        }

    }

    public final void setShouldSeparateByBeads(boolean aShouldSeparateByBeads) {
    }

    protected void processTextPosition(TextPosition text) {
        if (!Objects.nonNull(this.regionArea) || this.regionArea.contains((double) text.getX(), (double) text.getY())) {
            super.processTextPosition(text);
        }

    }

    public static class Interval {
        double start;
        double end;

        Interval(double start, double end) {
            this.start = start;
            this.end = end;
        }

        public void add(Interval column) {
            if (column.start < this.start) {
                this.start = column.start;
            }

            if (column.end > this.end) {
                this.end = column.end;
            }

        }

        static void addTo(Interval interval, LinkedList<Interval> columns) {
            int elementIndex = 0;

            Iterator intervalIterator;
            Interval col;
            for (intervalIterator = columns.iterator(); intervalIterator.hasNext(); ++elementIndex) {
                col = (Interval) intervalIterator.next();
                if (interval.end >= col.start) {
                    if (interval.start <= col.end) {
                        interval.add(col);
                        intervalIterator.remove();
                    }
                    break;
                }
            }

            while (intervalIterator.hasNext()) {
                col = (Interval) intervalIterator.next();
                if (interval.start > col.end) {
                    break;
                }

                interval.add(col);
                intervalIterator.remove();
            }

            columns.add(elementIndex, interval);
        }
    }
}

