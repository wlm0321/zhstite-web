//ODA Generated JavaScript Stub for OrgTerminateQueryVS.java.getOrgTerminateInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgTerminateInfoStub.js"></script>
function getOrgTerminateInfo(jsrq,aae036,flag,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.jsrq = jsrq;
  ODA_TRANSMIT_OBJECT.aae036 = aae036;
  ODA_TRANSMIT_OBJECT.flag = flag;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/orgterminatequery/GetOrgTerminateInfoAction.do?method=getOrgTerminateInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

