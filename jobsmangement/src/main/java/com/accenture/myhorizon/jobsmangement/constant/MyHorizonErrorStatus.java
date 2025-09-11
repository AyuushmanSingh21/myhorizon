package com.accenture.myhorizon.jobsmangement.constant;

public enum MyHorizonErrorStatus {
	
	/** Client Input Error Codes */
	InvalidUseridPassword(40301), PasswordExpired(40302), AccountLocked(40303), UserDoesNotExist(40304),
	NotAuthorized(40305), InvalidUserSession(40306), InvalidJSONDataInRequest(40309), InvalidRequest(40310),
	CannotAddTileToTemplate(40311), CannotUnshare(40312), CannotUnsubscribe(40313), CannotRespond(40314),
	CannotCommentOnUnsharedMosaic(40315), UserAccountDeactivated(40316), CannotDeleteSharedFilter(40317),
	FilterNotPresentInMetaData(40318), MetaDataXmlFilesNotFound(40319), InvalidCharacterUsed(40320),
	invalidDomainEntered(40321), DuplicateUser(40322),

	/** Fabric Persistence Error Codes */
	DataBaseNotAccessible(10001), IncorrectDataInUserSetting(10002), EntityNotFound(10003),
	DataIntegrityViolation(10004), DataBaseException(10005), HealthMetricFetchError(10006),
	IncorrectDataInTileLayout(10007), EntityNotSaved(10008), IllegalArgumentException(10009),
	TransactionRequiredException(10010), EntityExistsException(10011), IllegalStateException(10012),
	QueryTimeoutException(10013), PessimisticLockException(10014), LockTimeoutException(10015),
	PersistenceException(10016), OtherError(60000), DataDeletedSuccessfully(1005), DataUpdatedSuccessfully(1004),
	DataAddedSuccessfully(1003), DuplicateData(1002), DataNotFound(1001), InternalServerError(500),
	GlobalExceptionHandler(5000), Success(200);

	private int errorCode;

	private MyHorizonErrorStatus(int ec) {
		errorCode = ec;
	}

	public int getErrorCode() {
		return errorCode;
	}


}
