//ODA Generated JavaScript Stub for SpecialPropertyAlterVS.java.getPersonnelShuXing
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
function getPersonnelShuXing(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/specialpropertyalter/GetPersonnelShuXingAction.do?method=getPersonnelShuXing',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

