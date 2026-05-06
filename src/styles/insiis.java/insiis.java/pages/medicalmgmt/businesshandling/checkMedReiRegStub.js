//ODA Generated JavaScript Stub for ExpenseEntryVS.java.checkMedReiReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMedReiRegStub.js"></script>
function checkMedReiReg(qemDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expenseentry/CheckMedReiRegAction.do?method=checkMedReiReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

