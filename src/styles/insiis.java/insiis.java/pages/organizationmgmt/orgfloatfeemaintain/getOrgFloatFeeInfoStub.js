//ODA Generated JavaScript Stub for OrgFloatFeeMaintainVS.java.getOrgFloatFeeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgFloatFeeInfoStub.js"></script>
function getOrgFloatFeeInfo(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/orgfloatfeemaintain/GetOrgFloatFeeInfoAction.do?method=getOrgFloatFeeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

