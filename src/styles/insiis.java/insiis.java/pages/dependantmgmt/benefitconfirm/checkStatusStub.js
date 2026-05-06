//ODA Generated JavaScript Stub for BenefitConfirmVS.java.checkStatus
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkStatusStub.js"></script>
function checkStatus(eac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/CheckStatusAction.do?method=checkStatus',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

