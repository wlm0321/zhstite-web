//ODA Generated JavaScript Stub for CheckApplyVS.java.produceHdpc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="produceHdpcStub.js"></script>
function produceHdpc(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/checkapply/ProduceHdpcAction.do?method=produceHdpc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

