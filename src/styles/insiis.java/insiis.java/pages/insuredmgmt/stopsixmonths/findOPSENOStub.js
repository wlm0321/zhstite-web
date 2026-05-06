//ODA Generated JavaScript Stub for StopSixMonthsVS.java.findOPSENO
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOPSENOStub.js"></script>
function findOPSENO(aaz002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/stopsixmonths/FindOPSENOAction.do?method=findOPSENO',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

