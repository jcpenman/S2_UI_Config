package com.webmethods.caf;

public class IsPackage {

	private int rowID;
	private int parentRowId;	
	private String nodeName;
	private String packageName; 
	private String description; 
	private String serviceName;
	private String comment;
	private String browse_acl;
	private String read_acl; 
	private String write_acl; 
	private String last_modified;
	private String available;
	
	public String getName() {
		return packageName;
	}
	
	public void setName(String name) {
		this.packageName = name;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getRowID() {
		return rowID;
	}
	
	public void setRowID(Integer rowID) {
		this.rowID = rowID;
	}
	
	public int getParentRowId() {
		return parentRowId;
	}
	
	public void setParentRowId(int parentRowId) {
		this.parentRowId = parentRowId;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	public String getPackageName() {
		return packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public String getBrowse_acl() {
		return browse_acl;
	}

	public void setBrowse_acl(String browse_acl) {
		this.browse_acl = browse_acl;
	}

	public String getRead_acl() {
		return read_acl;
	}

	public void setRead_acl(String read_acl) {
		this.read_acl = read_acl;
	}

	public String getWrite_acl() {
		return write_acl;
	}

	public void setWrite_acl(String write_acl) {
		this.write_acl = write_acl;
	}

	public String getLast_modified() {
		return last_modified;
	}

	public void setLast_modified(String last_modified) {
		this.last_modified = last_modified;
	}

	public String getAvailable() {
		return available;
	}

	public void setAvailable(String available) {
		this.available = available;
	}

	public void setRowID(int rowID) {
		this.rowID = rowID;
	}
	
}
