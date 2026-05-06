//ODA Generated JavaScript Stub for IndRiskParaMaintainVS.java.getIndRiskInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getIndRiskInfoStub.js"></script>
function getIndRiskInfo(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/indriskparamaintain/GetIndRiskInfoAction.do?method=getIndRiskInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

