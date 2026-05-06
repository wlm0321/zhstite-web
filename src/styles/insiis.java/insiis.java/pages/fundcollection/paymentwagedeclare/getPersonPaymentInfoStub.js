//ODA Generated JavaScript Stub for PaymentWageDeclareVS.java.getPersonPaymentInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonPaymentInfoStub.js"></script>
function getPersonPaymentInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwagedeclare/GetPersonPaymentInfoAction.do?method=getPersonPaymentInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

