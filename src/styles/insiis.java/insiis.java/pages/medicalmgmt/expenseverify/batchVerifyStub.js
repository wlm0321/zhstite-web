//ODA Generated JavaScript Stub for ExpenseVerifyVS.java.batchVerify
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="batchVerifyStub.js"></script>
function batchVerify(evdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.evdto = evdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expenseverify/BatchVerifyAction.do?method=batchVerify',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

