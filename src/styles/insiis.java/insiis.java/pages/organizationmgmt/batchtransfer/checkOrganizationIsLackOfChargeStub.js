//ODA Generated JavaScript Stub for BatchTransferVS.java.checkOrganizationIsLackOfCharge
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkOrganizationIsLackOfChargeStub.js"></script>
function checkOrganizationIsLackOfCharge(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchtransfer/CheckOrganizationIsLackOfChargeAction.do?method=checkOrganizationIsLackOfCharge',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

