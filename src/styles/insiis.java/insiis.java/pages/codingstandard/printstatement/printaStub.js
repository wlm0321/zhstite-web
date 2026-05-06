//ODA Generated JavaScript Stub for PrintStatementVS.java.printa
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="printaStub.js"></script>
function printa(eac001,response1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  ODA_TRANSMIT_OBJECT.response1 = response1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/codingstandard/printstatement/PrintaAction.do?method=printa',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

