package com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.IgetAssetTypes_WSD_PortType.getAssetTypes.
 */
public class GetAssetTypes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 574003109248232448L;

	/**
	 * Default constructor
	 */
	public GetAssetTypes_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.IgetAssetTypes_WSD_PortType.class, // port type proxy class
			"getAssetTypes", // method to invoke
			new String[] { "getAssetTypes", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.getAssetTypes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAssetTypes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAssetTypes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.getAssetTypesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8427178782609552384L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.getAssetTypes getAssetTypes  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.getAssetTypes() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.getAssetTypes getGetAssetTypes() {
			return getAssetTypes;
		}

		public void setGetAssetTypes(com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.getAssetTypes getAssetTypes) {
			this.getAssetTypes = getAssetTypes;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.getAssetTypesResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getassettypes_wsd.getAssetTypesResponse)result;
	}
	

		
}