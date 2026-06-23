package com.webmethods.caf.showdropdeployment;

import java.util.ArrayList;
import java.util.Iterator;

import com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.Steps;

 public class DeploymentSteps extends com.webmethods.caf.faces.bean.BaseFacesSessionBean{
		
	private ArrayList<Steps> steps = new ArrayList<Steps>();

	public  ArrayList<Steps> getSteps() {
		return steps;
	}

	public  void addStep(Steps step) {
		steps.add(step);
	}
	
	public void clearSteps(){
		steps.clear();
	}
	
	public  ArrayList<Steps> getInstructions(String type){
		
		ArrayList<Steps> returnedSteps = new ArrayList<Steps>();
		Iterator<Steps> stepsIt = getSteps().iterator();
		Steps instruct = null;
	
		while(stepsIt.hasNext()){			
			instruct = stepsIt.next();
			
			if (type.equalsIgnoreCase(instruct.getType())){
				returnedSteps.add(instruct);
			}			
			instruct = null;			
		}		
		return returnedSteps;
	}

	@Override
	protected void release() {
		this.clearSteps();		
	}

}
