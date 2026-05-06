//ODA Generated JavaScript Stub for TerminateRegVS.java.findOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOrgInfoStub.js"></script>
function findOrgInfo(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/terminatereg/FindOrgInfoAction.do?method=findOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

