package com.webmethods.caf.showdropdeployment;

import java.util.ArrayList;

import com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.DeploymentSteps;
import com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.Steps;

public class DeploymentActionList extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ArrayList<Steps> deploymentActionList = new ArrayList<Steps>();
			
	public ArrayList<Steps> getDeploymentActionList() {
		return deploymentActionList;
	}
	
	public void createDeploymentActionList(DeploymentSteps[] depSteps){
		
		int step = 1;
	
		for(DeploymentSteps newStep: depSteps){		
			Steps deployInstruct = new Steps();			
			deployInstruct.setDescription(String.valueOf(step) + ": " + newStep.getDescription());	
			deployInstruct.setStep(String.valueOf(step));	
			this.addDeploymentActionList(deployInstruct);
			deployInstruct = null;
			step++;						
		}		
				
	}
	
	private void addDeploymentActionList(Steps step){
		deploymentActionList.add(step);
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getDeploymentActionList().clear();    
    };
}