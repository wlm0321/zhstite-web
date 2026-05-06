//ODA Generated JavaScript Stub for OldAgeElementVS.java.retriveEae026Value
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveEae026ValueStub.js"></script>
function retriveEae026Value(aae001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/oldageelement/RetriveEae026ValueAction.do?method=retriveEae026Value',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

