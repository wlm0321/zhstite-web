//ODA Generated JavaScript Stub for PlanWithinBackVS.java.isRepeatPayment
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isRepeatPaymentStub.js"></script>
function isRepeatPayment(aac001,aae140,eaz036,eaz037,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.eaz036 = eaz036;
  ODA_TRANSMIT_OBJECT.eaz037 = eaz037;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/planwithinback/IsRepeatPaymentAction.do?method=isRepeatPayment',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

