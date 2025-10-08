package com.excellence.transformer.poc.parser;

import java.io.IOException;
import java.util.Map;

public interface RequestTemplateContentParser {
	
	public Map<String, String> parseFolderForGetReqTemplate(String methodName, String folderPath) throws IOException ;
	
	public Map<String, String> parseFolderForGetReqTemplate1(String methodName, String folderPath) throws IOException ;
	
	

}
