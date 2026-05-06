//ODA Generated JavaScript Stub for InspectRegVS.java.getAaz306ByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz306ByAaz001Stub.js"></script>
function getAaz306ByAaz001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/inspectreg/GetAaz306ByAaz001Action.do?method=getAaz306ByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

