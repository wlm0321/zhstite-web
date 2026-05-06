//ODA Generated JavaScript Stub for BatchTransferVS.java.getPersonInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInfoByAaz001Stub.js"></script>
function getPersonInfoByAaz001(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchtransfer/GetPersonInfoByAaz001Action.do?method=getPersonInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

