//ODA Generated JavaScript Stub for EgressHospitalizeVS.java.checklbf
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checklbfStub.js"></script>
function checklbf(chrDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.chrDTO = chrDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalize/ChecklbfAction.do?method=checklbf',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

