//ODA Generated JavaScript Stub for DiseaseCategoryMgmtVS.java.getIme
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getImeStub.js"></script>
function getIme(ekz021,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ekz021 = ekz021;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/diseasecategorymgmt/GetImeAction.do?method=getIme',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

