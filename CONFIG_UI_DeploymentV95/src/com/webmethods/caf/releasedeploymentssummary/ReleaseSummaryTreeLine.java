package com.webmethods.caf.releasedeploymentssummary;

public class ReleaseSummaryTreeLine extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String rowId;
	private java.lang.String parentRowId;
	private java.lang.String nodeName;
	private java.lang.String releaseId;
	private java.lang.String creationDate;
	private java.lang.String createdBy;
	private java.lang.String sealed;
	private java.lang.String valid;
	private java.lang.String dropId;
	private java.lang.String description;
	private java.lang.String hasDB;
	private java.lang.String hasIS;
	private java.lang.String hasMWS;
	private java.lang.String hasWiring;
	private java.lang.String dropCreatedDate;
	private java.lang.String dropCreatedBy;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getRowId()  {
		
		return rowId;
	}

	public void setRowId(java.lang.String rowId)  {
		this.rowId = rowId;
	}

	public java.lang.String getParentRowId()  {
		
		return parentRowId;
	}

	public void setParentRowId(java.lang.String parentRowId)  {
		this.parentRowId = parentRowId;
	}

	public java.lang.String getNodeName()  {
		
		return nodeName;
	}

	public void setNodeName(java.lang.String nodeName)  {
		this.nodeName = nodeName;
	}

	public java.lang.String getReleaseId()  {
		
		return releaseId;
	}

	public void setReleaseId(java.lang.String releaseId)  {
		this.releaseId = releaseId;
	}

	public java.lang.String getCreationDate()  {
		
		return creationDate;
	}

	public void setCreationDate(java.lang.String creationDate)  {
		this.creationDate = creationDate;
	}

	public java.lang.String getCreatedBy()  {
		
		return createdBy;
	}

	public void setCreatedBy(java.lang.String createdBy)  {
		this.createdBy = createdBy;
	}

	public java.lang.String getSealed()  {
		
		return sealed;
	}

	public void setSealed(java.lang.String sealed)  {
		this.sealed = sealed;
	}

	public java.lang.String getValid()  {
		
		return valid;
	}

	public void setValid(java.lang.String valid)  {
		this.valid = valid;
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

	public java.lang.String getHasDB()  {
		
		return hasDB;
	}

	public void setHasDB(java.lang.String hasDB)  {
		this.hasDB = hasDB;
	}

	public java.lang.String getHasIS()  {
		
		return hasIS;
	}

	public void setHasIS(java.lang.String hasIS)  {
		this.hasIS = hasIS;
	}

	public java.lang.String getHasMWS()  {
		
		return hasMWS;
	}

	public void setHasMWS(java.lang.String hasMWS)  {
		this.hasMWS = hasMWS;
	}

	public java.lang.String getHasWiring()  {
		
		return hasWiring;
	}

	public void setHasWiring(java.lang.String hasWiring)  {
		this.hasWiring = hasWiring;
	}

	public java.lang.String getDropCreatedDate()  {
		
		return dropCreatedDate;
	}

	public void setDropCreatedDate(java.lang.String dropCreatedDate)  {
		this.dropCreatedDate = dropCreatedDate;
	}

	public java.lang.String getDropCreatedBy()  {
		
		return dropCreatedBy;
	}

	public void setDropCreatedBy(java.lang.String dropCreatedBy)  {
		this.dropCreatedBy = dropCreatedBy;
	};
}