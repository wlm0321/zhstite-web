//ODA Generated JavaScript Stub for YbdzjspzscVS.java.queryac02bysfz
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryac02bysfzStub.js"></script>
function queryac02bysfz(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/ybdzjspzsc/Queryac02bysfzAction.do?method=queryac02bysfz',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

