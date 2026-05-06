//ODA Generated JavaScript Stub for TransferAccountsVS.java.queryTransferAccounts
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryTransferAccountsStub.js"></script>
function queryTransferAccounts(taDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.taDTO = taDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/QueryTransferAccountsAction.do?method=queryTransferAccounts',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

