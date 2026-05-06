//ODA Generated JavaScript Stub for ExpenseEntryVS.java.saveMedExpInf
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveMedExpInfStub.js"></script>
function saveMedExpInf(mrriDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.mrriDTO = mrriDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expenseentry/SaveMedExpInfAction.do?method=saveMedExpInf',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

