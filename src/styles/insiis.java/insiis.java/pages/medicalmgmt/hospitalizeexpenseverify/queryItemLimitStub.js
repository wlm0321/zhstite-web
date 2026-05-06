//ODA Generated JavaScript Stub for HospitalizeExpenseVerifyVS.java.queryItemLimit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemLimitStub.js"></script>
function queryItemLimit(emdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.emdto = emdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hospitalizeexpenseverify/QueryItemLimitAction.do?method=queryItemLimit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

