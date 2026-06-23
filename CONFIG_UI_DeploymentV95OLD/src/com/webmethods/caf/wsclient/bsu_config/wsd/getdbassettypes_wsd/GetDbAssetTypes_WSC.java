package com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.IgetDbAssetTypes_WSD_PortType.getDbAssetTypes.
 */
public class GetDbAssetTypes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 882859084076207104L;

	/**
	 * Default constructor
	 */
	public GetDbAssetTypes_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.IgetDbAssetTypes_WSD_PortType.class, // port type proxy class
			"getDbAssetTypes", // method to invoke
			new String[] { "getDbAssetTypes", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.getDbAssetTypes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDbAssetTypes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDbAssetTypes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.getDbAssetTypesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3346933597031856128L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.getDbAssetTypes getDbAssetTypes  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.getDbAssetTypes() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.getDbAssetTypes getGetDbAssetTypes() {
			return getDbAssetTypes;
		}

		public void setGetDbAssetTypes(com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.getDbAssetTypes getDbAssetTypes) {
			this.getDbAssetTypes = getDbAssetTypes;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.getDbAssetTypesResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdbassettypes_wsd.getDbAssetTypesResponse)result;
	}
	

		
}