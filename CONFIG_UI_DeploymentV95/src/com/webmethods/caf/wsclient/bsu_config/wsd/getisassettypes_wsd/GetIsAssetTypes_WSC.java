package com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.IgetIsAssetTypes_WSD_PortType.getIsAssetTypes.
 */
public class GetIsAssetTypes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5081597306355408896L;

	/**
	 * Default constructor
	 */
	public GetIsAssetTypes_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.IgetIsAssetTypes_WSD_PortType.class, // port type proxy class
			"getIsAssetTypes", // method to invoke
			new String[] { "getIsAssetTypes", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.getIsAssetTypes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getIsAssetTypes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getIsAssetTypes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.getIsAssetTypesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8174258903934968832L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.getIsAssetTypes getIsAssetTypes  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.getIsAssetTypes() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.getIsAssetTypes getGetIsAssetTypes() {
			return getIsAssetTypes;
		}

		public void setGetIsAssetTypes(com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.getIsAssetTypes getIsAssetTypes) {
			this.getIsAssetTypes = getIsAssetTypes;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.getIsAssetTypesResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getisassettypes_wsd.getIsAssetTypesResponse)result;
	}
	

		
}