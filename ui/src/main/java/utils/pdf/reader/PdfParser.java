package utils.pdf.reader;


import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.java.Log;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;
import org.testng.Assert;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Log
@Data
@NoArgsConstructor
public class PdfParser {
	private PDDocument pdDocument;
	private int startPage;
	private int currentPage;
	private int y;
	public String pathname;
	public int endPageNumber;


	public @Setter
	@Getter
	int rowCount;
	private @Setter
	@Getter
	String textToFind;

	public @Setter
	@Getter
	List<Integer> y_Coordinates = new ArrayList<Integer>();
	public @Setter
	@Getter
	List<Integer> x_Coordinates = new ArrayList<Integer>();
	public @Setter
	@Getter
	List<Integer> page_Numbers = new ArrayList<Integer>();
	public static List<String> sortedDataLabels = new ArrayList<>();

	public PdfParser(PDDocument document, int startPage) {
		this.pdDocument = document;
		this.startPage = startPage;

	}

	// public pdfRegions pdfRegion= new pdfRegions(document);

	public PdfParser(PDDocument document) {
		this.pdDocument = document;
	}

	public List<String> getPlainText() {
		PDFTextStripper stripper = null;
		List<String> result = new ArrayList<>();
		try {
			stripper = new PDFTextStripper();
			result = Arrays.asList(stripper.getText(pdDocument).split("/r/n"));
		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing error: " + e.getMessage());
			Assert.fail();
			//	log.warning("Document parsing failed: " + e.getMessage());
		}
		return result;
	}

	public List<String> getAllTextStartingFromPage(int startPage) {
		endPageNumber = pdDocument.getNumberOfPages();
		return getTextLineByLineFromPdf(startPage, pdDocument.getNumberOfPages());
	}

	public List<String> getTextLineByLineFromPdf(int startPage, int endPage) {
		PDFTextStripper stripper = null;
		try {

			stripper = new PDFTextStripper() {
				String prevBaseFont = "";
				float prevBaseSize = 0;

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					StringBuilder builder = new StringBuilder();
					for (TextPosition position : textPositions) {
						String baseFont = position.getFont().getName();
						float baseSize = position.getFontSizeInPt();
						if (Objects.nonNull(baseFont) && !baseFont.equals(prevBaseFont)) {
							prevBaseFont = baseFont;
						}
						if (Objects.nonNull(baseSize) && baseSize != prevBaseSize) {
							prevBaseSize = baseSize;
						}
						builder.append(position.getUnicode());
					}
					writeString(builder.toString());
				}
			};
		} catch (IOException e) {
			log.warning("Document parsing failed: " + e.getMessage());
		}

