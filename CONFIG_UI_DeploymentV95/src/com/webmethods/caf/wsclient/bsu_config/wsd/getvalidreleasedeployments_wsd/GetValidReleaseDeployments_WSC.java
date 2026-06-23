package com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.IgetValidReleaseDeployments_WSD_PortType.getValidReleaseDeployments.
 */
public class GetValidReleaseDeployments_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8353000193478323200L;

	/**
	 * Default constructor
	 */
	public GetValidReleaseDeployments_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.IgetValidReleaseDeployments_WSD_PortType.class, // port type proxy class
			"getValidReleaseDeployments", // method to invoke
			new String[] { "getValidReleaseDeployments", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.getValidReleaseDeployments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getValidReleaseDeployments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getValidReleaseDeployments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.getValidReleaseDeploymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3242032044973896704L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.getValidReleaseDeployments getValidReleaseDeployments  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.getValidReleaseDeployments() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.getValidReleaseDeployments getGetValidReleaseDeployments() {
			return getValidReleaseDeployments;
		}

		public void setGetValidReleaseDeployments(com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.getValidReleaseDeployments getValidReleaseDeployments) {
			this.getValidReleaseDeployments = getValidReleaseDeployments;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.getValidReleaseDeploymentsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getvalidreleasedeployments_wsd.getValidReleaseDeploymentsResponse)result;
	}
	

		
}