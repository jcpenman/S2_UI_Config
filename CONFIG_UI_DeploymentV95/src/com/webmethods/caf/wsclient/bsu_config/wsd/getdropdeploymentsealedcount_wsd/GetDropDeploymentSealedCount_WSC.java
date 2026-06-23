package com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.IgetDropDeploymentSealedCount_WSD_PortType.getDropDeploymentSealedCount.
 */
public class GetDropDeploymentSealedCount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3300885968427352064L;

	/**
	 * Default constructor
	 */
	public GetDropDeploymentSealedCount_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.IgetDropDeploymentSealedCount_WSD_PortType.class, // port type proxy class
			"getDropDeploymentSealedCount", // method to invoke
			new String[] { "getDropDeploymentSealedCount", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.getDropDeploymentSealedCount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDropDeploymentSealedCount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDropDeploymentSealedCount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.getDropDeploymentSealedCountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2914770603934330880L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.getDropDeploymentSealedCount getDropDeploymentSealedCount  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.getDropDeploymentSealedCount() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.getDropDeploymentSealedCount getGetDropDeploymentSealedCount() {
			return getDropDeploymentSealedCount;
		}

		public void setGetDropDeploymentSealedCount(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.getDropDeploymentSealedCount getDropDeploymentSealedCount) {
			this.getDropDeploymentSealedCount = getDropDeploymentSealedCount;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.getDropDeploymentSealedCountResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentsealedcount_wsd.getDropDeploymentSealedCountResponse)result;
	}
	

		
}