package com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.IgetBPMAssets_WSD_PortType.get_BPMAssets.
 */
public class Get_BPMAssets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 307532107807913984L;

	/**
	 * Default constructor
	 */
	public Get_BPMAssets_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.IgetBPMAssets_WSD_PortType.class, // port type proxy class
			"get_BPMAssets", // method to invoke
			new String[] { "get_BPMAssets", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.get_BPMAssets.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getBPMAssets_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getBPMAssets_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.get_BPMAssetsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2240671998494476288L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.get_BPMAssets get_BPMAssets  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.get_BPMAssets() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.get_BPMAssets getGet_BPMAssets() {
			return get_BPMAssets;
		}

		public void setGet_BPMAssets(com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.get_BPMAssets get_BPMAssets) {
			this.get_BPMAssets = get_BPMAssets;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.get_BPMAssetsResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getbpmassets_wsd.get_BPMAssetsResponse)result;
	}
	

		
}