package com.webmethods.caf.showdropdeployment;

import com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.Deployment_Process_Steps;
import com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.Deployment_process_step;

public class DeploymentProcessSteps {

	private Deployment_Process_Steps deployment_process_step = new Deployment_Process_Steps(); 

	public void populateArrayList(Deployment_process_step[] array) throws Exception{
		try{				
			deployment_process_step.setDeployment_process_step(array);
		} catch (Exception e) {
			throw new Exception(e);
		}			
	}
	
	public Deployment_Process_Steps getDeployment_process_step() {
		return deployment_process_step;
	}		
}
