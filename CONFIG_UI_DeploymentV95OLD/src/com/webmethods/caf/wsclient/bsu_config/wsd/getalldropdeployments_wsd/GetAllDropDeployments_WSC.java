package com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.IgetAllDropDeployments_WSD_PortType.getAllDropDeployments.
 */
public class GetAllDropDeployments_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1424797426937292800L;

	/**
	 * Default constructor
	 */
	public GetAllDropDeployments_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.IgetAllDropDeployments_WSD_PortType.class, // port type proxy class
			"getAllDropDeployments", // method to invoke
			new String[] { "getAllDropDeployments", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.getAllDropDeployments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAllDropDeployments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAllDropDeployments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.getAllDropDeploymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 165205441889036288L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.getAllDropDeployments getAllDropDeployments  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.getAllDropDeployments() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.getAllDropDeployments getGetAllDropDeployments() {
			return getAllDropDeployments;
		}

		public void setGetAllDropDeployments(com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.getAllDropDeployments getAllDropDeployments) {
			this.getAllDropDeployments = getAllDropDeployments;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.getAllDropDeploymentsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getalldropdeployments_wsd.getAllDropDeploymentsResponse)result;
	}
	

		
}