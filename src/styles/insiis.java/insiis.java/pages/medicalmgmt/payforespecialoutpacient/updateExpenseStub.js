//ODA Generated JavaScript Stub for PayforespecialoutpacientVS.java.updateExpense
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="updateExpenseStub.js"></script>
function updateExpense(aaz216,aaz217,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz216 = aaz216;
  ODA_TRANSMIT_OBJECT.aaz217 = aaz217;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespecialoutpacient/UpdateExpenseAction.do?method=updateExpense',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

