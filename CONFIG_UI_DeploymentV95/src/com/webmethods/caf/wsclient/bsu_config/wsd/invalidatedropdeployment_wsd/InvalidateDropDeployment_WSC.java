package com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.IinvalidateDropDeployment_WSD_PortType.invalidateDropDeployment.
 */
public class InvalidateDropDeployment_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4404606931002967040L;

	/**
	 * Default constructor
	 */
	public InvalidateDropDeployment_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.IinvalidateDropDeployment_WSD_PortType.class, // port type proxy class
			"invalidateDropDeployment", // method to invoke
			new String[] { "invalidateDropDeployment", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.invalidateDropDeployment.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:invalidateDropDeployment_WSD.wsdl");
		setMapUrls(new String[] { "classpath:invalidateDropDeployment_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.invalidateDropDeploymentResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7322562511316417536L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.invalidateDropDeployment invalidateDropDeployment  = new  com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.invalidateDropDeployment() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.invalidateDropDeployment getInvalidateDropDeployment() {
			return invalidateDropDeployment;
		}

		public void setInvalidateDropDeployment(com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.invalidateDropDeployment invalidateDropDeployment) {
			this.invalidateDropDeployment = invalidateDropDeployment;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.invalidateDropDeploymentResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.invalidatedropdeployment_wsd.invalidateDropDeploymentResponse)result;
	}
	

		
}