//ODA Generated JavaScript Stub for InsureRegVS.java.getOrgBasePropertyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgBasePropertyInfoStub.js"></script>
function getOrgBasePropertyInfo(aab030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab030 = aab030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/GetOrgBasePropertyInfoAction.do?method=getOrgBasePropertyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

