//ODA Generated JavaScript Stub for FinancePayByCCBConfirmVS.java.getConfirmInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getConfirmInfoStub.js"></script>
function getConfirmInfo(date,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.date = date;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financepaybyccbconfirm/GetConfirmInfoAction.do?method=getConfirmInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

