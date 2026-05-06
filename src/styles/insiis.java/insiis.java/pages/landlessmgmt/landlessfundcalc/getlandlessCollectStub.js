//ODA Generated JavaScript Stub for LandlessFundCalcVS.java.getlandlessCollect
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getlandlessCollectStub.js"></script>
function getlandlessCollect(aaz002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/landlessfundcalc/GetlandlessCollectAction.do?method=getlandlessCollect',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

