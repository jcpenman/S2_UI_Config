package com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.IgetReleaseDeploymentsSummary_PortType.getReleaseDeploymentsSummary.
 */
public class GetReleaseDeploymentsSummary_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7022964635619800064L;

	/**
	 * Default constructor
	 */
	public GetReleaseDeploymentsSummary_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.IgetReleaseDeploymentsSummary_PortType.class, // port type proxy class
			"getReleaseDeploymentsSummary", // method to invoke
			new String[] { "getReleaseDeploymentsSummary", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.getReleaseDeploymentsSummary.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getReleaseDeploymentsSummary.wsdl");
		setMapUrls(new String[] { "classpath:getReleaseDeploymentsSummary.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.getReleaseDeploymentsSummaryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8875851792682718208L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.getReleaseDeploymentsSummary getReleaseDeploymentsSummary  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.getReleaseDeploymentsSummary() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.getReleaseDeploymentsSummary getGetReleaseDeploymentsSummary() {
			return getReleaseDeploymentsSummary;
		}

		public void setGetReleaseDeploymentsSummary(com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.getReleaseDeploymentsSummary getReleaseDeploymentsSummary) {
			this.getReleaseDeploymentsSummary = getReleaseDeploymentsSummary;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.getReleaseDeploymentsSummaryResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasedeploymentssummary.getReleaseDeploymentsSummaryResponse)result;
	}
	

		
}