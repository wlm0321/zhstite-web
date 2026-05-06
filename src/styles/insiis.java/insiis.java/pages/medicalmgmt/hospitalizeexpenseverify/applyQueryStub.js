//ODA Generated JavaScript Stub for HospitalizeExpenseVerifyVS.java.applyQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="applyQueryStub.js"></script>
function applyQuery(emdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.emdto = emdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hospitalizeexpenseverify/ApplyQueryAction.do?method=applyQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

