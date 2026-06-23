package com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.IcreateDropContentsRecord_WSD_PortType.createDropContentsRecord.
 */
public class CreateDropContentsRecord_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5913993033134426112L;

	/**
	 * Default constructor
	 */
	public CreateDropContentsRecord_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.IcreateDropContentsRecord_WSD_PortType.class, // port type proxy class
			"createDropContentsRecord", // method to invoke
			new String[] { "createDropContentsRecord", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.createDropContentsRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:createDropContentsRecord_WSD.wsdl");
		setMapUrls(new String[] { "classpath:createDropContentsRecord_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.createDropContentsRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1598708301815373824L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.createDropContentsRecord createDropContentsRecord  = new  com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.createDropContentsRecord() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.createDropContentsRecord getCreateDropContentsRecord() {
			return createDropContentsRecord;
		}

		public void setCreateDropContentsRecord(com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.createDropContentsRecord createDropContentsRecord) {
			this.createDropContentsRecord = createDropContentsRecord;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.createDropContentsRecordResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.createdropcontentsrecord_wsd.createDropContentsRecordResponse)result;
	}
	

		
}