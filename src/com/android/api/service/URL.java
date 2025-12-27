package com.android.api.service;


import java.net.InetAddress;
import java.net.UnknownHostException;

public class URL {
	
	public static String getURL() throws UnknownHostException
	{
		
    /* return "http://192.168.0.35:8080/FlyerMantraTag/";*/
	return "http://"+InetAddress.getLocalHost().getHostAddress()+":8080/flyermantra_windows/";
	}

	
	
}
