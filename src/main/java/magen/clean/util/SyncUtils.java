package magen.clean.util;

import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@SuppressWarnings({"unused", "unchecked", "rawtypes", "null"})
@Log4j2
public class SyncUtils {
	
public static final String DATE_PATTERN = "yyyy-MM-dd";
	
	// ######## STORED PROCEDURE RETURN ########
	public static final String SP_STATUS_MSG = "O_STATUS_MSG";
	public static final String SP_CURR_RECORD = "O_CURR_RECORD";
	
	public static Map<String, Object> globalVar = new ConcurrentHashMap<>();
	 
	private static <T> Predicate<T> distinctByKeys(Function<? super T, ?>... keyExtractors) {
		final Map<List<?>, Boolean> seen = new ConcurrentHashMap<>();

		return t -> {
			final List<?> keys = Arrays.stream(keyExtractors)
					.map(ke -> ke.apply(t)).collect(Collectors.toList());

			return seen.putIfAbsent(keys, Boolean.TRUE) == null;
		};
	}

	public static String getNFirstCharacter(String value, Integer length, String de_fault) {
		if (StringUtils.isEmpty(value)) {
			return de_fault;
		} else {
			if (value.length() > length) {
				return value.substring(0, length);
			} else {
				return value;
			}
		}
	}
	
	public static String getNLastCharacter(String value, Integer length, String de_fault) {
		if (StringUtils.isEmpty(value)) {
			return de_fault;
		} else {
			if (value.length() > length) {
				return value.substring(value.length() - length, value.length());
			} else {
				return value;
			}
		}
	}
	
	public static String dateStringConvPattern(String date, String srcPattern, String destPattern) throws ParseException {
		if (null == date || date.trim().isEmpty()) {
			return null;
		} else {
			if (null == srcPattern || srcPattern.trim().isEmpty())
				srcPattern = SyncUtils.DATE_PATTERN;
			if (null == destPattern || destPattern.trim().isEmpty())
				destPattern = SyncUtils.DATE_PATTERN;
			
			Date srcDate = SyncUtils.string2Date(date, srcPattern);
			
			SimpleDateFormat sdf = new SimpleDateFormat(destPattern);
			return sdf.format(srcDate);
		}
	}

	public static String date2String(Date date, String pattern) {
		if (null == date) {
			return null;
		} else {
			if (StringUtils.isBlank(pattern)) {
				pattern = SyncUtils.DATE_PATTERN;
			}
			SimpleDateFormat sdf = new SimpleDateFormat(pattern);
			return sdf.format(date);
		}
	}

	public static Date string2Date(String date, String pattern) throws ParseException {
		if (StringUtils.isBlank(date)) {
			return null;
		} else {
			if (StringUtils.isBlank(pattern)) {
				pattern = SyncUtils.DATE_PATTERN;
			}
			SimpleDateFormat sdf = new SimpleDateFormat(pattern);
			return sdf.parse(date);
		}
	}

	public static boolean compareString(String str1, String str2) {
		if (null != str1 && null != str2)
			return str1.equals(str2);

		if (null == str1 && null == str2)
			return true;
		
		return false;
	}
	
	public static boolean compareStringIgnoreCase(String str1, String str2) {
		if (StringUtils.isBlank(str1) || str1.trim().equalsIgnoreCase("null")) {
			str1 = null;
		}
		if (StringUtils.isBlank(str2) || str2.trim().equalsIgnoreCase("null")) {
			str2 = null;
		}
		if (null != str1 && null != str2)
			return str1.equalsIgnoreCase(str2);

		if (null == str1 && null == str2)
			return true;

		return false;
	}

	public static boolean compareInteger(Integer int1, Integer int2) {
		if (null != int1 && null != int2)
			return int1.equals(int2);

		if (null == int1 && null == int2)
			return true;
		
		return false;
	}

	public static boolean compareDate(Date date1, Date date2) {
		if (null != date1 && null != date2)
			return date1.compareTo(date2) == 0;

		if (null == date1 && null == date2)
			return true;
		
		return false;
	}

	public static boolean compareBoolean(Boolean bol1, Boolean bol2) {
		if (null != bol1 && null != bol2)
			return bol1.equals(bol2);

		if (null == bol1 && null == bol2)
			return true;
		
		return false;
	}
	
	public static String cutString(String str, int endIndex) {
		if (null != str && str.length() > endIndex) {
			return str.substring(0, endIndex);
		} else {
			return str;
		}
	}
	
	public static Long convertBigDecimal2Long(BigDecimal bc) {
		if (null != bc) {
			return bc.longValue();
		} else {
			return null;
		}
	}
	
	public static String map2String(Map inParamMap) {
		if (null == inParamMap)
			return null;
		return Arrays.toString(inParamMap.entrySet().toArray());
	}
	
    public static String StackTraceToString(Exception ex) {
		String result = ex.getMessage() + "\n";
		result += ex.toString() + "\n";
		StackTraceElement[] trace = ex.getStackTrace();
		for (int i = 0; i < trace.length; i++) {
			result += trace[i].toString() + "\n";
		}
		return result;
    }
	
	public static String reformat(String text) {
		if (text != null) {
			text = text.replace(System.lineSeparator(), " ").trim();
			text = text.replaceAll("[^\\x20-\\x7E]", " ");
		}
		return text;
	}
}