		stripper.setStartPage(startPage);
		stripper.setEndPage(endPage);
		String content = "";
		try {
			content = stripper.getText(pdDocument);
		} catch (IOException e) {
			log.warning("Document parsing failed: " + e.getMessage());
		}
		String[] pdfLinesWithFont = content.split("/r/n");
		return Arrays.asList(pdfLinesWithFont);
	}

	private void setY(int y) {
		this.y = y;
	}

	private int getY() {
		return this.y;
	}

	// new method to get sorted order
	public void getE2bSortedDataLabels() {
		PDFTextStripper stripper = null;
		sortedDataLabels.clear();
		try {
			stripper = new PDFTextStripper() {
				int prevDataXpos = 0;
				String prevText = "";

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					int Yposition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					int dataXPos = Math.round(textPositions.stream().findFirst().get().getXDirAdj());
					if (dataXPos - prevDataXpos > 222 && dataXPos > 300 && Yposition < 700) {
						sortedDataLabels.add(prevText);
					} else {
						if (dataXPos > 200 && dataXPos < 300 && Yposition < 700 && currentFont.contains("ArialMT") || text.contains("ElementNumber")) {
							sortedDataLabels.add(text);
						}
					}
					prevText = text;
					prevDataXpos = dataXPos;
					writeString(text);
				}
			};
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(0);
		stripper.setEndPage(pdDocument.getNumberOfPages());
		try {
			stripper.getText(pdDocument);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void getDifferenceReportSortedDataLabels() throws IOException {
		PDFTextStripper stripper = null;
		sortedDataLabels.clear();
		try {
			stripper = new PDFTextStripper() {
				int prevY;
				String prevString;

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					int Yposition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					int dataXPos = Math.round(textPositions.stream().findFirst().get().getXDirAdj());
					if (dataXPos < 80 && currentFont.contains("ArialMT")) {
						byte[] ascii = text.getBytes(StandardCharsets.US_ASCII);
						String asciiString = new String(ascii, "UTF8");
						String replaceString = asciiString.replace("?", " ").trim();
						String eachElem = asciiString.endsWith("?") ? replaceString + "?"
								: asciiString.contains("??(N") ? replaceString.replace("  (N", "? (N") :
								replaceString;
						if (Yposition - prevY <= 10 && !(Yposition - prevY < 0)) {
							sortedDataLabels.remove(sortedDataLabels.size() - 1);
							sortedDataLabels.add(prevString + " " + eachElem);
						} else {
							sortedDataLabels.add(eachElem);
						}
						prevString = eachElem;
						prevY = Yposition;
					}

					writeString(text);
				}
			};
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(0);
		stripper.setEndPage(pdDocument.getNumberOfPages());
		stripper.getText(pdDocument);
	}

	// New method for multi Line Data
	public int getStringCoordinates(Object textToFind, int leftColumnText_yCoordinate, int startPage) {
		PDFTextStripper stripper = null;
		int count = 0;

		try {
			stripper = new PDFTextStripper() {
				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					if (text.toLowerCase().contains(getTextToFind().toLowerCase())) {
						int Yposition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
						if (Yposition - leftColumnText_yCoordinate < getRowCount() + 1 * 10) {
							setY(Yposition);
						}
					}
					writeString(text);
				}
			};

		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(startPage);
		stripper.setEndPage(startPage);
		setTextToFind(textToFind.toString());
		try {
			int value = getTextToFind().length() - 1;
			if (!stripper.getText(pdDocument).contains(getTextToFind())) {
				while (value != 0) {
					String data = getTextToFind().subSequence(0, value - 2).toString();
					setTextToFind(data);
					if (stripper.getText(pdDocument).contains(getTextToFind())) {
						break;
					}
					value--;
					count++;
					if (count > 27) {
						setRowCount(getRowCount() + 1);
						count = 0;
					}
				}
			}
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		return getY();
	}

	// Pdf Parsing for R2 Plus
	public void getStringR2PlusCoordinates(Object textToFind) throws IOException {
		PDFTextStripper stripper = null;
		List<Integer> pages = new ArrayList<>();
		List<Integer> yCoord = new ArrayList<>();

		try {
			stripper = new PDFTextStripper() {
				String prevText = "";

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					int Yposition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
					int dataXPos = Math.round(textPositions.stream().findFirst().get().getXDirAdj());
					if (prevText.equals(textToFind.toString()) && dataXPos > 300) {
						pages.add(getCurrentPageNo());
						yCoord.add(Yposition);
					}
					prevText = text;
					writeString(text);
				}
			};

		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(startPage);
		stripper.setEndPage(pdDocument.getNumberOfPages());
		if (!stripper.getText(pdDocument).contains(textToFind.toString())) {
			throw new NoSuchElementException("Header" + textToFind + " not found");
		}
		setPage_Numbers(pages);
		setY_Coordinates(yCoord);
	}

	public Multimap<String, ArrayList<Integer>> getStringCoordinates(String textToFind) {
		int endpage;
		Multimap<String, ArrayList<Integer>> multiMap = ArrayListMultimap.create();
		ArrayList<Integer> y1 = new ArrayList<Integer>();
		ArrayList<Integer> y2 = new ArrayList<Integer>();
		ArrayList<Integer> fontSize = new ArrayList<Integer>();
		setCurrentPage(0);
		PDFTextStripper stripper = null;
		try {
			stripper = new PDFTextStripper() {

				protected void writeString(String string, List<TextPosition> textPositions) throws IOException {
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();

					byte[] ascii = string.getBytes(StandardCharsets.UTF_8);
					String asciiString = new String(ascii, StandardCharsets.UTF_8);
					String pdfString = asciiString.endsWith("?") ? asciiString.replace("?", " ").trim() + "?"
							: asciiString.replace("?", " ");
					if ((pdfString).equalsIgnoreCase(textToFind)
							&& currentFont.contains("ArialMT")) {
						int y = Math.round(textPositions.get(0).getYDirAdj());
						Integer textFontSize = Math.round(textPositions.get(textPositions.size() - 1).getFontSize());
						fontSize.add(textFontSize);
						//System.out.println("Font Size --> " + textFontSize);
						int pageno = getCurrentPageNo();
						y1.add(y);
						y2.add(pageno);
						// setY(Math.round(textPositions.get(0).getYDirAdj()));
						if (multiMap.isEmpty()) {
							multiMap.put(textToFind, y1);
							multiMap.put(textToFind, y2);

							multiMap.put(textToFind, fontSize);
							// System.out.println("MultiMap --> " + multiMap.toString());
						}
						Set<String> keys = multiMap.keySet();
						for (String key : keys) {

						}
						setCurrentPage(getCurrentPageNo());
					}

					// iterate through the key set and display key and values

					writeString(string);

				}

			};

		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing error: " + e.getMessage());
			Assert.fail();
			//	log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(0);
		stripper.setEndPage(getPdDocument().getNumberOfPages());
		endpage = stripper.getEndPage();

		try {
			if (!stripper.getText(pdDocument).contains(textToFind)) {
				y_Coordinates = y1;
				page_Numbers = y2;

				return multiMap;

			}
		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing error: " + e.getMessage());
			Assert.fail();
			//	log.warning("Document parsing error: " + e.getMessage());
		}
		y_Coordinates = y1;
		page_Numbers = y2;

		return multiMap;
	}

	public Map<Integer, String> mapTextCoordinates(int startPage) {
		PDFTextStripper stripper = null;
		Map<Integer, String> lineCoordinates = new TreeMap<>();
		try {
			stripper = new PDFTextStripper() {
				float prevYPosition = 0;

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					int newYPosition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					byte[] ascii = text.getBytes(StandardCharsets.US_ASCII);
					String asciiString = new String(ascii, "UTF8");
					String decodedPdfString = asciiString.replace("?", " ");
					if (!decodedPdfString.trim().isEmpty()) {
						lineCoordinates.put(newYPosition, (textPositions.get(textPositions.size() - 1).getFontSize() + " "
								+ currentFont + " " + text));
					}
					prevYPosition = newYPosition;
					writeString(text);
				}
			};

		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing error: " + e.getMessage());
			Assert.fail();
		}
		Objects.requireNonNull(stripper).setStartPage(startPage);
		stripper.setEndPage(startPage);
		try {
			stripper.getText(pdDocument);
		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing error: " + e.getMessage());
			Assert.fail();
		}

		return lineCoordinates;

	}

	public int findNextRowCordinates(String firstHeader, int topMargin, int pageno) {
		int firstHeaderCoordinate = topMargin;
		Map<Integer, String> stringCoordinates = mapTextCoordinates(pageno);
		for (Map.Entry<Integer, String> entry : stringCoordinates.entrySet()) {
			Integer stringYCoordinate = entry.getKey();
			String stringText = entry.getValue();

			if (((stringText.contains("9.0") && (stringText.contains("ArialMT") || (stringText.contains("Page"))))) && stringYCoordinate > firstHeaderCoordinate + 1) {
				return stringYCoordinate;
			}

		}
		throw new NoSuchElementException("Header next to " + firstHeader + " not found");
	}

	public int findNextLabelRowCordinates(String firstHeader, int topMargin, int pageno) {
		NavigableMap<Integer, String> stringCoordinates = (NavigableMap<Integer, String>) mapTextCoordinates(pageno);
		if (stringCoordinates.lastKey().equals(topMargin)) {
			return topMargin + 14;
		} else {
			try {
				Map.Entry<Integer, String> Nextentry = stringCoordinates.higherEntry(topMargin);
				return Nextentry.getKey();
			} catch (NoSuchElementException e) {
				throw new NoSuchElementException("Header next to " + firstHeader + " not found");
			}
		}
	}

	public int getHeaderStringCoordinates(String textToFind) {
		int endpage;

		setCurrentPage(0);
		PDFTextStripper stripper = null;
		try {
			stripper = new PDFTextStripper() {

				protected void writeString(String string, List<TextPosition> textPositions) throws IOException {
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					if ((string).toLowerCase().equalsIgnoreCase(textToFind.toLowerCase()) && currentFont.contains("BoldMT")) {
						setY(Math.round(textPositions.get(0).getYDirAdj()));
					}
					writeString(string);
				}
			};

		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(0);
		stripper.setEndPage(getPdDocument().getNumberOfPages());
		stripper.setEndPage(startPage + 1);

		try {
			if (!stripper.getText(pdDocument).contains(textToFind)) {
				// pageParam.setPageParamobject(pageParam);


			}
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		return getY();
	}

	public int findNextHeaderRowCordinates(String firstHeader, int topMargin) {
		int firstHeaderCoordinate = topMargin;
		Map<Integer, String> stringCoordinates = mapHeaderTextCoordinates(1);
		for (Map.Entry<Integer, String> entry : stringCoordinates.entrySet()) {
			Integer stringYCoordinate = entry.getKey();
			String stringText = entry.getValue();

			if (stringYCoordinate == firstHeaderCoordinate) {
			}
			if ((stringText.contains("10.0") && stringText.contains("Bold")) && stringYCoordinate > firstHeaderCoordinate) {


				return stringYCoordinate;
			}

			if (stringText.contains("9.0")) {
				return stringYCoordinate;
			}
		}
		throw new NoSuchElementException("Header next to " + firstHeader + " not found");
	}

	public Map<Integer, String> mapHeaderTextCoordinates(int startPage) {
		PDFTextStripper stripper = null;
		Map<Integer, String> lineCoordinates = new TreeMap<>();
		try {
			stripper = new PDFTextStripper() {
				float prevYPosition = 0;

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					int newYPosition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					if (currentFont.contains("BoldMT")) {
						lineCoordinates.put(newYPosition, (textPositions.get(textPositions.size() - 1).getFontSize() + " " + currentFont + " " + text));

					}
					writeString(text);
				}
			};

		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(startPage);
		stripper.setEndPage(startPage);
		try {
			stripper.getText(pdDocument);
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}

		return lineCoordinates;

	}

	public String getTextFont(String box) {
		PDFTextStripper stripper = null;
		final String[] testa = new String[1];
		try {
			stripper = new PDFTextStripper() {

				String texta = box;
				String prevBaseFont = "";
				float prevBaseSize = 0;

				protected void writeString(String textq, List<TextPosition> textPositions) throws IOException {
					StringBuilder builder = new StringBuilder();
					if (textq.equals(texta)) {
						for (TextPosition position : textPositions) {
							String baseFont = position.getFont().getName();
							float baseSize = position.getFontSizeInPt();
							if (Objects.nonNull(baseFont) && !baseFont.equals(prevBaseFont)) {
								builder.append('[').append(baseFont).append(']');
								prevBaseFont = baseFont;
							}
							if (Objects.nonNull(baseSize) && baseSize != prevBaseSize) {
								builder.append('[').append("font size: ").append(baseSize).append(']');
								prevBaseSize = baseSize;
							}
							builder.append(position.getUnicode());
						}
					}
					writeString(builder.toString());
					testa[0] = builder.toString();
				}
			};
		} catch (IOException e) {
			log.warning("Document parsing failed: " + e.getMessage());
		}


		String content = "";
		try {
			content = stripper.getText(pdDocument);
		} catch (IOException e) {
			log.warning("Document parsing failed: " + e.getMessage());
		}

		content.replace("\r\n", "");
		return content;
	}

	public Multimap<String, List<Integer>> getBoldStringCoordinates(String textToFind) {
		int endpage;
		Multimap<String, List<Integer>> multiMap = ArrayListMultimap.create();
		List<Integer> y1 = new ArrayList<Integer>();
		List<Integer> y2 = new ArrayList<Integer>();
		setCurrentPage(0);
		PDFTextStripper stripper = null;
		try {
			stripper = new PDFTextStripper() {

				protected void writeString(String string, List<TextPosition> textPositions) throws IOException {
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();

					if ((string).toLowerCase().equalsIgnoreCase(textToFind.toLowerCase()) && currentFont.contains("BoldMT")) {
						//if ((string).toLowerCase().equalsIgnoreCase(textToFind.toLowerCase())&& currentFont.contains("ArialMT")){
						int y = Math.round(textPositions.get(0).getYDirAdj());
						int pageno = getCurrentPageNo();
						y1.add(y);
						y2.add(pageno);
						// setY(Math.round(textPositions.get(0).getYDirAdj()));
						if (multiMap.isEmpty()) {
							multiMap.put(textToFind, y1);
							multiMap.put(textToFind, y2);
						}
						Set<String> keys = multiMap.keySet();
						for (String key : keys) {

						}
						setCurrentPage(getCurrentPageNo());
					}
					// iterate through the key set and display key and values
					writeString(string);

				}

			};

		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(0);
		stripper.setEndPage(getPdDocument().getNumberOfPages());
		endpage = stripper.getEndPage();

		try {
			if (!stripper.getText(pdDocument).contains(textToFind)) {
				// pageParam.setPageParamobject(pageParam);
				y_Coordinates = y1;
				page_Numbers = y2;
				return multiMap;

			}
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		y_Coordinates = y1;
		page_Numbers = y2;

		return multiMap;
	}

	public Multimap<String, List<Integer>> getStringXCoordinates(String textToFind) {
		int endpage;
		Multimap<String, List<Integer>> multiMap = ArrayListMultimap.create();
		List<Integer> y1 = new ArrayList<Integer>();
		List<Integer> y2 = new ArrayList<Integer>();
		setCurrentPage(0);
		PDFTextStripper stripper = null;
		try {
			stripper = new PDFTextStripper() {

				protected void writeString(String string, List<TextPosition> textPositions) throws IOException {
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();


					if ((string).toLowerCase().equalsIgnoreCase(textToFind.toLowerCase()) && !currentFont.contains("Bold")) {
						//if ((string).toLowerCase().equalsIgnoreCase(textToFind.toLowerCase())&& currentFont.contains("ArialMT")){
						int ycord = Math.round(textPositions.get(0).getYDirAdj());
						if (ycord > 97) {
							int y = Math.round(textPositions.get(0).getXDirAdj());
							int pageno = getCurrentPageNo();
							y1.add(y);
							y2.add(pageno);
							// setY(Math.round(textPositions.get(0).getYDirAdj()));
							if (multiMap.isEmpty()) {
								multiMap.put(textToFind, y1);
								multiMap.put(textToFind, y2);
							}
						}
						Set<String> keys = multiMap.keySet();
						for (String key : keys) {

						}
						setCurrentPage(getCurrentPageNo());
					}

					// iterate through the key set and display key and values

					writeString(string);

				}

			};

		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(0);
		stripper.setEndPage(getPdDocument().getNumberOfPages());
		endpage = stripper.getEndPage();

		try {
			if (!stripper.getText(pdDocument).contains(textToFind)) {
				// pageParam.setPageParamobject(pageParam);
				y_Coordinates = y1;
				page_Numbers = y2;
				return multiMap;

			}
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		y_Coordinates = y1;
		page_Numbers = y2;
		if (y_Coordinates.isEmpty()) {
			multiMap.put(textToFind, y1);
		}
		return multiMap;
	}

	public List<String> findAllSubHeadings() {
		int Endpageno = endPageNumber;
		List<String> headers = new ArrayList<>();

		IntStream.range(1, Endpageno + 1).forEach(
				pageNo -> {
					NavigableMap<Integer, String> stringCoordinates = (TreeMap<Integer, String>) mapTextCoordinates(pageNo);
					for (Map.Entry<Integer, String> entry : stringCoordinates.entrySet()) {
						String stringText = entry.getValue();
						if (stringText.contains("ElementNumber") || stringText.contains("Page") || stringText.contains("       ")) {
							String prevValue = stringCoordinates.lowerEntry(entry.getKey()).getValue();
							if (!prevValue.contains("ArialMT")) {
								if (!prevValue.substring(24).equals("Data") && !prevValue.substring(24).matches(".*[(].*[)].*") && !prevValue.contains("Worldwide Unique ID")) {
									headers.add(prevValue.substring(24));
								}
							}
						}
					}
				}
		);
		return headers;
	}

	public List<String> findAllDiffReportSubHeadings() {
		int Endpageno = endPageNumber;
		List<String> headers = new ArrayList<>();

		IntStream.range(1, Endpageno + 1).forEach(
				pageNo -> {
					NavigableMap<Integer, String> stringCoordinates = (TreeMap<Integer, String>) mapTextCoordinates(pageNo);
					for (Map.Entry<Integer, String> entry : stringCoordinates.entrySet()) {
						String stringText = entry.getValue();
						if (stringText.contains("Intake Record") || stringText.contains("Page") || stringText.contains("       ")) {
							String prevValue = stringCoordinates.lowerEntry(entry.getKey()).getValue();
							if (!prevValue.contains("ArialMT") && !prevValue.substring(24).equals("Intake Record")) {
								headers.add(prevValue.substring(24));
							}
						}
					}
				}
		);
		return headers;
	}

	public Map<String, String> getAllE2BDataLables(int startPage) {
		PDFTextStripper stripper = null;
		Map<String, String> lineCoordinates = new TreeMap<>();
		try {
			stripper = new PDFTextStripper() {
				int prevYPosition = 0;
				int prevXPosition = 0;
				String prevText = null;

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					int newYPosition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
					int newXPosition = Math.round(textPositions.stream().findFirst().get().getXDirAdj());
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					byte[] ascii = text.getBytes(StandardCharsets.US_ASCII);
					String asciiString = new String(ascii, "UTF8");
					String decodedPdfString =
							asciiString.endsWith("?") ? asciiString.replace("?", " ").trim() + "?"
									: asciiString.replace("?", " ");
					if (currentFont.contains("ArialMT") && newXPosition < 335 && text.matches("[A-Z][.].*")) {

						lineCoordinates.put(decodedPdfString.trim(), prevText.trim());
					}
					if (prevXPosition == newXPosition && prevText.length() < 60 && !decodedPdfString.equals("Sender Comments")) {
						prevText = prevText + " " + decodedPdfString;
					} else {
						prevText = decodedPdfString;
					}
					prevYPosition = newYPosition;
					prevXPosition = newXPosition;
					// }
					writeString(text);
				}
			};

		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(startPage);
		stripper.setEndPage(pdDocument.getNumberOfPages());
		try {
			stripper.getText(pdDocument);
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		return lineCoordinates;
	}

	public String getSectionEndMultiLineData(int startPage, int firstHeaderCoordinates) {
		PDFTextStripper stripper = null;
		Map<String, String> lineCoordinates = new TreeMap<>();
		StringBuilder builder = new StringBuilder();
		try {
			stripper = new PDFTextStripper() {
				int prevYPosition = 0;
				int headerCoord = firstHeaderCoordinates;
				int prevXPosition = 0;
				String prevText = "";
				boolean docTypeE2BR2 = false;

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {
					int newYPosition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
					int newXPosition = Math.round(textPositions.stream().findFirst().get().getXDirAdj());
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					byte[] ascii = text.getBytes(StandardCharsets.US_ASCII);
					String asciiString = new String(ascii, "UTF8");
					String decodedPdfString = asciiString.replace("?", " ");
					if (decodedPdfString.equals("E2B R2")) {
						docTypeE2BR2 = true;
					}
					if (getCurrentPageNo() > startPage) {
						headerCoord = 96;
					}
					if (decodedPdfString.trim().equals("Sender Comments") || currentFont.contains("BoldMT") && !decodedPdfString.contains("Page")) {
						if (newYPosition > headerCoord && docTypeE2BR2 == true && newYPosition < 720) {
							prevYPosition = newYPosition;
						}
						if (newYPosition > headerCoord && docTypeE2BR2 == false) {
							prevYPosition = newYPosition;
						}
					}
					if (decodedPdfString.trim().equals("Reporter Comments") || currentFont.contains("BoldMT") && !decodedPdfString.contains("Page")) {
						if (newYPosition > headerCoord && docTypeE2BR2 == false) {
							prevYPosition = newYPosition;
						}
					}
					if (currentFont.contains("ArialMT") && newXPosition < 100 && newYPosition > headerCoord && prevYPosition == 0 && newYPosition - headerCoord > 6 && !text.matches("^[0-9]{2}-[A-Z]{1}[a-z]{2}-[0-9]{4}.*")) {
						builder.append(decodedPdfString);
					}

					writeString(text);
				}
			};

		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(startPage);
		stripper.setEndPage(pdDocument.getNumberOfPages());
		try {
			stripper.getText(pdDocument);
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		return builder.toString();
	}

	public List<String> findHeadings() {
		int Endpageno = endPageNumber;
		List<String> headers = new ArrayList<>();

		IntStream.range(0, Endpageno + 1).forEach(
				pageNo -> {
					NavigableMap<Integer, String> stringCoordinates = (TreeMap<Integer, String>) mapTextCoordinates(pageNo);
					for (Map.Entry<Integer, String> entry : stringCoordinates.entrySet()) {
						String stringText = entry.getValue();
						if (!stringText.contains("Page") && !stringText.contains("ElementNumber") && stringText.contains("BoldMT")) {
							if (!stringText.substring(24).equals("Data")) {
								headers.add(stringText.substring(24));
							}
						}
					}
				}
		);
		return headers;
	}

	public void getVerificationSortedDataLabels() {
		PDFTextStripper stripper = null;
		sortedDataLabels.clear();
		try {
			stripper = new PDFTextStripper() {
				int prevDataXpos = 0;
				String prevText = "";

				protected void writeString(String text, List<TextPosition> textPositions) throws IOException {

					int Yposition = Math.round(textPositions.stream().findFirst().get().getYDirAdj());
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					int dataXPos = Math.round(textPositions.stream().findFirst().get().getXDirAdj());

					if (dataXPos - prevDataXpos > 222 && dataXPos > 112 && Yposition < 700) {
						sortedDataLabels.add(prevText);
					} else {
						if (dataXPos > 112 && dataXPos < 225 && Yposition < 700 && currentFont.contains("ArialMT") || text.equalsIgnoreCase("warnings")) {
							sortedDataLabels.add(text);
						}
					}
					prevText = text;
					prevDataXpos = dataXPos;
					writeString(text);

				}

			};
		} catch (IOException e) {
			log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(0);
		stripper.setEndPage(pdDocument.getNumberOfPages());
		try {
			stripper.getText(pdDocument);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public List<String> getColor(int x, int y, int width, int height, int pageNo) {
		PDFRenderer pdfRenderer = new PDFRenderer(pdDocument);
		BufferedImage image = null;
		List<String> colors = null;
		try {
			image = pdfRenderer.renderImage(pageNo - 1, 1);

			colors = new ArrayList<>();
			BufferedImage subImageRectangcle = image.getSubimage(x, y,
					width, height);
			for (int i = 0; i < subImageRectangcle.getWidth(); i++) {
				for (int q = 0; q < subImageRectangcle.getHeight(); q++) {
					colors.add(Integer.toHexString(subImageRectangcle.getRGB(i, q) & 0xFFFFFF).toUpperCase());
					//System.out.println(subImageRectangcle.getRGB(i, q));
					//System.out.println(Integer.toHexString(subImageRectangcle.getRGB(i, q) & 0xFFFFFF).toUpperCase().toString());
				}
			}
		} catch (IOException e) {
			log.info(e.getMessage());
		}
		return colors;
	}

	public String getColorDensity(int x, int y, int width, int height, int pageNo) {
		PDFRenderer pdfRenderer = new PDFRenderer(pdDocument);
		//System.out.println("Cordinates --> x " + x + "   Y --> " + y + "   Width --> " + width + "   height -->" + height + "  pageNo -->" + pageNo);
		BufferedImage image = null;
		String colorName = null;
		List<String> colors = null;
		try {
			image = pdfRenderer.renderImage(pageNo, 1);

			colors = new ArrayList<>();
			BufferedImage subImageRectangcle = image.getSubimage(x, y,
					width, height);
			//((DirectColorModel) subImageRectangcle.colorModel).maskArray[0]
			for (int i = 0; i < subImageRectangcle.getWidth(); i++) {
				for (int q = 0; q < subImageRectangcle.getHeight(); q++) {
					String color = Integer.toHexString(subImageRectangcle.getRGB(i, q) & 0xFFFFFF).toUpperCase();
					colors.add(color);

				}
			}

          /*  colorName = Collections.max(map.entrySet(), (entry1, entry2) -> entry1.getValue() - entry2.getValue()).getKey();
            System.out.println("color name --> " + colorName);*/

			Map<String, Long> frequencyMap =
					colors.stream().collect(Collectors.groupingBy(Function.identity(),
							Collectors.counting()));

			int maxColorOccurance=Collections.max(frequencyMap.values()).intValue();
			for (Map.Entry<String, Long> entry : frequencyMap.entrySet()) {
				if (entry.getValue()==maxColorOccurance) {
					//System.out.println("Maximum color value--> "+entry.getKey()+ "  maxColorOccurance--> "+ entry.getValue());
					colorName=entry.getKey();
				}
			}


		} catch (IOException e) {
			log.info(e.getMessage());
		}
		return colorName;
	}

	public String getPixelColor(int x, int y, int width, int height, int pageNo) {
		PDFRenderer pdfRenderer = new PDFRenderer(pdDocument);
		BufferedImage image = null;
		String color = null;
		try {
			image = pdfRenderer.renderImage(pageNo - 1, 1);


			BufferedImage subImageRectangcle = image.getSubimage(x, y,
					width, height);
			for (int i = 0; i < subImageRectangcle.getWidth(); i++) {
				for (int q = 0; q < subImageRectangcle.getHeight(); q++) {
					color = Integer.toHexString(subImageRectangcle.getRGB(i, q) & 0xFFFFFF).toUpperCase();
					//System.out.println(subImageRectangcle.getRGB(i, q));
					// System.out.println(Integer.toHexString(subImageRectangcle.getRGB(i, q) & 0xFFFFFF).toUpperCase().toString());
				}
			}
		} catch (IOException e) {
			log.info(e.getMessage());
		}
		return color;
	}

	public BufferedImage getSubSectionImage(int x, int y, int width, int height, int pageNo){
		PDFRenderer pdfRenderer = new PDFRenderer(pdDocument);
		BufferedImage image = null;
		String color = null;
		try {
			image = pdfRenderer.renderImage(pageNo - 1, 1);


			BufferedImage subImageRectangcle = image.getSubimage(x, y,
					width, height);
			return subImageRectangcle;
		}
			catch (IOException e) {
				log.info(e.getMessage());
			}
			return image;

	}

	public Multimap<String, ArrayList<Integer>> getStringCoordinatesForTanslatedReport(String textToFind) {
		int endpage;
		Multimap<String, ArrayList<Integer>> multiMap = ArrayListMultimap.create();
		ArrayList<Integer> ycordinates = new ArrayList<Integer>();
		ArrayList<Integer> xcordinates = new ArrayList<Integer>();
		ArrayList<Integer> pageNo = new ArrayList<Integer>();
		ArrayList<Integer> fontSize = new ArrayList<Integer>();
		setCurrentPage(0);
		PDFTextStripper stripper = null;
		try {
			stripper = new PDFTextStripper() {
				protected void writeString(String string, List<TextPosition> textPositions) throws IOException {
					String currentFont = textPositions.get(textPositions.size() - 1).getFont().getName();
					byte[] ascii = string.getBytes(StandardCharsets.US_ASCII);
					String asciiString = new String(ascii, "UTF8");
					String pdfString = asciiString.endsWith("?") ? asciiString.replace("?", " ").trim() + "?"
							: asciiString.replace("?", " ");
					if ((pdfString).equalsIgnoreCase(textToFind)
							&& (currentFont.contains("Courier")||currentFont.contains("Helvetica-Bold"))) {
						int y = Math.round(textPositions.get(0).getYDirAdj());
						int x = Math.round(textPositions.get(0).getXDirAdj());
						Integer textFontSize = Math.round(textPositions.get(textPositions.size() - 1).getFontSize());
						fontSize.add(textFontSize);
						//System.out.println("Font Size --> " + textFontSize);
						int pageno = getCurrentPageNo();
						ycordinates.add(y);
						xcordinates.add(x);
						pageNo.add(pageno);
						// setY(Math.round(textPositions.get(0).getYDirAdj()));
						if (multiMap.isEmpty()) {
							multiMap.put(textToFind, xcordinates);
							multiMap.put(textToFind, ycordinates);
							multiMap.put(textToFind, pageNo);
							multiMap.put(textToFind, fontSize);
							// System.out.println("MultiMap --> " + multiMap.toString());
						}
						Set<String> keys = multiMap.keySet();
						for (String key : keys) {
						}
						setCurrentPage(getCurrentPageNo());
					}
					// iterate through the key set and display key and values
					writeString(string);
				}
			};
		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing error: " + e.getMessage());
			Assert.fail();
			// log.warning("Document parsing error: " + e.getMessage());
		}
		Objects.requireNonNull(stripper).setStartPage(0);
		stripper.setEndPage(getPdDocument().getNumberOfPages());
		endpage = stripper.getEndPage();
		try {
			if (!stripper.getText(pdDocument).contains(textToFind)) {
				y_Coordinates = ycordinates;
				x_Coordinates= xcordinates;
				page_Numbers = pageNo;
				return multiMap;
			}
		} catch (IOException e) {
			//testSteps.log(Status.FAIL, "Document parsing error: " + e.getMessage());
			Assert.fail();
			// log.warning("Document parsing error: " + e.getMessage());
		}
		y_Coordinates = ycordinates;
		x_Coordinates= xcordinates;
		page_Numbers = pageNo;
		return multiMap;
	}
}
