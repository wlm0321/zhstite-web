//ODA Generated JavaScript Stub for MedicalPauseRestoreVS.java.checkOrgArrearsOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkOrgArrearsOrNotStub.js"></script>
function checkOrgArrearsOrNot(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalpauserestore/CheckOrgArrearsOrNotAction.do?method=checkOrgArrearsOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

