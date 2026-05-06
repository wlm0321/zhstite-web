//ODA Generated JavaScript Stub for ExpenseEntryVS.java.findRecListInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findRecListInfoStub.js"></script>
function findRecListInfo(qemDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expenseentry/FindRecListInfoAction.do?method=findRecListInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

