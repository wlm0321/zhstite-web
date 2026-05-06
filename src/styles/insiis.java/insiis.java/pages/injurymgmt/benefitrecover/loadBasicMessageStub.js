//ODA Generated JavaScript Stub for BenefitRecoverVS.java.loadBasicMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadBasicMessageStub.js"></script>
function loadBasicMessage(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/benefitrecover/LoadBasicMessageAction.do?method=loadBasicMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

