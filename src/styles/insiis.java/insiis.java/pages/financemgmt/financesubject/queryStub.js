//ODA Generated JavaScript Stub for FinanceSubjectVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(ead005,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financesubject/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

