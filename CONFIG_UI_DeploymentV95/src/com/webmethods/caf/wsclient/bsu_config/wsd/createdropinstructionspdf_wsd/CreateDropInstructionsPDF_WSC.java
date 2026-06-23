package com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.IcreateDropInstructionsPDF_WSD_PortType.createDropInstructionsPDF.
 */
public class CreateDropInstructionsPDF_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5234567167600152576L;

	/**
	 * Default constructor
	 */
	public CreateDropInstructionsPDF_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.IcreateDropInstructionsPDF_WSD_PortType.class, // port type proxy class
			"createDropInstructionsPDF", // method to invoke
			new String[] { "createDropInstructionsPDF", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.createDropInstructionsPDF.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:createDropInstructionsPDF_WSD.wsdl");
		setMapUrls(new String[] { "classpath:createDropInstructionsPDF_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.createDropInstructionsPDFResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3075218010643584000L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.createDropInstructionsPDF createDropInstructionsPDF  = new  com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.createDropInstructionsPDF() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.createDropInstructionsPDF getCreateDropInstructionsPDF() {
			return createDropInstructionsPDF;
		}

		public void setCreateDropInstructionsPDF(com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.createDropInstructionsPDF createDropInstructionsPDF) {
			this.createDropInstructionsPDF = createDropInstructionsPDF;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.createDropInstructionsPDFResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.createdropinstructionspdf_wsd.createDropInstructionsPDFResponse)result;
	}
	

		
}