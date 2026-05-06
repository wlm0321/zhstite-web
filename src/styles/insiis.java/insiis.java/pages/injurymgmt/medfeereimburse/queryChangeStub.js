//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.queryChange
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryChangeStub.js"></script>
function queryChange(eke009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eke009 = eke009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/QueryChangeAction.do?method=queryChange',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

