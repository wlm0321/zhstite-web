//ODA Generated JavaScript Stub for BenefitConfirmVS.java.personInfoSearchByName
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="personInfoSearchByNameStub.js"></script>
function personInfoSearchByName(aac003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/benefitconfirm/PersonInfoSearchByNameAction.do?method=personInfoSearchByName',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

