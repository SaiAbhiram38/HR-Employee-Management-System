package com.micro.main.common;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.micro.main.dto.ExperienceLetterDto;
import com.micro.main.dto.OfferLetterDto;
import com.micro.main.entity.AppEntity;
import com.micro.main.entity.EmpResignationRequest;
import com.micro.main.entity.UserDetailsEntity;
import com.micro.main.dto.UserPdfDto;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.time.LocalDate;
import java.util.List;

public class PdfUtil {

	private PdfUtil() {

	}

	public static void generatePdf(UserPdfDto dto, List<UserPdfDto> docDtoList, byte[] imageBytes,
			OutputStream outputStream) {
		try {
			Document document = new Document();
			PdfWriter.getInstance(document, outputStream);
			document.open();

			Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
			Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10);
			// ===== Title =====
			Paragraph title = new Paragraph("User Information", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 15));
			title.setAlignment(Element.ALIGN_CENTER);
			document.add(title);
			document.add(Chunk.NEWLINE);

			// ===== Top Section: Profile Image + Basic Info (Centered) =====
			PdfPTable innerTable = new PdfPTable(3);
			innerTable.setWidths(new float[] { 1, 0.40f, 3 }); // Second column ~15px space
			innerTable.setWidthPercentage(100);

			// Profile Image
			if (imageBytes != null && imageBytes.length > 0) {
				Image img = Image.getInstance(imageBytes);
				img.scaleToFit(100, 100);
				img.setAlignment(Image.ALIGN_CENTER);
				PdfPCell imageCell = new PdfPCell(img);
				imageCell.setBorder(Rectangle.NO_BORDER);
				imageCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				imageCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				innerTable.addCell(imageCell);
			}

			// Spacer Cell (15px)
			PdfPCell spacerCell = new PdfPCell();
			spacerCell.setBorder(Rectangle.NO_BORDER);
			spacerCell.setFixedHeight(100); // Match image height vertically
			spacerCell.setMinimumHeight(100); // Optional
			innerTable.addCell(spacerCell);

			// Info as vertical stacked text
			PdfPCell infoCell = new PdfPCell();
			infoCell.setBorder(Rectangle.NO_BORDER);
			infoCell.setVerticalAlignment(Element.ALIGN_MIDDLE);

			Paragraph infoPara = new Paragraph();
			infoPara.setSpacingAfter(5f);

			// Full Name
			infoPara.add(new Chunk("Full Name: ", boldFont));
			infoPara.add(new Chunk(dto.getFirstName() + " " + dto.getLastName() + "\n", normalFont));

			// Email
			infoPara.add(new Chunk("Email: ", boldFont));
			infoPara.add(new Chunk(dto.getEmail() + "\n", normalFont));

			// Employee Number
			infoPara.add(new Chunk("Employee Number: ", boldFont));
			infoPara.add(new Chunk(String.valueOf(dto.getEmpNumber()) + "\n", normalFont));

			// Manager Employee Number
			infoPara.add(new Chunk("Manager Name: ", boldFont));
			infoPara.add(new Chunk(dto.getManagerName() + "\n", normalFont));

			infoCell.addElement(infoPara);
			innerTable.addCell(infoCell);

			// Wrapper table for centering
			PdfPTable wrapper = new PdfPTable(1);
			wrapper.setWidthPercentage(60); // Controls overall width of centered block

			PdfPCell wrapperCell = new PdfPCell(innerTable);
			wrapperCell.setBorder(Rectangle.NO_BORDER);
			wrapperCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			wrapperCell.setVerticalAlignment(Element.ALIGN_MIDDLE);

			wrapper.addCell(wrapperCell);

			// Add to document
			document.add(wrapper);
			document.add(Chunk.NEWLINE);

			// ==== ROW 1: Personal Details & Professional Experience ====
			PdfPTable row1 = new PdfPTable(2);
			row1.setWidthPercentage(100);
			row1.setWidths(new float[] { 1, 1 }); // Equal width

			// Personal Details Header + Table
			PdfPTable personalTable = new PdfPTable(2);
			personalTable.setWidthPercentage(100);
			addRow(personalTable, "Gender", dto.getGender());
			addRow(personalTable, "Date of Birth", dto.getDateOfBirth());
			addRow(personalTable, "Blood Group", dto.getBloodGroup());
			addRow(personalTable, "Father's Name", dto.getFatherName());
			addRow(personalTable, "Mother's Name", dto.getMotherName());

			PdfPCell personalCell = new PdfPCell();
			personalCell.setPadding(3);
			personalCell.setBorder(Rectangle.NO_BORDER);
			personalCell.addElement(tableHeader("Personal Details"));
			personalCell.addElement(personalTable);
			row1.addCell(personalCell);

