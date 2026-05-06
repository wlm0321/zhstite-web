//ODA Generated JavaScript Stub for YbdzjspzscVS.java.querykc51
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querykc51Stub.js"></script>
function querykc51(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/ybdzjspzsc/Querykc51Action.do?method=querykc51',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

