package com.webmethods.caf.showdropdeployment;

import java.util.ArrayList;

import com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.DeploymentSteps;
import com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.Steps;

public class PdfActionList extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ArrayList<Steps> pdfActionList = new ArrayList<Steps>();		

	private void addStep(Steps step){
		pdfActionList.add(step);
	}

	public void createPdfActionList(DeploymentSteps[] depSteps){
		
		int stepNo = 1;
		 		
		for(DeploymentSteps newStep: depSteps){				
			Steps deployPdfInstruct = new Steps();
			deployPdfInstruct.setDescription(newStep.getDescription());
			deployPdfInstruct.setStep(String.valueOf(stepNo));
			deployPdfInstruct.setType(newStep.getType());
			this.addStep(deployPdfInstruct);			
			deployPdfInstruct = null;						
			stepNo++;						
		}		
		
	}

	public ArrayList<Steps> getPdfActionList() {
		return pdfActionList;
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getPdfActionList().clear();
    };
}