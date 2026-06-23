package com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.IinvalidateReleaseDeployment_WSD_PortType.invalidateReleaseDeployment.
 */
public class InvalidateReleaseDeployment_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4003204744564888576L;

	/**
	 * Default constructor
	 */
	public InvalidateReleaseDeployment_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.IinvalidateReleaseDeployment_WSD_PortType.class, // port type proxy class
			"invalidateReleaseDeployment", // method to invoke
			new String[] { "invalidateReleaseDeployment", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.invalidateReleaseDeployment.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:invalidateReleaseDeployment_WSD.wsdl");
		setMapUrls(new String[] { "classpath:invalidateReleaseDeployment_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.invalidateReleaseDeploymentResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6970433424276890624L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.invalidateReleaseDeployment invalidateReleaseDeployment  = new  com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.invalidateReleaseDeployment() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.invalidateReleaseDeployment getInvalidateReleaseDeployment() {
			return invalidateReleaseDeployment;
		}

		public void setInvalidateReleaseDeployment(com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.invalidateReleaseDeployment invalidateReleaseDeployment) {
			this.invalidateReleaseDeployment = invalidateReleaseDeployment;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.invalidateReleaseDeploymentResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.invalidatereleasedeployment_wsd.invalidateReleaseDeploymentResponse)result;
	}
	

		
}