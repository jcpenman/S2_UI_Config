package com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.IupdateDropContentsOrder_WSD_PortType.updateDropContentsOrder.
 */
public class UpdateDropContentsOrderDB_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7599606557708024832L;

	/**
	 * Default constructor
	 */
	public UpdateDropContentsOrderDB_WSC() {
		super(com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.IupdateDropContentsOrder_WSD_PortType.class, // port type proxy class
			"updateDropContentsOrder", // method to invoke
			new String[] { "updateDropContentsOrder", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.updateDropContentsOrder.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateDropContentsOrderDB_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateDropContentsOrder_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.updateDropContentsOrderResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2754308624131902464L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.updateDropContentsOrder updateDropContentsOrder  = new  com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.updateDropContentsOrder() ;

		public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.updateDropContentsOrder getUpdateDropContentsOrder() {
			return updateDropContentsOrder;
		}

		public void setUpdateDropContentsOrder(com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.updateDropContentsOrder updateDropContentsOrder) {
			this.updateDropContentsOrder = updateDropContentsOrder;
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
	public com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.updateDropContentsOrderResponse getResult() {
		return (com.webmethods.caf.wsclient.bsu_config.wsd.updatedropcontentsorder_wsd.updateDropContentsOrderResponse)result;
	}
	

		
}