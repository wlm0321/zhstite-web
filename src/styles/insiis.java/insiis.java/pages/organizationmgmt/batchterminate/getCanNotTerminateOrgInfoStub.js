//ODA Generated JavaScript Stub for BatchTerminateVS.java.getCanNotTerminateOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCanNotTerminateOrgInfoStub.js"></script>
function getCanNotTerminateOrgInfo(ab01Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ab01Data = ab01Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchterminate/GetCanNotTerminateOrgInfoAction.do?method=getCanNotTerminateOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

