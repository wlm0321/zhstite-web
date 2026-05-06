//ODA Generated JavaScript Stub for PersonArchiveQueryVS.java.getMedicalYearPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedicalYearParaStub.js"></script>
function getMedicalYearPara(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/nsofz/personarchivequery/GetMedicalYearParaAction.do?method=getMedicalYearPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

