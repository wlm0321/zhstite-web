//ODA Generated JavaScript Stub for SocializationProvideVS.java.getBankInfoSum
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBankInfoSumStub.js"></script>
function getBankInfoSum(aae008,aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae008 = aae008;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/bankpay/SocializationProvide/GetBankInfoSumAction.do?method=getBankInfoSum',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

