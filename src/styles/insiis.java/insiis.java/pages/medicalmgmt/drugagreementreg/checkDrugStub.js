//ODA Generated JavaScript Stub for DrugAgreementRegVS.java.checkDrug
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkDrugStub.js"></script>
function checkDrug(aaz107,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz107 = aaz107;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/drugagreementreg/CheckDrugAction.do?method=checkDrug',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

