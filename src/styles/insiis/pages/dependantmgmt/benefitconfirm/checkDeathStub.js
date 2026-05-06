//ODA Generated JavaScript Stub for BenefitConfirmVS.java.checkDeath
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkDeathStub.js"></script>
function checkDeath(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/CheckDeathAction.do?method=checkDeath',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

