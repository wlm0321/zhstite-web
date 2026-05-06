//ODA Generated JavaScript Stub for NetBankQueryVS.java.doQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doQueryStub.js"></script>
function doQuery(aae036_b,aae036_a,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae036_b = aae036_b;
  ODA_TRANSMIT_OBJECT.aae036_a = aae036_a;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netbank/netbankquery/DoQueryAction.do?method=doQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

