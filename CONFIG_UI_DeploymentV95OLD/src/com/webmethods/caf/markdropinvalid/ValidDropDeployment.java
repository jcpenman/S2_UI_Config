package com.webmethods.caf.markdropinvalid;

public class ValidDropDeployment extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String dropId;
	private java.lang.String description;
	private java.lang.String createdBy;
	private java.lang.String createdDate;
	private java.lang.String sealed;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setDropId("");
    	this.setDescription("");
    	this.setCreatedDate("");
    	this.setCreatedBy("");
    	this.setSealed("");
    }

	public java.lang.String getDropId()  {
		
		return dropId;
	}

	public void setDropId(java.lang.String dropId)  {
		this.dropId = dropId;
	}

	public java.lang.String getDescription()  {
		
		return description;
	}

	public void setDescription(java.lang.String description)  {
		this.description = description;
	}

	public java.lang.String getCreatedBy()  {
		
		return createdBy;
	}

	public void setCreatedBy(java.lang.String createdBy)  {
		this.createdBy = createdBy;
	}

	public java.lang.String getCreatedDate()  {
		
		return createdDate;
	}

	public void setCreatedDate(java.lang.String createdDate)  {
		this.createdDate = createdDate;
	}

	public java.lang.String getSealed()  {
		
		return sealed;
	}

	public void setSealed(java.lang.String sealed)  {
		this.sealed = sealed;
	};
}