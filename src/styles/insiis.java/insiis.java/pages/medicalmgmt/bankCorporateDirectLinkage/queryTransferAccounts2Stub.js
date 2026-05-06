//ODA Generated JavaScript Stub for TransferAccountsVS.java.queryTransferAccounts2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryTransferAccounts2Stub.js"></script>
function queryTransferAccounts2(taDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.taDTO = taDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/QueryTransferAccounts2Action.do?method=queryTransferAccounts2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

