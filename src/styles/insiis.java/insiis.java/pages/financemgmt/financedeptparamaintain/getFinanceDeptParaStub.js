//ODA Generated JavaScript Stub for FinanceDeptParaMaintainVS.java.getFinanceDeptPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceDeptParaStub.js"></script>
function getFinanceDeptPara(ead005,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financedeptparamaintain/GetFinanceDeptParaAction.do?method=getFinanceDeptPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

