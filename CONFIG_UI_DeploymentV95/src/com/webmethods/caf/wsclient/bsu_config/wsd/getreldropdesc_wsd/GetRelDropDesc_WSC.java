package com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.IgetRelDropDesc_WSD_PortType.getRelDropDesc.
 */
public class GetRelDropDesc_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3957191685844953088L;

	/**
	 * Default constructor
	 */
	public GetRelDropDesc_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.IgetRelDropDesc_WSD_PortType.class, // port type proxy class
			"getRelDropDesc", // method to invoke
			new String[] { "getRelDropDesc", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.getRelDropDesc.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getRelDropDesc_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getRelDropDesc_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.getRelDropDescResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8553088898225401856L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.getRelDropDesc getRelDropDesc  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.getRelDropDesc() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.getRelDropDesc getGetRelDropDesc() {
			return getRelDropDesc;
		}

		public void setGetRelDropDesc(com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.getRelDropDesc getRelDropDesc) {
			this.getRelDropDesc = getRelDropDesc;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.getRelDropDescResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getreldropdesc_wsd.getRelDropDescResponse)result;
	}
	

		
}