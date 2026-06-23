package com.webmethods.caf;

import java.util.ArrayList;

public class IsPackages extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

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
			packageCount++;
	}

	public int getPackageCount() {
		return packageCount;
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