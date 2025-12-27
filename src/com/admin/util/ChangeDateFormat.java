package com.admin.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ChangeDateFormat {
	public static String format(String oldFormat,String newFormat,String dateString ) throws ParseException {
		String newDateString;
		SimpleDateFormat sdf = new SimpleDateFormat(oldFormat);
		Date d = sdf.parse(dateString);
		sdf.applyPattern(newFormat);
		newDateString = sdf.format(d);
		return newDateString;
	}
}
