//ODA Generated JavaScript Stub for CivilMedReimbursedVS.java.takeMedExpenses
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeMedExpensesStub.js"></script>
function takeMedExpenses(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/civilmedreimbursed/TakeMedExpensesAction.do?method=takeMedExpenses',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

