//ODA Generated JavaScript Stub for BusinessPayParaMaintainVS.java.search
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchStub.js"></script>
function search(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/businesspayparamaintain/SearchAction.do?method=search',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

