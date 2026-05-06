//ODA Generated JavaScript Stub for NetPaymentWageVerifyVS.java.getPaymentWageInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPaymentWageInfoStub.js"></script>
function getPaymentWageInfo(aac001,aab001,cae005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netpaymentwageverify2/GetPaymentWageInfoAction.do?method=getPaymentWageInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

