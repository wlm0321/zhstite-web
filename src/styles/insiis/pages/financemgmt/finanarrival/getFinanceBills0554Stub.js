//ODA Generated JavaScript Stub for FinanArrivalVS.java.getFinanceBills0554
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceBills0554Stub.js"></script>
function getFinanceBills0554(start,end,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.end = end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/finanarrival/GetFinanceBills0554Action.do?method=getFinanceBills0554',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

