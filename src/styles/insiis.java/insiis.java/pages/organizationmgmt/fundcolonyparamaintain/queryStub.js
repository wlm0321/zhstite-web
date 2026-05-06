//ODA Generated JavaScript Stub for FundColonyParaMaintainVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/fundcolonyparamaintain/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

