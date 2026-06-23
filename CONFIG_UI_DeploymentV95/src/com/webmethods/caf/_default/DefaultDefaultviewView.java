/**
 * 
 */
package com.webmethods.caf._default;

/**
 * @author BSU-User
 *
 */

public class DefaultDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf._default._default _default = null;
	private transient com.webmethods.caf.addassetrecords.AddAssetRecordsDefaultviewView addAssetRecordsDefaultviewView = null;
	private static final String[][] ADDASSETRECORDSDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{addAssetRecordsDefaultviewView.expireWithPageFlow}", "true"},
	};

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf._default._default get_default()  {
		if (_default == null) {
		    _default = (com.webmethods.caf._default._default)resolveExpression("#{_default}");
		}
		return _default;
	}

	public com.webmethods.caf.addassetrecords.AddAssetRecordsDefaultviewView getAddAssetRecordsDefaultviewView()  {
		if (addAssetRecordsDefaultviewView == null) {
		    addAssetRecordsDefaultviewView = (com.webmethods.caf.addassetrecords.AddAssetRecordsDefaultviewView)resolveExpression("#{AddAssetRecordsDefaultviewView}");
		}
	
	    resolveDataBinding(ADDASSETRECORDSDEFAULTVIEWVIEW_PROPERTY_BINDINGS, addAssetRecordsDefaultviewView, "addAssetRecordsDefaultviewView", false, false);
		return addAssetRecordsDefaultviewView;
	}
	
}