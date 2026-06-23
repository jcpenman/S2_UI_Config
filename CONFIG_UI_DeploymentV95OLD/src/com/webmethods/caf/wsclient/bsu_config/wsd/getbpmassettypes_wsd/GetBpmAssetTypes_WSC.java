package com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.IgetBpmAssetTypes_WSD_PortType.getBpmAssetTypes.
 */
public class GetBpmAssetTypes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 28079823929137152L;

	/**
	 * Default constructor
	 */
	public GetBpmAssetTypes_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.IgetBpmAssetTypes_WSD_PortType.class, // port type proxy class
			"getBpmAssetTypes", // method to invoke
			new String[] { "getBpmAssetTypes", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.getBpmAssetTypes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getBpmAssetTypes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getBpmAssetTypes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.getBpmAssetTypesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1056182485576766464L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.getBpmAssetTypes getBpmAssetTypes  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.getBpmAssetTypes() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.getBpmAssetTypes getGetBpmAssetTypes() {
			return getBpmAssetTypes;
		}

		public void setGetBpmAssetTypes(com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.getBpmAssetTypes getBpmAssetTypes) {
			this.getBpmAssetTypes = getBpmAssetTypes;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.getBpmAssetTypesResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassettypes_wsd.getBpmAssetTypesResponse)result;
	}
	

		
}