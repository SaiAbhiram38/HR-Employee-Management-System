package com.micro.proasset.common;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class Utility {
	public static final String EMP_CODE = "userEmpCode";

	public static final String USER_ID = "userId";
	public static final String STATUS = "status";
	public static final String FAILED = "failed";
	public static final String DESCRIPTION = "description";
	public static final String VERSION = "version";
	public static final String SUCCESS_MESSAGE = "success";
	public static final String DATE_FORMAT = "MM/dd/yyyy";
	private static final String DATE_FORMAT_1 = "dd-MMM-yyyy";

	public static final String DATE_MONTHNAME_YEAR = "dd-MMM-yyyy";

	public static Map<String, Object> fail(String msg) {
		Map<String, Object> map = new HashMap<>();
		map.put(STATUS, FAILED);
		map.put(DESCRIPTION, msg);
		map.put(VERSION, "1.0");
		return map;
	}

	public static Map<String, Object> success(Object data) {
		Map<String, Object> map = new HashMap<>();
		map.put(STATUS, SUCCESS_MESSAGE);
		map.put("data", data);
		map.put(VERSION, "1.0");
		return map;
	}
	
	public static Map<String, Object> fail(Object data, String msg) {
		Map<String, Object> map = new HashMap<>();
		map.put(STATUS, FAILED);
		map.put(DESCRIPTION, msg);
		map.put("Data", data);
		return map;
	}

	public static Map<String, Object> success(Object data, String msg) {
		Map<String, Object> map = new HashMap<>();
		map.put(STATUS, SUCCESS_MESSAGE);
		map.put(DESCRIPTION, msg);
		map.put("Data", data);
		return map;
	}

	public String getStackTraceString(Exception e) {
		StringWriter sWriter = new StringWriter();
		PrintWriter pWriter = new PrintWriter(sWriter);
		e.printStackTrace(pWriter);
		return sWriter.toString();
	}

	public static void getStackTrace(Exception e) {
		StringWriter sWriter = new StringWriter();
		PrintWriter pWriter = new PrintWriter(sWriter);
		e.printStackTrace(pWriter);
		log.error(sWriter.toString());
	}

	public static LocalDateTime getDateFormat(String date) {
		if (date != null) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_FORMAT);
			LocalDate startDate = null;
			try {
				startDate = LocalDate.parse(date, formatter);
			} catch (Exception e) {
				formatter = DateTimeFormatter.ofPattern(DATE_FORMAT_1);
				startDate = LocalDate.parse(date, formatter);
			}
			if (startDate != null) {
				return startDate.atStartOfDay();
			}
			return null;
		} else {
			return null;
		}
	}

	public static String getTimeFormat(LocalTime date) {
		if (date != null) {
			DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);
			return date.format(dateTimeFormatter);
		} else {
			return "";
		}
	}

	public static String getDateFormat(LocalDate date) {
		if (date != null) {
			DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(DATE_FORMAT_1);
			return date.format(dateTimeFormatter);
		} else {
			return "";
		}
	}

	public static String getDateFormat(LocalDateTime date) {
		if (date != null) {
			DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(DATE_FORMAT_1);
			return date.format(dateTimeFormatter);
		} else {
			return "";
		}
	}
	
	public static LocalDate getDateFormat4(LocalDateTime date) {
		if (date != null) {
			return date.toLocalDate();
		} else {
			return null;
		}
	}

	public static String getTimeFormat(LocalDateTime date) {
		if (date != null) {
			DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("hh:mm:ss");
			return date.format(dateTimeFormatter);
		} else {
			return "";
		}
	}

	public static String getHourMinFormat(LocalDateTime date) {
		if (date != null) {
			DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("hh:mm");
			return date.format(dateTimeFormatter);
		} else {
			return "";
		}
	}

	public static boolean isNotBlank(String str) {
		return str != null && !str.trim().isEmpty();
	}

	public static boolean isBlank(String str) {
		return str == null || str.trim().isEmpty();
	}

	public static boolean isInteger(String str) {
		if (isNotBlank(str)) {
			try {
				Integer.parseInt(str);
				return true;
			} catch (Exception e) {
				return false;
			}
		}
		return false;
	}

	public static boolean isDouble(String str) {
		if (isNotBlank(str)) {
			try {
				Double.parseDouble(str);
				return true;
			} catch (Exception e) {
				return false;
			}
		}
		return false;
	}

	public static Integer getParsedIntValue(String input) {
		return Utility.isNotBlank(input) && isInteger(input) ? Integer.parseInt(input) : null;
	}

	public static Double getParsedDoubleValue(String input) {
		return Utility.isNotBlank(input) && isDouble(input) ? Double.parseDouble(input) : null;
	}
	
	public static String getParsedStringValue(Integer input) {
		return input != null ? String.valueOf(input) : "";
	}

	public static Double getParsedDouble(String input) {
		return Utility.isNotBlank(input) && isDouble(input) ? Double.parseDouble(input) : 0.0;
	}

	public static LocalDateTime getDateFormatValue(String input) {
		return Utility.isNotBlank(input) ? getDateFormat(input) : null;
	}

	public static LocalDate getLocalDateFormat(String date) {
		if (date != null) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_FORMAT);
			return LocalDate.parse(date, formatter);
		} else {
			return null;
		}
	}

	public static LocalDate getLocalDate(String date) {
		if (date != null) {
			return LocalDate.parse(date);
		} else {
			return null;
		}
	}

	public static LocalTime getLocalTimeFormat(String date) {
		if (date != null) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
			return LocalTime.parse(date, formatter);
		} else {
			return null;
		}
	}

	public static LocalTime getTimeFormatValue(String input) {
		return Utility.isNotBlank(input) ? getLocalTimeFormat(input) : null;
	}

	public static String trim(String value) {
		return value == null ? "" : value.trim();
	}
	
	public static double getDouble(Integer value) {
		return value == null ? 0.0 : value;
	}
	
	public static double getDouble(String value) {
		return value == null ? 0.0 : Double.valueOf(value);
	}

	public static String trim(Integer value) {
		return value == null ? "0" : value.toString();
	}

	public static boolean isEquals(String value1, String value2) {
		if (value1 == null || value2 == null) {
			return false;
		}

		return value1.equalsIgnoreCase(value2);
	}

	public static String getFinancialYear() {
		LocalDate currentDate = LocalDate.now();
		int curyear = currentDate.getYear();

		String financialYear = curyear + "-" + String.format("%02d", curyear + 1 % 100);
		if (currentDate.getMonthValue() < 4) {
			financialYear = curyear - 1 + "-" + String.format("%02d", curyear % 100);
		}
		return financialYear;
	}

	public static String getFinancialYear(LocalDate date) {
		if (date == null)
			return null;
		int curyear = date.getYear();

		String financialYear = curyear + "-" + String.format("%02d", curyear + 1 % 100);
		if (date.getMonthValue() < 4) {
			financialYear = curyear - 1 + "-" + String.format("%02d", curyear % 100);
		}
		return financialYear;

	}

	public static String listToString(List<String> list) {
		String stringofList = null;
		if (list != null && !list.isEmpty()) {
			stringofList = String.join(",", list);
		}
		return stringofList;
	}

	public static String setToString(Set<String> list) {
		String stringofList = null;
		if (list != null && !list.isEmpty()) {
			stringofList = String.join(",", list);
		}
		return stringofList;
	}

	public static String trim1(String input) {
		return input != null ? input.trim() : input;
	}

	public static boolean isNotEquals(String value1, String value2) {
		if (value1 != null && value2 != null) {
			return !value1.trim().equalsIgnoreCase(value2.trim());
		}
		return false;
	}

	public static String getString(Object obj) {
		if (obj != null) {
			return String.valueOf(obj);
		}
		return null;
	}

	public static Integer getParsedIntegerValue(String input) {
		if (isInteger(input)) {
			return Integer.parseInt(input);
		}
		return null;
	}

	public static Map<String, Object> convertObjectToMap(Object object) {
		Map<String, Object> map = new HashMap<>();
		Field[] fields = object.getClass().getDeclaredFields();

		for (Field field : fields) {
			field.setAccessible(true);
			try {
				map.put(field.getName(), field.get(object));
			} catch (IllegalArgumentException | IllegalAccessException e) {
				e.printStackTrace();
			}
		}

		return map;
	}

	private static final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

	public static <T> T convertMapToObject(Object source, Class<T> targetClass) {
		if (source == null)
			return null;
		try {
			return mapper.convertValue(source, targetClass);
		} catch (Exception e) {
			return null;
		}
	}

}
