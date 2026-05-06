//ODA Generated JavaScript Stub for ExpenseEntryVS.java.findRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findRegInfoStub.js"></script>
function findRegInfo(aaz217,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz217 = aaz217;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expenseentry/FindRegInfoAction.do?method=findRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

