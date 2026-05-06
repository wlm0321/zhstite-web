//ODA Generated JavaScript Stub for NetDeclareVS.java.getPersonAlterInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonAlterInfoStub.js"></script>
function getPersonAlterInfo(start,limit,cae002,cae003,cae005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  ODA_TRANSMIT_OBJECT.cae002 = cae002;
  ODA_TRANSMIT_OBJECT.cae003 = cae003;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclareverify/GetPersonAlterInfoAction.do?method=getPersonAlterInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

