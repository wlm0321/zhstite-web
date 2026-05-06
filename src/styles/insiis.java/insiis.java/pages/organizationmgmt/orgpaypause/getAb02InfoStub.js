//ODA Generated JavaScript Stub for OrgPayPauseRestorVS.java.getAb02Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAb02InfoStub.js"></script>
function getAb02Info(aaz001,flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/orgpaypause/GetAb02InfoAction.do?method=getAb02Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

