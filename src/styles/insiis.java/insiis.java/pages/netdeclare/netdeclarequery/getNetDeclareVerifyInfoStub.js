//ODA Generated JavaScript Stub for NetDeclareQueryVS.java.getNetDeclareVerifyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNetDeclareVerifyInfoStub.js"></script>
function getNetDeclareVerifyInfo(start,limit,aaa121,aae002beg,aae002end,orgInfo,aac003,aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aae002beg = aae002beg;
  ODA_TRANSMIT_OBJECT.aae002end = aae002end;
  ODA_TRANSMIT_OBJECT.orgInfo = orgInfo;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclarequery/GetNetDeclareVerifyInfoAction.do?method=getNetDeclareVerifyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

