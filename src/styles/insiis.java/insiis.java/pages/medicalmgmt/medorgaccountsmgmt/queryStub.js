//ODA Generated JavaScript Stub for MedOrgAccountsMgmtVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(momdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.momdto = momdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medorgaccountsmgmt/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

