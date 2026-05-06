//ODA Generated JavaScript Stub for FinanceItemParaMaintainVS.java.getFinanceItemPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceItemParaStub.js"></script>
function getFinanceItemPara(ead005,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financeitemparamaintain/GetFinanceItemParaAction.do?method=getFinanceItemPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

