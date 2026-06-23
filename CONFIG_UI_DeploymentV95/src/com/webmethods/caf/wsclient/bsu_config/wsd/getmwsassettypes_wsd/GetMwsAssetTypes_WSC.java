package com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.IgetMwsAssetTypes_WSD_PortType.getMwsAssetTypes.
 */
public class GetMwsAssetTypes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6136317804841097216L;

	/**
	 * Default constructor
	 */
	public GetMwsAssetTypes_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.IgetMwsAssetTypes_WSD_PortType.class, // port type proxy class
			"getMwsAssetTypes", // method to invoke
			new String[] { "getMwsAssetTypes", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.getMwsAssetTypes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getMwsAssetTypes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getMwsAssetTypes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.getMwsAssetTypesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1644068432340022272L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.getMwsAssetTypes getMwsAssetTypes  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.getMwsAssetTypes() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.getMwsAssetTypes getGetMwsAssetTypes() {
			return getMwsAssetTypes;
		}

		public void setGetMwsAssetTypes(com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.getMwsAssetTypes getMwsAssetTypes) {
			this.getMwsAssetTypes = getMwsAssetTypes;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.getMwsAssetTypesResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassettypes_wsd.getMwsAssetTypesResponse)result;
	}
	

		
}