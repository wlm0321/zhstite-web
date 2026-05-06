//ODA Generated JavaScript Stub for personQueryInfoVS.java.saveErweima
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveErweimaStub.js"></script>
function saveErweima(path,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.path = path;
  ODA_TRANSMIT_OBJECT.aac001=aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/personquery/SaveErweimaAction.do?method=saveErweima',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

