//ODA Generated JavaScript Stub for CutInsureVS.java.yltxcheck
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="yltxcheckStub.js"></script>
function yltxcheck(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/YltxcheckAction.do?method=yltxcheck',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

