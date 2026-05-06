//ODA Generated JavaScript Stub for BenefitConfirmVS.java.personInfoSearch
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="personInfoSearchStub.js"></script>
function personInfoSearch(eac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/benefitconfirm/PersonInfoSearchAction.do?method=personInfoSearch',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

