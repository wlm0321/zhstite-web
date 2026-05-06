//ODA Generated JavaScript Stub for MaterMonthSettlementVerifyVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(amdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.amdto = amdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/matermonthsettlementverify/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

