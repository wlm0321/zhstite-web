//ODA Generated JavaScript Stub for SpecialAccountVS.java.checkPersonNowTreatment
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonNowTreatmentStub.js"></script>
function checkPersonNowTreatment(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/specialaccount/CheckPersonNowTreatmentAction.do?method=checkPersonNowTreatment',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

