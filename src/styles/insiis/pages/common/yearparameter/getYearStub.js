//ODA Generated JavaScript Stub for YearParaMgmtVS.java.getYear
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getYearStub.js"></script>
function getYear(eaa024,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaa024 = eaa024;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/yearparameter/GetYearAction.do?method=getYear',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

