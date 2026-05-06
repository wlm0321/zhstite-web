//ODA Generated JavaScript Stub for ReimburseEspeciallyVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(redto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.redto = redto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseespecially/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

