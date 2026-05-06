//ODA Generated JavaScript Stub for CheckApplyVS.java.jttakeMedExpenses
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="jttakeMedExpensesStub.js"></script>
function jttakeMedExpenses(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/checkapply/JttakeMedExpensesAction.do?method=jttakeMedExpenses',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

