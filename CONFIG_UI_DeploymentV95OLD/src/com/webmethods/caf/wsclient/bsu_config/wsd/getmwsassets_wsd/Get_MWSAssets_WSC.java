package com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.IgetMWSAssets_WSD_PortType.get_MWSAssets.
 */
public class Get_MWSAssets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2230115233230236672L;

	/**
	 * Default constructor
	 */
	public Get_MWSAssets_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.IgetMWSAssets_WSD_PortType.class, // port type proxy class
			"get_MWSAssets", // method to invoke
			new String[] { "get_MWSAssets", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.get_MWSAssets.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getMWSAssets_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getMWSAssets_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.get_MWSAssetsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2519791108402039808L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.get_MWSAssets get_MWSAssets  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.get_MWSAssets() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.get_MWSAssets getGet_MWSAssets() {
			return get_MWSAssets;
		}

		public void setGet_MWSAssets(com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.get_MWSAssets get_MWSAssets) {
			this.get_MWSAssets = get_MWSAssets;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.get_MWSAssetsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getmwsassets_wsd.get_MWSAssetsResponse)result;
	}
	

		
}