			// Professional Experience Header + Table
			PdfPTable expTable = new PdfPTable(2);
			expTable.setWidthPercentage(100);
			addRow(expTable, "Skills", dto.getSkills());
			addRow(expTable, "Experience", dto.getExperience());
			addRow(expTable, "Expected Salary", dto.getExpectedSalary());

			PdfPCell expCell = new PdfPCell();
			expCell.setPadding(3);
			expCell.setBorder(Rectangle.NO_BORDER);
			expCell.addElement(tableHeader("Professional Experience"));
			expCell.addElement(expTable);
			row1.addCell(expCell);

			document.add(row1);
			document.add(Chunk.NEWLINE);

			// ==== ROW 2: Contact Details & Address ====

			PdfPTable row2 = new PdfPTable(2);
			row2.setWidthPercentage(100);
			row2.setWidths(new float[] { 1, 1 });

			// Contact Details Header + Table
			PdfPTable contactTable = new PdfPTable(2);
			contactTable.setWidthPercentage(100);
			addRow(contactTable, "Email", dto.getEmail());
			addRow(contactTable, "Contact Number", dto.getContactNumber());
			addRow(contactTable, "Employee Code", dto.getEmpCode().toString());
			addRow(contactTable, "Employee Number", dto.getEmpNumber().toString());

			PdfPCell contactCell = new PdfPCell();
			contactCell.setPadding(3);
			contactCell.setBorder(Rectangle.NO_BORDER);
			contactCell.addElement(tableHeader("User Contact Details"));
			contactCell.addElement(contactTable);
			row2.addCell(contactCell);

			// Address Header + Table
			PdfPTable addressTable = new PdfPTable(2);
			addressTable.setWidthPercentage(100);
			addRow(addressTable, "City", dto.getCity());
			addRow(addressTable, "Country", dto.getCountry());
			addRow(addressTable, "Pincode", dto.getPincode());

			PdfPCell addressCell = new PdfPCell();
			addressCell.setPadding(3);
			addressCell.setBorder(Rectangle.NO_BORDER);
			addressCell.addElement(tableHeader("Address"));
			addressCell.addElement(addressTable);
			row2.addCell(addressCell);

			document.add(row2);
			document.add(Chunk.NEWLINE);

			// ==== ROW 3: Contact Details & Address ====

			PdfPTable row3 = new PdfPTable(2);
			row3.setWidthPercentage(100);
			row3.setWidths(new float[] { 1, 1 });
			row3.setKeepTogether(true);

			// Contact Details Header + Table
			PdfPTable myOrgTable = new PdfPTable(2);
			myOrgTable.setWidthPercentage(100);
			myOrgTable.setKeepTogether(true);
			addRow(myOrgTable, "Designation", dto.getDesignation());
			addRow(myOrgTable, "Role", dto.getRole());
			addRow(myOrgTable, "Salary Provided", dto.getProvidedSalary().toString());
			addRow(myOrgTable, "Date of Joining", dto.getDoj().toString());

			PdfPCell myOrgCell = new PdfPCell();
			myOrgCell.setPadding(3);
			myOrgCell.setBorder(Rectangle.NO_BORDER);
			myOrgCell.addElement(tableHeader("My Organization Details"));
			myOrgCell.addElement(myOrgTable);
			row3.addCell(myOrgCell);

			// ==== Uploaded Documents Section ====
			if (docDtoList != null && !docDtoList.isEmpty()) {
				PdfPTable docsTable = new PdfPTable(2);
				docsTable.setWidthPercentage(100);
				docsTable.setWidths(new float[] { 1, 2 });

				for (UserPdfDto doc : docDtoList) {
					addRow(docsTable, doc.getDocType(), doc.getDocName());
				}

				PdfPCell docCell = new PdfPCell();
				docCell.setPadding(3);
				docCell.setBorder(Rectangle.NO_BORDER);
				docCell.addElement(tableHeader("My Document Details"));
				docCell.addElement(docsTable);
				row3.addCell(docCell);
			}

			document.add(row3);

			document.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ===== Helpers =====

//    private static Paragraph sectionHeader(String title) {
//        Paragraph header = new Paragraph(title, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14));
//        header.setSpacingBefore(10f);
//        header.setSpacingAfter(5f);
//        return header;
//    }
//
//    private static PdfPCell createInfoCell(String key, String value) {
//        PdfPCell cell = new PdfPCell(new Phrase(key + ": " + (value != null ? value : "")));
//        cell.setBorder(Rectangle.NO_BORDER);
//        return cell;
//    }

	private static void addRow(PdfPTable table, String key, String value) {
		PdfPCell keyCell = new PdfPCell(new Phrase(key));
		keyCell.setPadding(5);
		keyCell.setBackgroundColor(BaseColor.LIGHT_GRAY);

		PdfPCell valueCell = new PdfPCell(new Phrase(value != null ? value : ""));
		valueCell.setPadding(5);

		table.addCell(keyCell);
		table.addCell(valueCell);
	}

