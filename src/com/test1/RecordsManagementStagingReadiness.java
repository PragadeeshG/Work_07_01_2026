package com.test1;

public class RecordsManagementStagingReadiness {
	private long stagingReadinessId;
	private String applicationName;
	private String environmentName;
	private String readinessChecklistVersion;
	private String securityValidationStatus;
	private String performanceBenchmarkStatus;
	private String dataMigrationStatus;
	private String userAcceptanceStatus;
	private String integrationHealthStatus;
	private String backupVerificationStatus;
	private String rollbackPlanAvailable;
	private String validatedBy;
	private String remarks;

	public RecordsManagementStagingReadiness() {

	}

	public RecordsManagementStagingReadiness(long stagingReadinessId, String applicationName, String environmentName,
			String readinessChecklistVersion, String securityValidationStatus, String performanceBenchmarkStatus,
			String dataMigrationStatus, String userAcceptanceStatus, String integrationHealthStatus,
			String backupVerificationStatus, String rollbackPlanAvailable, String validatedBy, String remarks) {
		super();
		this.stagingReadinessId = stagingReadinessId;
		this.applicationName = applicationName;
		this.environmentName = environmentName;
		this.readinessChecklistVersion = readinessChecklistVersion;
		this.securityValidationStatus = securityValidationStatus;
		this.performanceBenchmarkStatus = performanceBenchmarkStatus;
		this.dataMigrationStatus = dataMigrationStatus;
		this.userAcceptanceStatus = userAcceptanceStatus;
		this.integrationHealthStatus = integrationHealthStatus;
		this.backupVerificationStatus = backupVerificationStatus;
		this.rollbackPlanAvailable = rollbackPlanAvailable;
		this.validatedBy = validatedBy;
		this.remarks = remarks;
	}

	public long getStagingReadinessId() {
		return stagingReadinessId;
	}

	public void setStagingReadinessId(long stagingReadinessId) {
		this.stagingReadinessId = stagingReadinessId;
	}

	public String getApplicationName() {
		return applicationName;
	}

	public void setApplicationName(String applicationName) {
		this.applicationName = applicationName;
	}

	public String getEnvironmentName() {
		return environmentName;
	}

	public void setEnvironmentName(String environmentName) {
		this.environmentName = environmentName;
	}

	public String getReadinessChecklistVersion() {
		return readinessChecklistVersion;
	}

	public void setReadinessChecklistVersion(String readinessChecklistVersion) {
		this.readinessChecklistVersion = readinessChecklistVersion;
	}

	public String getSecurityValidationStatus() {
		return securityValidationStatus;
	}

	public void setSecurityValidationStatus(String securityValidationStatus) {
		this.securityValidationStatus = securityValidationStatus;
	}

	public String getPerformanceBenchmarkStatus() {
		return performanceBenchmarkStatus;
	}

	public void setPerformanceBenchmarkStatus(String performanceBenchmarkStatus) {
		this.performanceBenchmarkStatus = performanceBenchmarkStatus;
	}

	public String getDataMigrationStatus() {
		return dataMigrationStatus;
	}

	public void setDataMigrationStatus(String dataMigrationStatus) {
		this.dataMigrationStatus = dataMigrationStatus;
	}

	public String getUserAcceptanceStatus() {
		return userAcceptanceStatus;
	}

	public void setUserAcceptanceStatus(String userAcceptanceStatus) {
		this.userAcceptanceStatus = userAcceptanceStatus;
	}

	public String getIntegrationHealthStatus() {
		return integrationHealthStatus;
	}

	public void setIntegrationHealthStatus(String integrationHealthStatus) {
		this.integrationHealthStatus = integrationHealthStatus;
	}

	public String getBackupVerificationStatus() {
		return backupVerificationStatus;
	}

	public void setBackupVerificationStatus(String backupVerificationStatus) {
		this.backupVerificationStatus = backupVerificationStatus;
	}

	public String getRollbackPlanAvailable() {
		return rollbackPlanAvailable;
	}

	public void setRollbackPlanAvailable(String rollbackPlanAvailable) {
		this.rollbackPlanAvailable = rollbackPlanAvailable;
	}

	public String getValidatedBy() {
		return validatedBy;
	}

	public void setValidatedBy(String validatedBy) {
		this.validatedBy = validatedBy;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
