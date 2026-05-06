//ODA Generated JavaScript Stub for TransferAccountsVS.java.queryTransferAccounts3
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryTransferAccounts3Stub.js"></script>
function queryTransferAccounts3(taDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.taDTO = taDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/QueryTransferAccounts3Action.do?method=queryTransferAccounts3',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

