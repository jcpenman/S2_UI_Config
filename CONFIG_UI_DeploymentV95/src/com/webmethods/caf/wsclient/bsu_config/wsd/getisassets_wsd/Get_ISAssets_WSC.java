package com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.IgetISAssets_WSD_PortType.get_ISAssets.
 */
public class Get_ISAssets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1527091149482471424L;

	/**
	 * Default constructor
	 */
	public Get_ISAssets_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.IgetISAssets_WSD_PortType.class, // port type proxy class
			"get_ISAssets", // method to invoke
			new String[] { "get_ISAssets", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.get_ISAssets.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getISAssets_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getISAssets_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.get_ISAssetsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 66405966254174208L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.get_ISAssets get_ISAssets  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.get_ISAssets() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.get_ISAssets getGet_ISAssets() {
			return get_ISAssets;
		}

		public void setGet_ISAssets(com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.get_ISAssets get_ISAssets) {
			this.get_ISAssets = get_ISAssets;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.get_ISAssetsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getisassets_wsd.get_ISAssetsResponse)result;
	}
	

		
}