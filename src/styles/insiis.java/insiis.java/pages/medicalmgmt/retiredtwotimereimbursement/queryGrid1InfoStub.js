//ODA Generated JavaScript Stub for RetiredTwoTimeReimbursementVS.java.queryGrid1Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryGrid1InfoStub.js"></script>
function queryGrid1Info(aaz217,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz217 = aaz217;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/retiredtwotimereimbursement/QueryGrid1InfoAction.do?method=queryGrid1Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

