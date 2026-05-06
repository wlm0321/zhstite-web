//ODA Generated JavaScript Stub for FeiShuiResultVS.java.getFeiShuidowning
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFeiShuidowningStub.js"></script>
function getFeiShuidowning(aae002a,aae002b,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002a = aae002a;
  ODA_TRANSMIT_OBJECT.aae002b = aae002b;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/feishuijk/GetFeiShuidowningAction.do?method=getFeiShuidowning',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

