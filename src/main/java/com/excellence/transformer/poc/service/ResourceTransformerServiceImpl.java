package com.excellence.transformer.poc.service;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.excellence.transformer.poc.parser.RequestTemplateContentParser;
import static com.excellence.transformer.poc.constant.AppConstant.FOLDER_PATH;

@Service
public class ResourceTransformerServiceImpl implements ResourceTransformerService {
	
	
	private final RequestTemplateContentParser templateContentParser;

	 @Value("${opr.file.path}")
	 private String folderPath;
	 
	public ResourceTransformerServiceImpl(RequestTemplateContentParser templateContentParser) {
		this.templateContentParser = templateContentParser;		
	}

	@Override
	public String transformByMethodName(String methodName) {
		try {
			Map<String, String> results = templateContentParser.parseFolderForGetReqTemplate(methodName, folderPath);
			
			System.out.println("The Parsed file content is below:");
			for (String key : results.keySet()) {
				System.out.println(key + " == " + results.get(key));
			}
		} catch (IOException e) {

			e.printStackTrace();
		}
		return "Success";
	}

}
