//ODA Generated JavaScript Stub for FamilyBedRegVS.java.checkFamBedRelReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkFamBedRelRegStub.js"></script>
function checkFamBedRelReg(chrDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.chrDTO = chrDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/familybedreg/CheckFamBedRelRegAction.do?method=checkFamBedRelReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

