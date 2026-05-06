//ODA Generated JavaScript Stub for ExpenseVerifyCrossProVS.java.saveEke111Time
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveEke111TimeStub.js"></script>
function saveEke111Time(evdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.evdto = evdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expenseverifycrosspro/SaveEke111TimeAction.do?method=saveEke111Time',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

