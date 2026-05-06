//ODA Generated JavaScript Stub for InsureRegVS.java.getOrgInfoByEab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInfoByEab001Stub.js"></script>
function getOrgInfoByEab001(aab001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/GetOrgInfoByEab001Action.do?method=getOrgInfoByEab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

