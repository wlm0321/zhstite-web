//ODA Generated JavaScript Stub for RepairCardVS.java.producecard
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="producecardStub.js"></script>
function producecard(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/repaircard/ProducecardAction.do?method=producecard',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

