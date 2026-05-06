//ODA Generated JavaScript Stub for NetBankPaymentVS.java.doQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doQueryStub.js"></script>
function doQuery(eae054,aae036_b,aae036_a,aac003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae054 = eae054;
  ODA_TRANSMIT_OBJECT.aae036_b = aae036_b;
  ODA_TRANSMIT_OBJECT.aae036_a = aae036_a;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netbank/netbankpayment/DoQueryAction.do?method=doQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

