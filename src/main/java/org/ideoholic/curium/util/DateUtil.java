/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ideoholic.curium.util;

import java.text.DateFormat;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 *
 * @author Musaib
 */
public class DateUtil {

    static SimpleDateFormat simpleDateFormat;
    static Date returnDate;

    /**
     *
     * @param source String Object
     * @return Date Object
     */
    public static Date dateParser1(String source) {
        simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy kk:mm");
        try {
            returnDate = simpleDateFormat.parse(source);

        } catch (ParseException ex) {
            ex.printStackTrace();
            returnDate = null;
        }
        return returnDate;

    }

    /**
     *
     * @param source String Object
     * @return
     */
    public static Date dateParser(String source) {
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss");
        try {
            returnDate = simpleDateFormat.parse(source);

        } catch (ParseException ex) {
            ex.printStackTrace();
            returnDate = null;
        } finally {
            return returnDate;
        }

    }

    /**
     *
     * @param source
     * @return
     */
    public static Date simpleDateParser(String stringDate) {/*
        //simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        // DateFormat formatter = new SimpleDateFormat("yyyy/MM/dd"); original
    	DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            returnDate = formatter.parse(source);
            System.out.println("the date in the dateutil is "+returnDate);

        } catch (ParseException ex) {
            ex.printStackTrace();
            returnDate = null;
        } finally {
            return returnDate;
        }

    */


		Date datefinal = null;
		try {
			Date date = null;

			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy",
					Locale.ENGLISH);
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat dateformatter = new SimpleDateFormat("yyyy-MM-dd");

			date = (Date) formatter.parse(stringDate);
			String secdate = df.format(date);

			datefinal = (Date) dateformatter.parse(secdate);

		} catch (ParseException e) {

			System.out.println("Exception :" + e);

		}
		return datefinal;
    
    }

    
    public static Date datePars(String stringDate) {
    	
		Date datefinal = null;
		try {
			Date date = null;

			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat dateformatter = new SimpleDateFormat("yyyy-MM-dd");

			date = (Date) formatter.parse(stringDate);
			String secdate = df.format(date);

			datefinal = (Date) dateformatter.parse(secdate);

		} catch (ParseException e) {

			Date datefinal1 = null;
			try {
				Date date = null;

				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy",
						Locale.ENGLISH);
				SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
				SimpleDateFormat dateformatter = new SimpleDateFormat("yyyy-MM-dd");

				date = (Date) formatter.parse(stringDate);
				String secdate = df.format(date);

				datefinal1 = (Date) dateformatter.parse(secdate);
				datefinal = datefinal1;
			} catch (ParseException e1) {
				System.out.println("Exception :" + e1);
			}
		}
		return datefinal;
    }
    /**
     *
     * @param source
     * @return
     */
    public static Date yesterdayDateParser(String source) {
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss");
        Calendar calender = Calendar.getInstance();

        try {
            returnDate = simpleDateFormat.parse(source);
            calender.setTime(returnDate);
            calender.add(Calendar.HOUR_OF_DAY, -24);
            returnDate = calender.getTime();

        } catch (ParseException ex) {
            ex.printStackTrace();
            returnDate = null;
        } finally {
            return returnDate;
        }

    }

    /**
     *
     * @param source
     * @return
     */
    public static Date yesterdayDateParser1(String source) {
        simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy kk:mm");
        Calendar calender = Calendar.getInstance();

        try {
            returnDate = simpleDateFormat.parse(source);
            calender.setTime(returnDate);
            calender.add(Calendar.HOUR_OF_DAY, -24);
            returnDate = calender.getTime();

        } catch (ParseException ex) {
            ex.printStackTrace();
            returnDate = null;
        } finally {
            return returnDate;
        }

    }

    /**
     *
     * @param source
     * @return
     */
    public static Date tomorrowsDateParser(String source) {
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss");
        Calendar calender = Calendar.getInstance();

        try {
            returnDate = simpleDateFormat.parse(source);
            calender.setTime(returnDate);
            calender.add(Calendar.HOUR_OF_DAY, 24);
            returnDate = calender.getTime();

        } catch (ParseException ex) {
            ex.printStackTrace();
            returnDate = null;
        } finally {
            return returnDate;
        }

    }

    /**
     *
     * @param source
     * @return
     */
    public static Date tomorrowsDate(Date source) {
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss");
        Calendar calender = Calendar.getInstance();

        try {
            calender.setTime(source);
            calender.add(Calendar.HOUR_OF_DAY, 24);
            returnDate = calender.getTime();

        } catch (Exception ex) {
            ex.printStackTrace();
            returnDate = null;
        } finally {
            return returnDate;
        }

    }

    public static String todaysDateydm() {
    	Format f = new SimpleDateFormat("yyyyMMdd");
	    String strDate = f.format(new Date());
        return strDate;
    }
    
    /**
     *
     * @return
     */
    public static Date todaysDate() {
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss");
        Calendar calender = Calendar.getInstance();
        calender.set(Calendar.HOUR_OF_DAY, 0);
        calender.set(Calendar.MINUTE, 0);
        calender.set(Calendar.SECOND, 0);
        returnDate = calender.getTime();
        return returnDate;
    }

    /**
     *
     * @return
     */
    public static Date todaysDateTime() {
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss");
        Calendar calender = Calendar.getInstance();
        returnDate = calender.getTime();
        return returnDate;
    }

    /**
     *
     * @param hour
     * @param min
     * @return
     */
    public static Date todaysDateTime(int hour, int min) {
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss");

        Calendar calender = Calendar.getInstance();
        calender.set(Calendar.MINUTE, min);
        calender.set(Calendar.HOUR_OF_DAY, hour);
        returnDate = calender.getTime();
        return returnDate;
    }

    /**
     *
     * @param src
     * @return
     */
    public static String format(Date src) {
        simpleDateFormat = new SimpleDateFormat("hh:mm a");
        return simpleDateFormat.format(src);
    }

    /**
     *
     * @param source
     * @param months
     * @return
     */
    public static Date forwardMonths(Date source, int months) {
        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd kk:mm:ss");
        Calendar calender = Calendar.getInstance();
        try {
            calender.setTime(source);
            calender.add(Calendar.MONTH, months);
            returnDate = calender.getTime();

        } catch (Exception ex) {
            ex.printStackTrace();
            returnDate = null;
        } finally {
            return returnDate;
        }

    }
    
