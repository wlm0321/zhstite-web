//ODA Generated JavaScript Stub for QueryFinishInfoVS.java.querybusiness
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querybusinessStub.js"></script>
function querybusiness(start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/queryfinishinfo/QuerybusinessAction.do?method=querybusiness',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

