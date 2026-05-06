//ODA Generated JavaScript Stub for YbdzjspzscVS.java.doSave
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doSaveStub.js"></script>
function doSave(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/ybdzjspzsc/DoSaveAction.do?method=doSave',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

