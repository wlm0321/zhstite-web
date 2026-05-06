//ODA Generated JavaScript Stub for TaskTableVS.java.SendBack
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="SendBackStub.js"></script>
function SendBack(aaz308,aab301,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/tasktable/SendBackAction.do?method=SendBack',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

