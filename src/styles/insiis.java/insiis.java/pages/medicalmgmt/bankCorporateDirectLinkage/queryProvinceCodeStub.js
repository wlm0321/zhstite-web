//ODA Generated JavaScript Stub for TransferAccountsVS.java.queryProvinceCode
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryProvinceCodeStub.js"></script>
function queryProvinceCode(a,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.a = a;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/QueryProvinceCodeAction.do?method=queryProvinceCode',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

