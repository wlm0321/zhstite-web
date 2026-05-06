//ODA Generated JavaScript Stub for InsureRegVS.java.getOrgInfoByAab030
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInfoByAab030Stub.js"></script>
function getOrgInfoByAab030(aab030,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab030 = aab030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/GetOrgInfoByAab030Action.do?method=getOrgInfoByAab030',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

