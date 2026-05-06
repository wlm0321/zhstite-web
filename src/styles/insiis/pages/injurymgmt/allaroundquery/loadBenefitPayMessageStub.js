//ODA Generated JavaScript Stub for AllAroundQueryVS.java.loadBenefitPayMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadBenefitPayMessageStub.js"></script>
function loadBenefitPayMessage(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/allaroundquery/LoadBenefitPayMessageAction.do?method=loadBenefitPayMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

