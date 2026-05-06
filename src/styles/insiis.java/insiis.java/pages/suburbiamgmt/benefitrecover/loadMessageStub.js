//ODA Generated JavaScript Stub for BenefitRecoverVS.java.loadMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadMessageStub.js"></script>
function loadMessage(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/benefitrecover/LoadMessageAction.do?method=loadMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

