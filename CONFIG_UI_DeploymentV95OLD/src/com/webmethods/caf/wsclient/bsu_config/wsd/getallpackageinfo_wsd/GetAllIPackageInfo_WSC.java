package com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.IgetAllPackageInfo_WSD_PortType.getAllIPackageInfo.
 */
public class GetAllIPackageInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2056792269894837248L;

	/**
	 * Default constructor
	 */
	public GetAllIPackageInfo_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.IgetAllPackageInfo_WSD_PortType.class, // port type proxy class
			"getAllIPackageInfo", // method to invoke
			new String[] { "getAllIPackageInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.getAllIPackageInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAllPackageInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAllPackageInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.getAllIPackageInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3504253522478342144L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.getAllIPackageInfo getAllIPackageInfo  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.getAllIPackageInfo() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.getAllIPackageInfo getGetAllIPackageInfo() {
			return getAllIPackageInfo;
		}

		public void setGetAllIPackageInfo(com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.getAllIPackageInfo getAllIPackageInfo) {
			this.getAllIPackageInfo = getAllIPackageInfo;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.getAllIPackageInfoResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getallpackageinfo_wsd.getAllIPackageInfoResponse)result;
	}
	

		
}