package com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.IgetDropDeploymentsSummary_WSD_PortType.getDropDeploymentsSummary.
 */
public class GetDropDeploymentsSummary_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5700429183751348224L;

	/**
	 * Default constructor
	 */
	public GetDropDeploymentsSummary_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.IgetDropDeploymentsSummary_WSD_PortType.class, // port type proxy class
			"getDropDeploymentsSummary", // method to invoke
			new String[] { "getDropDeploymentsSummary", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.getDropDeploymentsSummary.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDropDeploymentsSummary_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDropDeploymentsSummary_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.getDropDeploymentsSummaryResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7215999201287357440L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.getDropDeploymentsSummary getDropDeploymentsSummary  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.getDropDeploymentsSummary() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.getDropDeploymentsSummary getGetDropDeploymentsSummary() {
			return getDropDeploymentsSummary;
		}

		public void setGetDropDeploymentsSummary(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.getDropDeploymentsSummary getDropDeploymentsSummary) {
			this.getDropDeploymentsSummary = getDropDeploymentsSummary;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.getDropDeploymentsSummaryResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentssummary_wsd.getDropDeploymentsSummaryResponse)result;
	}
	

		
}