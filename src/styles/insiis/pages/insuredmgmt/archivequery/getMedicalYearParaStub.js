//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getMedicalYearPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalYearParaStub.js"></script>
function getMedicalYearPara(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetMedicalYearParaAction.do?method=getMedicalYearPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

