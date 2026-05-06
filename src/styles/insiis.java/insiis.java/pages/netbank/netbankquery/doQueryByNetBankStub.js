//ODA Generated JavaScript Stub for NetBankQueryVS.java.doQueryByNetBank
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doQueryByNetBankStub.js"></script>
function doQueryByNetBank(gridJsonStr,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.gridJsonStr = gridJsonStr;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netbank/netbankquery/DoQueryByNetBankAction.do?method=doQueryByNetBank',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

