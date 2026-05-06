//ODA Generated JavaScript Stub for InsureRegVS.java.getFatherOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFatherOrgInfoStub.js"></script>
function getFatherOrgInfo(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/GetFatherOrgInfoAction.do?method=getFatherOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

