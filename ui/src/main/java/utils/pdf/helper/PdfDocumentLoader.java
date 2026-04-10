package utils.pdf.helper;

import lombok.NoArgsConstructor;
import lombok.extern.java.Log;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.testng.Assert;
import utils.pdf.reader.PdfTableStripper;

import java.awt.geom.Rectangle2D;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

;

@Log
@NoArgsConstructor
public class PdfDocumentLoader {
	private PDDocument document;
	private PdfTableStripper pdfTableParser;
	public static int rows;


	
	public PDDocument loadDocument(File file) {
		try {

			document = PDDocument.load(file);
		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "File loading failed: " + e.getMessage());
			Assert.fail();
		//	log.warning("File loading failed: " + e.getMessage());
		}
		return document;
	}

	public PdfTableStripper setupDocument(Rectangle2D region, double dx, int pageIndex) {
		try {
			
			pdfTableParser = new PdfTableStripper();
			pdfTableParser.setRegion(region);
			pdfTableParser.setDx(dx);
			PDPage page = document.getPage(pageIndex);
			pdfTableParser.extractTable(page);
			// pdfTableParser.getColumns();
			rows = pdfTableParser.getRows();
		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing failed: " + e.getMessage());
			Assert.fail();
		//	log.warning("Document parsing failed: " + e.getMessage());
		}
		return pdfTableParser;
	}

	public PdfTableStripper setupDocumentAnkit(Rectangle2D region, double dx, int pageIndex) {
		try {
			pdfTableParser = new PdfTableStripper();
			pdfTableParser.setRegion(region);
			pdfTableParser.setDx(dx);
			PDPage page = document.getPage(pageIndex);
			pdfTableParser.extractTable(page);
			// pdfTableParser.getColumns();
			rows = pdfTableParser.getRows();
		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing failed: " + e.getMessage());
			Assert.fail();
		//	log.warning("Document parsing failed: " + e.getMessage());
		}
		return pdfTableParser;
	}

	public void closeDocument() {
		if (Objects.nonNull(document)) {
			try {
				document.close();
			} catch (IOException e) {
				//testSteps.log(Status.FAIL, "Document closing failed: " + e.getMessage());
				Assert.fail();
			//	log.warning("Document closing failed: " + e.getMessage());
			}
		}
	}
}