public static Date dateParserUpdateStd(String stringDate) {
    	
		Date datefinal = null;
		try {
			Date date = null;

			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd",
					Locale.ENGLISH);
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat dateformatter = new SimpleDateFormat("yyyy-MM-dd");

			date = (Date) formatter.parse(stringDate);
			String secdate = df.format(date);

			datefinal = (Date) dateformatter.parse(secdate);

		} catch (ParseException e) {
				e.printStackTrace();
		
		}

		return datefinal;
    }


public static Date dateParserdd(String stringDate) {
	
	Date datefinal = null;
	try {
		Date date = null;

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd",
				Locale.ENGLISH);

		date = (Date) formatter.parse(stringDate);
		String secdate = formatter.format(date);

		datefinal = (Date) formatter.parse(secdate);

	} catch (ParseException e) {
			e.printStackTrace();
	}
	return datefinal;
}

public static Date dateParserddmmyyyy(String stringDate) {
	
	Date datefinal = null;
	try {
		Date date = null;

		SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy",
				Locale.ENGLISH);
		SimpleDateFormat dateformatter = new SimpleDateFormat("yyyy-MM-dd");

		date = (Date) formatter.parse(stringDate);
		String secdate = dateformatter.format(date);

		datefinal = (Date) dateformatter.parse(secdate);

	} catch (ParseException e) {
			e.printStackTrace();
	
	}

	return datefinal;
}

public static String getStringDate(Date dateofbirth) {
	
	String date = null;
	
	if(dateofbirth!=null) {
		date = dateofbirth.toString();
	}
	
	return date;
	}

