//ODA Generated JavaScript Stub for PayForPatientRelocatedVS.java.showMedAcc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="showMedAccStub.js"></script>
function showMedAcc(pfesdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pfesdto = pfesdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforpatientrelocated/ShowMedAccAction.do?method=showMedAcc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

