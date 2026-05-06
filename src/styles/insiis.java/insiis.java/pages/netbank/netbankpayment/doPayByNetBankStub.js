//ODA Generated JavaScript Stub for NetBankPaymentVS.java.doPayByNetBank
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doPayByNetBankStub.js"></script>
function doPayByNetBank(gridJsonStr,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.gridJsonStr = gridJsonStr;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netbank/netbankpayment/DoPayByNetBankAction.do?method=doPayByNetBank',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

