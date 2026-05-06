//ODA Generated JavaScript Stub for TaskTableVS.java.query1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="query1Stub.js"></script>
function query1(obj,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.obj = obj;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/tasktable/Query1Action.do?method=query1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

