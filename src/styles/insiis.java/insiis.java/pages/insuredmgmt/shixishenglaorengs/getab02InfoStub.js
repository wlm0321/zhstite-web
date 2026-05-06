//ODA Generated JavaScript Stub for ShiXiShengLaoRenGSVS.java.getab02Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getab02InfoStub.js"></script>
function getab02Info(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/shixishenglaorengs/Getab02InfoAction.do?method=getab02Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

