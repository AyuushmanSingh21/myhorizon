package com.accenture.myhorizon.jobsmangement.util;

import org.springframework.stereotype.Component;

@Component
public class ResponseBody {

	private Object responseObject;
	private String responseStatus;
	private int responseStatusCode;

	/**
	 * @return the responseObject
	 */
	public Object getResponseObject() {
		return responseObject;
	}

	/**
	 * @param responseObject the responseObject to set
	 */
	public void setResponseObject(Object responseObject) {
		this.responseObject = responseObject;
	}

	/**
	 * @return the responseStatus
	 */
	public String getResponseStatus() {
		return responseStatus;
	}

	/**
	 * @param responseStatus the responseStatus to set
	 */
	public void setResponseStatus(String responseStatus) {
		this.responseStatus = responseStatus;
	}

	/**
	 * @return the responseStatusCode
	 */
	public int getResponseStatusCode() {
		return responseStatusCode;
	}

	/**
	 * @param responseStatusCode the responseStatusCode to set
	 */
	public void setResponseStatusCode(int responseStatusCode) {
		this.responseStatusCode = responseStatusCode;
	}

}
