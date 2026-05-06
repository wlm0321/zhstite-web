//ODA Generated JavaScript Stub for BenefitOncePayVS.java.checkStatus
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkStatusStub.js"></script>
function checkStatus(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitoncepay/CheckStatusAction.do?method=checkStatus',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

