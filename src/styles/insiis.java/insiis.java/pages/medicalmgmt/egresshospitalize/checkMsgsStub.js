//ODA Generated JavaScript Stub for EgressHospitalizeVS.java.checkMsgs
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMsgsStub.js"></script>
function checkMsgs(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/egresshospitalize/CheckMsgsAction.do?method=checkMsgs',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

