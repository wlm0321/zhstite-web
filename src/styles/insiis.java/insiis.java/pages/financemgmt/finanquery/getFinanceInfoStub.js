//ODA Generated JavaScript Stub for FinanQueryVS.java.getFinanceInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceInfoStub.js"></script>
function getFinanceInfo(start,end,eaz109,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.eaz109 = eaz109;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/finanquery/GetFinanceInfoAction.do?method=getFinanceInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

