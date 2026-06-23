package com.webmethods.caf;

import java.util.ArrayList;

public class AllIsPackages extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	
	private ArrayList<IsPackage> Packages = new ArrayList<IsPackage>();
	private int packageCount = 0;
	
	public ArrayList<IsPackage> getPackages() {
		return Packages;
	}

	public void setPackages(ArrayList<IsPackage> packages) {
		Packages = packages;
	}

	public void addPackage(IsPackage Package) {		
		Packages.add(Package);		
		this.incrementPackageCount();
	}
	
	private void incrementPackageCount(){
		packageCount++;
	}

	public int getPackageCount() {
		return packageCount;
	}
 
	public void setPackageCount(int packageCount) {
		this.packageCount = packageCount;
	}

	public void clearPackages(){
		this.release();
	}
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	Packages.clear();
    	packageCount = 0;    	
    };
}