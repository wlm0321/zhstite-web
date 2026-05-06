//ODA Generated JavaScript Stub for HospitalizeExpenseVerifyVS.java.queryItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemStub.js"></script>
function queryItem(aaz217,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz217 = aaz217;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hospitalizeexpenseverify/QueryItemAction.do?method=queryItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

