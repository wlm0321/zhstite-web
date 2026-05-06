//ODA Generated JavaScript Stub for YbdzjspzscVS.java.queryac02
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryac02Stub.js"></script>
function queryac02(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/ybdzjspzsc/Queryac02Action.do?method=queryac02',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

