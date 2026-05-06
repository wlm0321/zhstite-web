//ODA Generated JavaScript Stub for LandlessFundCalcVS.java.getAaz289
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz289Stub.js"></script>
function getAaz289(aaz289,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz289 = aaz289;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/landlessfundcalc/GetAaz289Action.do?method=getAaz289',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

