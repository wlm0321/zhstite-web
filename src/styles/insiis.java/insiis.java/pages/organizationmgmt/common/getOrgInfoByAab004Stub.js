//ODA Generated JavaScript Stub for InsureRegVS.java.getOrgInfoByAae044
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInfoByAae044Stub.js"></script>
function getOrgInfoByAab004(aab004,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab004 = aab004;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/GetOrgInfoByAae044Action.do?method=getOrgInfoByAae044',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

