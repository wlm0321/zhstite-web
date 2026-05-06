//ODA Generated JavaScript Stub for TaskTableVS.java.getCloblist
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCloblistStub.js"></script>
function getCloblist(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/tasktable/GetCloblistAction.do?method=getCloblist',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

