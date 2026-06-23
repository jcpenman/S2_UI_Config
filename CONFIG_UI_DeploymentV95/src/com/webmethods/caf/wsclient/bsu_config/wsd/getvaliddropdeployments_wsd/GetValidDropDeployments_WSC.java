package com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.IgetValidDropDeployments_WSD_PortType.getValidDropDeployments.
 */
public class GetValidDropDeployments_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5974620095176832000L;

	/**
	 * Default constructor
	 */
	public GetValidDropDeployments_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.IgetValidDropDeployments_WSD_PortType.class, // port type proxy class
			"getValidDropDeployments", // method to invoke
			new String[] { "getValidDropDeployments", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.getValidDropDeployments.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getValidDropDeployments_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getValidDropDeployments_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.getValidDropDeploymentsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6783195602411268096L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.getValidDropDeployments getValidDropDeployments  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.getValidDropDeployments() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.getValidDropDeployments getGetValidDropDeployments() {
			return getValidDropDeployments;
		}

		public void setGetValidDropDeployments(com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.getValidDropDeployments getValidDropDeployments) {
			this.getValidDropDeployments = getValidDropDeployments;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.getValidDropDeploymentsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getvaliddropdeployments_wsd.getValidDropDeploymentsResponse)result;
	}
	

		
}