//ODA Generated JavaScript Stub for RegisterVS.java.getBassicMess
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBassicMessStub.js"></script>
function getBassicMess(aac002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/resourcesregister/GetBassicMessAction.do?method=getBassicMess',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

