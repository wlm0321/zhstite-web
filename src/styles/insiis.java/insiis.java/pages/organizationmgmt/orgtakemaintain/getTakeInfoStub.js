//ODA Generated JavaScript Stub for OrgTakeMaintainVS.java.getTakeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTakeInfoStub.js"></script>
function getTakeInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/orgtakemaintain/GetTakeInfoAction.do?method=getTakeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

