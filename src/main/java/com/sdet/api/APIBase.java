package com.sdet.api;

import com.sdet.config.APIConfig;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class APIBase {
	
	public static RequestSpecification getRequestSpecification() {

		return new RequestSpecBuilder()
	            .setBaseUri(APIConfig.getBaseURI())
	            .setContentType("application/json")
	            .setAccept("application/json")
	            .build();
    }

}




//RequestSpecBuilder -	Builds common request settings
//setBaseUri()	- Sets the base URL
//setContentType()	- Sets JSON as the content type
//build() - Creates the reusable specification
//RequestSpecification	- Stores the request configuration