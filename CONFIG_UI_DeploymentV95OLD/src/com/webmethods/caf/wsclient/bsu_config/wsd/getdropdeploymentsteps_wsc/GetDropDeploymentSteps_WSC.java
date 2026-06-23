package com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.IgetDropDeploymentSteps_WSC_PortType.getDropDeploymentSteps.
 */
public class GetDropDeploymentSteps_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 9206105845257971712L;

	/**
	 * Default constructor
	 */
	public GetDropDeploymentSteps_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.IgetDropDeploymentSteps_WSC_PortType.class, // port type proxy class
			"getDropDeploymentSteps", // method to invoke
			new String[] { "getDropDeploymentSteps", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.getDropDeploymentSteps.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDropDeploymentSteps_WSC.wsdl");
		setMapUrls(new String[] { "classpath:getDropDeploymentSteps_WSC.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.getDropDeploymentStepsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2062549158167744512L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.getDropDeploymentSteps getDropDeploymentSteps  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.getDropDeploymentSteps() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.getDropDeploymentSteps getGetDropDeploymentSteps() {
			return getDropDeploymentSteps;
		}

		public void setGetDropDeploymentSteps(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.getDropDeploymentSteps getDropDeploymentSteps) {
			this.getDropDeploymentSteps = getDropDeploymentSteps;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.getDropDeploymentStepsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsteps_wsc.getDropDeploymentStepsResponse)result;
	}
	

		
}