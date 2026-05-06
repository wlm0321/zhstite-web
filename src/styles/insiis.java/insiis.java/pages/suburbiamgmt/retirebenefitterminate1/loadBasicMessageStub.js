//ODA Generated JavaScript Stub for RetireBenefitTerminate1VS.java.loadBasicMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadBasicMessageStub.js"></script>
function loadBasicMessage(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/retirebenefitterminate1/LoadBasicMessageAction.do?method=loadBasicMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

