package com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.IcreateDeploymentSteps_WSD_PortType.createDeploymentSteps.
 */
public class CreateDeploymentSteps_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8594037654855643136L;

	/**
	 * Default constructor
	 */
	public CreateDeploymentSteps_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.IcreateDeploymentSteps_WSD_PortType.class, // port type proxy class
			"createDeploymentSteps", // method to invoke
			new String[] { "createDeploymentSteps", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.createDeploymentSteps.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:createDeploymentSteps_WSD.wsdl");
		setMapUrls(new String[] { "classpath:createDeploymentSteps_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.createDeploymentStepsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3998036570930630656L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.createDeploymentSteps createDeploymentSteps  = new  com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.createDeploymentSteps() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.createDeploymentSteps getCreateDeploymentSteps() {
			return createDeploymentSteps;
		}

		public void setCreateDeploymentSteps(com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.createDeploymentSteps createDeploymentSteps) {
			this.createDeploymentSteps = createDeploymentSteps;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.createDeploymentStepsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.createdeploymentsteps_wsd.createDeploymentStepsResponse)result;
	}
	

		
}