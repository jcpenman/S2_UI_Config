package com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.IgetDBFiles_WSD_PortType.get_DBAssets.
 */
public class Get_DBAssets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3588212020877139968L;

	/**
	 * Default constructor
	 */
	public Get_DBAssets_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.IgetDBFiles_WSD_PortType.class, // port type proxy class
			"get_DBAssets", // method to invoke
			new String[] { "get_DBAssets", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.get_DBAssets.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDBFiles_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDBFiles_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.get_DBAssetsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6795265389500108800L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.get_DBAssets get_DBAssets  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.get_DBAssets() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.get_DBAssets getGet_DBAssets() {
			return get_DBAssets;
		}

		public void setGet_DBAssets(com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.get_DBAssets get_DBAssets) {
			this.get_DBAssets = get_DBAssets;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.get_DBAssetsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getdbfiles_wsd.get_DBAssetsResponse)result;
	}
	

		
}