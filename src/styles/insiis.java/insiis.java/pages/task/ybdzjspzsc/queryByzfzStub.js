//ODA Generated JavaScript Stub for YbdzjspzscVS.java.queryByzfz
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryByzfzStub.js"></script>
function queryByzfz(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/ybdzjspzsc/QueryByzfzAction.do?method=queryByzfz',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

