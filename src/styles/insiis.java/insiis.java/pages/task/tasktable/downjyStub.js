//ODA Generated JavaScript Stub for TaskTableVS.java.downjy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="downjyStub.js"></script>
function downjy(aaz308,jy,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  ODA_TRANSMIT_OBJECT.jy = jy;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/tasktable/DownjyAction.do?method=downjy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

