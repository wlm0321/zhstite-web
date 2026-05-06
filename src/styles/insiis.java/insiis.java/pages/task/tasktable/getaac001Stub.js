//ODA Generated JavaScript Stub for TaskTableVS.java.getaac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getaac001Stub.js"></script>
function getaac001(aaz308,jy,aga001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  ODA_TRANSMIT_OBJECT.jy = jy;
  ODA_TRANSMIT_OBJECT.aga001 = aga001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/tasktable/Getaac001Action.do?method=getaac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

