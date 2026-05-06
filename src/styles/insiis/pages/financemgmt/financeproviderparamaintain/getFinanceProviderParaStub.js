//ODA Generated JavaScript Stub for FinanceProviderParaMaintainVS.java.getFinanceProviderPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceProviderParaStub.js"></script>
function getFinanceProviderPara(ead005,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financeproviderparamaintain/GetFinanceProviderParaAction.do?method=getFinanceProviderPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

