//ODA Generated JavaScript Stub for FinancePayByCCBAgainVS.java.getFailureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFailureInfoStub.js"></script>
function getFailureInfo(date,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.date = date;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financepaybyccbagain/GetFailureInfoAction.do?method=getFailureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

