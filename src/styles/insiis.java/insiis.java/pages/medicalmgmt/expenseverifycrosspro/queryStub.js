//ODA Generated JavaScript Stub for ExpenseVerifyCrossProVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(evdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.evdto = evdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expenseverifycrosspro/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

