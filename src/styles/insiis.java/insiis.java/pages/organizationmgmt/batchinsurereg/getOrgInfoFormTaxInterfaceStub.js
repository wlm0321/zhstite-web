//ODA Generated JavaScript Stub for BatchInsureRegVS.java.getOrgInfoFormTaxInterface
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgInfoFormTaxInterfaceStub.js"></script>
function getOrgInfoFormTaxInterface(aab020,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab020 = aab020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchinsurereg/GetOrgInfoFormTaxInterfaceAction.do?method=getOrgInfoFormTaxInterface',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

