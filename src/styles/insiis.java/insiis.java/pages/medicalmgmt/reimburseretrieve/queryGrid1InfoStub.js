//ODA Generated JavaScript Stub for ReimburseRetrieveVS.java.queryGrid1Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryGrid1InfoStub.js"></script>
function queryGrid1Info(aaz217,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz217 = aaz217;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseretrieve/QueryGrid1InfoAction.do?method=queryGrid1Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

