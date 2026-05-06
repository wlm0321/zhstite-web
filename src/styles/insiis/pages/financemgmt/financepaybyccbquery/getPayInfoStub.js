//ODA Generated JavaScript Stub for FinancePayByCCBQueryVS.java.getPayInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPayInfoStub.js"></script>
function getPayInfo(ead185,aae140,ead202,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead185 = ead185;
  ODA_TRANSMIT_OBJECT.ead202 = ead202;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financepaybyccbquery/GetPayInfoAction.do?method=getPayInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