public static String dateParserddMMYYYY(Date date) {
	
	if (date == null) {
        return "";
    }
	
	String datefinal = null;
	try {
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy",
				Locale.ENGLISH);
		datefinal = formatter.format(date);

			} catch (Exception e) {
				e.printStackTrace();
			}
		return datefinal;
	}

	public static String dateParseryyyymmdd(Date date) {
		String datefinal = null;
		if (date != null) {
			try {
				SimpleDateFormat dateformatter = new SimpleDateFormat("yyyy-MM-dd");

				datefinal = dateformatter.format(date);
				System.out.println("datefinal " + datefinal);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return datefinal;
	}

public static Date indiandateParser(String stringDate) {
    if (stringDate == null || stringDate.equalsIgnoreCase("")) {
        return null;
    }

	Date datefinal = null;
	
	try {
		Date date = null;

		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy",
				Locale.ENGLISH);
		SimpleDateFormat dateformatter = new SimpleDateFormat("yyyy-MM-dd");

		date = (Date) formatter.parse(stringDate);
		String secdate = dateformatter.format(date);

		datefinal = (Date) dateformatter.parse(secdate);

	} catch (ParseException e) {
			e.printStackTrace();
	
	}

	return datefinal;
}


public static String dateFromatConversionSlash(String ddmmyyyy) {
	   String date = null;
	   
	   if(ddmmyyyy!=null) {
		   String s = ddmmyyyy.trim();
		    if (!s.isEmpty() && !"null".equalsIgnoreCase(s) && s.contains("/")) {
		        String[] parts = s.split("/");
		        if (parts.length >= 3) {
		            date = parts[2] + "-" + parts[1] + "-" + parts[0];
		        }
		    }
	   }
	   
	   return date;
}

public String generateDateInWord(Date dateofbirth) {
	
	String dateOfBirth = DateUtil.dateParseryyyymmdd(dateofbirth);
	String[] dob = dateOfBirth.split("-");
	String dayInWords = formatDayInWords(Integer.parseInt(dob[2]));
    String monthInWords = formatMonthInWords(Integer.parseInt(dob[1]));
    String yearInWords = formatYearInWords(Integer.parseInt(dob[0]));

    return dayInWords+" "+monthInWords+" "+yearInWords;

    }


private String formatYearInWords(int year) {
    if (year >= 1900 && year <= 2099) {
        String[] units = {
            "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"
        };
        String[] teens = {
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
        };
        String[] tens = {
            "", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };

        int thousandsDigit = (year / 1000) % 10;
        int hundredsDigit = (year / 100) % 10;
        int tensDigit = (year / 10) % 10;
        int onesDigit = year % 10;

        String yearInWords = "";

        if (thousandsDigit > 0) {
            yearInWords += units[thousandsDigit] + " Thousand ";
        }

        if (hundredsDigit > 0) {
            yearInWords += units[hundredsDigit] + " Hundred ";
        }

        if (tensDigit > 1) {
            yearInWords += tens[tensDigit];
            if (onesDigit > 0) {
                yearInWords += "-" + units[onesDigit];
            }
        } else if (tensDigit == 1) {
            yearInWords += teens[onesDigit];
        } else if (onesDigit > 0) {
            yearInWords += units[onesDigit];
        }

        return yearInWords.trim();
    } else {
        return "Invalid year";
    }
}


private String formatMonthInWords(int month) {
        String[] monthNames = {
            "", "January", "February", "March", "April", "May", "June", "July", "August", "September",
            "October", "November", "December"
        };

        if (month >= 1 && month <= 12) {
            return monthNames[month];
        } else {
            return "Invalid month";
        }
    }


private String formatDayInWords(int day) {
        String[] dayNames = {
            "", "First", "Second", "Third", "Fourth", "Fifth", "Sixth", "Seventh", "Eighth", "Ninth",
            "Tenth", "Eleventh", "Twelfth", "Thirteenth", "Fourteenth", "Fifteenth", "Sixteenth",
            "Seventeenth", "Eighteenth", "Nineteenth", "Twentieth", "Twenty-First", "Twenty-Second",
            "Twenty-Third", "Twenty-Fourth", "Twenty-Fifth", "Twenty-Sixth", "Twenty-Seventh",
            "Twenty-Eighth", "Twenty-Ninth", "Thirtieth", "Thirty-First"
        };

        if (day >= 1 && day <= 31) {
            return dayNames[day];
        } else {
            return "Invalid day";
        }
    }

/**
 * Strictly parses a date string into a yyyy-MM-dd Date.
 * Callers pass yyyy-MM-dd, yyyy/MM/dd (DataUtil.dateFromatConversionSlash), dd/MM/yyyy or dd-MM-yyyy.
 * Non-lenient parsing avoids wrong dates (e.g. "2025/06/12" being read as dd/MM/yyyy).
 */
public static Date parseToYyyyMmDd(String stringDate) {
	if (stringDate == null || stringDate.trim().isEmpty()) {
		return null;
	}
	String value = stringDate.trim();
	String[] patterns = value.matches("\\d{4}[-/]\\d{1,2}[-/]\\d{1,2}")
			? new String[] { "yyyy-MM-dd", "yyyy/MM/dd" }
			: new String[] { "dd/MM/yyyy", "dd-MM-yyyy" };
	for (String pattern : patterns) {
		try {
			SimpleDateFormat formatter = new SimpleDateFormat(pattern, Locale.ENGLISH);
			formatter.setLenient(false);
			Date parsed = formatter.parse(value);
			SimpleDateFormat yyyyMmDd = new SimpleDateFormat("yyyy-MM-dd");
			return yyyyMmDd.parse(yyyyMmDd.format(parsed));
		} catch (ParseException e) {
			// try the next pattern
		}
	}
	System.out.println("Unable to parse date: {}" + stringDate);
	return null;
}



}
