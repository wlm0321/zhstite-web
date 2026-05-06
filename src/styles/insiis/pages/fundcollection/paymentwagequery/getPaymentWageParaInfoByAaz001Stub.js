//ODA Generated JavaScript Stub for PaymentWageQueryVS.java.getPaymentWageParaInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPaymentWageParaInfoByAaz001Stub.js"></script>
function getPaymentWageParaInfoByAaz001(aaz001,declareFlag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.declareFlag = declareFlag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/paymentwagequery/GetPaymentWageParaInfoByAaz001Action.do?method=getPaymentWageParaInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

