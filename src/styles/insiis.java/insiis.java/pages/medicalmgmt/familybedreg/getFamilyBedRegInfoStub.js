//ODA Generated JavaScript Stub for FamilyBedRegVS.java.getFamilyBedRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFamilyBedRegInfoStub.js"></script>
function getFamilyBedRegInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familybedreg/GetFamilyBedRegInfoAction.do?method=getFamilyBedRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

