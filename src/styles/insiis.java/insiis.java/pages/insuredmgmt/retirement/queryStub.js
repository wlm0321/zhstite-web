//ODA Generated JavaScript Stub for RetirementVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/retirement/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

