package com.webmethods.caf.showdropdeployment;

import java.util.ArrayList;

import com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.Deployment_process_step;
import com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.Steps;

public class PdfFile extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private Deployment_process_step[] stepArray = null;	
	
	public Deployment_process_step[] getStepArray() {
		return stepArray;
	}

	public void createPdfFile(ArrayList<Steps> pdfSteps){		
				
		stepArray = new Deployment_process_step[pdfSteps.size()];		
		int stepNo = 0;		
		
		for (Steps step: pdfSteps){
			Deployment_process_step newStep = new Deployment_process_step();				
			newStep.setStep(step.getStep());
			newStep.setDescription(step.getDescription());
			//newStep.setComplete("");
			stepArray[stepNo] = newStep; 
			newStep = null;		
			stepNo++;								
		}							
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    		stepArray = null;
    };
}