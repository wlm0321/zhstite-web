//ODA Generated JavaScript Stub for AddRegVS.java.getAic020ByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAic020ByAaz001Stub.js"></script>
function getAic020ByAaz001(aaz289,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz289 = aaz289;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/GetAic020ByAaz001Action.do?method=getAic020ByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

