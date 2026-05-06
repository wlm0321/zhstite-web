//ODA Generated JavaScript Stub for OldAgeElementVS.java.retriveEic002Value
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveEic002ValueStub.js"></script>
function retriveEic002Value(aae180,eae026,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae180 = aae180;
  ODA_TRANSMIT_OBJECT.eae026 = eae026;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/oldageelement/RetriveEic002ValueAction.do?method=retriveEic002Value',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

