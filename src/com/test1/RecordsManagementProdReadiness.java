package com.test1;

public class RecordsManagementProdReadiness {
	private long prodReadinessId;
	private String applicationName;
	private String goLiveWindow;
	private String changeRequestId;
	private String securityHardeningStatus;
	private String capacityPlanningStatus;
	private String disasterRecoveryStatus;
	private String complianceCertification;
	private String finalSignoffBy;
	private String finalSignoffString;
	private String releaseVersion;
	private String monitoringEnabled;
	private String postGoLiveSupportOwner;
	private String supportHandoverString;

	public RecordsManagementProdReadiness() {

	}

	public RecordsManagementProdReadiness(long prodReadinessId, String applicationName, String goLiveWindow,
			String changeRequestId, String securityHardeningStatus, String capacityPlanningStatus,
			String disasterRecoveryStatus, String complianceCertification, String finalSignoffBy,
			String finalSignoffString, String releaseVersion, String monitoringEnabled, String postGoLiveSupportOwner,
			String supportHandoverString) {
		super();
		this.prodReadinessId = prodReadinessId;
		this.applicationName = applicationName;
		this.goLiveWindow = goLiveWindow;
		this.changeRequestId = changeRequestId;
		this.securityHardeningStatus = securityHardeningStatus;
		this.capacityPlanningStatus = capacityPlanningStatus;
		this.disasterRecoveryStatus = disasterRecoveryStatus;
		this.complianceCertification = complianceCertification;
		this.finalSignoffBy = finalSignoffBy;
		this.finalSignoffString = finalSignoffString;
		this.releaseVersion = releaseVersion;
		this.monitoringEnabled = monitoringEnabled;
		this.postGoLiveSupportOwner = postGoLiveSupportOwner;
		this.supportHandoverString = supportHandoverString;
	}

	public long getProdReadinessId() {
		return prodReadinessId;
	}

	public void setProdReadinessId(long prodReadinessId) {
		this.prodReadinessId = prodReadinessId;
	}

	public String getApplicationName() {
		return applicationName;
	}

	public void setApplicationName(String applicationName) {
		this.applicationName = applicationName;
	}

	public String getGoLiveWindow() {
		return goLiveWindow;
	}

	public void setGoLiveWindow(String goLiveWindow) {
		this.goLiveWindow = goLiveWindow;
	}

	public String getChangeRequestId() {
		return changeRequestId;
	}

	public void setChangeRequestId(String changeRequestId) {
		this.changeRequestId = changeRequestId;
	}

	public String getSecurityHardeningStatus() {
		return securityHardeningStatus;
	}

	public void setSecurityHardeningStatus(String securityHardeningStatus) {
		this.securityHardeningStatus = securityHardeningStatus;
	}

	public String getCapacityPlanningStatus() {
		return capacityPlanningStatus;
	}

	public void setCapacityPlanningStatus(String capacityPlanningStatus) {
		this.capacityPlanningStatus = capacityPlanningStatus;
	}

	public String getDisasterRecoveryStatus() {
		return disasterRecoveryStatus;
	}

	public void setDisasterRecoveryStatus(String disasterRecoveryStatus) {
		this.disasterRecoveryStatus = disasterRecoveryStatus;
	}

	public String getComplianceCertification() {
		return complianceCertification;
	}

	public void setComplianceCertification(String complianceCertification) {
		this.complianceCertification = complianceCertification;
	}

	public String getFinalSignoffBy() {
		return finalSignoffBy;
	}

	public void setFinalSignoffBy(String finalSignoffBy) {
		this.finalSignoffBy = finalSignoffBy;
	}

	public String getFinalSignoffString() {
		return finalSignoffString;
	}

	public void setFinalSignoffString(String finalSignoffString) {
		this.finalSignoffString = finalSignoffString;
	}

	public String getReleaseVersion() {
		return releaseVersion;
	}

	public void setReleaseVersion(String releaseVersion) {
		this.releaseVersion = releaseVersion;
	}

	public String getMonitoringEnabled() {
		return monitoringEnabled;
	}

	public void setMonitoringEnabled(String monitoringEnabled) {
		this.monitoringEnabled = monitoringEnabled;
	}

	public String getPostGoLiveSupportOwner() {
		return postGoLiveSupportOwner;
	}

	public void setPostGoLiveSupportOwner(String postGoLiveSupportOwner) {
		this.postGoLiveSupportOwner = postGoLiveSupportOwner;
	}

	public String getSupportHandoverString() {
		return supportHandoverString;
	}

	public void setSupportHandoverString(String supportHandoverString) {
		this.supportHandoverString = supportHandoverString;
	}

}
