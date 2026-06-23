package com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.IgetReleaseNote_WSD_PortType.getReleaseNote.
 */
public class GetReleaseNote_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7890016680498211840L;

	/**
	 * Default constructor
	 */
	public GetReleaseNote_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.IgetReleaseNote_WSD_PortType.class, // port type proxy class
			"getReleaseNote", // method to invoke
			new String[] { "getReleaseNote", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.getReleaseNote.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getReleaseNote_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getReleaseNote_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.getReleaseNoteResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5786901671077536768L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.getReleaseNote getReleaseNote  = new  com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.getReleaseNote() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.getReleaseNote getGetReleaseNote() {
			return getReleaseNote;
		}

		public void setGetReleaseNote(com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.getReleaseNote getReleaseNote) {
			this.getReleaseNote = getReleaseNote;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.getReleaseNoteResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.getreleasenote_wsd.getReleaseNoteResponse)result;
	}
	

		
}