package com.admin.util;

import java.math.BigInteger;
import java.util.Random;

public class ChangeParam {

	private static Random randomGenerator = new Random();
	private static int randomInt = randomGenerator.nextInt(999999999 - 100000000) + 100000000;
	
	private static BigInteger key=new BigInteger(Integer.toString(randomInt));
	
	public static String encrypt(int no){
		 BigInteger value=new BigInteger(Integer.toString(no));
		 BigInteger result=key.multiply(value);
		 String hexValue=result.toString(16);
		 return hexValue+key;
	}
 
	public static int decrypt(String no){
		 key=new BigInteger(no.substring(no.length() - 9));
		 String data=no.substring(0,no.length() - 9);
		 BigInteger value=new BigInteger(data,16);
		 int result=value.divide(key).intValue();
		 return result;
	}
	
}
