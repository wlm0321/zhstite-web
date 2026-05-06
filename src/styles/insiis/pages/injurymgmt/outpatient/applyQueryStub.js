//ODA Generated JavaScript Stub for OutpacientVerifyVS.java.applyQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="applyQueryStub.js"></script>
function applyQuery(emdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.emdto = emdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/outpatient/ApplyQueryAction.do?method=applyQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

