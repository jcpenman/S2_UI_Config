package com.webmethods.caf.markreleasedeploymentinvalid;

public class ValidReleaseDeployment extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	
	private java.lang.String releaseId;
	private java.lang.String createdBy;
	private java.lang.String createdDate;
	private java.lang.String sealed;
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setReleaseId("");
    	this.setCreatedBy("");
    	this.setCreatedDate("");
    	this.setSealed("");
    }


	public java.lang.String getReleaseId() {
		return releaseId;
	}


	public void setReleaseId(java.lang.String releaseId) {
		this.releaseId = releaseId;
	}


	public java.lang.String getCreatedBy() {
		return createdBy;
	}


	public void setCreatedBy(java.lang.String createdBy) {
		this.createdBy = createdBy;
	}


	public java.lang.String getCreatedDate() {
		return createdDate;
	}


	public void setCreatedDate(java.lang.String createdDate) {
		this.createdDate = createdDate;
	}


	public java.lang.String getSealed() {
		return sealed;
	}


	public void setSealed(java.lang.String sealed) {
		this.sealed = sealed;
	};
    
}