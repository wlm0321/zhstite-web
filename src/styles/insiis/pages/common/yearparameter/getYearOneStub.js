//ODA Generated JavaScript Stub for YearParaMgmtVS.java.getYearOne
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getYearOneStub.js"></script>
function getYearOne(eaz047,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz047 = eaz047;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/yearparameter/GetYearOneAction.do?method=getYearOne',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

