//ODA Generated JavaScript Stub for FinanceClientParaMaintainVS.java.getFinanceClientPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceClientParaStub.js"></script>
function getFinanceClientPara(ead005,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financeclientparamaintain/GetFinanceClientParaAction.do?method=getFinanceClientPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

