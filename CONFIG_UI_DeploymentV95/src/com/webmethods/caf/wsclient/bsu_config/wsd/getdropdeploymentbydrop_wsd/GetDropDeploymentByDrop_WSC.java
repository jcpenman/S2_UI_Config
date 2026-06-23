package com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.IgetDropDeploymentByDrop_WSD_PortType.getDropDeploymentByDrop.
 */
public class GetDropDeploymentByDrop_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4340039792232508416L;

	/**
	 * Default constructor
	 */
	public GetDropDeploymentByDrop_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.IgetDropDeploymentByDrop_WSD_PortType.class, // port type proxy class
			"getDropDeploymentByDrop", // method to invoke
			new String[] { "getDropDeploymentByDrop", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.getDropDeploymentByDrop.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDropDeploymentByDrop_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDropDeploymentByDrop_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.getDropDeploymentByDropResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5010787696524650496L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.getDropDeploymentByDrop getDropDeploymentByDrop  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.getDropDeploymentByDrop() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.getDropDeploymentByDrop getGetDropDeploymentByDrop() {
			return getDropDeploymentByDrop;
		}

		public void setGetDropDeploymentByDrop(com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.getDropDeploymentByDrop getDropDeploymentByDrop) {
			this.getDropDeploymentByDrop = getDropDeploymentByDrop;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.getDropDeploymentByDropResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdropdeploymentbydrop_wsd.getDropDeploymentByDropResponse)result;
	}
	

		
}