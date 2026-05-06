//ODA Generated JavaScript Stub for PaymentWageParaMaiatainVS.java.getPaymentWageParaInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPaymentWageParaInfoStub.js"></script>
function getPaymentWageParaInfo(aab019,eaz002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  ODA_TRANSMIT_OBJECT.eaz002 = eaz002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwageparamaintain/GetPaymentWageParaInfoAction.do?method=getPaymentWageParaInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

