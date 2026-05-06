//ODA Generated JavaScript Stub for BatchAdjustImportVS.java.loadPersons
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadPersonsStub.js"></script>
function loadPersons(eae003,eae031,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.eae031 = eae031;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/batchadjustimport/LoadPersonsAction.do?method=loadPersons',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

