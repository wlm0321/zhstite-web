//ODA Generated JavaScript Stub for InjuryQueryVS.java.getquery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getqueryStub.js"></script>
function getquery(elc303,elc306,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.elc303 = elc303;
  ODA_TRANSMIT_OBJECT.elc306 = elc306;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/injuryquery/GetqueryAction.do?method=getquery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

