//ODA Generated JavaScript Stub for MaterMonthSettlementVerifyVS.java.queryItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemStub.js"></script>
function queryItem(amdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.amdto = amdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/matermonthsettlementverify/QueryItemAction.do?method=queryItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