	// Helper to create header paragraph centered
	private static Paragraph tableHeader(String title) {
		Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
		Paragraph header = new Paragraph(title, font);
		header.setAlignment(Element.ALIGN_CENTER);
		header.setSpacingAfter(5f);
		return header;
	}

	private static void addRow(PdfPTable table, String key, Long value) {
		addRow(table, key, value != null ? value.toString() : "");
	}

	private static void addRow(PdfPTable table, String key, LocalDate value) {
		addRow(table, key, value != null ? value.toString() : "");
	}

	private static void addRow(PdfPTable table, String key, Double value) {
		addRow(table, key, value != null ? value.toString() : "");
	}

	private static void boldRow(PdfPTable table, String label, String value) {
		Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);

		PdfPCell labelCell = new PdfPCell(new Phrase(label, boldFont));
		labelCell.setBorder(Rectangle.NO_BORDER);
		labelCell.setPaddingBottom(10f);
		table.addCell(labelCell);

		PdfPCell valueCell = new PdfPCell(new Phrase(value, boldFont));
		valueCell.setBorder(Rectangle.NO_BORDER);
		valueCell.setPaddingBottom(10f);
		table.addCell(valueCell);

	}

	private static void addTransparentRow(PdfPTable table, String key, String value1, String value2, boolean isCentered,
			boolean isFullWidth, Font font) {
		if (isFullWidth) {
			PdfPCell cell = new PdfPCell(new Phrase(key, font));
			cell.setColspan(3); // Span across all 3 columns
			if (isCentered) {
				cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				cell.setBackgroundColor(BaseColor.LIGHT_GRAY); // Optional styling
			}
			cell.setPadding(5);
			table.addCell(cell);
		} else {
			// Key in column 1
			PdfPCell keyCell = new PdfPCell(new Phrase(key, font));
			keyCell.setPadding(5);

			// Value spans columns 2 and 3
			PdfPCell valueCell = new PdfPCell(new Phrase(value1 != null ? value1 : "", font));
			valueCell.setColspan(2);
			valueCell.setPadding(5);

			table.addCell(keyCell);
			table.addCell(valueCell);
		}
	}

	private static void addThreeValueRow(PdfPTable table, String value1, String value2, String value3, Font font) {
		PdfPCell cell1 = new PdfPCell(new Phrase(value1 != null ? value1 : "", font));
		cell1.setPadding(5);
		cell1.setBackgroundColor(BaseColor.LIGHT_GRAY);

		PdfPCell cell2 = new PdfPCell(new Phrase(value2 != null ? value2 : "", font));
		cell2.setPadding(5);
		cell2.setBackgroundColor(BaseColor.LIGHT_GRAY);

		PdfPCell cell3 = new PdfPCell(new Phrase(value3 != null ? value3 : "", font));
		cell3.setPadding(5);
		cell3.setBackgroundColor(BaseColor.LIGHT_GRAY);

		table.addCell(cell1);
		table.addCell(cell2);
		table.addCell(cell3);
	}

	private static void addThreeStrValueRow(PdfPTable table, String value1, String value2, String value3, Font font) {
		PdfPCell cell1 = new PdfPCell(new Phrase(value1 != null ? value1 : "", font));
		cell1.setPadding(5);

		PdfPCell cell2 = new PdfPCell(new Phrase(value2 != null ? String.valueOf(value2) : "", font));
		cell2.setPadding(5);

		PdfPCell cell3 = new PdfPCell(new Phrase(value3 != null ? String.valueOf(value3) : "", font));
		cell3.setPadding(5);

		table.addCell(cell1);
		table.addCell(cell2);
		table.addCell(cell3);
	}

	public static final String TEXT = "Based on the various discussions and interviews we had with you, we are pleased to offer you an employment \r\n"
			+ "with Error Technologies, on the following terms and conditions.";

	public static final String AGGTEXT = "Working with Error for consecutive Rs.1,00,000/- for 1 Year. agreement. This is mandatory as there would \r\n"
			+ "be a rigorous training on Tools/Techniques/Projects which would be imparted to you to execute the assignment assigned to you.";

	public static final String OFFER = "Please submit the duplicate copy of this offer letter duly signed by you, as a token of your \r\n"
			+ "acceptance. Your acceptance should reach us within a week.";

	public static final String PRE = "After you submit your resignation with current employer, please send us the copy of the same and communicate \r\n"
			+ "your confirmed date of joining.";

	public static final String POINT6 = "6.   Address proof certificates (Photocopy of Electricity Bill / Ration Card / Telephone Landline Bill/ Aadhaar"
			+ "\n" + "\u00A0\u00A0\u00A0\u00A0  Card)(two Copy)";

	public static final String NOTE = "Note: Please note that continuation of your Employment is subject to your positive (Pre &Post joining) Reference Check.";

	public static final String SP1 = "1.   Take home salary = {A} - {Monthly PF contribution + Professional tax + Income tax (as applicable) + "
			+ "\n" + "\u00A0\u00A0\u00A0\u00A0\u00A0 any other deductions e.g. ESIC if applicable}";

	public static final String SP2 = "3.   GIC Deduction: As per your grade Rs. 470 will be deducted from your Gross Salary every month as "
			+ "\n" + "\u00A0\u00A0\u00A0\u00A0\u00A0 premium for mediclaim (Employee Contribution) ";

	public static void generateOfferLetter(OfferLetterDto dto, AppEntity app, OutputStream out) {

		try {

			Document document = new Document();
			PdfWriter.getInstance(document, out);
			document.open();

			Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
			Font semiBold = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE, 11);
			Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10);

			Font tabBoldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);
			Font tabNormalFont = FontFactory.getFont(FontFactory.HELVETICA, 8);

			// Load logo image
			Image logo = Image.getInstance("src/main/resources/static/images/ErrorTechnologie.png");
			logo.scaleToFit(200, 100);
			logo.setAbsolutePosition(390, 700); // Top-right corner (adjust as needed)
			document.add(logo);
			for (int i = 0; i < 7; i++) {
				document.add(new Paragraph(" "));
			}

			// Confidential
			Paragraph title = new Paragraph("CONFIDENTIAL", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11));
			title.setAlignment(Element.ALIGN_LEFT);
			title.setFont(boldFont);
			document.add(title);

			PdfPCell infoCell = new PdfPCell();
			infoCell.setBorder(Rectangle.NO_BORDER);
			Paragraph datePara = new Paragraph();
			// date
			datePara.setSpacingAfter(5f);
			datePara.add(new Chunk("Date: ", boldFont));
			datePara.add(new Chunk(LocalDate.now() + "\n", normalFont));
			infoCell.addElement(datePara);
			document.add(datePara);

			// subject
			Paragraph subjectPara = new Paragraph();
			for (int i = 0; i < 2; i++) {
				document.add(new Paragraph(" "));
			}
			subjectPara.add(new Chunk("Subject: ", boldFont));
			subjectPara.add(new Chunk("Employment Offer" + "\n", boldFont));
			subjectPara.setAlignment(Element.ALIGN_CENTER);
			document.add(subjectPara);
			document.add(Chunk.NEWLINE);

			// Name
			Paragraph namePara = new Paragraph();
			namePara.setSpacingAfter(5f);
			namePara.add(new Chunk("Dear ", boldFont));
			namePara.add(new Chunk(dto.getUserFullName() + "," + "\n", boldFont));
			namePara.setSpacingAfter(5f);
			namePara.add(
					new Chunk("Thank you for showing interest in Error. We welcome you to Error Technologies!" + "\n",
							normalFont));
			document.add(namePara);

			// Desc
			Paragraph descPara = new Paragraph();

			for (int i = 0; i < 1; i++) {
				document.add(new Paragraph(" "));
			}
			descPara.add(new Chunk(TEXT + "\n", normalFont));
			document.add(descPara);

			for (int i = 0; i < 2; i++) {
				document.add(new Paragraph(" "));
			}
			// Details
			PdfPTable personalTable = new PdfPTable(2);
			personalTable.setWidthPercentage(100);
			boldRow(personalTable, "Designation:", dto.getDesignation());
			boldRow(personalTable, "Location:", "Hyderabad");
			boldRow(personalTable, "Cost to company:", "As per Annexure");
			boldRow(personalTable, "Service Agreement:", "Rs.1,00,000/- for 1 Years.");
			boldRow(personalTable, "Probation Period:", "90 Days");
			boldRow(personalTable, "Notice Period:", "90 Days");
			boldRow(personalTable, "Expected date of joining:", "On or before " + dto.getDoj().plusDays(7));
			document.add(personalTable);

			// Agreement
			Paragraph aggPara = new Paragraph();
			aggPara.setSpacingAfter(5f);
			aggPara.add(new Chunk(
					"*A separate agreement would be required to sign off on the minimum commitment of " + "\n",
					normalFont));
			aggPara.add(new Chunk(AGGTEXT, normalFont));

			document.add(aggPara);

			// Governance
			Paragraph govPara = new Paragraph();
			for (int i = 0; i < 1; i++) {
				document.add(new Paragraph(" "));
			}
			govPara.add(new Chunk(
					"You will be governed by the policies and procedures applicable to Error Hyderabad office.",
					normalFont));
			document.add(govPara);

			// offer Acceptance
			Paragraph offPara = new Paragraph();
			for (int i = 0; i < 1; i++) {
				document.add(new Paragraph(" "));
			}

			Chunk offerChunk = new Chunk("Offer Acceptance: ", boldFont);
			offerChunk.setUnderline(0.1f, -2f); // thickness and y-position
			offPara.add(offerChunk);
			offPara.add(new Chunk(OFFER + "," + "\n", normalFont));
			document.add(offPara);

			// previous employer
			Paragraph prePara = new Paragraph();
			for (int i = 0; i < 1; i++) {
				document.add(new Paragraph(" "));
			}
			prePara.add(new Chunk(PRE, normalFont));
			document.add(prePara);

			// New Page
			document.newPage();
			// Load logo image
			logo.scaleToFit(200, 100);
			logo.setAbsolutePosition(390, 700); // Top-right corner (adjust as needed)
			document.add(logo);
			for (int i = 0; i < 8; i++) {
				document.add(new Paragraph(" "));
			}

			// DocHeader
			Paragraph headPara = new Paragraph();
			headPara.add(
					new Chunk("You are requested to bring the following documents at the time of your joining" + "\n",
							normalFont));
			document.add(headPara);

			// points
			Paragraph p1Para = new Paragraph();
			p1Para.add(new Chunk("1.   Resignation acceptance letter ", normalFont));
			p1Para.add(new Chunk("(Originals for Verification + Two Photocopies)" + "\n", boldFont));
			p1Para.add(new Chunk("2.   Relieving / experience letter of the all previous companies ", normalFont));
			p1Para.add(new Chunk("(Originals for Verification + two Photocopies)" + "\n", boldFont));
			p1Para.add(new Chunk("3.   Pay slips of last two months of the previous company." + "\n", normalFont));
			p1Para.add(new Chunk("4.   All Educational certificates and Mark sheets ", normalFont));
			p1Para.add(new Chunk("(Originals for Verification + Two Photocopies)." + "\n", boldFont));
			p1Para.add(new Chunk("5.   Five Colour photographs (Passport size) with white colored background" + "\n",
					normalFont));
			p1Para.add(new Chunk(POINT6 + "\n", normalFont));
			p1Para.add(new Chunk("7.   Passport (Two Photocopies – Optional" + "\n", normalFont));
			p1Para.add(new Chunk("8.   PAN Card (2 copies) Compulsory ", boldFont));
			p1Para.add(new Chunk("(WithoutPAN Card salary will not be processed)." + "\n", normalFont));

			p1Para.add(new Chunk("On the day of joining, please report ", normalFont));
			p1Para.add(new Chunk("sharp at 9.30 AM." + "\n", boldFont));
			document.add(p1Para);

			for (int i = 0; i < 2; i++) {
				document.add(new Paragraph(" "));
			}
			// quote
			Paragraph quotePara = new Paragraph();
			quotePara.add(new Chunk("We look forward to your early Association!!" + "\n", normalFont));
			document.add(quotePara);

			for (int i = 0; i < 4; i++) {
				document.add(new Paragraph(" "));
			}

			// signature part
			Image sig = Image.getInstance("src/main/resources/static/images/Sig.jpg");
			sig.scaleToFit(100, 60);
			sig.setAbsolutePosition(50, 270); // Top-right corner (adjust as needed)
			document.add(sig);
			PdfPTable table1 = new PdfPTable(2); // 2 columns
			table1.setWidthPercentage(100); // Full width of the page

			table1.setWidths(new float[] { 70f, 30f });

			// Left cell
			PdfPCell leftCell = new PdfPCell();
			leftCell.setBorder(Rectangle.NO_BORDER);
			Paragraph leftPara = new Paragraph();
			leftPara.add(new Chunk("for ", normalFont));
			leftPara.add(new Chunk("Error Technologies", boldFont));
			leftCell.addElement(leftPara);

			// Right cell
			PdfPCell rightCell = new PdfPCell();
			rightCell.setBorder(Rectangle.NO_BORDER);
			rightCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			Paragraph rightPara = new Paragraph(new Chunk("I Agree and Accept", boldFont));
			rightCell.addElement(rightPara);

			// Add cells to table
			table1.addCell(leftCell);
			table1.addCell(rightCell);

			// Add table to document
			document.add(table1);

			for (int i = 0; i < 4; i++) {
				document.add(new Paragraph(" "));
			}

			PdfPTable table2 = new PdfPTable(2); // 2 columns
			table2.setWidthPercentage(100); // Full width of the page

			table2.setWidths(new float[] { 70f, 30f });

			// Left cell
			PdfPCell leCell = new PdfPCell();
			leCell.setBorder(Rectangle.NO_BORDER);
			Paragraph lePara = new Paragraph();
			lePara.add(new Chunk("Grandhisila Sai Abhiram" + "\n", boldFont));
			lePara.add(new Chunk("Founder & CEO", boldFont));
			leCell.addElement(lePara);

			// Right cell
			PdfPCell riCell = new PdfPCell();
			riCell.setBorder(Rectangle.NO_BORDER);
			riCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			Paragraph riPara = new Paragraph(new Chunk("Name:", boldFont));
			Paragraph ri2Para = new Paragraph(new Chunk("Date:", boldFont));
			riCell.addElement(riPara);
			riCell.addElement(ri2Para);

			// Add cells to table
			table2.addCell(leCell);
			table2.addCell(riCell);
			document.add(table2);

			for (int i = 0; i < 3; i++) {
				document.add(new Paragraph(" "));
			}

			// Note Para
			Paragraph notePara = new Paragraph();
			notePara.add(new Chunk(NOTE, semiBold));
			document.add(notePara);

			// New Page
			document.newPage();
			// Load logo image
			logo.scaleToFit(200, 100);
			logo.setAbsolutePosition(390, 700); // Top-right corner (adjust as needed)
			document.add(logo);
			for (int i = 0; i < 7; i++) {
				document.add(new Paragraph(" "));
			}

			// Table
			PdfPTable ann = new PdfPTable(3);

			ann.setWidthPercentage(100);
			ann.setWidths(new float[] { 40f, 30f, 30f });

			Double basic = (dto.getSalary() / 100) * 51.4;
			Double dBasic = basic / 12;
			String sBasic = String.format("%.2f", dBasic);

			Double hra = (dto.getSalary() / 100) * 25.7;
			Double dHra = hra / 12;
			String sHra = String.format("%.2f", dHra);

			Double lta = (dto.getSalary() / 100) * 4.2;
			Double dLta = lta / 12;
			String sLta = String.format("%.2f", dLta);

			Double sa = (dto.getSalary() / 100) * 6.4;
			Double dSa = sa / 12;
			String sSa = String.format("%.2f", dSa);

			Double mdb = (dto.getSalary() / 100) * 3.4;
			Double dMdb = mdb / 12;
			String sMdb = String.format("%.2f", dMdb);

			Double total = basic + hra + lta + sa + mdb;
			Double dMTot = (total / 12);
			String sMot = String.format("%.2f", dMTot);

			Double pf = (dto.getSalary() / 100) * 6.5;
			Double dPf = pf / 12;
			String sPf = String.format("%.2f", dPf);

			Double pfg = (dto.getSalary() / 100) * 2.4;
			Double dPfg = pfg / 12;
			String sPfg = String.format("%.2f", dPfg);

			Double trb = pf + pfg;
			Double gmc = total + trb;
			Double dGmc = gmc / 12;
			String sGmc = String.format("%.2f", dGmc);

			Double dTrb = trb / 12;
			String sTrb = String.format("%.2f", dTrb);

			addTransparentRow(ann, "Annexure", null, null, true, true, tabBoldFont);
			addTransparentRow(ann, "Employee Name", dto.getUserFullName(), null, false, false, tabNormalFont);
			addTransparentRow(ann, "Designation", dto.getDesignation(), null, false, false, tabNormalFont);
			addThreeValueRow(ann, "Salary Components", "Per Month", "Per Annum", tabBoldFont);
			addThreeStrValueRow(ann, "Basic", sBasic, basic.toString(), tabNormalFont);
			addThreeStrValueRow(ann, "House Rent Allowance", sHra, hra.toString(), tabNormalFont);
			addThreeStrValueRow(ann, "Transport Allowance", "0", "0", tabNormalFont);
			addThreeStrValueRow(ann, "LTA", sLta, lta.toString(), tabNormalFont);
			addThreeStrValueRow(ann, "Medical", "0", "0", tabNormalFont);
			addThreeStrValueRow(ann, "Supplementary Allowance", sSa, sa.toString(), tabNormalFont);
			addThreeStrValueRow(ann, "Monthly Differed Bonus", sMdb, mdb.toString(), tabNormalFont);
			addThreeValueRow(ann, "Total", sMot, total.toString(), tabBoldFont);
			addThreeStrValueRow(ann, "Retiral and other Benefits", null, null, tabBoldFont);
			addThreeStrValueRow(ann, "Employer’s Contribution toward Provident Fund", sPf, pf.toString(),
					tabNormalFont);
			addThreeStrValueRow(ann, "Premium for Gratuity", sPfg, pfg.toString(), tabNormalFont);
			addThreeStrValueRow(ann, "ESIC", "0", "0", tabNormalFont);
			addThreeValueRow(ann, "Total Retiral and other Benefits", sTrb, trb.toString(), tabBoldFont);
			addThreeValueRow(ann, "Gross Monthly Compensation", sGmc, gmc.toString(), tabBoldFont);
			addThreeStrValueRow(ann, "Variable Compensation (Annual)", "0", "0", tabBoldFont);
			addThreeValueRow(ann, "Total Cost-to-Company (C+D)", "-", gmc.toString(), tabBoldFont);
			document.add(ann);

			Paragraph note2Para = new Paragraph();
			note2Para.add(new Chunk("Note:" + "\n", boldFont));
			note2Para.add(new Chunk(SP1 + "\n", normalFont));
			note2Para.add(new Chunk("2.   Gratuity will be paid as per gratuity policy." + "\n", normalFont));
			note2Para.add(new Chunk(SP2 + "\n", normalFont));
			document.add(note2Para);

			for (int i = 0; i < 3; i++) {
				document.add(new Paragraph(" "));
			}

			// signature part
			PdfPTable table3 = new PdfPTable(2); // 2 columns

			sig.scaleToFit(100, 60);
			sig.setAbsolutePosition(50, 80); // Top-right corner (adjust as needed)
			document.add(sig);

			table3.setWidthPercentage(100); // Full width of the page

			table3.setWidths(new float[] { 70f, 30f });

			// Left cell
			PdfPCell lfCell = new PdfPCell();
			lfCell.setBorder(Rectangle.NO_BORDER);
			Paragraph lftPara = new Paragraph();
			lftPara.add(new Chunk("for ", normalFont));
			lftPara.add(new Chunk("Error Technologies", boldFont));
			lfCell.addElement(lftPara);

			// Right cell
			PdfPCell rtCell = new PdfPCell();
			rtCell.setBorder(Rectangle.NO_BORDER);
			rtCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			Paragraph rtPara = new Paragraph(new Chunk("I Agree and Accept", boldFont));
			rtCell.addElement(rtPara);

			// Add cells to table
			table3.addCell(lfCell);
			table3.addCell(rtCell);

			// Add table to document
			document.add(table3);

			for (int i = 0; i < 3; i++) {
				document.add(new Paragraph(" "));
			}

			PdfPTable table4 = new PdfPTable(2); // 2 columns
			table4.setWidthPercentage(100); // Full width of the page

			table4.setWidths(new float[] { 70f, 30f });

			// Left cell
			PdfPCell lCell = new PdfPCell();
			lCell.setBorder(Rectangle.NO_BORDER);
			Paragraph lPara = new Paragraph();
			lPara.add(new Chunk("Grandhisila Sai Abhiram" + "\n", boldFont));
			lPara.add(new Chunk("Founder & CEO", boldFont));
			lCell.addElement(lPara);

			// Right cell
			PdfPCell rCell = new PdfPCell();
			rCell.setBorder(Rectangle.NO_BORDER);
			rCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			Paragraph rPara = new Paragraph(new Chunk("Name:", boldFont));
			Paragraph r2Para = new Paragraph(new Chunk("Date:", boldFont));
			rCell.addElement(rPara);
			rCell.addElement(r2Para);

			// Add cells to table
			table4.addCell(lCell);
			table4.addCell(rCell);
			document.add(table4);

			document.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static final String DATA1 = "Demonstrated professionalism, dedication and a strong work ethic. ";
	public static final String DATA2 = "was Responsible for supporting engineering operations, contributing to project development.";
	public static final String DATA3 = "performance was Consistently satisfactory, and ";
	public static final String DATA32 =	"maintained a positive attitude towards learning and growth.";
	public static final String DATA4 = "departure was processed following all company protocols. "
			+ "We appreciate his effort and contribution to the organization and wish ";
	public static final String DATA51 = "This letter is issued upon ";
	public static final String DATA52 = " request and serves as a formal record of ";
	
	
	public static void generateExperienceLetter(ExperienceLetterDto dto, AppEntity app, UserDetailsEntity user,
			EmpResignationRequest resig, OutputStream out) {

		try {
			Document document = new Document();
			PdfWriter.getInstance(document, out);
			document.open();

			Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
			Font bboldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
			Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10);
			
			String gender = user.getGender();

	        String subjectPronoun = "M".equalsIgnoreCase(gender) ? "He" : "She";
	        String title = "M".equalsIgnoreCase(gender) ? "Mr." : "Ms.";
	        String possessivePronoun = "M".equalsIgnoreCase(gender) ? "His" : "Her";
	        String normalPronoun = "M".equalsIgnoreCase(gender) ? "him" : "her";


			// Load logo image
			Image logo = Image.getInstance("src/main/resources/static/images/ErrorTechnologie.png");
			logo.scaleToFit(200, 100);
			logo.setAbsolutePosition(390, 700); // Top-right corner (adjust as needed)
			document.add(logo);
			for (int i = 0; i < 7; i++) {
				document.add(new Paragraph(" "));
			}

			Paragraph comPara = new Paragraph();
			comPara.setLeading(20f);
			comPara.add(new Chunk("Error Technologies" + "\n", boldFont));
			comPara.add(new Chunk("Hyderabad" + "\n", boldFont));
			comPara.add(new Chunk("Phone: ", boldFont));
			comPara.add(new Chunk("6301144192" + "\n", normalFont));
			comPara.add(new Chunk("Email: ", boldFont));
			comPara.add(new Chunk("errortec@errorgroup.com" + "\n", normalFont));
			comPara.add(new Chunk("Website: ", boldFont));
			comPara.add(new Chunk("errortecnologies.com" + "\n", normalFont));
			document.add(comPara);

			for (int i = 0; i < 2; i++) {
				document.add(new Paragraph(" "));
			}
			
			Paragraph concernPara = new Paragraph();
			concernPara.add(new Chunk("To Whom It May Concern" + "\n", bboldFont));
			concernPara.setAlignment(Element.ALIGN_CENTER);
			document.add(concernPara);
			
			Paragraph datePara = new Paragraph();
			datePara.setLeading(25f);
			datePara.add(new Chunk("Date: ", boldFont));
			datePara.add(new Chunk(LocalDate.now().toString() + "\n", normalFont));
			document.add(datePara);

			for (int i = 0; i < 1; i++) {
				document.add(new Paragraph(" "));
			}
			Paragraph descPara = new Paragraph();
			descPara.add(new Chunk("This is to certify that ", normalFont));
			descPara.add(new Chunk(title+" " + dto.getFirstName() + " " + dto.getLastName() + " ", boldFont));
			descPara.add(new Chunk("(Employee Code: " + dto.getEmpNumebr() + ")"+" ", normalFont));
			descPara.add(new Chunk("was Employed with ", normalFont));
			descPara.add(new Chunk("Error Technologies ", boldFont));
			descPara.add(new Chunk("as a ", normalFont));
			descPara.add(new Chunk(dto.getDesignation() + " ", boldFont));
			descPara.add(new Chunk("from ", normalFont));
			descPara.add(new Chunk(dto.getDoj().toString() + " ", boldFont));
			descPara.add(new Chunk("to ", normalFont));
			descPara.add(new Chunk(dto.getLwd().toString() + ". ", boldFont));
			document.add(descPara);

			for (int i = 0; i < 1; i++) {
				document.add(new Paragraph(" "));
			}

			Paragraph desc2Para = new Paragraph();
			desc2Para.add(new Chunk("During his tenure with us, "+title+" ", normalFont));
			desc2Para.add(new Chunk(dto.getLastName() + " ", normalFont));
			desc2Para.add(new Chunk(DATA1 + "\n", normalFont));
			desc2Para.add(new Chunk(subjectPronoun+" "+DATA2 + " ", normalFont));
			desc2Para.add(new Chunk(possessivePronoun+" "+DATA3 +subjectPronoun+" "+DATA32+ "\n", normalFont));
			document.add(desc2Para);

			for (int i = 0; i < 1; i++) {
				document.add(new Paragraph(" "));
			}

			Paragraph desc3Para = new Paragraph();
			desc3Para.add(new Chunk(title+" " + dto.getLastName() + " ", normalFont));
			desc3Para.add(new Chunk("resigned from " +possessivePronoun+" own accord, and" +possessivePronoun+" "+DATA4, normalFont));
			desc3Para.add(new Chunk(normalPronoun+"continued success in "+ possessivePronoun+" future endeavors.", normalFont));
			document.add(desc3Para);
			
			for (int i = 0; i < 1; i++) {
				document.add(new Paragraph(" "));
			}
			
			Paragraph desc4Para = new Paragraph();
			desc4Para.add(new Chunk(DATA51+possessivePronoun+DATA52+possessivePronoun+ " employemnt with us."+"\n"+"\n",normalFont));
			desc4Para.add(new Chunk("Warm Regards,"+"\n",normalFont));
			document.add(desc4Para);
			
			Paragraph regPara = new Paragraph();
			regPara.setLeading(20f);
			regPara.add(new Chunk("For Error Technologies"+"\n", boldFont));
			regPara.add(new Chunk("Sincerly,"+"\n", boldFont));
			document.add(regPara);
			
			for (int i = 0; i < 4; i++) {
				document.add(new Paragraph(" "));
			}
			
			Paragraph namePara = new Paragraph();
			namePara.add(new Chunk("G. Sai Abhiram"+"\n", boldFont));
			namePara.add(new Chunk("Founder & CEO"+"\n", boldFont));
			document.add(namePara);
			
			Image sig = Image.getInstance("src/main/resources/static/images/Sig.jpg");
			sig.scaleToFit(100, 60);
			sig.setAbsolutePosition(35, 167); 
			document.add(sig);
			
			document.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
