//ODA Generated JavaScript Stub for ExpenseEntryVS.java.getAddress
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAddressStub.js"></script>
function getAddress(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expenseentry/GetAddressAction.do?method=getAddress',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

