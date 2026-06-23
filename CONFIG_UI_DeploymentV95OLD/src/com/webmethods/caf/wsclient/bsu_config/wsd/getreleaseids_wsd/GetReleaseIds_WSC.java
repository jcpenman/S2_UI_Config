package com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.IgetReleaseIds_WSD_PortType.getReleaseIds.
 */
public class GetReleaseIds_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1997761629618308096L;

	/**
	 * Default constructor
	 */
	public GetReleaseIds_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.IgetReleaseIds_WSD_PortType.class, // port type proxy class
			"getReleaseIds", // method to invoke
			new String[] { "getReleaseIds", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.getReleaseIds.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getReleaseIds_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getReleaseIds_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.getReleaseIdsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7151015418458185728L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.getReleaseIds getReleaseIds  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.getReleaseIds() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.getReleaseIds getGetReleaseIds() {
			return getReleaseIds;
		}

		public void setGetReleaseIds(com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.getReleaseIds getReleaseIds) {
			this.getReleaseIds = getReleaseIds;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.getReleaseIdsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getreleaseids_wsd.getReleaseIdsResponse)result;
	}
	

		
}