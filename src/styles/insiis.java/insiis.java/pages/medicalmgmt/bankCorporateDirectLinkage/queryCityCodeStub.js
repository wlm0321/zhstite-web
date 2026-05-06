//ODA Generated JavaScript Stub for TransferAccountsVS.java.queryCityCode
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryCityCodeStub.js"></script>
function queryCityCode(qcDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qcDTO = qcDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/QueryCityCodeAction.do?method=queryCityCode',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

