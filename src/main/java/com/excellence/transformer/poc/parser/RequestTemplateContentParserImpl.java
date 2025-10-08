package com.excellence.transformer.poc.parser;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.excellence.transformer.poc.util.FileUtils;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.stmt.ReturnStmt;

@Component
public class RequestTemplateContentParserImpl  implements RequestTemplateContentParser{

	public Map<String, String> parseFolderForGetReqTemplate1(String methodName, String folderPath) throws IOException {
		Map<String, String> results = null;
		
		List<Path> javaFiles = FileUtils.getJavaFilesFromFolder(folderPath);
		
		if(Objects.nonNull(javaFiles)) {
			results = new HashMap<String, String>();	
		}		
		return results;
	}
	@Override
	public Map<String, String> parseFolderForGetReqTemplate(String methodName, String folderPath) throws IOException {
		Map<String, String> results = new HashMap<>();
		  
        List<Path> javaFiles = FileUtils.getJavaFilesFromFolder(folderPath);
        
        for (Path path : javaFiles) {
            try {
                CompilationUnit cu = parseFile(path);
                extractGetReqTemplateReturnValue(cu,methodName)
                        .ifPresentOrElse(
                                value -> results.put(getDisplayName(cu, path), value),
                                () -> results.put(path.getFileName().toString(), "No return statement found")
                        );
            } catch (Exception e) {
                results.put(path.getFileName().toString(), "Error parsing: " + e.getMessage());
            }
        }
        
        return results;
	}
	
	  private CompilationUnit parseFile(Path filePath) throws IOException {
	        return StaticJavaParser.parse(filePath);
	    }
	  
	    private Optional<String> extractGetReqTemplateReturnValue(CompilationUnit cu,String methodName) {
	        return cu.findAll(MethodDeclaration.class).stream()
	                .filter(m -> m.getNameAsString().equals(methodName))
	                .findFirst()
	                .flatMap(this::extractReturnValues);
	    }

	    private Optional<String> extractReturnValues(MethodDeclaration method) {
	    	Optional<ReturnStmt> returnStmts = method.findFirst(ReturnStmt.class);

	        if (returnStmts.isEmpty()) {
	            return Optional.empty();
	        }	        
	      return   Optional.of(cleanReturnValue(returnStmts.get().getExpression().map(Object::toString).orElse("No expression")));	        
	    }

	    private String cleanReturnValue(String value) {
	        return cleanXmlString(value);
	    }

	    private String getDisplayName(CompilationUnit cu, Path path) {
	        String className = cu.getPrimaryTypeName().orElse("UnknownClass");
	        return className + " (" + path.getFileName().toString() + ")";
	    }
	    
	    private String cleanXmlString(String rawXml) {
	        if (rawXml == null || rawXml.isEmpty()) {
	            return rawXml;
	        }

	        // Step 1: Remove all concatenation '+' signs
	        String cleaned = rawXml.replaceAll("\\s*\\+\\s*", "");

	        // Step 2: Replace escaped quotes \" with actual quotes
	        cleaned = cleaned.replace("\\\"", "\"");

	        // Step 3: Replace escaped newlines \r\n or \n with actual newlines
	        cleaned = cleaned.replace("\\r\\n", "\n").replace("\\n", "\n");

	        // Step 4: Remove any double quotes at the start or end of each line (after optional spaces)
	        // This handles all lines reliably
	        cleaned = cleaned.replaceAll("(?m)^\\s*\"|\"\\s*$", "");
	        
	        cleaned = cleaned.replaceAll("(?m)^\\s*\"|\"\\s*$", "");

	        // Step 5: Remove **any remaining standalone double quotes** in lines (for lines that only have a quote)
	        cleaned = cleaned.replaceAll("(?m)^\"$", "");

	        // Step 6: Optional: trim each line and join
	        cleaned = cleaned.lines()
	                         .map(String::trim)
	                         .reduce((a, b) -> a + "\n" + b)
	                         .orElse("");

	        return cleaned;
	    }

}
